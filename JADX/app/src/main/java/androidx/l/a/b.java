package androidx.l.a;

import android.content.Context;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KeyGenParameterSpec f2624b;

    /* JADX INFO: renamed from: androidx.l.a.b$b, reason: collision with other inner class name */
    public enum EnumC0065b {
        AES256_GCM
    }

    b(String str, Object obj) {
        this.f2623a = str;
        if (Build.VERSION.SDK_INT >= 23) {
            this.f2624b = (KeyGenParameterSpec) obj;
        } else {
            this.f2624b = null;
        }
    }

    public boolean a() {
        if (Build.VERSION.SDK_INT < 23) {
            return false;
        }
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            return keyStore.containsAlias(this.f2623a);
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException unused) {
            return false;
        }
    }

    public String toString() {
        return "MasterKey{keyAlias=" + this.f2623a + ", isKeyStoreBacked=" + a() + "}";
    }

    String b() {
        return this.f2623a;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f2626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private KeyGenParameterSpec f2627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private EnumC0065b f2628c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f2629d;
        private int e;
        private boolean f;
        private final Context g;

        public a(Context context) {
            this(context, "_androidx_security_master_key_");
        }

        public a(Context context, String str) {
            this.g = context.getApplicationContext();
            this.f2626a = str;
        }

        public a a(EnumC0065b enumC0065b) {
            if (AnonymousClass1.f2625a[enumC0065b.ordinal()] == 1) {
                if (Build.VERSION.SDK_INT >= 23 && this.f2627b != null) {
                    throw new IllegalArgumentException("KeyScheme set after setting a KeyGenParamSpec");
                }
                this.f2628c = enumC0065b;
                return this;
            }
            throw new IllegalArgumentException("Unsupported scheme: " + enumC0065b);
        }

        public b a() throws GeneralSecurityException, IOException {
            if (Build.VERSION.SDK_INT >= 23) {
                return b();
            }
            return new b(this.f2626a, null);
        }

        private b b() throws GeneralSecurityException, IOException {
            EnumC0065b enumC0065b = this.f2628c;
            if (enumC0065b == null && this.f2627b == null) {
                throw new IllegalArgumentException("build() called before setKeyGenParameterSpec or setKeyScheme.");
            }
            if (enumC0065b == EnumC0065b.AES256_GCM) {
                KeyGenParameterSpec.Builder keySize = new KeyGenParameterSpec.Builder(this.f2626a, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256);
                if (this.f2629d) {
                    keySize.setUserAuthenticationRequired(true).setUserAuthenticationValidityDurationSeconds(this.e);
                }
                if (Build.VERSION.SDK_INT >= 28 && this.f && this.g.getPackageManager().hasSystemFeature("android.hardware.strongbox_keystore")) {
                    keySize.setIsStrongBoxBacked(true);
                }
                this.f2627b = keySize.build();
            }
            KeyGenParameterSpec keyGenParameterSpec = this.f2627b;
            Objects.requireNonNull(keyGenParameterSpec, "KeyGenParameterSpec was null after build() check");
            return new b(c.a(keyGenParameterSpec), this.f2627b);
        }
    }

    /* JADX INFO: renamed from: androidx.l.a.b$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2625a;

        static {
            int[] iArr = new int[EnumC0065b.values().length];
            f2625a = iArr;
            try {
                iArr[EnumC0065b.AES256_GCM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }
}
