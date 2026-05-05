package id.anteraja.maa.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f16398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f16399d;
    public final ConstraintLayout e;
    public final RecyclerView f;
    public final ConstraintLayout g;

    protected a(Object obj, View view, int i, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, RecyclerView recyclerView, ConstraintLayout constraintLayout3) {
        super(obj, view, i);
        this.f16398c = appCompatImageView;
        this.f16399d = constraintLayout;
        this.e = constraintLayout2;
        this.f = recyclerView;
        this.g = constraintLayout3;
    }
}
