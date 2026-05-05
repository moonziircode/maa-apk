package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.viewmodel.MaaDistrictViewModel;
import id.anteraja.maa.common.utils.ui.FontEditText;

/* JADX INFO: loaded from: classes2.dex */
public abstract class am extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11244d;
    public final ConstraintLayout e;
    public final CardView f;
    public final FontEditText g;
    public final ImageView h;
    public final RecyclerView i;
    public final ConstraintLayout j;
    protected MaaDistrictViewModel k;

    public abstract void a(MaaDistrictViewModel maaDistrictViewModel);

    protected am(Object obj, View view, int i, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, CardView cardView, FontEditText fontEditText, ImageView imageView, RecyclerView recyclerView, ConstraintLayout constraintLayout3) {
        super(obj, view, i);
        this.f11243c = appCompatImageView;
        this.f11244d = constraintLayout;
        this.e = constraintLayout2;
        this.f = cardView;
        this.g = fontEditText;
        this.h = imageView;
        this.i = recyclerView;
        this.j = constraintLayout3;
    }
}
