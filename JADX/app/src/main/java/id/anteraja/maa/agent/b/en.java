package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.anteraja.maa.agent.b;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class en {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f11383a;

    private en(ConstraintLayout constraintLayout) {
        this.f11383a = constraintLayout;
    }

    public ConstraintLayout a() {
        return this.f11383a;
    }

    public static en a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static en a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.aB, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static en a(View view) {
        Objects.requireNonNull(view, "rootView");
        return new en((ConstraintLayout) view);
    }
}
