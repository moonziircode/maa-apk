package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class hn extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontButton f11551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontTextView f11552d;
    public final ChipGroup e;
    public final ChipGroup f;
    public final ChipGroup g;
    public final ChipGroup h;
    public final Chip i;
    public final Chip j;
    public final Chip k;
    public final Chip l;
    public final Chip m;
    public final Chip n;
    public final Chip o;
    public final Chip p;
    public final Chip q;
    public final ConstraintLayout r;
    public final ConstraintLayout s;
    public final FontTextView t;
    public final FontTextView u;
    public final FontTextView v;
    public final FontTextView w;
    public final FontTextView x;
    public final View y;

    protected hn(Object obj, View view, int i, FontButton fontButton, FontTextView fontTextView, ChipGroup chipGroup, ChipGroup chipGroup2, ChipGroup chipGroup3, ChipGroup chipGroup4, Chip chip, Chip chip2, Chip chip3, Chip chip4, Chip chip5, Chip chip6, Chip chip7, Chip chip8, Chip chip9, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, View view2) {
        super(obj, view, i);
        this.f11551c = fontButton;
        this.f11552d = fontTextView;
        this.e = chipGroup;
        this.f = chipGroup2;
        this.g = chipGroup3;
        this.h = chipGroup4;
        this.i = chip;
        this.j = chip2;
        this.k = chip3;
        this.l = chip4;
        this.m = chip5;
        this.n = chip6;
        this.o = chip7;
        this.p = chip8;
        this.q = chip9;
        this.r = constraintLayout;
        this.s = constraintLayout2;
        this.t = fontTextView2;
        this.u = fontTextView3;
        this.v = fontTextView4;
        this.w = fontTextView5;
        this.x = fontTextView6;
        this.y = view2;
    }

    public static hn a(LayoutInflater layoutInflater) {
        return a(layoutInflater, androidx.databinding.e.a());
    }

    @Deprecated
    public static hn a(LayoutInflater layoutInflater, Object obj) {
        return (hn) ViewDataBinding.a(layoutInflater, b.g.bH, (ViewGroup) null, false, obj);
    }
}
