package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import id.anteraja.maa.agent.b;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FragmentContainerView f11702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConstraintLayout f11703b;

    private k(ConstraintLayout constraintLayout, FragmentContainerView fragmentContainerView) {
        this.f11703b = constraintLayout;
        this.f11702a = fragmentContainerView;
    }

    public ConstraintLayout a() {
        return this.f11703b;
    }

    public static k a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static k a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.g, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static k a(View view) {
        int i = b.f.li;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) view.findViewById(i);
        if (fragmentContainerView != null) {
            return new k((ConstraintLayout) view, fragmentContainerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
