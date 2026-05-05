package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cl extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11306d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final FontTextView g;
    public final AppCompatImageView h;
    public final ConstraintLayout i;
    public final View j;

    protected cl(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, FontTextView fontTextView, AppCompatImageView appCompatImageView2, ConstraintLayout constraintLayout3, View view2) {
        super(obj, view, i);
        this.f11305c = appCompatImageView;
        this.f11306d = fontButton;
        this.e = constraintLayout;
        this.f = constraintLayout2;
        this.g = fontTextView;
        this.h = appCompatImageView2;
        this.i = constraintLayout3;
        this.j = view2;
    }
}
