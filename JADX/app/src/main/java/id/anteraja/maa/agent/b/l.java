package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.anteraja.maa.agent.b;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f11815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConstraintLayout f11816b;

    private l(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.f11816b = constraintLayout;
        this.f11815a = constraintLayout2;
    }

    public ConstraintLayout a() {
        return this.f11816b;
    }

    public static l a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static l a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.h, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static l a(View view) {
        Objects.requireNonNull(view, "rootView");
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        return new l(constraintLayout, constraintLayout);
    }
}
