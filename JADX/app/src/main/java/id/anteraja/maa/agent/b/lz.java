package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import id.anteraja.maa.agent.b;

/* JADX INFO: loaded from: classes2.dex */
public final class lz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f11897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppCompatImageView f11898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatTextView f11899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LinearLayout f11900d;

    private lz(LinearLayout linearLayout, LinearLayout linearLayout2, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView) {
        this.f11900d = linearLayout;
        this.f11897a = linearLayout2;
        this.f11898b = appCompatImageView;
        this.f11899c = appCompatTextView;
    }

    public LinearLayout a() {
        return this.f11900d;
    }

    public static lz a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.dh, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static lz a(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = b.f.iz;
        AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i);
        if (appCompatImageView != null) {
            i = b.f.kr;
            AppCompatTextView appCompatTextView = (AppCompatTextView) view.findViewById(i);
            if (appCompatTextView != null) {
                return new lz(linearLayout, linearLayout, appCompatImageView, appCompatTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
