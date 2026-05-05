package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.chip.Chip;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;

/* JADX INFO: loaded from: classes2.dex */
public final class kv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FontButton f11801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Chip f11802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Chip f11803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Chip f11804d;
    public final Chip e;
    public final Chip f;
    public final Chip g;
    public final Chip h;
    public final LinearLayout i;
    public final LinearLayout j;
    public final LinearLayout k;
    public final TextView l;
    public final TextView m;
    public final TextView n;
    public final TextView o;
    public final View p;
    private final ConstraintLayout q;

    private kv(ConstraintLayout constraintLayout, FontButton fontButton, Chip chip, Chip chip2, Chip chip3, Chip chip4, Chip chip5, Chip chip6, Chip chip7, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView, TextView textView2, TextView textView3, TextView textView4, View view) {
        this.q = constraintLayout;
        this.f11801a = fontButton;
        this.f11802b = chip;
        this.f11803c = chip2;
        this.f11804d = chip3;
        this.e = chip4;
        this.f = chip5;
        this.g = chip6;
        this.h = chip7;
        this.i = linearLayout;
        this.j = linearLayout2;
        this.k = linearLayout3;
        this.l = textView;
        this.m = textView2;
        this.n = textView3;
        this.o = textView4;
        this.p = view;
    }

    public ConstraintLayout a() {
        return this.q;
    }

    public static kv a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static kv a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cH, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static kv a(View view) {
        View viewFindViewById;
        int i = b.f.by;
        FontButton fontButton = (FontButton) view.findViewById(i);
        if (fontButton != null) {
            i = b.f.bR;
            Chip chip = (Chip) view.findViewById(i);
            if (chip != null) {
                i = b.f.bS;
                Chip chip2 = (Chip) view.findViewById(i);
                if (chip2 != null) {
                    i = b.f.bT;
                    Chip chip3 = (Chip) view.findViewById(i);
                    if (chip3 != null) {
                        i = b.f.bU;
                        Chip chip4 = (Chip) view.findViewById(i);
                        if (chip4 != null) {
                            i = b.f.bV;
                            Chip chip5 = (Chip) view.findViewById(i);
                            if (chip5 != null) {
                                i = b.f.bW;
                                Chip chip6 = (Chip) view.findViewById(i);
                                if (chip6 != null) {
                                    i = b.f.bX;
                                    Chip chip7 = (Chip) view.findViewById(i);
                                    if (chip7 != null) {
                                        i = b.f.cm;
                                        LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
                                        if (linearLayout != null) {
                                            i = b.f.cv;
                                            LinearLayout linearLayout2 = (LinearLayout) view.findViewById(i);
                                            if (linearLayout2 != null) {
                                                i = b.f.cw;
                                                LinearLayout linearLayout3 = (LinearLayout) view.findViewById(i);
                                                if (linearLayout3 != null) {
                                                    i = b.f.oH;
                                                    TextView textView = (TextView) view.findViewById(i);
                                                    if (textView != null) {
                                                        i = b.f.qX;
                                                        TextView textView2 = (TextView) view.findViewById(i);
                                                        if (textView2 != null) {
                                                            i = b.f.sW;
                                                            TextView textView3 = (TextView) view.findViewById(i);
                                                            if (textView3 != null) {
                                                                i = b.f.tc;
                                                                TextView textView4 = (TextView) view.findViewById(i);
                                                                if (textView4 != null && (viewFindViewById = view.findViewById((i = b.f.tW))) != null) {
                                                                    return new kv((ConstraintLayout) view, fontButton, chip, chip2, chip3, chip4, chip5, chip6, chip7, linearLayout, linearLayout2, linearLayout3, textView, textView2, textView3, textView4, viewFindViewById);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
