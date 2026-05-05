package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.ClaimBulkyViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class gq extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11491d;
    public final FontButton e;
    public final ConstraintLayout f;
    public final ConstraintLayout g;
    public final TabLayout h;
    public final ConstraintLayout i;
    public final FontTextView j;
    public final FontTextView k;
    public final View l;
    public final ViewPager m;
    protected ClaimBulkyViewModel n;

    public abstract void a(ClaimBulkyViewModel claimBulkyViewModel);

    protected gq(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, FontButton fontButton2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TabLayout tabLayout, ConstraintLayout constraintLayout3, FontTextView fontTextView, FontTextView fontTextView2, View view2, ViewPager viewPager) {
        super(obj, view, i);
        this.f11490c = appCompatImageView;
        this.f11491d = fontButton;
        this.e = fontButton2;
        this.f = constraintLayout;
        this.g = constraintLayout2;
        this.h = tabLayout;
        this.i = constraintLayout3;
        this.j = fontTextView;
        this.k = fontTextView2;
        this.l = view2;
        this.m = viewPager;
    }

    public static gq a(LayoutInflater layoutInflater) {
        return a(layoutInflater, androidx.databinding.e.a());
    }

    @Deprecated
    public static gq a(LayoutInflater layoutInflater, Object obj) {
        return (gq) ViewDataBinding.a(layoutInflater, b.g.br, (ViewGroup) null, false, obj);
    }
}
