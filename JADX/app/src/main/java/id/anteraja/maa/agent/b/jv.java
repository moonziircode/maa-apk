package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class jv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f11688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FontTextView f11689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontTextView f11690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f11691d;
    private final ConstraintLayout e;

    private jv(ConstraintLayout constraintLayout, LinearLayout linearLayout, FontTextView fontTextView, FontTextView fontTextView2, View view) {
        this.e = constraintLayout;
        this.f11688a = linearLayout;
        this.f11689b = fontTextView;
        this.f11690c = fontTextView2;
        this.f11691d = view;
    }

    public ConstraintLayout a() {
        return this.e;
    }

    public static jv a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static jv a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cn, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static jv a(View view) {
        View viewFindViewById;
        int i = b.f.kI;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
        if (linearLayout != null) {
            i = b.f.nY;
            FontTextView fontTextView = (FontTextView) view.findViewById(i);
            if (fontTextView != null) {
                i = b.f.tc;
                FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                if (fontTextView2 != null && (viewFindViewById = view.findViewById((i = b.f.tZ))) != null) {
                    return new jv((ConstraintLayout) view, linearLayout, fontTextView, fontTextView2, viewFindViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
