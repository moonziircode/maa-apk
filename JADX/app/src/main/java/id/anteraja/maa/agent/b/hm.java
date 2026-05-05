package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class hm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f11547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FontTextView f11548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ProgressBar f11550d;
    public final TextView e;
    public final TextView f;
    public final View g;
    private final ConstraintLayout h;

    private hm(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, FontTextView fontTextView, AppCompatImageView appCompatImageView, ProgressBar progressBar, TextView textView, TextView textView2, View view) {
        this.h = constraintLayout;
        this.f11547a = constraintLayout2;
        this.f11548b = fontTextView;
        this.f11549c = appCompatImageView;
        this.f11550d = progressBar;
        this.e = textView;
        this.f = textView2;
        this.g = view;
    }

    public ConstraintLayout a() {
        return this.h;
    }

    public static hm a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static hm a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.bG, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static hm a(View view) {
        View viewFindViewById;
        int i = b.f.bF;
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
        if (constraintLayout != null) {
            i = b.f.gS;
            FontTextView fontTextView = (FontTextView) view.findViewById(i);
            if (fontTextView != null) {
                i = b.f.jt;
                AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i);
                if (appCompatImageView != null) {
                    i = b.f.kX;
                    ProgressBar progressBar = (ProgressBar) view.findViewById(i);
                    if (progressBar != null) {
                        i = b.f.qY;
                        TextView textView = (TextView) view.findViewById(i);
                        if (textView != null) {
                            i = b.f.qZ;
                            TextView textView2 = (TextView) view.findViewById(i);
                            if (textView2 != null && (viewFindViewById = view.findViewById((i = b.f.tW))) != null) {
                                return new hm((ConstraintLayout) view, constraintLayout, fontTextView, appCompatImageView, progressBar, textView, textView2, viewFindViewById);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
