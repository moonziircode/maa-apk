package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dn extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11344d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final TabLayout g;
    public final ConstraintLayout h;
    public final FontTextView i;
    public final ViewPager j;

    protected dn(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TabLayout tabLayout, ConstraintLayout constraintLayout3, FontTextView fontTextView, ViewPager viewPager) {
        super(obj, view, i);
        this.f11343c = appCompatImageView;
        this.f11344d = fontButton;
        this.e = constraintLayout;
        this.f = constraintLayout2;
        this.g = tabLayout;
        this.h = constraintLayout3;
        this.i = fontTextView;
        this.j = viewPager;
    }
}
