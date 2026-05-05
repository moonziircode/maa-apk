package com.google.firebase.messaging;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import androidx.core.app.k;
import com.google.firebase.messaging.a;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f10303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f10304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ai f10305c;

    public c(Context context, ai aiVar, Executor executor) {
        this.f10303a = executor;
        this.f10304b = context;
        this.f10305c = aiVar;
    }

    private void a(k.e eVar, ad adVar) {
        if (adVar == null) {
            return;
        }
        try {
            Bitmap bitmap = (Bitmap) com.google.android.gms.j.o.a(adVar.a(), 5L, TimeUnit.SECONDS);
            eVar.a(bitmap);
            eVar.a(new k.b().a(bitmap).b((Bitmap) null));
        } catch (InterruptedException unused) {
            Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
            adVar.close();
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
            String strValueOf = String.valueOf(e.getCause());
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 26);
            sb.append("Failed to download image: ");
            sb.append(strValueOf);
            Log.w("FirebaseMessaging", sb.toString());
        } catch (TimeoutException unused2) {
            Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
            adVar.close();
        }
    }

    private void a(a.C0225a c0225a) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Showing notification");
        }
        ((NotificationManager) this.f10304b.getSystemService("notification")).notify(c0225a.f10193b, c0225a.f10194c, c0225a.f10192a.b());
    }

    private boolean b() {
        if (((KeyguardManager) this.f10304b.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            return false;
        }
        if (!com.google.android.gms.common.util.m.f()) {
            SystemClock.sleep(10L);
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.f10304b.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ActivityManager.RunningAppProcessInfo next = it.next();
                if (next.pid == iMyPid) {
                    if (next.importance == 100) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private ad c() {
        ad adVarA = ad.a(this.f10305c.a("gcm.n.image"));
        if (adVarA != null) {
            adVarA.a(this.f10303a);
        }
        return adVarA;
    }

    boolean a() {
        if (this.f10305c.b("gcm.n.noui")) {
            return true;
        }
        if (b()) {
            return false;
        }
        ad adVarC = c();
        a.C0225a c0225aA = a.a(this.f10304b, this.f10305c);
        a(c0225aA.f10192a, adVarC);
        a(c0225aA);
        return true;
    }
}
