package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class fz extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontTextView f11445d;

    protected fz(Object obj, View view, int i, ConstraintLayout constraintLayout, FontTextView fontTextView) {
        super(obj, view, i);
        this.f11444c = constraintLayout;
        this.f11445d = fontTextView;
    }
}
