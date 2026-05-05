package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class oe extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontEditText f11963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CheckBox f11964d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final Guideline g;
    public final Guideline h;
    public final View i;
    public final LinearLayout j;
    public final LinearLayout k;
    public final FontTextView l;
    public final FontTextView m;
    public final FontTextView n;
    public final FontTextView o;
    public final FontTextView p;
    public final FontTextView q;

    protected oe(Object obj, View view, int i, FontEditText fontEditText, CheckBox checkBox, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Guideline guideline, Guideline guideline2, View view2, LinearLayout linearLayout, LinearLayout linearLayout2, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6) {
        super(obj, view, i);
        this.f11963c = fontEditText;
        this.f11964d = checkBox;
        this.e = constraintLayout;
        this.f = constraintLayout2;
        this.g = guideline;
        this.h = guideline2;
        this.i = view2;
        this.j = linearLayout;
        this.k = linearLayout2;
        this.l = fontTextView;
        this.m = fontTextView2;
        this.n = fontTextView3;
        this.o = fontTextView4;
        this.p = fontTextView5;
        this.q = fontTextView6;
    }
}
