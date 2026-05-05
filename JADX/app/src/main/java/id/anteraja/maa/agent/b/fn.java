package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class fn extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontTextView f11426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontTextView f11427d;
    public final ChipGroup e;
    public final ChipGroup f;
    public final Chip g;
    public final Chip h;
    public final ConstraintLayout i;
    public final ConstraintLayout j;
    public final TextInputEditText k;
    public final TextInputLayout l;
    public final FontTextView m;
    public final FontTextView n;
    public final FontTextView o;
    public final FontTextView p;
    public final View q;

    protected fn(Object obj, View view, int i, FontTextView fontTextView, FontTextView fontTextView2, ChipGroup chipGroup, ChipGroup chipGroup2, Chip chip, Chip chip2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextInputEditText textInputEditText, TextInputLayout textInputLayout, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, View view2) {
        super(obj, view, i);
        this.f11426c = fontTextView;
        this.f11427d = fontTextView2;
        this.e = chipGroup;
        this.f = chipGroup2;
        this.g = chip;
        this.h = chip2;
        this.i = constraintLayout;
        this.j = constraintLayout2;
        this.k = textInputEditText;
        this.l = textInputLayout;
        this.m = fontTextView3;
        this.n = fontTextView4;
        this.o = fontTextView5;
        this.p = fontTextView6;
        this.q = view2;
    }

    public static fn a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static fn a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (fn) ViewDataBinding.a(layoutInflater, b.g.aS, viewGroup, z, obj);
    }
}
