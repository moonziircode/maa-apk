package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dx extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11363d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final View g;
    public final RecyclerView h;
    public final ConstraintLayout i;
    public final FontTextView j;
    public final FontTextView k;
    public final FontTextView l;
    public final View m;

    protected dx(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, View view2, RecyclerView recyclerView, ConstraintLayout constraintLayout3, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, View view3) {
        super(obj, view, i);
        this.f11362c = appCompatImageView;
        this.f11363d = fontButton;
        this.e = constraintLayout;
        this.f = constraintLayout2;
        this.g = view2;
        this.h = recyclerView;
        this.i = constraintLayout3;
        this.j = fontTextView;
        this.k = fontTextView2;
        this.l = fontTextView3;
        this.m = view3;
    }
}
