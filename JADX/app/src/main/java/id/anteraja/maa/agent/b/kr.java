package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class kr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f11791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FontButton f11792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FontTextView f11793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11794d;
    public final TextInputEditText e;
    public final RecyclerView f;
    public final TextInputLayout g;
    public final FontTextView h;
    public final TextView i;
    public final TextView j;
    public final FontTextView k;
    public final View l;
    private final ConstraintLayout m;

    private kr(ConstraintLayout constraintLayout, ImageView imageView, FontButton fontButton, FontTextView fontTextView, ConstraintLayout constraintLayout2, TextInputEditText textInputEditText, RecyclerView recyclerView, TextInputLayout textInputLayout, FontTextView fontTextView2, TextView textView, TextView textView2, FontTextView fontTextView3, View view) {
        this.m = constraintLayout;
        this.f11791a = imageView;
        this.f11792b = fontButton;
        this.f11793c = fontTextView;
        this.f11794d = constraintLayout2;
        this.e = textInputEditText;
        this.f = recyclerView;
        this.g = textInputLayout;
        this.h = fontTextView2;
        this.i = textView;
        this.j = textView2;
        this.k = fontTextView3;
        this.l = view;
    }

    public ConstraintLayout a() {
        return this.m;
    }

    public static kr a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static kr a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cE, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static kr a(View view) {
        View viewFindViewById;
        int i = b.f.aA;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = b.f.bA;
            FontButton fontButton = (FontButton) view.findViewById(i);
            if (fontButton != null) {
                i = b.f.bF;
                FontTextView fontTextView = (FontTextView) view.findViewById(i);
                if (fontTextView != null) {
                    i = b.f.dz;
                    ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
                    if (constraintLayout != null) {
                        i = b.f.fQ;
                        TextInputEditText textInputEditText = (TextInputEditText) view.findViewById(i);
                        if (textInputEditText != null) {
                            i = b.f.mh;
                            RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                            if (recyclerView != null) {
                                i = b.f.nw;
                                TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(i);
                                if (textInputLayout != null) {
                                    i = b.f.nR;
                                    FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                                    if (fontTextView2 != null) {
                                        i = b.f.pR;
                                        TextView textView = (TextView) view.findViewById(i);
                                        if (textView != null) {
                                            i = b.f.pS;
                                            TextView textView2 = (TextView) view.findViewById(i);
                                            if (textView2 != null) {
                                                i = b.f.sj;
                                                FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                                                if (fontTextView3 != null && (viewFindViewById = view.findViewById((i = b.f.uc))) != null) {
                                                    return new kr((ConstraintLayout) view, imageView, fontButton, fontTextView, constraintLayout, textInputEditText, recyclerView, textInputLayout, fontTextView2, textView, textView2, fontTextView3, viewFindViewById);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
