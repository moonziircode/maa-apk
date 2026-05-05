package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.messaging.a.a;
import com.google.firebase.messaging.a.b;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public class af {
    static com.google.firebase.messaging.a.a a(a.b bVar, Intent intent) {
        if (intent == null) {
            return null;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = Bundle.EMPTY;
        }
        a.C0226a c0226aA = com.google.firebase.messaging.a.a.a();
        c0226aA.a(c(extras));
        c0226aA.a(bVar);
        c0226aA.b(k(extras));
        c0226aA.c(b());
        c0226aA.a(a.d.ANDROID);
        c0226aA.a(m(extras));
        String strJ = j(extras);
        if (strJ != null) {
            c0226aA.a(strJ);
        }
        String strN = n(extras);
        if (strN != null) {
            c0226aA.e(strN);
        }
        String strD = d(extras);
        if (strD != null) {
            c0226aA.d(strD);
        }
        String strG = g(extras);
        if (strG != null) {
            c0226aA.f(strG);
        }
        String strF = f(extras);
        if (strF != null) {
            c0226aA.g(strF);
        }
        long jP = p(extras);
        if (jP > 0) {
            c0226aA.a(jP);
        }
        return c0226aA.a();
    }

    public static void a(Intent intent) {
        if (d(intent)) {
            a("_nr", intent.getExtras());
        }
        if (e(intent)) {
            a(a.b.MESSAGE_DELIVERED, intent, FirebaseMessaging.d());
        }
    }

    public static void a(Bundle bundle) {
        q(bundle);
        a("_no", bundle);
    }

    private static void a(a.b bVar, Intent intent, com.google.android.datatransport.g gVar) {
        if (gVar == null) {
            Log.e("FirebaseMessaging", "TransportFactory is null. Skip exporting message delivery metrics to Big Query");
            return;
        }
        com.google.firebase.messaging.a.a aVarA = a(bVar, intent);
        if (aVarA == null) {
            return;
        }
        try {
            com.google.android.datatransport.f fVarA = gVar.a("FCM_CLIENT_EVENT_LOGGING", com.google.firebase.messaging.a.b.class, com.google.android.datatransport.b.a("proto"), ag.f10228a);
            b.a aVarB = com.google.firebase.messaging.a.b.b();
            aVarB.a(aVarA);
            fVarA.a(com.google.android.datatransport.c.b(aVarB.a()));
        } catch (RuntimeException e) {
            Log.w("FirebaseMessaging", "Failed to send big query analytics payload.", e);
        }
    }

    static void a(String str, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = new Bundle();
        String strE = e(bundle);
        if (strE != null) {
            bundle2.putString("_nmid", strE);
        }
        String strF = f(bundle);
        if (strF != null) {
            bundle2.putString("_nmn", strF);
        }
        String strG = g(bundle);
        if (!TextUtils.isEmpty(strG)) {
            bundle2.putString("label", strG);
        }
        String strH = h(bundle);
        if (!TextUtils.isEmpty(strH)) {
            bundle2.putString("message_channel", strH);
        }
        String strN = n(bundle);
        if (strN != null) {
            bundle2.putString("_nt", strN);
        }
        String strI = i(bundle);
        if (strI != null) {
            try {
                bundle2.putInt("_nmt", Integer.parseInt(strI));
            } catch (NumberFormatException e) {
                Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e);
            }
        }
        String strO = o(bundle);
        if (strO != null) {
            try {
                bundle2.putInt("_ndt", Integer.parseInt(strO));
            } catch (NumberFormatException e2) {
                Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e2);
            }
        }
        String strL = l(bundle);
        if ("_nr".equals(str) || "_nf".equals(str)) {
            bundle2.putString("_nmc", strL);
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            String strValueOf = String.valueOf(bundle2);
            StringBuilder sb = new StringBuilder(str.length() + 37 + String.valueOf(strValueOf).length());
            sb.append("Logging to scion event=");
            sb.append(str);
            sb.append(" scionPayload=");
            sb.append(strValueOf);
            Log.d("FirebaseMessaging", sb.toString());
        }
        com.google.firebase.analytics.connector.a aVar = (com.google.firebase.analytics.connector.a) com.google.firebase.b.d().a(com.google.firebase.analytics.connector.a.class);
        if (aVar != null) {
            aVar.a("fcm", str, bundle2);
        } else {
            Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
        }
    }

    static boolean a() {
        ApplicationInfo applicationInfo;
        try {
            com.google.firebase.b.d();
            Context contextA = com.google.firebase.b.d().a();
            SharedPreferences sharedPreferences = contextA.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("export_to_big_query")) {
                return sharedPreferences.getBoolean("export_to_big_query", false);
            }
            try {
                PackageManager packageManager = contextA.getPackageManager();
                if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(contextA.getPackageName(), 128)) != null && applicationInfo.metaData != null && applicationInfo.metaData.containsKey("delivery_metrics_exported_to_big_query_enabled")) {
                    return applicationInfo.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            return false;
        } catch (IllegalStateException unused2) {
            Log.i("FirebaseMessaging", "FirebaseApp has not being initialized. Device might be in direct boot mode. Skip exporting delivery metrics to Big Query");
            return false;
        }
    }

    static String b() {
        return com.google.firebase.b.d().a().getPackageName();
    }

    public static void b(Intent intent) {
        a("_nd", intent.getExtras());
    }

    static int c(Bundle bundle) {
        Object obj = bundle.get("google.ttl");
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (!(obj instanceof String)) {
            return 0;
        }
        try {
            return Integer.parseInt((String) obj);
        } catch (NumberFormatException unused) {
            String strValueOf = String.valueOf(obj);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 13);
            sb.append("Invalid TTL: ");
            sb.append(strValueOf);
            Log.w("FirebaseMessaging", sb.toString());
            return 0;
        }
    }

    public static void c(Intent intent) {
        a("_nf", intent.getExtras());
    }

    static String d(Bundle bundle) {
        return bundle.getString("collapse_key");
    }

    public static boolean d(Intent intent) {
        if (intent == null || f(intent)) {
            return false;
        }
        return b(intent.getExtras());
    }

    static String e(Bundle bundle) {
        return bundle.getString("google.c.a.c_id");
    }

    public static boolean e(Intent intent) {
        if (intent == null || f(intent)) {
            return false;
        }
        return a();
    }

    static String f(Bundle bundle) {
        return bundle.getString("google.c.a.c_l");
    }

    private static boolean f(Intent intent) {
        return "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction());
    }

    static String g(Bundle bundle) {
        return bundle.getString("google.c.a.m_l");
    }

    static String h(Bundle bundle) {
        return bundle.getString("google.c.a.m_c");
    }

    static String i(Bundle bundle) {
        return bundle.getString("google.c.a.ts");
    }

    static String j(Bundle bundle) {
        String string = bundle.getString("google.message_id");
        return string == null ? bundle.getString("message_id") : string;
    }

    static String k(Bundle bundle) {
        String string = bundle.getString("google.to");
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        try {
            return (String) com.google.android.gms.j.o.a((com.google.android.gms.j.l) com.google.firebase.installations.c.a(com.google.firebase.b.d()).e());
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
    }

    static String l(Bundle bundle) {
        return true != ai.a(bundle) ? "data" : "display";
    }

    static a.c m(Bundle bundle) {
        return (bundle == null || !ai.a(bundle)) ? a.c.DATA_MESSAGE : a.c.DISPLAY_NOTIFICATION;
    }

    static String n(Bundle bundle) {
        String string = bundle.getString("from");
        if (string == null || !string.startsWith("/topics/")) {
            return null;
        }
        return string;
    }

    static String o(Bundle bundle) {
        if (bundle.containsKey("google.c.a.udt")) {
            return bundle.getString("google.c.a.udt");
        }
        return null;
    }

    static long p(Bundle bundle) {
        if (bundle.containsKey("google.c.sender.id")) {
            try {
                return Long.parseLong(bundle.getString("google.c.sender.id"));
            } catch (NumberFormatException e) {
                Log.w("FirebaseMessaging", "error parsing project number", e);
            }
        }
        com.google.firebase.b bVarD = com.google.firebase.b.d();
        String strC = bVarD.c().c();
        if (strC != null) {
            try {
                return Long.parseLong(strC);
            } catch (NumberFormatException e2) {
                Log.w("FirebaseMessaging", "error parsing sender ID", e2);
            }
        }
        String strB = bVarD.c().b();
        if (strB.startsWith("1:")) {
            String[] strArrSplit = strB.split(":");
            if (strArrSplit.length < 2) {
                return 0L;
            }
            String str = strArrSplit[1];
            if (str.isEmpty()) {
                return 0L;
            }
            try {
                return Long.parseLong(str);
            } catch (NumberFormatException e3) {
                Log.w("FirebaseMessaging", "error parsing app ID", e3);
            }
        } else {
            try {
                return Long.parseLong(strB);
            } catch (NumberFormatException e4) {
                Log.w("FirebaseMessaging", "error parsing app ID", e4);
            }
        }
        return 0L;
    }

    private static void q(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (!"1".equals(bundle.getString("google.c.a.tc"))) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Received event with track-conversion=false. Do not set user property");
                return;
            }
            return;
        }
        com.google.firebase.analytics.connector.a aVar = (com.google.firebase.analytics.connector.a) com.google.firebase.b.d().a(com.google.firebase.analytics.connector.a.class);
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Received event with track-conversion=true. Setting user property and reengagement event");
        }
        if (aVar == null) {
            Log.w("FirebaseMessaging", "Unable to set user property for conversion tracking:  analytics library is missing");
            return;
        }
        String string = bundle.getString("google.c.a.c_id");
        aVar.a("fcm", "_ln", string);
        Bundle bundle2 = new Bundle();
        bundle2.putString("source", "Firebase");
        bundle2.putString("medium", "notification");
        bundle2.putString("campaign", string);
        aVar.a("fcm", "_cmp", bundle2);
    }

    public static boolean b(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        return "1".equals(bundle.getString("google.c.a.e"));
    }
}
