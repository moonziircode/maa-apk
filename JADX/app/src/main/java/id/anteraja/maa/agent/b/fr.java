package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class fr extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontTextView f11437d;
    public final FontTextView e;
    public final ConstraintLayout f;
    public final ConstraintLayout g;
    public final ConstraintLayout h;
    public final ConstraintLayout i;
    public final FontTextView j;
    public final FontTextView k;
    public final FontTextView l;
    public final FontTextView m;
    public final FontTextView n;
    public final FontTextView o;
    public final FontTextView p;

    protected fr(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontTextView fontTextView, FontTextView fontTextView2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, FontTextView fontTextView7, FontTextView fontTextView8, FontTextView fontTextView9) {
        super(obj, view, i);
        this.f11436c = appCompatImageView;
        this.f11437d = fontTextView;
        this.e = fontTextView2;
        this.f = constraintLayout;
        this.g = constraintLayout2;
        this.h = constraintLayout3;
        this.i = constraintLayout4;
        this.j = fontTextView3;
        this.k = fontTextView4;
        this.l = fontTextView5;
        this.m = fontTextView6;
        this.n = fontTextView7;
        this.o = fontTextView8;
        this.p = fontTextView9;
    }

    public static fr a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static fr a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (fr) ViewDataBinding.a(layoutInflater, b.g.aV, viewGroup, z, obj);
    }
}
