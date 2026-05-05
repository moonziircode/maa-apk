package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.e;
import androidx.navigation.fragment.c;
import androidx.navigation.fragment.d;
import androidx.navigation.j;
import androidx.navigation.r;
import androidx.navigation.v;
import androidx.navigation.w;

/* JADX INFO: loaded from: classes.dex */
public class NavHostFragment extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r f2794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f2795b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2797d;

    public static j a(e eVar) {
        for (e parentFragment = eVar; parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
            if (parentFragment instanceof NavHostFragment) {
                return ((NavHostFragment) parentFragment).a();
            }
            e eVarB = parentFragment.requireFragmentManager().B();
            if (eVarB instanceof NavHostFragment) {
                return ((NavHostFragment) eVarB).a();
            }
        }
        View f14172a = eVar.getF14172a();
        if (f14172a != null) {
            return v.a(f14172a);
        }
        throw new IllegalStateException("Fragment " + eVar + " does not have a NavController set");
    }

    public final j a() {
        r rVar = this.f2794a;
        if (rVar != null) {
            return rVar;
        }
        throw new IllegalStateException("NavController is not available before onCreate()");
    }

    @Override // androidx.fragment.app.e
    public void onAttach(Context context) {
        super.onAttach(context);
        if (this.f2797d) {
            requireFragmentManager().a().b(this).b();
        }
    }

    @Override // androidx.fragment.app.e
    public void onCreate(Bundle bundle) {
        Bundle bundle2;
        super.onCreate(bundle);
        r rVar = new r(requireContext());
        this.f2794a = rVar;
        rVar.a(this);
        this.f2794a.a(requireActivity().getOnBackPressedDispatcher());
        r rVar2 = this.f2794a;
        Boolean bool = this.f2795b;
        rVar2.a(bool != null && bool.booleanValue());
        this.f2795b = null;
        this.f2794a.a(getViewModelStore());
        a(this.f2794a);
        if (bundle != null) {
            bundle2 = bundle.getBundle("android-support-nav:fragment:navControllerState");
            if (bundle.getBoolean("android-support-nav:fragment:defaultHost", false)) {
                this.f2797d = true;
                requireFragmentManager().a().b(this).b();
            }
        } else {
            bundle2 = null;
        }
        if (bundle2 != null) {
            this.f2794a.a(bundle2);
        }
        int i = this.f2796c;
        if (i != 0) {
            this.f2794a.a(i);
            return;
        }
        Bundle arguments = getArguments();
        int i2 = arguments != null ? arguments.getInt("android-support-nav:fragment:graphId") : 0;
        Bundle bundle3 = arguments != null ? arguments.getBundle("android-support-nav:fragment:startDestinationArgs") : null;
        if (i2 != 0) {
            this.f2794a.a(i2, bundle3);
        }
    }

    protected void a(j jVar) {
        jVar.b().a(new a(requireContext(), getChildFragmentManager()));
        jVar.b().a(b());
    }

    @Override // androidx.fragment.app.e
    public void onPrimaryNavigationFragmentChanged(boolean z) {
        r rVar = this.f2794a;
        if (rVar != null) {
            rVar.a(z);
        } else {
            this.f2795b = Boolean.valueOf(z);
        }
    }

    @Deprecated
    protected w<? extends c.a> b() {
        return new c(requireContext(), getChildFragmentManager(), getId());
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        frameLayout.setId(getId());
        return frameLayout;
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (!(view instanceof ViewGroup)) {
            throw new IllegalStateException("created host view " + view + " is not a ViewGroup");
        }
        v.a(view, this.f2794a);
        if (view.getParent() != null) {
            View view2 = (View) view.getParent();
            if (view2.getId() == getId()) {
                v.a(view2, this.f2794a);
            }
        }
    }

    @Override // androidx.fragment.app.e
    public void onInflate(Context context, AttributeSet attributeSet, Bundle bundle) {
        super.onInflate(context, attributeSet, bundle);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.a.o);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(d.a.p, 0);
        if (resourceId != 0) {
            this.f2796c = resourceId;
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, d.a.q);
        if (typedArrayObtainStyledAttributes2.getBoolean(d.a.r, false)) {
            this.f2797d = true;
        }
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.fragment.app.e
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Bundle bundleH = this.f2794a.h();
        if (bundleH != null) {
            bundle.putBundle("android-support-nav:fragment:navControllerState", bundleH);
        }
        if (this.f2797d) {
            bundle.putBoolean("android-support-nav:fragment:defaultHost", true);
        }
    }
}
