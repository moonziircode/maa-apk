package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: classes2.dex */
public abstract class hd extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FloatingActionButton f11527d;
    public final ConstraintLayout e;
    public final TabLayout f;
    public final ConstraintLayout g;
    public final View h;
    public final ViewPager i;

    protected hd(Object obj, View view, int i, AppCompatImageView appCompatImageView, FloatingActionButton floatingActionButton, ConstraintLayout constraintLayout, TabLayout tabLayout, ConstraintLayout constraintLayout2, View view2, ViewPager viewPager) {
        super(obj, view, i);
        this.f11526c = appCompatImageView;
        this.f11527d = floatingActionButton;
        this.e = constraintLayout;
        this.f = tabLayout;
        this.g = constraintLayout2;
        this.h = view2;
        this.i = viewPager;
    }
}
