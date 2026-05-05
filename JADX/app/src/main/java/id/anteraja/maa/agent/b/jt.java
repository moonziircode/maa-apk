package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.chip.ChipGroup;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jt extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f11686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11687d;
    public final ChipGroup e;
    public final ConstraintLayout f;
    public final CoordinatorLayout g;
    public final TextView h;
    public final HorizontalScrollView i;
    public final AppCompatImageView j;
    public final AppCompatImageView k;
    public final TextView l;
    public final TextView m;
    public final RecyclerView n;
    public final FontTextView o;

    protected jt(Object obj, View view, int i, ImageView imageView, ConstraintLayout constraintLayout, ChipGroup chipGroup, ConstraintLayout constraintLayout2, CoordinatorLayout coordinatorLayout, TextView textView, HorizontalScrollView horizontalScrollView, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, TextView textView2, TextView textView3, RecyclerView recyclerView, FontTextView fontTextView) {
        super(obj, view, i);
        this.f11686c = imageView;
        this.f11687d = constraintLayout;
        this.e = chipGroup;
        this.f = constraintLayout2;
        this.g = coordinatorLayout;
        this.h = textView;
        this.i = horizontalScrollView;
        this.j = appCompatImageView;
        this.k = appCompatImageView2;
        this.l = textView2;
        this.m = textView3;
        this.n = recyclerView;
        this.o = fontTextView;
    }

    public static jt a(LayoutInflater layoutInflater) {
        return a(layoutInflater, androidx.databinding.e.a());
    }

    @Deprecated
    public static jt a(LayoutInflater layoutInflater, Object obj) {
        return (jt) ViewDataBinding.a(layoutInflater, b.g.cm, (ViewGroup) null, false, obj);
    }
}
