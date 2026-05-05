package id.anteraja.maa.agent.b;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.common.utils.ui.FontEditText;

/* JADX INFO: loaded from: classes2.dex */
public abstract class br extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11283d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final CardView g;
    public final FontEditText h;
    public final AppCompatImageView i;
    public final AppCompatImageView j;
    public final RecyclerView k;
    public final ConstraintLayout l;

    protected br(Object obj, View view, int i, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, CardView cardView, FontEditText fontEditText, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, RecyclerView recyclerView, ConstraintLayout constraintLayout4) {
        super(obj, view, i);
        this.f11282c = appCompatImageView;
        this.f11283d = constraintLayout;
        this.e = constraintLayout2;
        this.f = constraintLayout3;
        this.g = cardView;
        this.h = fontEditText;
        this.i = appCompatImageView2;
        this.j = appCompatImageView3;
        this.k = recyclerView;
        this.l = constraintLayout4;
    }
}
