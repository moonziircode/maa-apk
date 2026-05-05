package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.Fragment;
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
public final class bd extends Fragment implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static WeakHashMap<Activity, WeakReference<bd>> f5007a = new WeakHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, LifecycleCallback> f5008b = Collections.synchronizedMap(new androidx.b.a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5009c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Bundle f5010d;

    public static bd a(Activity activity) {
        bd bdVar;
        WeakReference<bd> weakReference = f5007a.get(activity);
        if (weakReference != null && (bdVar = weakReference.get()) != null) {
            return bdVar;
        }
        try {
            bd bdVar2 = (bd) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (bdVar2 == null || bdVar2.isRemoving()) {
                bdVar2 = new bd();
                activity.getFragmentManager().beginTransaction().add(bdVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            f5007a.put(activity, new WeakReference<>(bdVar2));
            return bdVar2;
        } catch (ClassCastException e) {
            throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
        }
    }

    @Override // com.google.android.gms.common.api.internal.h
    public final <T extends LifecycleCallback> T a(String str, Class<T> cls) {
        return cls.cast(this.f5008b.get(str));
    }

    @Override // com.google.android.gms.common.api.internal.h
    public final void a(String str, LifecycleCallback lifecycleCallback) {
        if (!this.f5008b.containsKey(str)) {
            this.f5008b.put(str, lifecycleCallback);
            if (this.f5009c > 0) {
                new com.google.android.gms.f.f.i(Looper.getMainLooper()).post(new bc(this, lifecycleCallback, str));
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

    @Override // com.google.android.gms.common.api.internal.h
    public final Activity a() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f5009c = 1;
        this.f5010d = bundle;
        for (Map.Entry<String, LifecycleCallback> entry : this.f5008b.entrySet()) {
            entry.getValue().a(bundle != null ? bundle.getBundle(entry.getKey()) : null);
        }
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f5009c = 2;
        Iterator<LifecycleCallback> it = this.f5008b.values().iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f5009c = 3;
        Iterator<LifecycleCallback> it = this.f5008b.values().iterator();
        while (it.hasNext()) {
            it.next().c();
        }
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator<LifecycleCallback> it = this.f5008b.values().iterator();
        while (it.hasNext()) {
            it.next().a(i, i2, intent);
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle == null) {
            return;
        }
        for (Map.Entry<String, LifecycleCallback> entry : this.f5008b.entrySet()) {
            Bundle bundle2 = new Bundle();
            entry.getValue().b(bundle2);
            bundle.putBundle(entry.getKey(), bundle2);
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f5009c = 4;
        Iterator<LifecycleCallback> it = this.f5008b.values().iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f5009c = 5;
        Iterator<LifecycleCallback> it = this.f5008b.values().iterator();
        while (it.hasNext()) {
            it.next().e();
        }
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator<LifecycleCallback> it = this.f5008b.values().iterator();
        while (it.hasNext()) {
            it.next().a(str, fileDescriptor, printWriter, strArr);
        }
    }
}
