package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.base.MaaWheelView;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class me extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11908d;
    public final ConstraintLayout e;
    public final FontButton f;
    public final MaaWheelView g;
    public final FontTextView h;
    public final LinearLayout i;

    protected me(Object obj, View view, int i, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, FontButton fontButton, MaaWheelView maaWheelView, FontTextView fontTextView, LinearLayout linearLayout) {
        super(obj, view, i);
        this.f11907c = constraintLayout;
        this.f11908d = constraintLayout2;
        this.e = constraintLayout3;
        this.f = fontButton;
        this.g = maaWheelView;
        this.h = fontTextView;
        this.i = linearLayout;
    }
}
