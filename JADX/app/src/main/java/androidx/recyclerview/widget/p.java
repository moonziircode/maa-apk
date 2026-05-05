package androidx.recyclerview.widget;

import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
public abstract class p extends RecyclerView.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    RecyclerView f3238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Scroller f3239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RecyclerView.n f3240c = new RecyclerView.n() { // from class: androidx.recyclerview.widget.p.1

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f3241a = false;

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0 && this.f3241a) {
                this.f3241a = false;
                p.this.a();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            if (i == 0 && i2 == 0) {
                return;
            }
            this.f3241a = true;
        }
    };

    public abstract int a(RecyclerView.i iVar, int i, int i2);

    public abstract View a(RecyclerView.i iVar);

    public abstract int[] a(RecyclerView.i iVar, View view);

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean a(int i, int i2) {
        RecyclerView.i layoutManager = this.f3238a.getLayoutManager();
        if (layoutManager == null || this.f3238a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f3238a.getMinFlingVelocity();
        return (Math.abs(i2) > minFlingVelocity || Math.abs(i) > minFlingVelocity) && b(layoutManager, i, i2);
    }

    public void a(RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.f3238a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            c();
        }
        this.f3238a = recyclerView;
        if (recyclerView != null) {
            b();
            this.f3239b = new Scroller(this.f3238a.getContext(), new DecelerateInterpolator());
            a();
        }
    }

    private void b() throws IllegalStateException {
        if (this.f3238a.getOnFlingListener() != null) {
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
        this.f3238a.a(this.f3240c);
        this.f3238a.setOnFlingListener(this);
    }

    private void c() {
        this.f3238a.b(this.f3240c);
        this.f3238a.setOnFlingListener(null);
    }

    public int[] b(int i, int i2) {
        this.f3239b.fling(0, 0, i, i2, Integer.MIN_VALUE, Reader.READ_DONE, Integer.MIN_VALUE, Reader.READ_DONE);
        return new int[]{this.f3239b.getFinalX(), this.f3239b.getFinalY()};
    }

    private boolean b(RecyclerView.i iVar, int i, int i2) {
        RecyclerView.t tVarC;
        int iA;
        if (!(iVar instanceof RecyclerView.t.b) || (tVarC = c(iVar)) == null || (iA = a(iVar, i, i2)) == -1) {
            return false;
        }
        tVarC.c(iA);
        iVar.a(tVarC);
        return true;
    }

    void a() {
        RecyclerView.i layoutManager;
        View viewA;
        RecyclerView recyclerView = this.f3238a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewA = a(layoutManager)) == null) {
            return;
        }
        int[] iArrA = a(layoutManager, viewA);
        if (iArrA[0] == 0 && iArrA[1] == 0) {
            return;
        }
        this.f3238a.a(iArrA[0], iArrA[1]);
    }

    protected RecyclerView.t c(RecyclerView.i iVar) {
        return b(iVar);
    }

    @Deprecated
    protected h b(RecyclerView.i iVar) {
        if (iVar instanceof RecyclerView.t.b) {
            return new h(this.f3238a.getContext()) { // from class: androidx.recyclerview.widget.p.2
                @Override // androidx.recyclerview.widget.h, androidx.recyclerview.widget.RecyclerView.t
                protected void a(View view, RecyclerView.u uVar, RecyclerView.t.a aVar) {
                    if (p.this.f3238a == null) {
                        return;
                    }
                    p pVar = p.this;
                    int[] iArrA = pVar.a(pVar.f3238a.getLayoutManager(), view);
                    int i = iArrA[0];
                    int i2 = iArrA[1];
                    int iA = a(Math.max(Math.abs(i), Math.abs(i2)));
                    if (iA > 0) {
                        aVar.a(i, i2, iA, this.f3223b);
                    }
                }

                @Override // androidx.recyclerview.widget.h
                protected float a(DisplayMetrics displayMetrics) {
                    return 100.0f / displayMetrics.densityDpi;
                }
            };
        }
        return null;
    }
}
