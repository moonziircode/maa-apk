package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.anteraja.maa.agent.b;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class eq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f11388a;

    private eq(ConstraintLayout constraintLayout) {
        this.f11388a = constraintLayout;
    }

    public ConstraintLayout a() {
        return this.f11388a;
    }

    public static eq a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static eq a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.aE, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static eq a(View view) {
        Objects.requireNonNull(view, "rootView");
        return new eq((ConstraintLayout) view);
    }
}
