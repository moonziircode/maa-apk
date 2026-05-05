package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class ar extends LifecycleCallback implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected volatile boolean f4984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final AtomicReference<at> f4985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final com.google.android.gms.common.e f4986d;
    private final Handler e;

    protected abstract void a(com.google.android.gms.common.b bVar, int i);

    protected abstract void f();

    ar(h hVar, com.google.android.gms.common.e eVar) {
        super(hVar);
        this.f4985c = new AtomicReference<>(null);
        this.e = new com.google.android.gms.f.c.e(Looper.getMainLooper());
        this.f4986d = eVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        a(new com.google.android.gms.common.b(13, null), a(this.f4985c.get()));
        g();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void a(Bundle bundle) {
        super.a(bundle);
        if (bundle != null) {
            this.f4985c.set(bundle.getBoolean("resolving_error", false) ? new at(new com.google.android.gms.common.b(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void b(Bundle bundle) {
        super.b(bundle);
        at atVar = this.f4985c.get();
        if (atVar != null) {
            bundle.putBoolean("resolving_error", true);
            bundle.putInt("failed_client_id", atVar.a());
            bundle.putInt("failed_status", atVar.b().c());
            bundle.putParcelable("failed_resolution", atVar.b().d());
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void b() {
        super.b();
        this.f4984b = true;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void a(int i, int i2, Intent intent) {
        at atVar = this.f4985c.get();
        if (i != 1) {
            if (i != 2) {
                z = false;
            } else {
                int iA = this.f4986d.a(a());
                z = iA == 0;
                if (atVar == null) {
                    return;
                }
                if (atVar.b().c() == 18 && iA == 18) {
                    return;
                }
            }
        } else if (i2 != -1) {
            if (i2 == 0) {
                if (atVar == null) {
                    return;
                }
                at atVar2 = new at(new com.google.android.gms.common.b(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, atVar.b().toString()), a(atVar));
                this.f4985c.set(atVar2);
                atVar = atVar2;
            }
            z = false;
        }
        if (z) {
            g();
        } else if (atVar != null) {
            a(atVar.b(), atVar.a());
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void d() {
        super.d();
        this.f4984b = false;
    }

    protected final void g() {
        this.f4985c.set(null);
        f();
    }

    public final void b(com.google.android.gms.common.b bVar, int i) {
        at atVar = new at(bVar, i);
        if (this.f4985c.compareAndSet(null, atVar)) {
            this.e.post(new as(this, atVar));
        }
    }

    private static int a(at atVar) {
        if (atVar == null) {
            return -1;
        }
        return atVar.a();
    }
}
