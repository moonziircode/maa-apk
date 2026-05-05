package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class fm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FontTextView f11422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f11423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f11424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f11425d;
    public final ImageView e;
    public final FontTextView f;
    public final FontTextView g;
    public final FontTextView h;
    public final View i;
    private final ConstraintLayout j;

    private fm(ConstraintLayout constraintLayout, FontTextView fontTextView, LinearLayout linearLayout, LinearLayout linearLayout2, ImageView imageView, ImageView imageView2, FontTextView fontTextView2, FontTextView fontTextView3, FontTextView fontTextView4, View view) {
        this.j = constraintLayout;
        this.f11422a = fontTextView;
        this.f11423b = linearLayout;
        this.f11424c = linearLayout2;
        this.f11425d = imageView;
        this.e = imageView2;
        this.f = fontTextView2;
        this.g = fontTextView3;
        this.h = fontTextView4;
        this.i = view;
    }

    public ConstraintLayout a() {
        return this.j;
    }

    public static fm a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static fm a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.aR, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static fm a(View view) {
        View viewFindViewById;
        int i = b.f.bF;
        FontTextView fontTextView = (FontTextView) view.findViewById(i);
        if (fontTextView != null) {
            i = b.f.cW;
            LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
            if (linearLayout != null) {
                i = b.f.cX;
                LinearLayout linearLayout2 = (LinearLayout) view.findViewById(i);
                if (linearLayout2 != null) {
                    i = b.f.iF;
                    ImageView imageView = (ImageView) view.findViewById(i);
                    if (imageView != null) {
                        i = b.f.iG;
                        ImageView imageView2 = (ImageView) view.findViewById(i);
                        if (imageView2 != null) {
                            i = b.f.nY;
                            FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                            if (fontTextView2 != null) {
                                i = b.f.nZ;
                                FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                                if (fontTextView3 != null) {
                                    i = b.f.tc;
                                    FontTextView fontTextView4 = (FontTextView) view.findViewById(i);
                                    if (fontTextView4 != null && (viewFindViewById = view.findViewById((i = b.f.tZ))) != null) {
                                        return new fm((ConstraintLayout) view, fontTextView, linearLayout, linearLayout2, imageView, imageView2, fontTextView2, fontTextView3, fontTextView4, viewFindViewById);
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
