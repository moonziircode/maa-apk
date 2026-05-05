package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaTaskListViewModel;
import id.anteraja.maa.common.utils.ui.CustomTabLayout;

/* JADX INFO: loaded from: classes2.dex */
public abstract class lo extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f11863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f11864d;
    public final AppCompatImageView e;
    public final CoordinatorLayout f;
    public final CustomTabLayout g;
    public final TextView h;
    public final ViewPager2 i;
    protected MaaTaskListViewModel j;

    public abstract void a(MaaTaskListViewModel maaTaskListViewModel);

    protected lo(Object obj, View view, int i, TextView textView, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, CoordinatorLayout coordinatorLayout, CustomTabLayout customTabLayout, TextView textView2, ViewPager2 viewPager2) {
        super(obj, view, i);
        this.f11863c = textView;
        this.f11864d = appCompatImageView;
        this.e = appCompatImageView2;
        this.f = coordinatorLayout;
        this.g = customTabLayout;
        this.h = textView2;
        this.i = viewPager2;
    }

    public static lo a(LayoutInflater layoutInflater) {
        return a(layoutInflater, androidx.databinding.e.a());
    }

    @Deprecated
    public static lo a(LayoutInflater layoutInflater, Object obj) {
        return (lo) ViewDataBinding.a(layoutInflater, b.g.cX, (ViewGroup) null, false, obj);
    }
}
