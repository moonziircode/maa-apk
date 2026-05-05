package com.google.android.gms.f.j;

import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class bb extends bh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<Bundle> f5836a = new AtomicReference<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5837b;

    public static final <T> T a(Bundle bundle, Class<T> cls) {
        Object obj;
        if (bundle == null || (obj = bundle.get("r")) == null) {
            return null;
        }
        try {
            return cls.cast(obj);
        } catch (ClassCastException e) {
            Log.w("AM", String.format("Unexpected object type. Expected, Received: %s, %s", cls.getCanonicalName(), obj.getClass().getCanonicalName()), e);
            throw e;
        }
    }

    public final Bundle a(long j) {
        Bundle bundle;
        synchronized (this.f5836a) {
            if (!this.f5837b) {
                try {
                    this.f5836a.wait(j);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = this.f5836a.get();
        }
        return bundle;
    }

    @Override // com.google.android.gms.f.j.bi
    public final void a(Bundle bundle) {
        synchronized (this.f5836a) {
            try {
                this.f5836a.set(bundle);
                this.f5837b = true;
            } finally {
                this.f5836a.notify();
            }
        }
    }

    public final String b(long j) {
        return (String) a(a(j), String.class);
    }
}
