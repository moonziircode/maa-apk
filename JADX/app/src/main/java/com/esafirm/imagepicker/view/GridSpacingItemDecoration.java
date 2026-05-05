package com.esafirm.imagepicker.view;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.esafirm.imagepicker.view.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/esafirm/imagepicker/view/GridSpacingItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "spanCount", BuildConfig.FLAVOR, "spacing", "includeEdge", BuildConfig.FLAVOR, "(IIZ)V", "getItemOffsets", BuildConfig.FLAVOR, "outRect", "Landroid/graphics/Rect;", "view", "Landroid/view/View;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", "imagepicker_release"}, k = 1, mv = {1, 4, 0})
public final class GridSpacingItemDecoration extends RecyclerView.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f4566c;

    public GridSpacingItemDecoration(int i, int i2, boolean z) {
        this.f4564a = i;
        this.f4565b = i2;
        this.f4566c = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void a(Rect rect, View view, RecyclerView recyclerView, RecyclerView.u uVar) {
        j.d(rect, "outRect");
        j.d(view, "view");
        j.d(recyclerView, "parent");
        j.d(uVar, "state");
        int iF = recyclerView.f(view);
        int i = this.f4564a;
        int i2 = iF % i;
        if (this.f4566c) {
            int i3 = this.f4565b;
            rect.left = i3 - ((i2 * i3) / i);
            rect.right = ((i2 + 1) * this.f4565b) / this.f4564a;
            if (iF < this.f4564a) {
                rect.top = this.f4565b;
            }
            rect.bottom = this.f4565b;
            return;
        }
        rect.left = (this.f4565b * i2) / i;
        int i4 = this.f4565b;
        rect.right = i4 - (((i2 + 1) * i4) / this.f4564a);
        if (iF >= this.f4564a) {
            rect.top = this.f4565b;
        }
    }
}
