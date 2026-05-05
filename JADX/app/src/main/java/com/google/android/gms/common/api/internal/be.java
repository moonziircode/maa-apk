package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class be extends androidx.fragment.app.e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static WeakHashMap<androidx.fragment.app.f, WeakReference<be>> f5011a = new WeakHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, LifecycleCallback> f5012b = Collections.synchronizedMap(new androidx.b.a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5013c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Bundle f5014d;

    public static be a(androidx.fragment.app.f fVar) {
        be beVar;
        WeakReference<be> weakReference = f5011a.get(fVar);
        if (weakReference != null && (beVar = weakReference.get()) != null) {
            return beVar;
        }
        try {
            be beVar2 = (be) fVar.getSupportFragmentManager().a("SupportLifecycleFragmentImpl");
            if (beVar2 == null || beVar2.isRemoving()) {
                beVar2 = new be();
                fVar.getSupportFragmentManager().a().a(beVar2, "SupportLifecycleFragmentImpl").c();
            }
            f5011a.put(fVar, new WeakReference<>(beVar2));
            return beVar2;
        } catch (ClassCastException e) {
            throw new IllegalStateException("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
        }
    }

    @Override // com.google.android.gms.common.api.internal.h
    public final <T extends LifecycleCallback> T a(String str, Class<T> cls) {
        return cls.cast(this.f5012b.get(str));
    }

    @Override // com.google.android.gms.common.api.internal.h
    public final void a(String str, LifecycleCallback lifecycleCallback) {
        if (!this.f5012b.containsKey(str)) {
            this.f5012b.put(str, lifecycleCallback);
            if (this.f5013c > 0) {
                new com.google.android.gms.f.f.i(Looper.getMainLooper()).post(new bf(this, lifecycleCallback, str));
                return;
            }
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 59);
        sb.append("LifecycleCallback with tag ");
        sb.append(str);
        sb.append(" already added to this fragment.");
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // androidx.fragment.app.e
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f5013c = 1;
        this.f5014d = bundle;
        for (Map.Entry<String, LifecycleCallback> entry : this.f5012b.entrySet()) {
            entry.getValue().a(bundle != null ? bundle.getBundle(entry.getKey()) : null);
        }
    }

    @Override // androidx.fragment.app.e
    public final void onStart() {
        super.onStart();
        this.f5013c = 2;
        Iterator<LifecycleCallback> it = this.f5012b.values().iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    @Override // androidx.fragment.app.e
    public final void onResume() {
        super.onResume();
        this.f5013c = 3;
        Iterator<LifecycleCallback> it = this.f5012b.values().iterator();
        while (it.hasNext()) {
            it.next().c();
        }
    }

    @Override // androidx.fragment.app.e
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator<LifecycleCallback> it = this.f5012b.values().iterator();
        while (it.hasNext()) {
            it.next().a(i, i2, intent);
        }
    }

    @Override // androidx.fragment.app.e
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle == null) {
            return;
        }
        for (Map.Entry<String, LifecycleCallback> entry : this.f5012b.entrySet()) {
            Bundle bundle2 = new Bundle();
            entry.getValue().b(bundle2);
            bundle.putBundle(entry.getKey(), bundle2);
        }
    }

    @Override // androidx.fragment.app.e
    public final void onStop() {
        super.onStop();
        this.f5013c = 4;
        Iterator<LifecycleCallback> it = this.f5012b.values().iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }

    @Override // androidx.fragment.app.e
    public final void onDestroy() {
        super.onDestroy();
        this.f5013c = 5;
        Iterator<LifecycleCallback> it = this.f5012b.values().iterator();
        while (it.hasNext()) {
            it.next().e();
        }
    }

    @Override // androidx.fragment.app.e
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator<LifecycleCallback> it = this.f5012b.values().iterator();
        while (it.hasNext()) {
            it.next().a(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.common.api.internal.h
    public final /* synthetic */ Activity a() {
        return getActivity();
    }
}
