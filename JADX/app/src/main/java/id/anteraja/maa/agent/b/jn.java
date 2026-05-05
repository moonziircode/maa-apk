package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.SearchView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaRemarksViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jn extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FontButton f11680d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final ConstraintLayout g;
    public final ConstraintLayout h;
    public final CardView i;
    public final TextInputEditText j;
    public final ImageView k;
    public final ProgressBar l;
    public final RecyclerView m;
    public final SwipeRefreshLayout n;
    public final SearchView o;
    public final TextInputLayout p;
    public final FontTextView q;
    public final View r;
    protected MaaRemarksViewModel s;

    public abstract void a(MaaRemarksViewModel maaRemarksViewModel);

    protected jn(Object obj, View view, int i, AppCompatImageView appCompatImageView, FontButton fontButton, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, CardView cardView, TextInputEditText textInputEditText, ImageView imageView, ProgressBar progressBar, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, SearchView searchView, TextInputLayout textInputLayout, FontTextView fontTextView, View view2) {
        super(obj, view, i);
        this.f11679c = appCompatImageView;
        this.f11680d = fontButton;
        this.e = constraintLayout;
        this.f = constraintLayout2;
        this.g = constraintLayout3;
        this.h = constraintLayout4;
        this.i = cardView;
        this.j = textInputEditText;
        this.k = imageView;
        this.l = progressBar;
        this.m = recyclerView;
        this.n = swipeRefreshLayout;
        this.o = searchView;
        this.p = textInputLayout;
        this.q = fontTextView;
        this.r = view2;
    }

    public static jn a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return a(layoutInflater, viewGroup, z, androidx.databinding.e.a());
    }

    @Deprecated
    public static jn a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (jn) ViewDataBinding.a(layoutInflater, b.g.ci, viewGroup, z, obj);
    }
}
