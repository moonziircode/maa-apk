package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class om extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11972d;
    public final ConstraintLayout e;
    public final Guideline f;
    public final AppCompatImageView g;
    public final FontTextView h;
    public final FontTextView i;
    public final FontTextView j;

    protected om(Object obj, View view, int i, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, Guideline guideline, AppCompatImageView appCompatImageView, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3) {
        super(obj, view, i);
        this.f11971c = constraintLayout;
        this.f11972d = constraintLayout2;
        this.e = constraintLayout3;
        this.f = guideline;
        this.g = appCompatImageView;
        this.h = fontTextView;
        this.i = fontTextView2;
        this.j = fontTextView3;
    }
}
