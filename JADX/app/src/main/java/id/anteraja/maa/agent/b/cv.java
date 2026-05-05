package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import id.anteraja.maa.agent.viewmodel.MaaPromoCodeListViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cv extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Button f11317d;
    public final FontButton e;
    public final ConstraintLayout f;
    public final FrameLayout g;
    public final ProgressBar h;
    public final EditText i;
    public final RecyclerView j;
    public final SwipeRefreshLayout k;
    public final ConstraintLayout l;
    public final FontTextView m;
    protected MaaPromoCodeListViewModel n;

    public abstract void a(MaaPromoCodeListViewModel maaPromoCodeListViewModel);

    protected cv(Object obj, View view, int i, AppCompatImageView appCompatImageView, Button button, FontButton fontButton, ConstraintLayout constraintLayout, FrameLayout frameLayout, ProgressBar progressBar, EditText editText, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, ConstraintLayout constraintLayout2, FontTextView fontTextView) {
        super(obj, view, i);
        this.f11316c = appCompatImageView;
        this.f11317d = button;
        this.e = fontButton;
        this.f = constraintLayout;
        this.g = frameLayout;
        this.h = progressBar;
        this.i = editText;
        this.j = recyclerView;
        this.k = swipeRefreshLayout;
        this.l = constraintLayout2;
        this.m = fontTextView;
    }
}
