package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class au extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11252d;
    public final ConstraintLayout e;
    public final RecyclerView f;
    public final ConstraintLayout g;

    protected au(Object obj, View view, int i, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, RecyclerView recyclerView, ConstraintLayout constraintLayout3) {
        super(obj, view, i);
        this.f11251c = appCompatImageView;
        this.f11252d = constraintLayout;
        this.e = constraintLayout2;
        this.f = recyclerView;
        this.g = constraintLayout3;
    }
}
