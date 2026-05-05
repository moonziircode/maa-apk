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
import id.anteraja.maa.agent.viewmodel.ClaimBulkyViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class gw extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontTextView f11510d;
    public final FontButton e;
    public final ConstraintLayout f;
    public final FontTextView g;
    public final ProgressBar h;
    public final RecyclerView i;
    public final ConstraintLayout j;
    protected ClaimBulkyViewModel k;

    public abstract void a(ClaimBulkyViewModel claimBulkyViewModel);

    protected gw(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontTextView fontTextView, FontButton fontButton, ConstraintLayout constraintLayout, FontTextView fontTextView2, ProgressBar progressBar, RecyclerView recyclerView, ConstraintLayout constraintLayout2) {
        super(obj, view, i);
        this.f11509c = appCompatImageView;
        this.f11510d = fontTextView;
        this.e = fontButton;
        this.f = constraintLayout;
        this.g = fontTextView2;
        this.h = progressBar;
        this.i = recyclerView;
        this.j = constraintLayout2;
    }

    public static gw a(LayoutInflater layoutInflater) {
        return a(layoutInflater, androidx.databinding.e.a());
    }

    @Deprecated
    public static gw a(LayoutInflater layoutInflater, Object obj) {
        return (gw) ViewDataBinding.a(layoutInflater, b.g.bu, (ViewGroup) null, false, obj);
    }
}
