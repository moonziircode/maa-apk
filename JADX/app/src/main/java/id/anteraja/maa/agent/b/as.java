package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import id.anteraja.maa.common.utils.ui.CustomTabLayout;

/* JADX INFO: loaded from: classes2.dex */
public abstract class as extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f11249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11250d;
    public final CustomTabLayout e;
    public final TextView f;
    public final ViewPager2 g;

    protected as(Object obj, View view, int i, ImageView imageView, ConstraintLayout constraintLayout, CustomTabLayout customTabLayout, TextView textView, ViewPager2 viewPager2) {
        super(obj, view, i);
        this.f11249c = imageView;
        this.f11250d = constraintLayout;
        this.e = customTabLayout;
        this.f = textView;
        this.g = viewPager2;
    }
}
