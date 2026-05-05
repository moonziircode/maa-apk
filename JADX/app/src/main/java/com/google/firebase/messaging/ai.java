package com.google.firebase.messaging;

import android.content.res.Resources;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import java.util.MissingFormatArgumentException;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f10233a;

    public ai(Bundle bundle) {
        Objects.requireNonNull(bundle, "data");
        this.f10233a = new Bundle(bundle);
    }

    private String h(String str) {
        if (!this.f10233a.containsKey(str) && str.startsWith("gcm.n.")) {
            String strM = m(str);
            if (this.f10233a.containsKey(strM)) {
                return strM;
            }
        }
        return str;
    }

    private static String i(String str) {
        return str.startsWith("gcm.n.") ? str.substring(6) : str;
    }

    private static boolean j(String str) {
        return str.startsWith("google.c.a.") || str.equals("from");
    }

    private static boolean k(String str) {
        return str.startsWith("google.c.") || str.startsWith("gcm.n.") || str.startsWith("gcm.notification.");
    }

    private static int l(String str) {
        int color = Color.parseColor(str);
        if (color != -16777216) {
            return color;
        }
        throw new IllegalArgumentException("Transparent color is invalid");
    }

    private static String m(String str) {
        return !str.startsWith("gcm.n.") ? str : str.replace("gcm.n.", "gcm.notification.");
    }

    Integer a() {
        Integer numC = c("gcm.n.notification_count");
        if (numC == null) {
            return null;
        }
        if (numC.intValue() >= 0) {
            return numC;
        }
        String strValueOf = String.valueOf(numC);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 67);
        sb.append("notificationCount is invalid: ");
        sb.append(strValueOf);
        sb.append(". Skipping setting notificationCount.");
        Log.w("FirebaseMessaging", sb.toString());
        return null;
    }

    public String a(Resources resources, String str, String str2) {
        String strE = e(str2);
        if (TextUtils.isEmpty(strE)) {
            return null;
        }
        int identifier = resources.getIdentifier(strE, "string", str);
        if (identifier == 0) {
            String strI = i(String.valueOf(str2).concat("_loc_key"));
            StringBuilder sb = new StringBuilder(String.valueOf(strI).length() + 49 + String.valueOf(str2).length());
            sb.append(strI);
            sb.append(" resource not found: ");
            sb.append(str2);
            sb.append(" Default value will be used.");
            Log.w("NotificationParams", sb.toString());
            return null;
        }
        Object[] objArrF = f(str2);
        if (objArrF == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, objArrF);
        } catch (MissingFormatArgumentException e) {
            String strI2 = i(str2);
            String string = Arrays.toString(objArrF);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strI2).length() + 58 + String.valueOf(string).length());
            sb2.append("Missing format argument for ");
            sb2.append(strI2);
            sb2.append(": ");
            sb2.append(string);
            sb2.append(" Default value will be used.");
            Log.w("NotificationParams", sb2.toString(), e);
            return null;
        }
    }

    public String a(String str) {
        return this.f10233a.getString(h(str));
    }

    Integer b() {
        Integer numC = c("gcm.n.notification_priority");
        if (numC == null) {
            return null;
        }
        if (numC.intValue() >= -2 && numC.intValue() <= 2) {
            return numC;
        }
        String strValueOf = String.valueOf(numC);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 72);
        sb.append("notificationPriority is invalid ");
        sb.append(strValueOf);
        sb.append(". Skipping setting notificationPriority.");
        Log.w("FirebaseMessaging", sb.toString());
        return null;
    }

    public String b(Resources resources, String str, String str2) {
        String strA = a(str2);
        return !TextUtils.isEmpty(strA) ? strA : a(resources, str, str2);
    }

    public boolean b(String str) {
        String strA = a(str);
        return "1".equals(strA) || Boolean.parseBoolean(strA);
    }

    Integer c() {
        Integer numC = c("gcm.n.visibility");
        if (numC == null) {
            return null;
        }
        if (numC.intValue() >= -1 && numC.intValue() <= 1) {
            return numC;
        }
        String strValueOf = String.valueOf(numC);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 53);
        sb.append("visibility is invalid: ");
        sb.append(strValueOf);
        sb.append(". Skipping setting visibility.");
        Log.w("NotificationParams", sb.toString());
        return null;
    }

    public Integer c(String str) {
        String strA = a(str);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(strA));
        } catch (NumberFormatException unused) {
            String strI = i(str);
            StringBuilder sb = new StringBuilder(String.valueOf(strI).length() + 38 + String.valueOf(strA).length());
            sb.append("Couldn't parse value of ");
            sb.append(strI);
            sb.append("(");
            sb.append(strA);
            sb.append(") into an int");
            Log.w("NotificationParams", sb.toString());
            return null;
        }
    }

    public Uri d() {
        String strA = a("gcm.n.link_android");
        if (TextUtils.isEmpty(strA)) {
            strA = a("gcm.n.link");
        }
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return Uri.parse(strA);
    }

    public Long d(String str) {
        String strA = a(str);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        try {
            return Long.valueOf(Long.parseLong(strA));
        } catch (NumberFormatException unused) {
            String strI = i(str);
            StringBuilder sb = new StringBuilder(String.valueOf(strI).length() + 38 + String.valueOf(strA).length());
            sb.append("Couldn't parse value of ");
            sb.append(strI);
            sb.append("(");
            sb.append(strA);
            sb.append(") into a long");
            Log.w("NotificationParams", sb.toString());
            return null;
        }
    }

    public String e() {
        String strA = a("gcm.n.sound2");
        return TextUtils.isEmpty(strA) ? a("gcm.n.sound") : strA;
    }

    public String e(String str) {
        return a(String.valueOf(str).concat("_loc_key"));
    }

    public long[] f() {
        JSONArray jSONArrayG = g("gcm.n.vibrate_timings");
        if (jSONArrayG == null) {
            return null;
        }
        try {
            if (jSONArrayG.length() <= 1) {
                throw new JSONException("vibrateTimings have invalid length");
            }
            int length = jSONArrayG.length();
            long[] jArr = new long[length];
            for (int i = 0; i < length; i++) {
                jArr[i] = jSONArrayG.optLong(i);
            }
            return jArr;
        } catch (NumberFormatException | JSONException unused) {
            String strValueOf = String.valueOf(jSONArrayG);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 74);
            sb.append("User defined vibrateTimings is invalid: ");
            sb.append(strValueOf);
            sb.append(". Skipping setting vibrateTimings.");
            Log.w("NotificationParams", sb.toString());
            return null;
        }
    }

    public Object[] f(String str) {
        JSONArray jSONArrayG = g(String.valueOf(str).concat("_loc_args"));
        if (jSONArrayG == null) {
            return null;
        }
        int length = jSONArrayG.length();
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = jSONArrayG.optString(i);
        }
        return strArr;
    }

    public JSONArray g(String str) {
        String strA = a(str);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        try {
            return new JSONArray(strA);
        } catch (JSONException unused) {
            String strI = i(str);
            StringBuilder sb = new StringBuilder(String.valueOf(strI).length() + 50 + String.valueOf(strA).length());
            sb.append("Malformed JSON for key ");
            sb.append(strI);
            sb.append(": ");
            sb.append(strA);
            sb.append(", falling back to default");
            Log.w("NotificationParams", sb.toString());
            return null;
        }
    }

    int[] g() {
        JSONArray jSONArrayG = g("gcm.n.light_settings");
        if (jSONArrayG == null) {
            return null;
        }
        int[] iArr = new int[3];
        try {
            if (jSONArrayG.length() != 3) {
                throw new JSONException("lightSettings don't have all three fields");
            }
            iArr[0] = l(jSONArrayG.optString(0));
            iArr[1] = jSONArrayG.optInt(1);
            iArr[2] = jSONArrayG.optInt(2);
            return iArr;
        } catch (IllegalArgumentException e) {
            String strValueOf = String.valueOf(jSONArrayG);
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 60 + String.valueOf(message).length());
            sb.append("LightSettings is invalid: ");
            sb.append(strValueOf);
            sb.append(". ");
            sb.append(message);
            sb.append(". Skipping setting LightSettings");
            Log.w("NotificationParams", sb.toString());
            return null;
        } catch (JSONException unused) {
            String strValueOf2 = String.valueOf(jSONArrayG);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf2).length() + 58);
            sb2.append("LightSettings is invalid: ");
            sb2.append(strValueOf2);
            sb2.append(". Skipping setting LightSettings");
            Log.w("NotificationParams", sb2.toString());
            return null;
        }
    }

    public Bundle h() {
        Bundle bundle = new Bundle(this.f10233a);
        for (String str : this.f10233a.keySet()) {
            if (k(str)) {
                bundle.remove(str);
            }
        }
        return bundle;
    }

    public Bundle i() {
        Bundle bundle = new Bundle(this.f10233a);
        for (String str : this.f10233a.keySet()) {
            if (!j(str)) {
                bundle.remove(str);
            }
        }
        return bundle;
    }

    public String j() {
        return a("gcm.n.android_channel_id");
    }

    public static boolean a(Bundle bundle) {
        return "1".equals(bundle.getString("gcm.n.e")) || "1".equals(bundle.getString(m("gcm.n.e")));
    }
}
