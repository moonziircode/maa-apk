package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f3219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f3220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f3221d;
    int e;
    boolean h;
    boolean i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f3218a = true;
    int f = 0;
    int g = 0;

    g() {
    }

    boolean a(RecyclerView.u uVar) {
        int i = this.f3220c;
        return i >= 0 && i < uVar.e();
    }

    View a(RecyclerView.p pVar) {
        View viewC = pVar.c(this.f3220c);
        this.f3220c += this.f3221d;
        return viewC;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f3219b + ", mCurrentPosition=" + this.f3220c + ", mItemDirection=" + this.f3221d + ", mLayoutDirection=" + this.e + ", mStartLine=" + this.f + ", mEndLine=" + this.g + '}';
    }
}
