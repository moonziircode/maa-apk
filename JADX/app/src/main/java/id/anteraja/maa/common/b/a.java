package id.anteraja.maa.common.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.anteraja.maa.common.a;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f16472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f16473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f16474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f16475d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final TextView i;
    public final View j;
    private final ConstraintLayout k;

    private a(ConstraintLayout constraintLayout, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, View view) {
        this.k = constraintLayout;
        this.f16472a = linearLayout;
        this.f16473b = textView;
        this.f16474c = textView2;
        this.f16475d = textView3;
        this.e = textView4;
        this.f = textView5;
        this.g = textView6;
        this.h = textView7;
        this.i = textView8;
        this.j = view;
    }

    public ConstraintLayout a() {
        return this.k;
    }

    public static a a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static a a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(a.c.f16457a, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static a a(View view) {
        View viewFindViewById;
        int i = a.b.as;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
        if (linearLayout != null) {
            i = a.b.aC;
            TextView textView = (TextView) view.findViewById(i);
            if (textView != null) {
                i = a.b.aD;
                TextView textView2 = (TextView) view.findViewById(i);
                if (textView2 != null) {
                    i = a.b.aE;
                    TextView textView3 = (TextView) view.findViewById(i);
                    if (textView3 != null) {
                        i = a.b.aF;
                        TextView textView4 = (TextView) view.findViewById(i);
                        if (textView4 != null) {
                            i = a.b.aG;
                            TextView textView5 = (TextView) view.findViewById(i);
                            if (textView5 != null) {
                                i = a.b.aH;
                                TextView textView6 = (TextView) view.findViewById(i);
                                if (textView6 != null) {
                                    i = a.b.aI;
                                    TextView textView7 = (TextView) view.findViewById(i);
                                    if (textView7 != null) {
                                        i = a.b.bh;
                                        TextView textView8 = (TextView) view.findViewById(i);
                                        if (textView8 != null && (viewFindViewById = view.findViewById((i = a.b.bj))) != null) {
                                            return new a((ConstraintLayout) view, linearLayout, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, viewFindViewById);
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
