package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;

/* JADX INFO: loaded from: classes2.dex */
public final class hc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FontButton f11522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FontButton f11523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Guideline f11524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f11525d;
    public final TextView e;
    public final TextView f;
    private final ConstraintLayout g;

    private hc(ConstraintLayout constraintLayout, FontButton fontButton, FontButton fontButton2, Guideline guideline, AppCompatImageView appCompatImageView, TextView textView, TextView textView2) {
        this.g = constraintLayout;
        this.f11522a = fontButton;
        this.f11523b = fontButton2;
        this.f11524c = guideline;
        this.f11525d = appCompatImageView;
        this.e = textView;
        this.f = textView2;
    }

    public ConstraintLayout a() {
        return this.g;
    }

    public static hc a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static hc a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.by, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static hc a(View view) {
        int i = b.f.aA;
        FontButton fontButton = (FontButton) view.findViewById(i);
        if (fontButton != null) {
            i = b.f.bJ;
            FontButton fontButton2 = (FontButton) view.findViewById(i);
            if (fontButton2 != null) {
                i = b.f.fj;
                Guideline guideline = (Guideline) view.findViewById(i);
                if (guideline != null) {
                    i = b.f.jt;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i);
                    if (appCompatImageView != null) {
                        i = b.f.qY;
                        TextView textView = (TextView) view.findViewById(i);
                        if (textView != null) {
                            i = b.f.qZ;
                            TextView textView2 = (TextView) view.findViewById(i);
                            if (textView2 != null) {
                                return new hc((ConstraintLayout) view, fontButton, fontButton2, guideline, appCompatImageView, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
