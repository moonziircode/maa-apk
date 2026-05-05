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
public final class gk {
    public final FontTextView A;
    public final View B;
    private final ConstraintLayout C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f11472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FontTextView f11473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ChipGroup f11474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ChipGroup f11475d;
    public final Chip e;
    public final Chip f;
    public final Chip g;
    public final Chip h;
    public final Chip i;
    public final Chip j;
    public final Chip k;
    public final Chip l;
    public final ConstraintLayout m;
    public final ConstraintLayout n;
    public final CoordinatorLayout o;
    public final TextInputEditText p;
    public final TextInputEditText q;
    public final FontTextView r;
    public final LinearLayoutCompat s;
    public final ProgressBar t;
    public final TextInputLayout u;
    public final TextInputLayout v;
    public final FontTextView w;
    public final FontTextView x;
    public final FontTextView y;
    public final FontTextView z;

    private gk(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, FontTextView fontTextView, ChipGroup chipGroup, ChipGroup chipGroup2, Chip chip, Chip chip2, Chip chip3, Chip chip4, Chip chip5, Chip chip6, Chip chip7, Chip chip8, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, CoordinatorLayout coordinatorLayout, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, FontTextView fontTextView2, LinearLayoutCompat linearLayoutCompat, ProgressBar progressBar, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, FontTextView fontTextView3, FontTextView fontTextView4, FontTextView fontTextView5, FontTextView fontTextView6, FontTextView fontTextView7, View view) {
        this.C = constraintLayout;
        this.f11472a = constraintLayout2;
        this.f11473b = fontTextView;
        this.f11474c = chipGroup;
        this.f11475d = chipGroup2;
        this.e = chip;
        this.f = chip2;
        this.g = chip3;
        this.h = chip4;
        this.i = chip5;
        this.j = chip6;
        this.k = chip7;
        this.l = chip8;
        this.m = constraintLayout3;
        this.n = constraintLayout4;
        this.o = coordinatorLayout;
        this.p = textInputEditText;
        this.q = textInputEditText2;
        this.r = fontTextView2;
        this.s = linearLayoutCompat;
        this.t = progressBar;
        this.u = textInputLayout;
        this.v = textInputLayout2;
        this.w = fontTextView3;
        this.x = fontTextView4;
        this.y = fontTextView5;
        this.z = fontTextView6;
        this.A = fontTextView7;
        this.B = view;
    }

    public ConstraintLayout a() {
        return this.C;
    }

    public static gk a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static gk a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.bn, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static gk a(View view) {
        View viewFindViewById;
        int i = b.f.aM;
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
        if (constraintLayout != null) {
            i = b.f.bx;
            FontTextView fontTextView = (FontTextView) view.findViewById(i);
            if (fontTextView != null) {
                i = b.f.cp;
                ChipGroup chipGroup = (ChipGroup) view.findViewById(i);
                if (chipGroup != null) {
                    i = b.f.cq;
                    ChipGroup chipGroup2 = (ChipGroup) view.findViewById(i);
                    if (chipGroup2 != null) {
                        i = b.f.cA;
                        Chip chip = (Chip) view.findViewById(i);
                        if (chip != null) {
                            i = b.f.cB;
                            Chip chip2 = (Chip) view.findViewById(i);
                            if (chip2 != null) {
                                i = b.f.cD;
                                Chip chip3 = (Chip) view.findViewById(i);
                                if (chip3 != null) {
                                    i = b.f.cI;
                                    Chip chip4 = (Chip) view.findViewById(i);
                                    if (chip4 != null) {
                                        i = b.f.cJ;
                                        Chip chip5 = (Chip) view.findViewById(i);
                                        if (chip5 != null) {
                                            i = b.f.cN;
                                            Chip chip6 = (Chip) view.findViewById(i);
                                            if (chip6 != null) {
                                                i = b.f.cO;
                                                Chip chip7 = (Chip) view.findViewById(i);
                                                if (chip7 != null) {
                                                    i = b.f.cP;
                                                    Chip chip8 = (Chip) view.findViewById(i);
                                                    if (chip8 != null) {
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
                                                                        FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                                                                        if (fontTextView2 != null) {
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
                                                                                            FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                                                                                            if (fontTextView3 != null) {
                                                                                                i = b.f.qo;
                                                                                                FontTextView fontTextView4 = (FontTextView) view.findViewById(i);
                                                                                                if (fontTextView4 != null) {
                                                                                                    i = b.f.qX;
                                                                                                    FontTextView fontTextView5 = (FontTextView) view.findViewById(i);
                                                                                                    if (fontTextView5 != null) {
                                                                                                        i = b.f.rw;
                                                                                                        FontTextView fontTextView6 = (FontTextView) view.findViewById(i);
                                                                                                        if (fontTextView6 != null) {
                                                                                                            i = b.f.tc;
                                                                                                            FontTextView fontTextView7 = (FontTextView) view.findViewById(i);
                                                                                                            if (fontTextView7 != null && (viewFindViewById = view.findViewById((i = b.f.tW))) != null) {
                                                                                                                return new gk(constraintLayout2, constraintLayout, fontTextView, chipGroup, chipGroup2, chip, chip2, chip3, chip4, chip5, chip6, chip7, chip8, constraintLayout2, constraintLayout3, coordinatorLayout, textInputEditText, textInputEditText2, fontTextView2, linearLayoutCompat, progressBar, textInputLayout, textInputLayout2, fontTextView3, fontTextView4, fontTextView5, fontTextView6, fontTextView7, viewFindViewById);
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
