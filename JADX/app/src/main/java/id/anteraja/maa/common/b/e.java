package id.anteraja.maa.common.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.anteraja.maa.common.a;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppCompatImageView f16488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConstraintLayout f16489b;

    private e(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView) {
        this.f16489b = constraintLayout;
        this.f16488a = appCompatImageView;
    }

    public static e a(View view) {
        int i = a.b.f16453a;
        AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i);
        if (appCompatImageView != null) {
            return new e((ConstraintLayout) view, appCompatImageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
