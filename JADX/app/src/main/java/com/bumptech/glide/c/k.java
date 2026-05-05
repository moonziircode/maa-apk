package com.bumptech.glide.c;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class k extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.c.a f3778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f3779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<k> f3780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.bumptech.glide.j f3781d;
    private k e;
    private Fragment f;

    public k() {
        this(new com.bumptech.glide.c.a());
    }

    k(com.bumptech.glide.c.a aVar) {
        this.f3779b = new a();
        this.f3780c = new HashSet();
        this.f3778a = aVar;
    }

    public void a(com.bumptech.glide.j jVar) {
        this.f3781d = jVar;
    }

    com.bumptech.glide.c.a a() {
        return this.f3778a;
    }

    public com.bumptech.glide.j b() {
        return this.f3781d;
    }

    public m c() {
        return this.f3779b;
    }

    private void a(k kVar) {
        this.f3780c.add(kVar);
    }

    private void b(k kVar) {
        this.f3780c.remove(kVar);
    }

    Set<k> d() {
        if (equals(this.e)) {
            return Collections.unmodifiableSet(this.f3780c);
        }
        if (this.e == null || Build.VERSION.SDK_INT < 17) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet();
        for (k kVar : this.e.d()) {
            if (b(kVar.getParentFragment())) {
                hashSet.add(kVar);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    void a(Fragment fragment) {
        this.f = fragment;
        if (fragment == null || fragment.getActivity() == null) {
            return;
        }
        a(fragment.getActivity());
    }

    private Fragment e() {
        Fragment parentFragment = Build.VERSION.SDK_INT >= 17 ? getParentFragment() : null;
        return parentFragment != null ? parentFragment : this.f;
    }

    private boolean b(Fragment fragment) {
        Fragment parentFragment = getParentFragment();
        while (true) {
            Fragment parentFragment2 = fragment.getParentFragment();
            if (parentFragment2 == null) {
                return false;
            }
            if (parentFragment2.equals(parentFragment)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    private void a(Activity activity) {
        f();
        k kVarB = com.bumptech.glide.b.a(activity).g().b(activity);
        this.e = kVarB;
        if (equals(kVarB)) {
            return;
        }
        this.e.a(this);
    }

    private void f() {
        k kVar = this.e;
        if (kVar != null) {
            kVar.b(this);
            this.e = null;
        }
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            a(activity);
        } catch (IllegalStateException e) {
            if (Log.isLoggable("RMFragment", 5)) {
                Log.w("RMFragment", "Unable to register fragment with root", e);
            }
        }
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        f();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f3778a.a();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f3778a.b();
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f3778a.c();
        f();
    }

    @Override // android.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + e() + "}";
    }

    private class a implements m {
        a() {
        }

        @Override // com.bumptech.glide.c.m
        public Set<com.bumptech.glide.j> a() {
            Set<k> setD = k.this.d();
            HashSet hashSet = new HashSet(setD.size());
            for (k kVar : setD) {
                if (kVar.b() != null) {
                    hashSet.add(kVar.b());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + k.this + "}";
        }
    }
}
