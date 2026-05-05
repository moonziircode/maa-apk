package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.q;
import com.google.android.gms.f.j.cw;
import com.google.android.gms.j.o;
import com.google.android.gms.measurement.internal.hd;
import com.google.firebase.installations.c;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class FirebaseAnalytics {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile FirebaseAnalytics f9531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cw f9532b;

    public FirebaseAnalytics(cw cwVar) {
        q.a(cwVar);
        this.f9532b = cwVar;
    }

    public static FirebaseAnalytics getInstance(Context context) {
        if (f9531a == null) {
            synchronized (FirebaseAnalytics.class) {
                if (f9531a == null) {
                    f9531a = new FirebaseAnalytics(cw.a(context, (String) null, (String) null, (String) null, (Bundle) null));
                }
            }
        }
        return f9531a;
    }

    public static hd getScionFrontendApiImplementation(Context context, Bundle bundle) {
        cw cwVarA = cw.a(context, (String) null, (String) null, (String) null, bundle);
        if (cwVarA == null) {
            return null;
        }
        return new a(cwVarA);
    }

    public void a(String str, Bundle bundle) {
        this.f9532b.a(str, bundle);
    }

    public String getFirebaseInstanceId() {
        try {
            return (String) o.a(c.b().e(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            throw new IllegalStateException(e);
        } catch (ExecutionException e2) {
            throw new IllegalStateException(e2.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Deprecated
    public void setCurrentScreen(Activity activity, String str, String str2) {
        this.f9532b.a(activity, str, str2);
    }
}
