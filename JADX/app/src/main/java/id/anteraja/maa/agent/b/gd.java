package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class gd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f11450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f11451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f11453d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final TextView i;
    public final TextView j;
    public final TextView k;
    public final TextView l;
    public final TextView m;
    public final TextView n;
    public final FontTextView o;
    public final FontTextView p;
    public final TextView q;
    public final TextView r;
    public final View s;
    private final ConstraintLayout t;

    private gd(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, AppCompatImageView appCompatImageView, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, FontTextView fontTextView, FontTextView fontTextView2, TextView textView11, TextView textView12, View view) {
        this.t = constraintLayout;
        this.f11450a = constraintLayout2;
        this.f11451b = constraintLayout3;
        this.f11452c = appCompatImageView;
        this.f11453d = linearLayout;
        this.e = textView;
        this.f = textView2;
        this.g = textView3;
        this.h = textView4;
        this.i = textView5;
        this.j = textView6;
        this.k = textView7;
        this.l = textView8;
        this.m = textView9;
        this.n = textView10;
        this.o = fontTextView;
        this.p = fontTextView2;
        this.q = textView11;
        this.r = textView12;
        this.s = view;
    }

    public ConstraintLayout a() {
        return this.t;
    }

    public static gd a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.bg, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static gd a(View view) {
        View viewFindViewById;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = b.f.eV;
        ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(i);
        if (constraintLayout2 != null) {
            i = b.f.jH;
            AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i);
            if (appCompatImageView != null) {
                i = b.f.kR;
                LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
                if (linearLayout != null) {
                    i = b.f.of;
                    TextView textView = (TextView) view.findViewById(i);
                    if (textView != null) {
                        i = b.f.oh;
                        TextView textView2 = (TextView) view.findViewById(i);
                        if (textView2 != null) {
                            i = b.f.on;
                            TextView textView3 = (TextView) view.findViewById(i);
                            if (textView3 != null) {
                                i = b.f.oo;
                                TextView textView4 = (TextView) view.findViewById(i);
                                if (textView4 != null) {
                                    i = b.f.pg;
                                    TextView textView5 = (TextView) view.findViewById(i);
                                    if (textView5 != null) {
                                        i = b.f.rj;
                                        TextView textView6 = (TextView) view.findViewById(i);
                                        if (textView6 != null) {
                                            i = b.f.rm;
                                            TextView textView7 = (TextView) view.findViewById(i);
                                            if (textView7 != null) {
                                                i = b.f.rr;
                                                TextView textView8 = (TextView) view.findViewById(i);
                                                if (textView8 != null) {
                                                    i = b.f.st;
                                                    TextView textView9 = (TextView) view.findViewById(i);
                                                    if (textView9 != null) {
                                                        i = b.f.su;
                                                        TextView textView10 = (TextView) view.findViewById(i);
                                                        if (textView10 != null) {
                                                            i = b.f.sx;
                                                            FontTextView fontTextView = (FontTextView) view.findViewById(i);
                                                            if (fontTextView != null) {
                                                                i = b.f.sy;
                                                                FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                                                                if (fontTextView2 != null) {
                                                                    i = b.f.tG;
                                                                    TextView textView11 = (TextView) view.findViewById(i);
                                                                    if (textView11 != null) {
                                                                        i = b.f.tI;
                                                                        TextView textView12 = (TextView) view.findViewById(i);
                                                                        if (textView12 != null && (viewFindViewById = view.findViewById((i = b.f.uc))) != null) {
                                                                            return new gd(constraintLayout, constraintLayout, constraintLayout2, appCompatImageView, linearLayout, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, fontTextView, fontTextView2, textView11, textView12, viewFindViewById);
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
