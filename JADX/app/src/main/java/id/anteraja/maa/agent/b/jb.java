package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.viewmodel.MaaPaymentRevampViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jb extends ViewDataBinding {
    public final FontTextView A;
    protected MaaPaymentRevampViewModel B;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Button f11667d;
    public final FontButton e;
    public final LinearLayout f;
    public final FontEditText g;
    public final ConstraintLayout h;
    public final ConstraintLayout i;
    public final ConstraintLayout j;
    public final ConstraintLayout k;
    public final ConstraintLayout l;
    public final FrameLayout m;
    public final FontTextView n;
    public final Guideline o;
    public final Guideline p;
    public final Guideline q;
    public final FontTextView r;
    public final FontTextView s;
    public final FontTextView t;
    public final EditText u;
    public final RecyclerView v;
    public final ConstraintLayout w;
    public final FontTextView x;
    public final FontTextView y;
    public final FontTextView z;

    protected jb(Object obj, View view, int i, AppCompatImageView appCompatImageView, Button button, FontButton fontButton, LinearLayout linearLayout, FontEditText fontEditText, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, FrameLayout frameLayout, FontTextView fontTextView, Guideline guideline, Guideline guideline2, Guideline guideline3, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, EditText editText, RecyclerView recyclerView, ConstraintLayout constraintLayout6, FontTextView fontTextView5, FontTextView fontTextView6, FontTextView fontTextView7, FontTextView fontTextView8) {
        super(obj, view, i);
        this.f11666c = appCompatImageView;
        this.f11667d = button;
        this.e = fontButton;
        this.f = linearLayout;
        this.g = fontEditText;
        this.h = constraintLayout;
        this.i = constraintLayout2;
        this.j = constraintLayout3;
        this.k = constraintLayout4;
        this.l = constraintLayout5;
        this.m = frameLayout;
        this.n = fontTextView;
        this.o = guideline;
        this.p = guideline2;
        this.q = guideline3;
        this.r = fontTextView2;
        this.s = fontTextView3;
        this.t = fontTextView4;
        this.u = editText;
        this.v = recyclerView;
        this.w = constraintLayout6;
        this.x = fontTextView5;
        this.y = fontTextView6;
        this.z = fontTextView7;
        this.A = fontTextView8;
    }
}
