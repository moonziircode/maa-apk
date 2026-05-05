package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dv extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11361d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final ConstraintLayout g;
    public final FontEditText h;
    public final AppCompatImageView i;
    public final RadioButton j;
    public final RadioGroup k;
    public final RadioButton l;
    public final RadioButton m;
    public final ConstraintLayout n;
    public final FontTextView o;
    public final FontTextView p;

    protected dv(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, FontEditText fontEditText, AppCompatImageView appCompatImageView2, RadioButton radioButton, RadioGroup radioGroup, RadioButton radioButton2, RadioButton radioButton3, ConstraintLayout constraintLayout4, FontTextView fontTextView, FontTextView fontTextView2) {
        super(obj, view, i);
        this.f11360c = appCompatImageView;
        this.f11361d = fontButton;
        this.e = constraintLayout;
        this.f = constraintLayout2;
        this.g = constraintLayout3;
        this.h = fontEditText;
        this.i = appCompatImageView2;
        this.j = radioButton;
        this.k = radioGroup;
        this.l = radioButton2;
        this.m = radioButton3;
        this.n = constraintLayout4;
        this.o = fontTextView;
        this.p = fontTextView2;
    }
}
