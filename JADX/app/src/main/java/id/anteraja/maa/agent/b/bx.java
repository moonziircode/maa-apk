package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.poovam.pinedittextfield.SquarePinField;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bx extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontTextView f11290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontTextView f11291d;
    public final FontTextView e;
    public final FontTextView f;
    public final FontTextView g;
    public final FontTextView h;
    public final Guideline i;
    public final SquarePinField j;
    public final AppCompatImageView k;
    public final ConstraintLayout l;
    public final ConstraintLayout m;

    protected bx(Object obj, View view, int i, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, Guideline guideline, SquarePinField squarePinField, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        super(obj, view, i);
        this.f11290c = fontTextView;
        this.f11291d = fontTextView2;
        this.e = fontTextView3;
        this.f = fontTextView4;
        this.g = fontTextView5;
        this.h = fontTextView6;
        this.i = guideline;
        this.j = squarePinField;
        this.k = appCompatImageView;
        this.l = constraintLayout;
        this.m = constraintLayout2;
    }
}
