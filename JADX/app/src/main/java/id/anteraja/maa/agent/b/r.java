package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import id.anteraja.maa.agent.viewmodel.MaaAddressBookViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f12007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f12008d;
    public final AppCompatImageView e;
    public final ConstraintLayout f;
    public final FontTextView g;
    public final AppCompatImageView h;
    public final TabLayout i;
    public final ConstraintLayout j;
    public final ViewPager k;
    protected MaaAddressBookViewModel l;

    public abstract void a(MaaAddressBookViewModel maaAddressBookViewModel);

    protected r(Object obj, View view, int i, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, ConstraintLayout constraintLayout, FontTextView fontTextView, AppCompatImageView appCompatImageView4, TabLayout tabLayout, ConstraintLayout constraintLayout2, ViewPager viewPager) {
        super(obj, view, i);
        this.f12007c = appCompatImageView;
        this.f12008d = appCompatImageView2;
        this.e = appCompatImageView3;
        this.f = constraintLayout;
        this.g = fontTextView;
        this.h = appCompatImageView4;
        this.i = tabLayout;
        this.j = constraintLayout2;
        this.k = viewPager;
    }
}
