package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.anteraja.maa.agent.b;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f11901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConstraintLayout f11902b;

    private m(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.f11902b = constraintLayout;
        this.f11901a = constraintLayout2;
    }

    public ConstraintLayout a() {
        return this.f11902b;
    }

    public static m a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static m a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.i, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static m a(View view) {
        Objects.requireNonNull(view, "rootView");
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        return new m(constraintLayout, constraintLayout);
    }
}
