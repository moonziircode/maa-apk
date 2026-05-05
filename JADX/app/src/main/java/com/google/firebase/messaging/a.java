package com.google.firebase.messaging;

import android.R;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.k;
import java.util.concurrent.atomic.AtomicInteger;
import net.sqlcipher.database.SQLiteDatabase;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicInteger f10191a = new AtomicInteger((int) SystemClock.elapsedRealtime());

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$a, reason: collision with other inner class name */
    public static class C0225a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k.e f10192a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f10193b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10194c = 0;

        C0225a(k.e eVar, String str, int i) {
            this.f10192a = eVar;
            this.f10193b = str;
        }
    }

    private static int a() {
        return f10191a.incrementAndGet();
    }

    private static int a(int i) {
        return Build.VERSION.SDK_INT >= 23 ? 1140850688 : 1073741824;
    }

    private static int a(PackageManager packageManager, Resources resources, String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str2)) {
            int identifier = resources.getIdentifier(str2, "drawable", str);
            if (identifier != 0 && a(resources, identifier)) {
                return identifier;
            }
            int identifier2 = resources.getIdentifier(str2, "mipmap", str);
            if (identifier2 != 0 && a(resources, identifier2)) {
                return identifier2;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 61);
            sb.append("Icon resource ");
            sb.append(str2);
            sb.append(" not found. Notification will use default icon.");
            Log.w("FirebaseMessaging", sb.toString());
        }
        int i = bundle.getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i == 0 || !a(resources, i)) {
            try {
                i = packageManager.getApplicationInfo(str, 0).icon;
            } catch (PackageManager.NameNotFoundException e) {
                String strValueOf = String.valueOf(e);
                StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf).length() + 35);
                sb2.append("Couldn't get own application info: ");
                sb2.append(strValueOf);
                Log.w("FirebaseMessaging", sb2.toString());
            }
        }
        return (i == 0 || !a(resources, i)) ? R.drawable.sym_def_app_icon : i;
    }

    private static PendingIntent a(Context context, Intent intent) {
        return PendingIntent.getBroadcast(context, a(), new Intent("com.google.firebase.MESSAGING_EVENT").setComponent(new ComponentName(context, "com.google.firebase.iid.FirebaseInstanceIdReceiver")).putExtra("wrapped_intent", intent), a(1073741824));
    }

    private static PendingIntent a(Context context, ai aiVar, String str, PackageManager packageManager) {
        Intent intentA = a(str, aiVar, packageManager);
        if (intentA == null) {
            return null;
        }
        intentA.addFlags(67108864);
        intentA.putExtras(aiVar.h());
        if (a(aiVar)) {
            intentA.putExtra("gcm.n.analytics_data", aiVar.i());
        }
        return PendingIntent.getActivity(context, a(), intentA, a(1073741824));
    }

    private static Intent a(String str, ai aiVar, PackageManager packageManager) {
        String strA = aiVar.a("gcm.n.click_action");
        if (!TextUtils.isEmpty(strA)) {
            Intent intent = new Intent(strA);
            intent.setPackage(str);
            intent.setFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
            return intent;
        }
        Uri uriD = aiVar.d();
        if (uriD != null) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setPackage(str);
            intent2.setData(uriD);
            return intent2;
        }
        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            Log.w("FirebaseMessaging", "No activity found to launch app");
        }
        return launchIntentForPackage;
    }

    private static Uri a(String str, ai aiVar, Resources resources) {
        String strE = aiVar.e();
        if (TextUtils.isEmpty(strE)) {
            return null;
        }
        if ("default".equals(strE) || resources.getIdentifier(strE, "raw", str) == 0) {
            return RingtoneManager.getDefaultUri(2);
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 24 + String.valueOf(strE).length());
        sb.append("android.resource://");
        sb.append(str);
        sb.append("/raw/");
        sb.append(strE);
        return Uri.parse(sb.toString());
    }

    private static Bundle a(PackageManager packageManager, String str) {
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 128);
            if (applicationInfo != null && applicationInfo.metaData != null) {
                return applicationInfo.metaData;
            }
        } catch (PackageManager.NameNotFoundException e) {
            String strValueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 35);
            sb.append("Couldn't get own application info: ");
            sb.append(strValueOf);
            Log.w("FirebaseMessaging", sb.toString());
        }
        return Bundle.EMPTY;
    }

    static C0225a a(Context context, ai aiVar) {
        Bundle bundleA = a(context.getPackageManager(), context.getPackageName());
        return a(context, context.getPackageName(), aiVar, a(context, aiVar.j(), bundleA), context.getResources(), context.getPackageManager(), bundleA);
    }

    public static String a(Context context, String str, Bundle bundle) {
        String string;
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        try {
            if (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).targetSdkVersion >= 26) {
                NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                if (!TextUtils.isEmpty(str)) {
                    if (notificationManager.getNotificationChannel(str) != null) {
                        return str;
                    }
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + com.karumi.dexter.R.styleable.AppCompatTheme_windowMinWidthMajor);
                    sb.append("Notification Channel requested (");
                    sb.append(str);
                    sb.append(") has not been created by the app. Manifest configuration, or default, value will be used.");
                    Log.w("FirebaseMessaging", sb.toString());
                }
                String string2 = bundle.getString("com.google.firebase.messaging.default_notification_channel_id");
                if (TextUtils.isEmpty(string2)) {
                    Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                } else {
                    if (notificationManager.getNotificationChannel(string2) != null) {
                        return string2;
                    }
                    Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                }
                if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                    int identifier = context.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", context.getPackageName());
                    if (identifier == 0) {
                        Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                        string = "Misc";
                    } else {
                        string = context.getString(identifier);
                    }
                    notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", string, 3));
                }
                return "fcm_fallback_notification_channel";
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }

    private static boolean a(Resources resources, int i) {
        if (Build.VERSION.SDK_INT != 26) {
            return true;
        }
        try {
            if (!(resources.getDrawable(i, null) instanceof AdaptiveIconDrawable)) {
                return true;
            }
            StringBuilder sb = new StringBuilder(77);
            sb.append("Adaptive icons cannot be used in notifications. Ignoring icon id: ");
            sb.append(i);
            Log.e("FirebaseMessaging", sb.toString());
            return false;
        } catch (Resources.NotFoundException unused) {
            StringBuilder sb2 = new StringBuilder(66);
            sb2.append("Couldn't find resource ");
            sb2.append(i);
            sb2.append(", treating it as an invalid icon");
            Log.e("FirebaseMessaging", sb2.toString());
            return false;
        }
    }

    static boolean a(ai aiVar) {
        return aiVar.b("google.c.a.e");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    private static int b(ai aiVar) {
        boolean zB = aiVar.b("gcm.n.default_sound");
        ?? r0 = zB;
        if (aiVar.b("gcm.n.default_vibrate_timings")) {
            r0 = (zB ? 1 : 0) | 2;
        }
        return aiVar.b("gcm.n.default_light_settings") ? r0 | 4 : r0;
    }

    private static PendingIntent b(Context context, ai aiVar) {
        if (a(aiVar)) {
            return a(context, new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(aiVar.i()));
        }
        return null;
    }

    private static Integer b(Context context, String str, Bundle bundle) {
        if (Build.VERSION.SDK_INT < 21) {
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.valueOf(Color.parseColor(str));
            } catch (IllegalArgumentException unused) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 56);
                sb.append("Color is invalid: ");
                sb.append(str);
                sb.append(". Notification will use default color.");
                Log.w("FirebaseMessaging", sb.toString());
            }
        }
        int i = bundle.getInt("com.google.firebase.messaging.default_notification_color", 0);
        if (i != 0) {
            try {
                return Integer.valueOf(androidx.core.content.a.c(context, i));
            } catch (Resources.NotFoundException unused2) {
                Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
            }
        }
        return null;
    }

    private static String c(ai aiVar) {
        String strA = aiVar.a("gcm.n.tag");
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        StringBuilder sb = new StringBuilder(37);
        sb.append("FCM-Notification:");
        sb.append(jUptimeMillis);
        return sb.toString();
    }

    public static C0225a a(Context context, String str, ai aiVar, String str2, Resources resources, PackageManager packageManager, Bundle bundle) {
        k.e eVar = new k.e(context, str2);
        String strB = aiVar.b(resources, str, "gcm.n.title");
        if (!TextUtils.isEmpty(strB)) {
            eVar.a((CharSequence) strB);
        }
        String strB2 = aiVar.b(resources, str, "gcm.n.body");
        if (!TextUtils.isEmpty(strB2)) {
            eVar.b(strB2);
            eVar.a(new k.c().a(strB2));
        }
        eVar.a(a(packageManager, resources, str, aiVar.a("gcm.n.icon"), bundle));
        Uri uriA = a(str, aiVar, resources);
        if (uriA != null) {
            eVar.a(uriA);
        }
        eVar.a(a(context, aiVar, str, packageManager));
        PendingIntent pendingIntentB = b(context, aiVar);
        if (pendingIntentB != null) {
            eVar.b(pendingIntentB);
        }
        Integer numB = b(context, aiVar.a("gcm.n.color"), bundle);
        if (numB != null) {
            eVar.e(numB.intValue());
        }
        eVar.c(!aiVar.b("gcm.n.sticky"));
        eVar.d(aiVar.b("gcm.n.local_only"));
        String strA = aiVar.a("gcm.n.ticker");
        if (strA != null) {
            eVar.c(strA);
        }
        Integer numB2 = aiVar.b();
        if (numB2 != null) {
            eVar.d(numB2.intValue());
        }
        Integer numC = aiVar.c();
        if (numC != null) {
            eVar.f(numC.intValue());
        }
        Integer numA = aiVar.a();
        if (numA != null) {
            eVar.b(numA.intValue());
        }
        Long lD = aiVar.d("gcm.n.event_time");
        if (lD != null) {
            eVar.a(true);
            eVar.a(lD.longValue());
        }
        long[] jArrF = aiVar.f();
        if (jArrF != null) {
            eVar.a(jArrF);
        }
        int[] iArrG = aiVar.g();
        if (iArrG != null) {
            eVar.a(iArrG[0], iArrG[1], iArrG[2]);
        }
        eVar.c(b(aiVar));
        return new C0225a(eVar, c(aiVar), 0);
    }
}
