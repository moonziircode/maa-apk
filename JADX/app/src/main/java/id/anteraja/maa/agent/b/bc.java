package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import id.anteraja.maa.agent.viewmodel.MaaDropoffViewAndEditViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bc extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11260d;
    public final FontButton e;
    public final FontButton f;
    public final ConstraintLayout g;
    public final ConstraintLayout h;
    public final Guideline i;
    public final TabLayout j;
    public final ConstraintLayout k;
    public final FontTextView l;
    public final FontTextView m;
    public final View n;
    public final ViewPager o;
    protected MaaDropoffViewAndEditViewModel p;

    public abstract void a(MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel);

    protected bc(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, FontButton fontButton2, FontButton fontButton3, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Guideline guideline, TabLayout tabLayout, ConstraintLayout constraintLayout3, FontTextView fontTextView, FontTextView fontTextView2, View view2, ViewPager viewPager) {
        super(obj, view, i);
        this.f11259c = appCompatImageView;
        this.f11260d = fontButton;
        this.e = fontButton2;
        this.f = fontButton3;
        this.g = constraintLayout;
        this.h = constraintLayout2;
        this.i = guideline;
        this.j = tabLayout;
        this.k = constraintLayout3;
        this.l = fontTextView;
        this.m = fontTextView2;
        this.n = view2;
        this.o = viewPager;
    }
}
