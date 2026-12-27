package app.googletts.extension;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Log;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Security;

/**
 * Google's speech app opens no internet connection, so downloads no voice, until Google Play services has given it a
 * TLS library. This gives it the one in Morphe MicroG 8.0 or newer. Without a usable MicroG the app keeps Android's
 * own library, like every other app. Certificates and server names are checked as usual in both cases.
 * <p>
 * Logcat tag: {@code GoogleTtsPatch}.
 */
@SuppressWarnings("unused")
public final class SecureConnection {
    private static final String TAG = "GoogleTtsPatch";
    private static final String MICROG = "app.morphe.android.gms";
    /** MorpheApp's signing certificate (SHA-256). MicroG's code runs inside this app, so only theirs is loaded. */
    private static final BigInteger MORPHE =
            new BigInteger("0b6c9515afb195fac59601696ba0a7907a0b217ccf720b43148427ccf64343e7", 16);
    private static final String INSTALLER = "com.google.android.gms.providerinstaller.ProviderInstallerImpl";
    private static final String LIBRARY = "GmsCore_OpenSSL";

    private enum Source { UNKNOWN, MICROG, ANDROID }

    private static Source source = Source.UNKNOWN;

    private SecureConnection() {
    }

    /** Injection point: runs before each new secure connection, and decides once per start of the app. */
    public static synchronized void prepare(Object context) {
        if (source != Source.UNKNOWN) return;
        source = Source.ANDROID;
        String reason = "no Morphe MicroG 8";
        try {
            if (isMorphes((Context) context)) {
                reason = load((Context) context) ? null : "MicroG gave no TLS library";
            }
        } catch (Throwable error) {
            reason = String.valueOf(error);
        }
        if (reason == null) source = Source.MICROG;
        else Security.removeProvider(LIBRARY); // Nothing half-started stays behind.
        Log.i(TAG, "TLS from " + source + (reason == null ? "" : ": " + reason));
    }

    private static boolean isMorphes(Context context) throws Exception {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.P) return false;
        PackageInfo microG;
        try {
            microG = context.getPackageManager().getPackageInfo(MICROG, PackageManager.GET_SIGNING_CERTIFICATES);
        } catch (PackageManager.NameNotFoundException missing) {
            return false;
        }
        if (microG.signingInfo == null || microG.signingInfo.hasMultipleSigners()) return false;
        Signature[] current = microG.signingInfo.getApkContentsSigners();
        byte[] digest = MessageDigest.getInstance("SHA-256").digest(current[0].toByteArray());
        return new BigInteger(1, digest).equals(MORPHE);
    }

    private static boolean load(Context context) throws Exception {
        Context microG = context.createPackageContext(MICROG,
                Context.CONTEXT_IGNORE_SECURITY | Context.CONTEXT_INCLUDE_CODE);
        Class<?> installer = Class.forName(INSTALLER, true, microG.getClassLoader());
        installer.getMethod("insertProvider", Context.class).invoke(null, microG);
        Provider library = Security.getProvider(LIBRARY);
        return library != null && library.getService("SSLContext", "TLS") != null;
    }
}
