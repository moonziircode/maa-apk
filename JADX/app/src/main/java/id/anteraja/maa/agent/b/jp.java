package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaRemarksViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jp extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11683d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final ConstraintLayout g;
    public final ConstraintLayout h;
    public final AppCompatImageView i;
    public final ImageView j;
    public final ProgressBar k;
    public final View l;
    protected MaaRemarksViewModel m;

    public abstract void a(MaaRemarksViewModel maaRemarksViewModel);

    protected jp(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, AppCompatImageView appCompatImageView2, ImageView imageView, ProgressBar progressBar, View view2) {
        super(obj, view, i);
        this.f11682c = appCompatImageView;
        this.f11683d = fontButton;
        this.e = constraintLayout;
        this.f = constraintLayout2;
        this.g = constraintLayout3;
        this.h = constraintLayout4;
        this.i = appCompatImageView2;
        this.j = imageView;
        this.k = progressBar;
        this.l = view2;
    }

    public static jp a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static jp a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (jp) ViewDataBinding.a(layoutInflater, b.g.cj, viewGroup, z, obj);
    }
}
