package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class nk extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f11942d;
    public final FontTextView e;

    protected nk(Object obj, View view, int i, ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, FontTextView fontTextView) {
        super(obj, view, i);
        this.f11941c = constraintLayout;
        this.f11942d = appCompatImageView;
        this.e = fontTextView;
    }
}
