package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class na extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f11932d;
    public final View e;
    public final FontTextView f;
    public final FontTextView g;
    public final FontTextView h;
    public final RelativeLayout i;
    public final RelativeLayout j;

    protected na(Object obj, View view, int i, ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, View view2, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, RelativeLayout relativeLayout, RelativeLayout relativeLayout2) {
        super(obj, view, i);
        this.f11931c = constraintLayout;
        this.f11932d = appCompatImageView;
        this.e = view2;
        this.f = fontTextView;
        this.g = fontTextView2;
        this.h = fontTextView3;
        this.i = relativeLayout;
        this.j = relativeLayout2;
    }
}
