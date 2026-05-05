package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class os {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f11977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppCompatImageView f11978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayoutCompat f11979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontTextView f11980d;
    public final FontTextView e;
    public final FontTextView f;
    private final ConstraintLayout g;

    private os(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView, LinearLayoutCompat linearLayoutCompat, FontTextView fontTextView, FontTextView fontTextView2, FontTextView fontTextView3) {
        this.g = constraintLayout;
        this.f11977a = constraintLayout2;
        this.f11978b = appCompatImageView;
        this.f11979c = linearLayoutCompat;
        this.f11980d = fontTextView;
        this.e = fontTextView2;
        this.f = fontTextView3;
    }

    public ConstraintLayout a() {
        return this.g;
    }

    public static os a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.dZ, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static os a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = b.f.iD;
        AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i);
        if (appCompatImageView != null) {
            i = b.f.kO;
            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) view.findViewById(i);
            if (linearLayoutCompat != null) {
                i = b.f.oa;
                FontTextView fontTextView = (FontTextView) view.findViewById(i);
                if (fontTextView != null) {
                    i = b.f.oT;
                    FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                    if (fontTextView2 != null) {
                        i = b.f.sF;
                        FontTextView fontTextView3 = (FontTextView) view.findViewById(i);
                        if (fontTextView3 != null) {
                            return new os(constraintLayout, constraintLayout, appCompatImageView, linearLayoutCompat, fontTextView, fontTextView2, fontTextView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
