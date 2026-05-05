package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class mo extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontEditText f11917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CheckBox f11918d;
    public final ConstraintLayout e;
    public final View f;
    public final LinearLayout g;
    public final LinearLayout h;
    public final FontTextView i;
    public final FontTextView j;
    public final FontTextView k;
    public final FontTextView l;
    public final FontTextView m;
    public final FontTextView n;

    protected mo(Object obj, View view, int i, FontEditText fontEditText, CheckBox checkBox, ConstraintLayout constraintLayout, View view2, LinearLayout linearLayout, LinearLayout linearLayout2, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6) {
        super(obj, view, i);
        this.f11917c = fontEditText;
        this.f11918d = checkBox;
        this.e = constraintLayout;
        this.f = view2;
        this.g = linearLayout;
        this.h = linearLayout2;
        this.i = fontTextView;
        this.j = fontTextView2;
        this.k = fontTextView3;
        this.l = fontTextView4;
        this.m = fontTextView5;
        this.n = fontTextView6;
    }
}
