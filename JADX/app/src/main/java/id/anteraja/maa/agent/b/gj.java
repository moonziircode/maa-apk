package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class gj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FontTextView f11468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FontTextView f11469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontTextView f11470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f11471d;
    private final ConstraintLayout e;

    private gj(ConstraintLayout constraintLayout, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3, View view) {
        this.e = constraintLayout;
        this.f11468a = fontTextView;
        this.f11469b = fontTextView2;
        this.f11470c = fontTextView3;
        this.f11471d = view;
    }

    public ConstraintLayout a() {
        return this.e;
    }

    public static gj a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static gj a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.bm, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static gj a(View view) {
        View viewFindViewById;
        int i = b.f.bF;
        FontTextView fontTextView = (FontTextView) view.findViewById(i);
        if (fontTextView != null) {
            i = b.f.oD;
            FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
            if (fontTextView2 != null) {
                i = b.f.tc;
                FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                if (fontTextView3 != null && (viewFindViewById = view.findViewById((i = b.f.tZ))) != null) {
                    return new gj((ConstraintLayout) view, fontTextView, fontTextView2, fontTextView3, viewFindViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
