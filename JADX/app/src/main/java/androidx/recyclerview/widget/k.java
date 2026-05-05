package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final RecyclerView.i f3229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Rect f3230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3231c;

    public abstract int a(View view);

    public abstract void a(int i);

    public abstract int b(View view);

    public abstract int c();

    public abstract int c(View view);

    public abstract int d();

    public abstract int d(View view);

    public abstract int e();

    public abstract int e(View view);

    public abstract int f();

    public abstract int f(View view);

    public abstract int g();

    public abstract int h();

    public abstract int i();

    private k(RecyclerView.i iVar) {
        this.f3231c = Integer.MIN_VALUE;
        this.f3230b = new Rect();
        this.f3229a = iVar;
    }

    public void a() {
        this.f3231c = f();
    }

    public int b() {
        if (Integer.MIN_VALUE == this.f3231c) {
            return 0;
        }
        return f() - this.f3231c;
    }

    public static k a(RecyclerView.i iVar, int i) {
        if (i == 0) {
            return a(iVar);
        }
        if (i == 1) {
            return b(iVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public static k a(RecyclerView.i iVar) {
        return new k(iVar) { // from class: androidx.recyclerview.widget.k.1
            @Override // androidx.recyclerview.widget.k
            public int d() {
                return this.f3229a.B() - this.f3229a.F();
            }

            @Override // androidx.recyclerview.widget.k
            public int e() {
                return this.f3229a.B();
            }

            @Override // androidx.recyclerview.widget.k
            public void a(int i) {
                this.f3229a.j(i);
            }

            @Override // androidx.recyclerview.widget.k
            public int c() {
                return this.f3229a.D();
            }

            @Override // androidx.recyclerview.widget.k
            public int e(View view) {
                RecyclerView.j jVar = (RecyclerView.j) view.getLayoutParams();
                return this.f3229a.f(view) + jVar.leftMargin + jVar.rightMargin;
            }

            @Override // androidx.recyclerview.widget.k
            public int f(View view) {
                RecyclerView.j jVar = (RecyclerView.j) view.getLayoutParams();
                return this.f3229a.g(view) + jVar.topMargin + jVar.bottomMargin;
            }

            @Override // androidx.recyclerview.widget.k
            public int b(View view) {
                return this.f3229a.j(view) + ((RecyclerView.j) view.getLayoutParams()).rightMargin;
            }

            @Override // androidx.recyclerview.widget.k
            public int a(View view) {
                return this.f3229a.h(view) - ((RecyclerView.j) view.getLayoutParams()).leftMargin;
            }

            @Override // androidx.recyclerview.widget.k
            public int c(View view) {
                this.f3229a.a(view, true, this.f3230b);
                return this.f3230b.right;
            }

            @Override // androidx.recyclerview.widget.k
            public int d(View view) {
                this.f3229a.a(view, true, this.f3230b);
                return this.f3230b.left;
            }

            @Override // androidx.recyclerview.widget.k
            public int f() {
                return (this.f3229a.B() - this.f3229a.D()) - this.f3229a.F();
            }

            @Override // androidx.recyclerview.widget.k
            public int g() {
                return this.f3229a.F();
            }

            @Override // androidx.recyclerview.widget.k
            public int h() {
                return this.f3229a.z();
            }

            @Override // androidx.recyclerview.widget.k
            public int i() {
                return this.f3229a.A();
            }
        };
    }

    public static k b(RecyclerView.i iVar) {
        return new k(iVar) { // from class: androidx.recyclerview.widget.k.2
            @Override // androidx.recyclerview.widget.k
            public int d() {
                return this.f3229a.C() - this.f3229a.G();
            }

            @Override // androidx.recyclerview.widget.k
            public int e() {
                return this.f3229a.C();
            }

            @Override // androidx.recyclerview.widget.k
            public void a(int i) {
                this.f3229a.k(i);
            }

            @Override // androidx.recyclerview.widget.k
            public int c() {
                return this.f3229a.E();
            }

            @Override // androidx.recyclerview.widget.k
            public int e(View view) {
                RecyclerView.j jVar = (RecyclerView.j) view.getLayoutParams();
                return this.f3229a.g(view) + jVar.topMargin + jVar.bottomMargin;
            }

            @Override // androidx.recyclerview.widget.k
            public int f(View view) {
                RecyclerView.j jVar = (RecyclerView.j) view.getLayoutParams();
                return this.f3229a.f(view) + jVar.leftMargin + jVar.rightMargin;
            }

            @Override // androidx.recyclerview.widget.k
            public int b(View view) {
                return this.f3229a.k(view) + ((RecyclerView.j) view.getLayoutParams()).bottomMargin;
            }

            @Override // androidx.recyclerview.widget.k
            public int a(View view) {
                return this.f3229a.i(view) - ((RecyclerView.j) view.getLayoutParams()).topMargin;
            }

            @Override // androidx.recyclerview.widget.k
            public int c(View view) {
                this.f3229a.a(view, true, this.f3230b);
                return this.f3230b.bottom;
            }

            @Override // androidx.recyclerview.widget.k
            public int d(View view) {
                this.f3229a.a(view, true, this.f3230b);
                return this.f3230b.top;
            }

            @Override // androidx.recyclerview.widget.k
            public int f() {
                return (this.f3229a.C() - this.f3229a.E()) - this.f3229a.G();
            }

            @Override // androidx.recyclerview.widget.k
            public int g() {
                return this.f3229a.G();
            }

            @Override // androidx.recyclerview.widget.k
            public int h() {
                return this.f3229a.A();
            }

            @Override // androidx.recyclerview.widget.k
            public int i() {
                return this.f3229a.z();
            }
        };
    }
}
