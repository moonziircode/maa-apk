package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.anteraja.maa.agent.b;

/* JADX INFO: loaded from: classes2.dex */
public final class ov {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f11983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f11984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f11985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f11986d;
    public final AppCompatImageView e;
    public final LinearLayoutCompat f;
    public final LinearLayoutCompat g;
    public final TextView h;
    public final TextView i;
    private final ConstraintLayout j;

    private ov(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, LinearLayoutCompat linearLayoutCompat, LinearLayoutCompat linearLayoutCompat2, TextView textView3, TextView textView4) {
        this.j = constraintLayout;
        this.f11983a = constraintLayout2;
        this.f11984b = textView;
        this.f11985c = textView2;
        this.f11986d = appCompatImageView;
        this.e = appCompatImageView2;
        this.f = linearLayoutCompat;
        this.g = linearLayoutCompat2;
        this.h = textView3;
        this.i = textView4;
    }

    public ConstraintLayout a() {
        return this.j;
    }

    public static ov a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.eb, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static ov a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = b.f.fg;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = b.f.fh;
            TextView textView2 = (TextView) view.findViewById(i);
            if (textView2 != null) {
                i = b.f.iy;
                AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i);
                if (appCompatImageView != null) {
                    i = b.f.iH;
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) view.findViewById(i);
                    if (appCompatImageView2 != null) {
                        i = b.f.kE;
                        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) view.findViewById(i);
                        if (linearLayoutCompat != null) {
                            i = b.f.kM;
                            LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) view.findViewById(i);
                            if (linearLayoutCompat2 != null) {
                                i = b.f.nE;
                                TextView textView3 = (TextView) view.findViewById(i);
                                if (textView3 != null) {
                                    i = b.f.ov;
                                    TextView textView4 = (TextView) view.findViewById(i);
                                    if (textView4 != null) {
                                        return new ov(constraintLayout, constraintLayout, textView, textView2, appCompatImageView, appCompatImageView2, linearLayoutCompat, linearLayoutCompat2, textView3, textView4);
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
