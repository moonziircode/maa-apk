package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.anteraja.maa.agent.b;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class er {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f11389a;

    private er(ConstraintLayout constraintLayout) {
        this.f11389a = constraintLayout;
    }

    public ConstraintLayout a() {
        return this.f11389a;
    }

    public static er a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static er a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.aF, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static er a(View view) {
        Objects.requireNonNull(view, "rootView");
        return new er((ConstraintLayout) view);
    }
}
