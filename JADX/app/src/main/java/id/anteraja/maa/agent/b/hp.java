package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.ItemDetailViewModel;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class hp extends ViewDataBinding {
    public final TextInputLayout A;
    public final FontTextView B;
    public final FontTextView C;
    public final FontTextView D;
    public final FontTextView E;
    public final FontTextView F;
    protected ItemDetailViewModel G;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f11553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontTextView f11554d;
    public final FontEditText e;
    public final FontEditText f;
    public final FontEditText g;
    public final FontEditText h;
    public final FontEditText i;
    public final FontEditText j;
    public final FontEditText k;
    public final FontEditText l;
    public final FontEditText m;
    public final FontEditText n;
    public final Guideline o;
    public final ProgressBar p;
    public final ScrollView q;
    public final TextInputLayout r;
    public final TextInputLayout s;
    public final TextInputLayout t;
    public final TextInputLayout u;
    public final TextInputLayout v;
    public final TextInputLayout w;
    public final TextInputLayout x;
    public final TextInputLayout y;
    public final TextInputLayout z;

    public abstract void a(ItemDetailViewModel itemDetailViewModel);

    protected hp(Object obj, View view, int i, ImageView imageView, FontTextView fontTextView, FontEditText fontEditText, FontEditText fontEditText2, FontEditText fontEditText3, FontEditText fontEditText4, FontEditText fontEditText5, FontEditText fontEditText6, FontEditText fontEditText7, FontEditText fontEditText8, FontEditText fontEditText9, FontEditText fontEditText10, Guideline guideline, ProgressBar progressBar, ScrollView scrollView, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, TextInputLayout textInputLayout4, TextInputLayout textInputLayout5, TextInputLayout textInputLayout6, TextInputLayout textInputLayout7, TextInputLayout textInputLayout8, TextInputLayout textInputLayout9, TextInputLayout textInputLayout10, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6) {
        super(obj, view, i);
        this.f11553c = imageView;
        this.f11554d = fontTextView;
        this.e = fontEditText;
        this.f = fontEditText2;
        this.g = fontEditText3;
        this.h = fontEditText4;
        this.i = fontEditText5;
        this.j = fontEditText6;
        this.k = fontEditText7;
        this.l = fontEditText8;
        this.m = fontEditText9;
        this.n = fontEditText10;
        this.o = guideline;
        this.p = progressBar;
        this.q = scrollView;
        this.r = textInputLayout;
        this.s = textInputLayout2;
        this.t = textInputLayout3;
        this.u = textInputLayout4;
        this.v = textInputLayout5;
        this.w = textInputLayout6;
        this.x = textInputLayout7;
        this.y = textInputLayout8;
        this.z = textInputLayout9;
        this.A = textInputLayout10;
        this.B = fontTextView2;
        this.C = fontTextView3;
        this.D = fontTextView4;
        this.E = fontTextView5;
        this.F = fontTextView6;
    }

    public static hp a(LayoutInflater layoutInflater) {
        return a(layoutInflater, androidx.databinding.e.a());
    }

    @Deprecated
    public static hp a(LayoutInflater layoutInflater, Object obj) {
        return (hp) ViewDataBinding.a(layoutInflater, b.g.bI, (ViewGroup) null, false, obj);
    }
}
