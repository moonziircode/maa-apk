package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.viewmodel.MaaPrinterSettingViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ct extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11315d;
    public final ConstraintLayout e;
    public final AppCompatImageView f;
    public final AppCompatImageView g;
    public final ProgressBar h;
    public final RecyclerView i;
    public final RecyclerView j;
    public final ConstraintLayout k;
    public final FontTextView l;
    public final FontTextView m;
    public final FontTextView n;
    public final FontTextView o;
    protected MaaPrinterSettingViewModel p;

    public abstract void a(MaaPrinterSettingViewModel maaPrinterSettingViewModel);

    protected ct(Object obj, View view, int i, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, ProgressBar progressBar, RecyclerView recyclerView, RecyclerView recyclerView2, ConstraintLayout constraintLayout3, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4) {
        super(obj, view, i);
        this.f11314c = appCompatImageView;
        this.f11315d = constraintLayout;
        this.e = constraintLayout2;
        this.f = appCompatImageView2;
        this.g = appCompatImageView3;
        this.h = progressBar;
        this.i = recyclerView;
        this.j = recyclerView2;
        this.k = constraintLayout3;
        this.l = fontTextView;
        this.m = fontTextView2;
        this.n = fontTextView3;
        this.o = fontTextView4;
    }
}
