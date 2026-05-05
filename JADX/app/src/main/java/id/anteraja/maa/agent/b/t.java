package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.viewmodel.MaaBuktiSetorCashViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class t extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f12009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f12010d;
    public final FontTextView e;
    public final FontTextView f;
    public final FontTextView g;
    public final FontTextView h;
    public final FontTextView i;
    public final ImageView j;
    public final ConstraintLayout k;
    public final View l;
    protected MaaBuktiSetorCashViewModel m;

    public abstract void a(MaaBuktiSetorCashViewModel maaBuktiSetorCashViewModel);

    protected t(Object obj, View view, int i, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, ImageView imageView, ConstraintLayout constraintLayout2, View view2) {
        super(obj, view, i);
        this.f12009c = appCompatImageView;
        this.f12010d = constraintLayout;
        this.e = fontTextView;
        this.f = fontTextView2;
        this.g = fontTextView3;
        this.h = fontTextView4;
        this.i = fontTextView5;
        this.j = imageView;
        this.k = constraintLayout2;
        this.l = view2;
    }
}
