package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import androidx.fragment.app.e;
import androidx.fragment.app.n;
import androidx.lifecycle.i;
import androidx.lifecycle.m;
import androidx.lifecycle.p;
import androidx.navigation.fragment.d;
import androidx.navigation.t;
import androidx.navigation.w;

/* JADX INFO: loaded from: classes.dex */
@w.b(a = "dialog")
public final class a extends w<C0073a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f2799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2800c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m f2801d = new m() { // from class: androidx.navigation.fragment.DialogFragmentNavigator$1
        @Override // androidx.lifecycle.m
        public void a(p pVar, i.a aVar) {
            if (aVar == i.a.ON_STOP) {
                androidx.fragment.app.d dVar = (androidx.fragment.app.d) pVar;
                if (dVar.d().isShowing()) {
                    return;
                }
                NavHostFragment.a(dVar).c();
            }
        }
    };

    public a(Context context, n nVar) {
        this.f2798a = context;
        this.f2799b = nVar;
    }

    @Override // androidx.navigation.w
    public boolean b() {
        if (this.f2800c == 0) {
            return false;
        }
        if (this.f2799b.h()) {
            Log.i("DialogFragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return false;
        }
        n nVar = this.f2799b;
        StringBuilder sb = new StringBuilder();
        sb.append("androidx-nav-fragment:navigator:dialog:");
        int i = this.f2800c - 1;
        this.f2800c = i;
        sb.append(i);
        e eVarA = nVar.a(sb.toString());
        if (eVarA != null) {
            eVarA.getLifecycle().b(this.f2801d);
            ((androidx.fragment.app.d) eVarA).a();
        }
        return true;
    }

    @Override // androidx.navigation.w
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0073a c() {
        return new C0073a(this);
    }

    @Override // androidx.navigation.w
    public androidx.navigation.n a(C0073a c0073a, Bundle bundle, t tVar, w.a aVar) {
        if (this.f2799b.h()) {
            Log.i("DialogFragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return null;
        }
        String strA = c0073a.a();
        if (strA.charAt(0) == '.') {
            strA = this.f2798a.getPackageName() + strA;
        }
        e eVarC = this.f2799b.C().c(this.f2798a.getClassLoader(), strA);
        if (!androidx.fragment.app.d.class.isAssignableFrom(eVarC.getClass())) {
            throw new IllegalArgumentException("Dialog destination " + c0073a.a() + " is not an instance of DialogFragment");
        }
        androidx.fragment.app.d dVar = (androidx.fragment.app.d) eVarC;
        dVar.setArguments(bundle);
        dVar.getLifecycle().a(this.f2801d);
        n nVar = this.f2799b;
        StringBuilder sb = new StringBuilder();
        sb.append("androidx-nav-fragment:navigator:dialog:");
        int i = this.f2800c;
        this.f2800c = i + 1;
        sb.append(i);
        dVar.a(nVar, sb.toString());
        return c0073a;
    }

    @Override // androidx.navigation.w
    public Bundle d() {
        if (this.f2800c == 0) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("androidx-nav-dialogfragment:navigator:count", this.f2800c);
        return bundle;
    }

    @Override // androidx.navigation.w
    public void a(Bundle bundle) {
        if (bundle != null) {
            this.f2800c = bundle.getInt("androidx-nav-dialogfragment:navigator:count", 0);
            for (int i = 0; i < this.f2800c; i++) {
                androidx.fragment.app.d dVar = (androidx.fragment.app.d) this.f2799b.a("androidx-nav-fragment:navigator:dialog:" + i);
                if (dVar != null) {
                    dVar.getLifecycle().a(this.f2801d);
                } else {
                    throw new IllegalStateException("DialogFragment " + i + " doesn't exist in the FragmentManager");
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.fragment.a$a, reason: collision with other inner class name */
    public static class C0073a extends androidx.navigation.n implements androidx.navigation.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f2802a;

        public C0073a(w<? extends C0073a> wVar) {
            super(wVar);
        }

        @Override // androidx.navigation.n
        public void a(Context context, AttributeSet attributeSet) {
            super.a(context, attributeSet);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, d.a.f2811c);
            String string = typedArrayObtainAttributes.getString(d.a.f2812d);
            if (string != null) {
                a(string);
            }
            typedArrayObtainAttributes.recycle();
        }

        public final C0073a a(String str) {
            this.f2802a = str;
            return this;
        }

        public final String a() {
            String str = this.f2802a;
            if (str != null) {
                return str;
            }
            throw new IllegalStateException("DialogFragment class was not set");
        }
    }
}
