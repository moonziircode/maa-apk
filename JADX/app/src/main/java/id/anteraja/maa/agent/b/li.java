package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class li {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FontButton f11839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FontButton f11840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f11842d;
    public final FontTextView e;
    public final FontTextView f;
    public final FontTextView g;
    private final ConstraintLayout h;

    private li(ConstraintLayout constraintLayout, FontButton fontButton, FontButton fontButton2, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3) {
        this.h = constraintLayout;
        this.f11839a = fontButton;
        this.f11840b = fontButton2;
        this.f11841c = constraintLayout2;
        this.f11842d = appCompatImageView;
        this.e = fontTextView;
        this.f = fontTextView2;
        this.g = fontTextView3;
    }

    public ConstraintLayout a() {
        return this.h;
    }

    public static li a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static li a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cR, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static li a(View view) {
        int i = b.f.aZ;
        FontButton fontButton = (FontButton) view.findViewById(i);
        if (fontButton != null) {
            i = b.f.bN;
            FontButton fontButton2 = (FontButton) view.findViewById(i);
            if (fontButton2 != null) {
                i = b.f.eI;
                ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
                if (constraintLayout != null) {
                    i = b.f.ja;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i);
                    if (appCompatImageView != null) {
                        i = b.f.ki;
                        FontTextView fontTextView = (FontTextView) view.findViewById(i);
                        if (fontTextView != null) {
                            i = b.f.kj;
                            FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                            if (fontTextView2 != null) {
                                i = b.f.kp;
                                FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                                if (fontTextView3 != null) {
                                    return new li((ConstraintLayout) view, fontButton, fontButton2, constraintLayout, appCompatImageView, fontTextView, fontTextView2, fontTextView3);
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
