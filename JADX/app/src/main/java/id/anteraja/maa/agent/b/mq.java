package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class mq extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontTextView f11919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontTextView f11920d;
    public final ConstraintLayout e;
    public final Guideline f;

    protected mq(Object obj, View view, int i, FontTextView fontTextView, FontTextView fontTextView2, ConstraintLayout constraintLayout, Guideline guideline) {
        super(obj, view, i);
        this.f11919c = fontTextView;
        this.f11920d = fontTextView2;
        this.e = constraintLayout;
        this.f = guideline;
    }
}
