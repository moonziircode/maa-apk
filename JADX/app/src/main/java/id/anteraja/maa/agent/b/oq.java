package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class oq extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Guideline f11976d;
    public final FontTextView e;
    public final FontTextView f;
    public final FontTextView g;
    public final FontTextView h;
    public final FontTextView i;

    protected oq(Object obj, View view, int i, ConstraintLayout constraintLayout, Guideline guideline, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5) {
        super(obj, view, i);
        this.f11975c = constraintLayout;
        this.f11976d = guideline;
        this.e = fontTextView;
        this.f = fontTextView2;
        this.g = fontTextView3;
        this.h = fontTextView4;
        this.i = fontTextView5;
    }
}
