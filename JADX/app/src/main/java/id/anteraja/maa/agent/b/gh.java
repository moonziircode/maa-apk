package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class gh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FontTextView f11460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f11461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontTextView f11462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ChipGroup f11463d;
    public final Chip e;
    public final Chip f;
    public final Chip g;
    public final Chip h;
    public final ConstraintLayout i;
    public final ConstraintLayout j;
    public final CoordinatorLayout k;
    public final TextInputEditText l;
    public final TextInputEditText m;
    public final FontTextView n;
    public final LinearLayoutCompat o;
    public final ProgressBar p;
    public final TextInputLayout q;
    public final TextInputLayout r;
    public final FontTextView s;
    public final FontTextView t;
    public final View u;
    private final ConstraintLayout v;

    private gh(ConstraintLayout constraintLayout, FontTextView fontTextView, ConstraintLayout constraintLayout2, FontTextView fontTextView2, ChipGroup chipGroup, Chip chip, Chip chip2, Chip chip3, Chip chip4, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, CoordinatorLayout coordinatorLayout, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, FontTextView fontTextView3, LinearLayoutCompat linearLayoutCompat, ProgressBar progressBar, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, FontTextView fontTextView4, FontTextView fontTextView5, View view) {
        this.v = constraintLayout;
        this.f11460a = fontTextView;
        this.f11461b = constraintLayout2;
        this.f11462c = fontTextView2;
        this.f11463d = chipGroup;
        this.e = chip;
        this.f = chip2;
        this.g = chip3;
        this.h = chip4;
        this.i = constraintLayout3;
        this.j = constraintLayout4;
        this.k = coordinatorLayout;
        this.l = textInputEditText;
        this.m = textInputEditText2;
        this.n = fontTextView3;
        this.o = linearLayoutCompat;
        this.p = progressBar;
        this.q = textInputLayout;
        this.r = textInputLayout2;
        this.s = fontTextView4;
        this.t = fontTextView5;
        this.u = view;
    }

    public ConstraintLayout a() {
        return this.v;
    }

    public static gh a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static gh a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.bk, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static gh a(View view) {
        View viewFindViewById;
        int i = b.f.aM;
        FontTextView fontTextView = (FontTextView) view.findViewById(i);
        if (fontTextView != null) {
            i = b.f.aN;
            ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
            if (constraintLayout != null) {
                i = b.f.bx;
                FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                if (fontTextView2 != null) {
                    i = b.f.co;
                    ChipGroup chipGroup = (ChipGroup) view.findViewById(i);
                    if (chipGroup != null) {
                        i = b.f.cA;
                        Chip chip = (Chip) view.findViewById(i);
                        if (chip != null) {
                            i = b.f.cI;
                            Chip chip2 = (Chip) view.findViewById(i);
                            if (chip2 != null) {
                                i = b.f.cJ;
                                Chip chip3 = (Chip) view.findViewById(i);
                                if (chip3 != null) {
                                    i = b.f.cP;
                                    Chip chip4 = (Chip) view.findViewById(i);
                                    if (chip4 != null) {
                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) view;
                                        i = b.f.eo;
                                        ConstraintLayout constraintLayout3 = (ConstraintLayout) view.findViewById(i);
                                        if (constraintLayout3 != null) {
                                            i = b.f.eO;
                                            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view.findViewById(i);
                                            if (coordinatorLayout != null) {
                                                i = b.f.fE;
                                                TextInputEditText textInputEditText = (TextInputEditText) view.findViewById(i);
                                                if (textInputEditText != null) {
                                                    i = b.f.fU;
                                                    TextInputEditText textInputEditText2 = (TextInputEditText) view.findViewById(i);
                                                    if (textInputEditText2 != null) {
                                                        i = b.f.gS;
                                                        FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                                                        if (fontTextView3 != null) {
                                                            i = b.f.kH;
                                                            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) view.findViewById(i);
                                                            if (linearLayoutCompat != null) {
                                                                i = b.f.kX;
                                                                ProgressBar progressBar = (ProgressBar) view.findViewById(i);
                                                                if (progressBar != null) {
                                                                    i = b.f.ng;
                                                                    TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(i);
                                                                    if (textInputLayout != null) {
                                                                        i = b.f.ny;
                                                                        TextInputLayout textInputLayout2 = (TextInputLayout) view.findViewById(i);
                                                                        if (textInputLayout2 != null) {
                                                                            i = b.f.pF;
                                                                            FontTextView fontTextView4 = (FontTextView) view.findViewById(i);
                                                                            if (fontTextView4 != null) {
                                                                                i = b.f.tc;
                                                                                FontTextView fontTextView5 = (FontTextView) view.findViewById(i);
                                                                                if (fontTextView5 != null && (viewFindViewById = view.findViewById((i = b.f.tW))) != null) {
                                                                                    return new gh(constraintLayout2, fontTextView, constraintLayout, fontTextView2, chipGroup, chip, chip2, chip3, chip4, constraintLayout2, constraintLayout3, coordinatorLayout, textInputEditText, textInputEditText2, fontTextView3, linearLayoutCompat, progressBar, textInputLayout, textInputLayout2, fontTextView4, fontTextView5, viewFindViewById);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
