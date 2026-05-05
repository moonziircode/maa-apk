package io.a.a.a;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private EnumC0255a f17061a = EnumC0255a.LOADED;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f17062b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f17064d;
    private final Integer e;
    private final Integer f;
    private final Integer g;
    private final Integer h;
    private final Integer i;
    private final Integer j;
    private final boolean k;
    private final boolean l;
    private final boolean m;
    private final boolean n;
    private final boolean o;
    private final boolean p;

    /* JADX INFO: renamed from: io.a.a.a.a$a, reason: collision with other inner class name */
    public enum EnumC0255a {
        LOADING,
        LOADED,
        FAILED,
        EMPTY
    }

    public abstract int a();

    public abstract RecyclerView.x a(View view);

    public void a(RecyclerView.x xVar) {
    }

    public abstract void a(RecyclerView.x xVar, int i);

    public void b(RecyclerView.x xVar) {
    }

    public void c(RecyclerView.x xVar) {
    }

    public void d(RecyclerView.x xVar) {
    }

    public void e(RecyclerView.x xVar) {
    }

    public a(c cVar) {
        boolean z = true;
        this.e = cVar.f17072a;
        Integer num = cVar.f17073b;
        this.f = num;
        Integer num2 = cVar.f17074c;
        this.g = num2;
        this.h = cVar.f17075d;
        this.i = cVar.e;
        this.j = cVar.f;
        this.k = cVar.g;
        boolean z2 = cVar.h;
        this.l = z2;
        boolean z3 = cVar.i;
        this.m = z3;
        this.n = cVar.j;
        this.o = cVar.k;
        this.p = cVar.l;
        this.f17063c = num != null || z2;
        if (num2 == null && !z3) {
            z = false;
        }
        this.f17064d = z;
    }

    /* JADX INFO: renamed from: io.a.a.a.a$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17065a;

        static {
            int[] iArr = new int[EnumC0255a.values().length];
            f17065a = iArr;
            try {
                iArr[EnumC0255a.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17065a[EnumC0255a.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17065a[EnumC0255a.EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17065a[EnumC0255a.LOADED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public final EnumC0255a c() {
        return this.f17061a;
    }

    public final boolean d() {
        return this.f17062b;
    }

    public final boolean e() {
        return this.f17063c;
    }

    public final boolean f() {
        return this.f17064d;
    }

    public final boolean g() {
        return this.k;
    }

    public final Integer h() {
        return this.e;
    }

    public final boolean i() {
        return this.l;
    }

    public final Integer j() {
        return this.f;
    }

    public final boolean k() {
        return this.m;
    }

    public final Integer l() {
        return this.g;
    }

    public final boolean m() {
        return this.n;
    }

    public final Integer n() {
        return this.h;
    }

    public final boolean o() {
        return this.o;
    }

    public final Integer p() {
        return this.i;
    }

    public final boolean q() {
        return this.p;
    }

    public final Integer r() {
        return this.j;
    }

    public final int s() {
        int i = AnonymousClass1.f17065a[this.f17061a.ordinal()];
        int iA = 1;
        if (i != 1 && i != 2 && i != 3) {
            if (i == 4) {
                iA = a();
            } else {
                throw new IllegalStateException("Invalid state");
            }
        }
        return iA + (this.f17063c ? 1 : 0) + (this.f17064d ? 1 : 0);
    }

    public View a(ViewGroup viewGroup) {
        throw new UnsupportedOperationException("You need to implement getItemView() if you set itemViewWillBeProvided");
    }

    public void a(RecyclerView.x xVar, int i, List<Object> list) {
        a(xVar, i);
    }

    public View b(ViewGroup viewGroup) {
        throw new UnsupportedOperationException("You need to implement getHeaderView() if you set headerViewWillBeProvided");
    }

    public RecyclerView.x b(View view) {
        throw new UnsupportedOperationException("You need to implement getHeaderViewHolder() if you set headerResourceId");
    }

    public void a(RecyclerView.x xVar, List<Object> list) {
        a(xVar);
    }

    public View c(ViewGroup viewGroup) {
        throw new UnsupportedOperationException("You need to implement getFooterView() if you set footerViewWillBeProvided");
    }

    public RecyclerView.x c(View view) {
        throw new UnsupportedOperationException("You need to implement getFooterViewHolder() if you set footerResourceId");
    }

    public void b(RecyclerView.x xVar, List<Object> list) {
        b(xVar);
    }

    public View d(ViewGroup viewGroup) {
        throw new UnsupportedOperationException("You need to implement getLoadingView() if you set loadingViewWillBeProvided");
    }

    public RecyclerView.x d(View view) {
        throw new UnsupportedOperationException("You need to implement getLoadingViewHolder() if you set loadingResourceId");
    }

    public void c(RecyclerView.x xVar, List<Object> list) {
        c(xVar);
    }

    public View e(ViewGroup viewGroup) {
        throw new UnsupportedOperationException("You need to implement getFailedView() if you set failedViewWillBeProvided");
    }

    public RecyclerView.x e(View view) {
        throw new UnsupportedOperationException("You need to implement getFailedViewHolder() if you set failedResourceId");
    }

    public void d(RecyclerView.x xVar, List<Object> list) {
        d(xVar);
    }

    public View f(ViewGroup viewGroup) {
        throw new UnsupportedOperationException("You need to implement getEmptyView() if you set emptyViewWillBeProvided");
    }

    public RecyclerView.x f(View view) {
        throw new UnsupportedOperationException("You need to implement getEmptyViewHolder() if you set emptyResourceId");
    }

    public void e(RecyclerView.x xVar, List<Object> list) {
        e(xVar);
    }
}
