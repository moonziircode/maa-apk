package id.anteraja.maa.agent.b;

import android.view.View;
import android.widget.HorizontalScrollView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

/* JADX INFO: loaded from: classes2.dex */
public abstract class fg extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f11410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ChipGroup f11411d;
    public final Chip e;
    public final Chip f;
    public final Chip g;
    public final Chip h;
    public final ConstraintLayout i;
    public final HorizontalScrollView j;
    public final AppCompatImageView k;
    public final RecyclerView l;
    public final ConstraintLayout m;

    protected fg(Object obj, View view, int i, AppCompatImageView appCompatImageView, ChipGroup chipGroup, Chip chip, Chip chip2, Chip chip3, Chip chip4, ConstraintLayout constraintLayout, HorizontalScrollView horizontalScrollView, AppCompatImageView appCompatImageView2, RecyclerView recyclerView, ConstraintLayout constraintLayout2) {
        super(obj, view, i);
        this.f11410c = appCompatImageView;
        this.f11411d = chipGroup;
        this.e = chip;
        this.f = chip2;
        this.g = chip3;
        this.h = chip4;
        this.i = constraintLayout;
        this.j = horizontalScrollView;
        this.k = appCompatImageView2;
        this.l = recyclerView;
        this.m = constraintLayout2;
    }
}
