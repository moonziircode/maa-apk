package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ph extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f12003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f12004d;
    public final FontTextView e;
    public final FontTextView f;
    public final View g;
    public final View h;
    public final View i;

    protected ph(Object obj, View view, int i, ConstraintLayout constraintLayout, ImageView imageView, FontTextView fontTextView, FontTextView fontTextView2, View view2, View view3, View view4) {
        super(obj, view, i);
        this.f12003c = constraintLayout;
        this.f12004d = imageView;
        this.e = fontTextView;
        this.f = fontTextView2;
        this.g = view2;
        this.h = view3;
        this.i = view4;
    }
}
