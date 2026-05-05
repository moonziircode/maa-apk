package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ag extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f11238d;
    public final AppCompatImageView e;
    public final ConstraintLayout f;
    public final TabLayout g;
    public final ConstraintLayout h;
    public final ViewPager i;

    protected ag(Object obj, View view, int i, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, ConstraintLayout constraintLayout, TabLayout tabLayout, ConstraintLayout constraintLayout2, ViewPager viewPager) {
        super(obj, view, i);
        this.f11237c = appCompatImageView;
        this.f11238d = appCompatImageView2;
        this.e = appCompatImageView3;
        this.f = constraintLayout;
        this.g = tabLayout;
        this.h = constraintLayout2;
        this.i = viewPager;
    }
}
