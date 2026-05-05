package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.anteraja.maa.agent.b;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class hk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f11542a;

    private hk(ConstraintLayout constraintLayout) {
        this.f11542a = constraintLayout;
    }

    public ConstraintLayout a() {
        return this.f11542a;
    }

    public static hk a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static hk a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.bE, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static hk a(View view) {
        Objects.requireNonNull(view, "rootView");
        return new hk((ConstraintLayout) view);
    }
}
