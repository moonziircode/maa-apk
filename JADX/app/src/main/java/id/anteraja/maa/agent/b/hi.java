package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;

/* JADX INFO: loaded from: classes2.dex */
public final class hi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FontButton f11534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FontButton f11535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConstraintLayout f11536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f11537d;
    public final TextView e;
    public final View f;
    private final ConstraintLayout g;

    private hi(ConstraintLayout constraintLayout, FontButton fontButton, FontButton fontButton2, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, View view) {
        this.g = constraintLayout;
        this.f11534a = fontButton;
        this.f11535b = fontButton2;
        this.f11536c = constraintLayout2;
        this.f11537d = textView;
        this.e = textView2;
        this.f = view;
    }

    public ConstraintLayout a() {
        return this.g;
    }

    public static hi a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static hi a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.bC, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static hi a(View view) {
        View viewFindViewById;
        int i = b.f.aM;
        FontButton fontButton = (FontButton) view.findViewById(i);
        if (fontButton != null) {
            i = b.f.bb;
            FontButton fontButton2 = (FontButton) view.findViewById(i);
            if (fontButton2 != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i = b.f.sO;
                TextView textView = (TextView) view.findViewById(i);
                if (textView != null) {
                    i = b.f.tc;
                    TextView textView2 = (TextView) view.findViewById(i);
                    if (textView2 != null && (viewFindViewById = view.findViewById((i = b.f.tW))) != null) {
                        return new hi(constraintLayout, fontButton, fontButton2, constraintLayout, textView, textView2, viewFindViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
