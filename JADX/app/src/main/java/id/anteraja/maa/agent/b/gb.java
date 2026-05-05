package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class gb extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11449d;
    public final ConstraintLayout e;
    public final Guideline f;
    public final AppCompatImageView g;
    public final FontTextView h;

    protected gb(Object obj, View view, int i, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, Guideline guideline, AppCompatImageView appCompatImageView, FontTextView fontTextView) {
        super(obj, view, i);
        this.f11448c = constraintLayout;
        this.f11449d = constraintLayout2;
        this.e = constraintLayout3;
        this.f = guideline;
        this.g = appCompatImageView;
        this.h = fontTextView;
    }
}
