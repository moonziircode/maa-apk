package com.bumptech.glide.c;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class l implements Handler.Callback {
    private static final a i = new a() { // from class: com.bumptech.glide.c.l.1
        @Override // com.bumptech.glide.c.l.a
        public com.bumptech.glide.j a(com.bumptech.glide.b bVar, h hVar, m mVar, Context context) {
            return new com.bumptech.glide.j(bVar, hVar, mVar, context);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile com.bumptech.glide.j f3785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f3786d;
    private final a e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map<FragmentManager, k> f3783a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map<androidx.fragment.app.n, o> f3784b = new HashMap();
    private final androidx.b.a<View, androidx.fragment.app.e> f = new androidx.b.a<>();
    private final androidx.b.a<View, Fragment> g = new androidx.b.a<>();
    private final Bundle h = new Bundle();

    public interface a {
        com.bumptech.glide.j a(com.bumptech.glide.b bVar, h hVar, m mVar, Context context);
    }

    public l(a aVar) {
        this.e = aVar == null ? i : aVar;
        this.f3786d = new Handler(Looper.getMainLooper(), this);
    }

    private com.bumptech.glide.j b(Context context) {
        if (this.f3785c == null) {
            synchronized (this) {
                if (this.f3785c == null) {
                    this.f3785c = this.e.a(com.bumptech.glide.b.a(context.getApplicationContext()), new b(), new g(), context.getApplicationContext());
                }
            }
        }
        return this.f3785c;
    }

    public com.bumptech.glide.j a(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (com.bumptech.glide.h.k.b() && !(context instanceof Application)) {
            if (context instanceof androidx.fragment.app.f) {
                return a((androidx.fragment.app.f) context);
            }
            if (context instanceof Activity) {
                return a((Activity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return a(contextWrapper.getBaseContext());
                }
            }
        }
        return b(context);
    }

    public com.bumptech.glide.j a(androidx.fragment.app.f fVar) {
        if (com.bumptech.glide.h.k.c()) {
            return a(fVar.getApplicationContext());
        }
        c((Activity) fVar);
        return a(fVar, fVar.getSupportFragmentManager(), (androidx.fragment.app.e) null, d(fVar));
    }

    public com.bumptech.glide.j a(androidx.fragment.app.e eVar) {
        com.bumptech.glide.h.j.a(eVar.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (com.bumptech.glide.h.k.c()) {
            return a(eVar.getContext().getApplicationContext());
        }
        return a(eVar.getContext(), eVar.getChildFragmentManager(), eVar, eVar.isVisible());
    }

    public com.bumptech.glide.j a(Activity activity) {
        if (com.bumptech.glide.h.k.c()) {
            return a(activity.getApplicationContext());
        }
        c(activity);
        return a(activity, activity.getFragmentManager(), (Fragment) null, d(activity));
    }

    private static Activity c(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    private static void c(Activity activity) {
        if (Build.VERSION.SDK_INT >= 17 && activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    @Deprecated
    k b(Activity activity) {
        return a(activity.getFragmentManager(), (Fragment) null, d(activity));
    }

    private k a(FragmentManager fragmentManager, Fragment fragment, boolean z) {
        k kVar = (k) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (kVar == null && (kVar = this.f3783a.get(fragmentManager)) == null) {
            kVar = new k();
            kVar.a(fragment);
            if (z) {
                kVar.a().a();
            }
            this.f3783a.put(fragmentManager, kVar);
            fragmentManager.beginTransaction().add(kVar, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.f3786d.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return kVar;
    }

    @Deprecated
    private com.bumptech.glide.j a(Context context, FragmentManager fragmentManager, Fragment fragment, boolean z) {
        k kVarA = a(fragmentManager, fragment, z);
        com.bumptech.glide.j jVarB = kVarA.b();
        if (jVarB != null) {
            return jVarB;
        }
        com.bumptech.glide.j jVarA = this.e.a(com.bumptech.glide.b.a(context), kVarA.a(), kVarA.c(), context);
        kVarA.a(jVarA);
        return jVarA;
    }

    o a(Context context, androidx.fragment.app.n nVar) {
        return a(nVar, (androidx.fragment.app.e) null, d(context));
    }

    private static boolean d(Context context) {
        Activity activityC = c(context);
        return activityC == null || !activityC.isFinishing();
    }

    private o a(androidx.fragment.app.n nVar, androidx.fragment.app.e eVar, boolean z) {
        o oVar = (o) nVar.a("com.bumptech.glide.manager");
        if (oVar == null && (oVar = this.f3784b.get(nVar)) == null) {
            oVar = new o();
            oVar.a(eVar);
            if (z) {
                oVar.a().a();
            }
            this.f3784b.put(nVar, oVar);
            nVar.a().a(oVar, "com.bumptech.glide.manager").c();
            this.f3786d.obtainMessage(2, nVar).sendToTarget();
        }
        return oVar;
    }

    private com.bumptech.glide.j a(Context context, androidx.fragment.app.n nVar, androidx.fragment.app.e eVar, boolean z) {
        o oVarA = a(nVar, eVar, z);
        com.bumptech.glide.j jVarB = oVarA.b();
        if (jVarB != null) {
            return jVarB;
        }
        com.bumptech.glide.j jVarA = this.e.a(com.bumptech.glide.b.a(context), oVarA.a(), oVarA.c(), context);
        oVarA.a(jVarA);
        return jVarA;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Object obj;
        Object objRemove;
        Object obj2;
        int i2 = message.what;
        Object obj3 = null;
        boolean z = true;
        if (i2 == 1) {
            obj = (FragmentManager) message.obj;
            objRemove = this.f3783a.remove(obj);
        } else if (i2 == 2) {
            obj = (androidx.fragment.app.n) message.obj;
            objRemove = this.f3784b.remove(obj);
        } else {
            z = false;
            obj2 = null;
            if (z && obj3 == null && Log.isLoggable("RMRetriever", 5)) {
                Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
            }
            return z;
        }
        Object obj4 = obj;
        obj3 = objRemove;
        obj2 = obj4;
        if (z) {
            Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
        }
        return z;
    }
}
