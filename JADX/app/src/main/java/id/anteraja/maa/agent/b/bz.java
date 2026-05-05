package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bz extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11293d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final ConstraintLayout g;
    public final ImageView h;
    public final ConstraintLayout i;
    public final FontTextView j;
    public final FontTextView k;
    public final FontTextView l;
    public final FontTextView m;

    protected bz(Object obj, View view, int i, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ImageView imageView, ConstraintLayout constraintLayout5, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4) {
        super(obj, view, i);
        this.f11292c = appCompatImageView;
        this.f11293d = constraintLayout;
        this.e = constraintLayout2;
        this.f = constraintLayout3;
        this.g = constraintLayout4;
        this.h = imageView;
        this.i = constraintLayout5;
        this.j = fontTextView;
        this.k = fontTextView2;
        this.l = fontTextView3;
        this.m = fontTextView4;
    }
}
