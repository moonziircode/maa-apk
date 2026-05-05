package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class pb extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11998d;
    public final FontTextView e;

    protected pb(Object obj, View view, int i, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, FontTextView fontTextView) {
        super(obj, view, i);
        this.f11997c = constraintLayout;
        this.f11998d = constraintLayout2;
        this.e = fontTextView;
    }
}
