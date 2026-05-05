package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class aw extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11254d;
    public final SearchView e;
    public final ProgressBar f;
    public final RecyclerView g;
    public final ConstraintLayout h;
    public final FontTextView i;

    protected aw(Object obj, View view, int i, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, SearchView searchView, ProgressBar progressBar, RecyclerView recyclerView, ConstraintLayout constraintLayout2, FontTextView fontTextView) {
        super(obj, view, i);
        this.f11253c = appCompatImageView;
        this.f11254d = constraintLayout;
        this.e = searchView;
        this.f = progressBar;
        this.g = recyclerView;
        this.h = constraintLayout2;
        this.i = fontTextView;
    }
}
