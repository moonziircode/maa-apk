package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.anteraja.maa.agent.b;

/* JADX INFO: loaded from: classes2.dex */
public final class bk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f11272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f11273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f11274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11275d;
    public final AppCompatImageView e;
    public final AppCompatTextView f;
    public final TextView g;
    public final AppCompatTextView h;
    public final TextView i;
    private final RelativeLayout j;

    private bk(RelativeLayout relativeLayout, ImageView imageView, ConstraintLayout constraintLayout, LinearLayout linearLayout, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView, TextView textView, AppCompatTextView appCompatTextView2, TextView textView2) {
        this.j = relativeLayout;
        this.f11272a = imageView;
        this.f11273b = constraintLayout;
        this.f11274c = linearLayout;
        this.f11275d = constraintLayout2;
        this.e = appCompatImageView;
        this.f = appCompatTextView;
        this.g = textView;
        this.h = appCompatTextView2;
        this.i = textView2;
    }

    public RelativeLayout a() {
        return this.j;
    }

    public static bk a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static bk a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.L, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static bk a(View view) {
        int i = b.f.aA;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = b.f.ep;
            ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
            if (constraintLayout != null) {
                i = b.f.im;
                LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
                if (linearLayout != null) {
                    i = b.f.lv;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(i);
                    if (constraintLayout2 != null) {
                        i = b.f.lw;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i);
                        if (appCompatImageView != null) {
                            i = b.f.lG;
                            AppCompatTextView appCompatTextView = (AppCompatTextView) view.findViewById(i);
                            if (appCompatTextView != null) {
                                i = b.f.mM;
                                TextView textView = (TextView) view.findViewById(i);
                                if (textView != null) {
                                    i = b.f.nD;
                                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) view.findViewById(i);
                                    if (appCompatTextView2 != null) {
                                        i = b.f.nE;
                                        TextView textView2 = (TextView) view.findViewById(i);
                                        if (textView2 != null) {
                                            return new bk((RelativeLayout) view, imageView, constraintLayout, linearLayout, constraintLayout2, appCompatImageView, appCompatTextView, textView, appCompatTextView2, textView2);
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
