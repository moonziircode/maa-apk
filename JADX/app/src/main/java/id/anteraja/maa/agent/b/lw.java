package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;

/* JADX INFO: loaded from: classes2.dex */
public final class lw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RecyclerView f11889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConstraintLayout f11890b;

    private lw(ConstraintLayout constraintLayout, RecyclerView recyclerView) {
        this.f11890b = constraintLayout;
        this.f11889a = recyclerView;
    }

    public ConstraintLayout a() {
        return this.f11890b;
    }

    public static lw a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static lw a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.de, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static lw a(View view) {
        int i = b.f.mn;
        RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
        if (recyclerView != null) {
            return new lw((ConstraintLayout) view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
