package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class aq extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11248d;
    public final ConstraintLayout e;
    public final FontTextView f;
    public final FontTextView g;
    public final LinearLayout h;
    public final ConstraintLayout i;

    protected aq(Object obj, View view, int i, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, FontTextView fontTextView, FontTextView fontTextView2, LinearLayout linearLayout, ConstraintLayout constraintLayout3) {
        super(obj, view, i);
        this.f11247c = appCompatImageView;
        this.f11248d = constraintLayout;
        this.e = constraintLayout2;
        this.f = fontTextView;
        this.g = fontTextView2;
        this.h = linearLayout;
        this.i = constraintLayout3;
    }
}
