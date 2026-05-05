package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.NumberPicker;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class fv extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontTextView f11440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11441d;
    public final LinearLayout e;
    public final NumberPicker f;
    public final NumberPicker g;
    public final FontTextView h;
    public final FontTextView i;
    public final FontTextView j;
    public final View k;
    public final NumberPicker l;

    protected fv(Object obj, View view, int i, FontTextView fontTextView, ConstraintLayout constraintLayout, LinearLayout linearLayout, NumberPicker numberPicker, NumberPicker numberPicker2, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, View view2, NumberPicker numberPicker3) {
        super(obj, view, i);
        this.f11440c = fontTextView;
        this.f11441d = constraintLayout;
        this.e = linearLayout;
        this.f = numberPicker;
        this.g = numberPicker2;
        this.h = fontTextView2;
        this.i = fontTextView3;
        this.j = fontTextView4;
        this.k = view2;
        this.l = numberPicker3;
    }

    public static fv a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static fv a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (fv) ViewDataBinding.a(layoutInflater, b.g.aY, viewGroup, z, obj);
    }
}
