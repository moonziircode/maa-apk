package com.bumptech.glide.c;

import android.content.Context;
import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class o extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.c.a f3790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f3791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<o> f3792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private o f3793d;
    private com.bumptech.glide.j e;
    private androidx.fragment.app.e f;

    public o() {
        this(new com.bumptech.glide.c.a());
    }

    public o(com.bumptech.glide.c.a aVar) {
        this.f3791b = new a();
        this.f3792c = new HashSet();
        this.f3790a = aVar;
    }

    public void a(com.bumptech.glide.j jVar) {
        this.e = jVar;
    }

    com.bumptech.glide.c.a a() {
        return this.f3790a;
    }

    public com.bumptech.glide.j b() {
        return this.e;
    }

    public m c() {
        return this.f3791b;
    }

    private void a(o oVar) {
        this.f3792c.add(oVar);
    }

    private void b(o oVar) {
        this.f3792c.remove(oVar);
    }

    Set<o> d() {
        o oVar = this.f3793d;
        if (oVar == null) {
            return Collections.emptySet();
        }
        if (equals(oVar)) {
            return Collections.unmodifiableSet(this.f3792c);
        }
        HashSet hashSet = new HashSet();
        for (o oVar2 : this.f3793d.d()) {
            if (c(oVar2.e())) {
                hashSet.add(oVar2);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    void a(androidx.fragment.app.e eVar) {
        androidx.fragment.app.n nVarB;
        this.f = eVar;
        if (eVar == null || eVar.getContext() == null || (nVarB = b(eVar)) == null) {
            return;
        }
        a(eVar.getContext(), nVarB);
    }

    private static androidx.fragment.app.n b(androidx.fragment.app.e eVar) {
        while (eVar.getParentFragment() != null) {
            eVar = eVar.getParentFragment();
        }
        return eVar.getFragmentManager();
    }

    private androidx.fragment.app.e e() {
        androidx.fragment.app.e parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f;
    }

    private boolean c(androidx.fragment.app.e eVar) {
        androidx.fragment.app.e eVarE = e();
        while (true) {
            androidx.fragment.app.e parentFragment = eVar.getParentFragment();
            if (parentFragment == null) {
                return false;
            }
            if (parentFragment.equals(eVarE)) {
                return true;
            }
            eVar = eVar.getParentFragment();
        }
    }

    private void a(Context context, androidx.fragment.app.n nVar) {
        f();
        o oVarA = com.bumptech.glide.b.a(context).g().a(context, nVar);
        this.f3793d = oVarA;
        if (equals(oVarA)) {
            return;
        }
        this.f3793d.a(this);
    }

    private void f() {
        o oVar = this.f3793d;
        if (oVar != null) {
            oVar.b(this);
            this.f3793d = null;
        }
    }

    @Override // androidx.fragment.app.e
    public void onAttach(Context context) {
        super.onAttach(context);
        androidx.fragment.app.n nVarB = b((androidx.fragment.app.e) this);
        if (nVarB == null) {
            if (Log.isLoggable("SupportRMFragment", 5)) {
                Log.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
            }
        } else {
            try {
                a(getContext(), nVarB);
            } catch (IllegalStateException e) {
                if (Log.isLoggable("SupportRMFragment", 5)) {
                    Log.w("SupportRMFragment", "Unable to register fragment with root", e);
                }
            }
        }
    }

    @Override // androidx.fragment.app.e
    public void onDetach() {
        super.onDetach();
        this.f = null;
        f();
    }

    @Override // androidx.fragment.app.e
    public void onStart() {
        super.onStart();
        this.f3790a.a();
    }

    @Override // androidx.fragment.app.e
    public void onStop() {
        super.onStop();
        this.f3790a.b();
    }

    @Override // androidx.fragment.app.e
    public void onDestroy() {
        super.onDestroy();
        this.f3790a.c();
        f();
    }

    @Override // androidx.fragment.app.e
    public String toString() {
        return super.toString() + "{parent=" + e() + "}";
    }

    private class a implements m {
        a() {
        }

        @Override // com.bumptech.glide.c.m
        public Set<com.bumptech.glide.j> a() {
            Set<o> setD = o.this.d();
            HashSet hashSet = new HashSet(setD.size());
            for (o oVar : setD) {
                if (oVar.b() != null) {
                    hashSet.add(oVar.b());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + o.this + "}";
        }
    }
}
