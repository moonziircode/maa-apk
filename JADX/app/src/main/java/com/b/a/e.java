package com.b.a;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import io.supercharge.shimmerlayout.ShimmerLayout;

/* JADX INFO: loaded from: classes.dex */
public class e extends RecyclerView.a<RecyclerView.x> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f3718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3719d;
    private boolean e;
    private int f;
    private int g;

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public RecyclerView.x onCreateViewHolder(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (a()) {
            this.f3717b = i;
        }
        if (this.e) {
            return new c(layoutInflaterFrom, viewGroup, this.f3717b);
        }
        return new RecyclerView.x(layoutInflaterFrom.inflate(this.f3717b, viewGroup, false)) { // from class: com.b.a.e.1
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public void onBindViewHolder(RecyclerView.x xVar, int i) {
        if (this.e) {
            ShimmerLayout shimmerLayout = (ShimmerLayout) xVar.itemView;
            shimmerLayout.setShimmerAnimationDuration(this.f);
            shimmerLayout.setShimmerAngle(this.g);
            shimmerLayout.setShimmerColor(this.f3719d);
            shimmerLayout.a();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemViewType(int i) {
        if (a()) {
            return f(i);
        }
        return super.getItemViewType(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f3716a;
    }

    public void a(int i) {
        this.f3717b = i;
    }

    public void a(int[] iArr) {
        this.f3718c = iArr;
    }

    public void b(int i) {
        this.f3716a = i;
    }

    public void c(int i) {
        this.f3719d = i;
    }

    public void a(boolean z) {
        this.e = z;
    }

    public void d(int i) {
        this.f = i;
    }

    public void e(int i) {
        this.g = i;
    }

    public int f(int i) {
        if (a()) {
            int[] iArr = this.f3718c;
            return iArr[i % iArr.length];
        }
        return this.f3717b;
    }

    private boolean a() {
        int[] iArr = this.f3718c;
        return (iArr == null || iArr.length == 0) ? false : true;
    }
}
