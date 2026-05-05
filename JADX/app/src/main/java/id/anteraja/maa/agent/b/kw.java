package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class kw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f11805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FontTextView f11806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextInputEditText f11807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextInputEditText f11808d;
    public final Guideline e;
    public final Guideline f;
    public final PreviewView g;
    public final TextInputLayout h;
    public final TextInputLayout i;
    public final FontTextView j;
    private final ConstraintLayout k;

    private kw(ConstraintLayout constraintLayout, ImageView imageView, FontTextView fontTextView, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, Guideline guideline, Guideline guideline2, PreviewView previewView, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, FontTextView fontTextView2) {
        this.k = constraintLayout;
        this.f11805a = imageView;
        this.f11806b = fontTextView;
        this.f11807c = textInputEditText;
        this.f11808d = textInputEditText2;
        this.e = guideline;
        this.f = guideline2;
        this.g = previewView;
        this.h = textInputLayout;
        this.i = textInputLayout2;
        this.j = fontTextView2;
    }

    public ConstraintLayout a() {
        return this.k;
    }

    public static kw a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static kw a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cI, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static kw a(View view) {
        int i = b.f.aA;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = b.f.bF;
            FontTextView fontTextView = (FontTextView) view.findViewById(i);
            if (fontTextView != null) {
                i = b.f.fv;
                TextInputEditText textInputEditText = (TextInputEditText) view.findViewById(i);
                if (textInputEditText != null) {
                    i = b.f.fw;
                    TextInputEditText textInputEditText2 = (TextInputEditText) view.findViewById(i);
                    if (textInputEditText2 != null) {
                        i = b.f.hI;
                        Guideline guideline = (Guideline) view.findViewById(i);
                        if (guideline != null) {
                            i = b.f.hS;
                            Guideline guideline2 = (Guideline) view.findViewById(i);
                            if (guideline2 != null) {
                                i = b.f.lr;
                                PreviewView previewView = (PreviewView) view.findViewById(i);
                                if (previewView != null) {
                                    i = b.f.nI;
                                    TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(i);
                                    if (textInputLayout != null) {
                                        i = b.f.nJ;
                                        TextInputLayout textInputLayout2 = (TextInputLayout) view.findViewById(i);
                                        if (textInputLayout2 != null) {
                                            i = b.f.nR;
                                            FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                                            if (fontTextView2 != null) {
                                                return new kw((ConstraintLayout) view, imageView, fontTextView, textInputEditText, textInputEditText2, guideline, guideline2, previewView, textInputLayout, textInputLayout2, fontTextView2);
                                            }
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
