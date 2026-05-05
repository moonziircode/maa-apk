package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class kc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f11712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FontTextView f11713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CoordinatorLayout f11714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontEditText f11715d;
    public final AppCompatImageView e;
    public final FontTextView f;
    public final FontTextView g;
    public final ProgressBar h;
    public final TextInputLayout i;
    public final FontTextView j;
    private final ConstraintLayout k;

    private kc(ConstraintLayout constraintLayout, ImageView imageView, FontTextView fontTextView, CoordinatorLayout coordinatorLayout, FontEditText fontEditText, AppCompatImageView appCompatImageView, FontTextView fontTextView2, FontTextView fontTextView3, ProgressBar progressBar, TextInputLayout textInputLayout, FontTextView fontTextView4) {
        this.k = constraintLayout;
        this.f11712a = imageView;
        this.f11713b = fontTextView;
        this.f11714c = coordinatorLayout;
        this.f11715d = fontEditText;
        this.e = appCompatImageView;
        this.f = fontTextView2;
        this.g = fontTextView3;
        this.h = progressBar;
        this.i = textInputLayout;
        this.j = fontTextView4;
    }

    public ConstraintLayout a() {
        return this.k;
    }

    public static kc a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static kc a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.ct, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static kc a(View view) {
        int i = b.f.aA;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = b.f.bF;
            FontTextView fontTextView = (FontTextView) view.findViewById(i);
            if (fontTextView != null) {
                i = b.f.eO;
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view.findViewById(i);
                if (coordinatorLayout != null) {
                    i = b.f.fN;
                    FontEditText fontEditText = (FontEditText) view.findViewById(i);
                    if (fontEditText != null) {
                        i = b.f.iA;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i);
                        if (appCompatImageView != null) {
                            i = b.f.jZ;
                            FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                            if (fontTextView2 != null) {
                                i = b.f.ka;
                                FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                                if (fontTextView3 != null) {
                                    i = b.f.kX;
                                    ProgressBar progressBar = (ProgressBar) view.findViewById(i);
                                    if (progressBar != null) {
                                        i = b.f.nu;
                                        TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(i);
                                        if (textInputLayout != null) {
                                            i = b.f.nR;
                                            FontTextView fontTextView4 = (FontTextView) view.findViewById(i);
                                            if (fontTextView4 != null) {
                                                return new kc((ConstraintLayout) view, imageView, fontTextView, coordinatorLayout, fontEditText, appCompatImageView, fontTextView2, fontTextView3, progressBar, textInputLayout, fontTextView4);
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
