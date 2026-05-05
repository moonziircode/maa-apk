package com.google.firebase.installations.b;

import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f10121a = {"*", "FCM", "GCM", BuildConfig.FLAVOR};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f10122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10123c;

    public b(com.google.firebase.b bVar) {
        this.f10122b = bVar.a().getSharedPreferences("com.google.android.gms.appid", 0);
        this.f10123c = a(bVar);
    }

    private static String a(com.google.firebase.b bVar) {
        String strC = bVar.c().c();
        if (strC != null) {
            return strC;
        }
        String strB = bVar.c().b();
        if (!strB.startsWith("1:") && !strB.startsWith("2:")) {
            return strB;
        }
        String[] strArrSplit = strB.split(":");
        if (strArrSplit.length != 4) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    private String a(String str, String str2) {
        return "|T|" + str + "|" + str2;
    }

    public String a() {
        synchronized (this.f10122b) {
            for (String str : f10121a) {
                String string = this.f10122b.getString(a(this.f10123c, str), null);
                if (string != null && !string.isEmpty()) {
                    if (string.startsWith("{")) {
                        string = a(string);
                    }
                    return string;
                }
            }
            return null;
        }
    }

    private String a(String str) {
        try {
            return new JSONObject(str).getString("token");
        } catch (JSONException unused) {
            return null;
        }
    }

    public String b() {
        synchronized (this.f10122b) {
            String strC = c();
            if (strC != null) {
                return strC;
            }
            return d();
        }
    }

    private String c() {
        String string;
        synchronized (this.f10122b) {
            string = this.f10122b.getString("|S|id", null);
        }
        return string;
    }

    private String d() {
        synchronized (this.f10122b) {
            String string = this.f10122b.getString("|S||P|", null);
            if (string == null) {
                return null;
            }
            PublicKey publicKeyB = b(string);
            if (publicKeyB == null) {
                return null;
            }
            return a(publicKeyB);
        }
    }

    private static String a(PublicKey publicKey) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKey.getEncoded());
            bArrDigest[0] = (byte) (((bArrDigest[0] & 15) + R.styleable.AppCompatTheme_tooltipForegroundColor) & 255);
            return Base64.encodeToString(bArrDigest, 0, 8, 11);
        } catch (NoSuchAlgorithmException unused) {
            Log.w("ContentValues", "Unexpected error, device missing required algorithms");
            return null;
        }
    }

    private PublicKey b(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 8)));
        } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e) {
            Log.w("ContentValues", "Invalid key stored " + e);
            return null;
        }
    }
}
