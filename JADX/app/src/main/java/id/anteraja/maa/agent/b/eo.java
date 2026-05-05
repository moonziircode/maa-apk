package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import id.anteraja.maa.agent.b;

/* JADX INFO: loaded from: classes2.dex */
public final class eo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FragmentContainerView f11384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConstraintLayout f11385b;

    private eo(ConstraintLayout constraintLayout, FragmentContainerView fragmentContainerView) {
        this.f11385b = constraintLayout;
        this.f11384a = fragmentContainerView;
    }

    public ConstraintLayout a() {
        return this.f11385b;
    }

    public static eo a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static eo a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.aC, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static eo a(View view) {
        int i = b.f.li;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) view.findViewById(i);
        if (fragmentContainerView != null) {
            return new eo((ConstraintLayout) view, fragmentContainerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
