package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bv extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11289d;
    public final AppCompatButton e;
    public final ConstraintLayout f;
    public final ConstraintLayout g;
    public final FontEditText h;
    public final AppCompatImageView i;
    public final AppCompatImageView j;
    public final ProgressBar k;
    public final FontTextView l;

    protected bv(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, AppCompatButton appCompatButton, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, FontEditText fontEditText, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, ProgressBar progressBar, FontTextView fontTextView) {
        super(obj, view, i);
        this.f11288c = appCompatImageView;
        this.f11289d = fontButton;
        this.e = appCompatButton;
        this.f = constraintLayout;
        this.g = constraintLayout2;
        this.h = fontEditText;
        this.i = appCompatImageView2;
        this.j = appCompatImageView3;
        this.k = progressBar;
        this.l = fontTextView;
    }
}
