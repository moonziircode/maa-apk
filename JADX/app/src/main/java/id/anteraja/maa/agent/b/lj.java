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
public final class lj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FontButton f11843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f11844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontTextView f11845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f11846d;
    private final ConstraintLayout e;

    private lj(ConstraintLayout constraintLayout, FontButton fontButton, ConstraintLayout constraintLayout2, FontTextView fontTextView, AppCompatImageView appCompatImageView) {
        this.e = constraintLayout;
        this.f11843a = fontButton;
        this.f11844b = constraintLayout2;
        this.f11845c = fontTextView;
        this.f11846d = appCompatImageView;
    }

    public ConstraintLayout a() {
        return this.e;
    }

    public static lj a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static lj a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cS, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static lj a(View view) {
        int i = b.f.bF;
        FontButton fontButton = (FontButton) view.findViewById(i);
        if (fontButton != null) {
            i = b.f.eI;
            ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
            if (constraintLayout != null) {
                i = b.f.gx;
                FontTextView fontTextView = (FontTextView) view.findViewById(i);
                if (fontTextView != null) {
                    i = b.f.iY;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i);
                    if (appCompatImageView != null) {
                        return new lj((ConstraintLayout) view, fontButton, constraintLayout, fontTextView, appCompatImageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
