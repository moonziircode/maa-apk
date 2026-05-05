package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.github.gcacace.signaturepad.views.SignaturePad;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class lg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f11831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FontButton f11832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f11833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SignaturePad f11834d;
    public final FontTextView e;
    private final ConstraintLayout f;

    private lg(ConstraintLayout constraintLayout, ImageView imageView, FontButton fontButton, ImageView imageView2, SignaturePad signaturePad, FontTextView fontTextView) {
        this.f = constraintLayout;
        this.f11831a = imageView;
        this.f11832b = fontButton;
        this.f11833c = imageView2;
        this.f11834d = signaturePad;
        this.e = fontTextView;
    }

    public ConstraintLayout a() {
        return this.f;
    }

    public static lg a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static lg a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cP, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static lg a(View view) {
        int i = b.f.aA;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = b.f.bF;
            FontButton fontButton = (FontButton) view.findViewById(i);
            if (fontButton != null) {
                i = b.f.jl;
                ImageView imageView2 = (ImageView) view.findViewById(i);
                if (imageView2 != null) {
                    i = b.f.mA;
                    SignaturePad signaturePad = (SignaturePad) view.findViewById(i);
                    if (signaturePad != null) {
                        i = b.f.nQ;
                        FontTextView fontTextView = (FontTextView) view.findViewById(i);
                        if (fontTextView != null) {
                            return new lg((ConstraintLayout) view, imageView, fontButton, imageView2, signaturePad, fontTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
