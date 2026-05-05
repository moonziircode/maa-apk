package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class kf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FontButton f11724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Guideline f11725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontTextView f11727d;
    public final FontTextView e;
    private final ConstraintLayout f;

    private kf(ConstraintLayout constraintLayout, FontButton fontButton, Guideline guideline, AppCompatImageView appCompatImageView, FontTextView fontTextView, FontTextView fontTextView2) {
        this.f = constraintLayout;
        this.f11724a = fontButton;
        this.f11725b = guideline;
        this.f11726c = appCompatImageView;
        this.f11727d = fontTextView;
        this.e = fontTextView2;
    }

    public ConstraintLayout a() {
        return this.f;
    }

    public static kf a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static kf a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cw, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static kf a(View view) {
        int i = b.f.bf;
        FontButton fontButton = (FontButton) view.findViewById(i);
        if (fontButton != null) {
            i = b.f.hB;
            Guideline guideline = (Guideline) view.findViewById(i);
            if (guideline != null) {
                i = b.f.iY;
                AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i);
                if (appCompatImageView != null) {
                    i = b.f.jZ;
                    FontTextView fontTextView = (FontTextView) view.findViewById(i);
                    if (fontTextView != null) {
                        i = b.f.ka;
                        FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                        if (fontTextView2 != null) {
                            return new kf((ConstraintLayout) view, fontButton, guideline, appCompatImageView, fontTextView, fontTextView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
