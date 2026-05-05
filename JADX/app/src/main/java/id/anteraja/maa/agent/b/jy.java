package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.PaymentViewModel;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jy extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f11700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontTextView f11701d;
    public final FontEditText e;
    public final FontEditText f;
    public final AppCompatImageView g;
    public final FontTextView h;
    public final FontTextView i;
    public final ProgressBar j;
    public final TextInputLayout k;
    public final TextInputLayout l;
    public final FontTextView m;
    protected PaymentViewModel n;

    public abstract void a(PaymentViewModel paymentViewModel);

    protected jy(Object obj, View view, int i, ImageView imageView, FontTextView fontTextView, FontEditText fontEditText, FontEditText fontEditText2, AppCompatImageView appCompatImageView, FontTextView fontTextView2, FontTextView fontTextView3, ProgressBar progressBar, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, FontTextView fontTextView4) {
        super(obj, view, i);
        this.f11700c = imageView;
        this.f11701d = fontTextView;
        this.e = fontEditText;
        this.f = fontEditText2;
        this.g = appCompatImageView;
        this.h = fontTextView2;
        this.i = fontTextView3;
        this.j = progressBar;
        this.k = textInputLayout;
        this.l = textInputLayout2;
        this.m = fontTextView4;
    }

    public static jy a(LayoutInflater layoutInflater) {
        return a(layoutInflater, androidx.databinding.e.a());
    }

    @Deprecated
    public static jy a(LayoutInflater layoutInflater, Object obj) {
        return (jy) ViewDataBinding.a(layoutInflater, b.g.cq, (ViewGroup) null, false, obj);
    }
}
