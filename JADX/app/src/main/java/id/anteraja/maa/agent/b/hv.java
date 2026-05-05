package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class hv extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11567d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final ProgressBar g;
    public final RecyclerView h;
    public final FontTextView i;
    public final ConstraintLayout j;

    protected hv(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ProgressBar progressBar, RecyclerView recyclerView, FontTextView fontTextView, ConstraintLayout constraintLayout3) {
        super(obj, view, i);
        this.f11566c = appCompatImageView;
        this.f11567d = fontButton;
        this.e = constraintLayout;
        this.f = constraintLayout2;
        this.g = progressBar;
        this.h = recyclerView;
        this.i = fontTextView;
        this.j = constraintLayout3;
    }

    public static hv a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static hv a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (hv) ViewDataBinding.a(layoutInflater, b.g.bL, viewGroup, z, obj);
    }
}
