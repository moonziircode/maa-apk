package com.bumptech.glide.f;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.f.a;
import com.bumptech.glide.h.k;
import com.bumptech.glide.load.b.j;
import com.bumptech.glide.load.d.a.l;
import com.bumptech.glide.load.d.a.o;
import com.bumptech.glide.load.d.a.q;
import com.bumptech.glide.load.m;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class a<T extends a<T>> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3826a;
    private Drawable e;
    private int f;
    private Drawable g;
    private int h;
    private boolean m;
    private Drawable o;
    private int p;
    private boolean t;
    private Resources.Theme u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f3827b = 1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private j f3828c = j.e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.bumptech.glide.f f3829d = com.bumptech.glide.f.NORMAL;
    private boolean i = true;
    private int j = -1;
    private int k = -1;
    private com.bumptech.glide.load.g l = com.bumptech.glide.g.c.a();
    private boolean n = true;
    private com.bumptech.glide.load.i q = new com.bumptech.glide.load.i();
    private Map<Class<?>, m<?>> r = new com.bumptech.glide.h.b();
    private Class<?> s = Object.class;
    private boolean y = true;

    private T K() {
        return this;
    }

    private static boolean b(int i, int i2) {
        return (i & i2) != 0;
    }

    public T b(float f) {
        if (this.v) {
            return (T) clone().b(f);
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f3827b = f;
        this.f3826a |= 2;
        return (T) a();
    }

    public T a(boolean z) {
        if (this.v) {
            return (T) clone().a(z);
        }
        this.z = z;
        this.f3826a |= 1048576;
        return (T) a();
    }

    public T a(j jVar) {
        if (this.v) {
            return (T) clone().a(jVar);
        }
        this.f3828c = (j) com.bumptech.glide.h.j.a(jVar);
        this.f3826a |= 4;
        return (T) a();
    }

    public T a(com.bumptech.glide.f fVar) {
        if (this.v) {
            return (T) clone().a(fVar);
        }
        this.f3829d = (com.bumptech.glide.f) com.bumptech.glide.h.j.a(fVar);
        this.f3826a |= 8;
        return (T) a();
    }

    public T a(int i) {
        if (this.v) {
            return (T) clone().a(i);
        }
        this.h = i;
        int i2 = this.f3826a | 128;
        this.f3826a = i2;
        this.g = null;
        this.f3826a = i2 & (-65);
        return (T) a();
    }

    public T b(int i) {
        if (this.v) {
            return (T) clone().b(i);
        }
        this.f = i;
        int i2 = this.f3826a | 32;
        this.f3826a = i2;
        this.e = null;
        this.f3826a = i2 & (-17);
        return (T) a();
    }

    public T b(boolean z) {
        if (this.v) {
            return (T) clone().b(true);
        }
        this.i = !z;
        this.f3826a |= 256;
        return (T) a();
    }

    public T a(int i, int i2) {
        if (this.v) {
            return (T) clone().a(i, i2);
        }
        this.k = i;
        this.j = i2;
        this.f3826a |= 512;
        return (T) a();
    }

    public T c(int i) {
        return (T) a(i, i);
    }

    public T a(com.bumptech.glide.load.g gVar) {
        if (this.v) {
            return (T) clone().a(gVar);
        }
        this.l = (com.bumptech.glide.load.g) com.bumptech.glide.h.j.a(gVar);
        this.f3826a |= 1024;
        return (T) a();
    }

    @Override // 
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public T clone() {
        try {
            T t = (T) super.clone();
            com.bumptech.glide.load.i iVar = new com.bumptech.glide.load.i();
            t.q = iVar;
            iVar.a(this.q);
            com.bumptech.glide.h.b bVar = new com.bumptech.glide.h.b();
            t.r = bVar;
            bVar.putAll(this.r);
            t.t = false;
            t.v = false;
            return t;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public <Y> T a(com.bumptech.glide.load.h<Y> hVar, Y y) {
        if (this.v) {
            return (T) clone().a(hVar, y);
        }
        com.bumptech.glide.h.j.a(hVar);
        com.bumptech.glide.h.j.a(y);
        this.q.a(hVar, y);
        return (T) a();
    }

    public T a(Class<?> cls) {
        if (this.v) {
            return (T) clone().a(cls);
        }
        this.s = (Class) com.bumptech.glide.h.j.a(cls);
        this.f3826a |= 4096;
        return (T) a();
    }

    public final boolean c() {
        return this.n;
    }

    public final boolean d() {
        return d(RecyclerView.f.FLAG_MOVED);
    }

    public T a(com.bumptech.glide.load.b bVar) {
        com.bumptech.glide.h.j.a(bVar);
        return (T) a((com.bumptech.glide.load.h<com.bumptech.glide.load.b>) com.bumptech.glide.load.d.a.m.f4320a, bVar).a(com.bumptech.glide.load.d.e.i.f4386a, bVar);
    }

    public T a(l lVar) {
        return (T) a((com.bumptech.glide.load.h<Object>) l.h, com.bumptech.glide.h.j.a(lVar));
    }

    public T e() {
        return (T) a(l.e, new com.bumptech.glide.load.d.a.i());
    }

    public T f() {
        return (T) b(l.e, new com.bumptech.glide.load.d.a.i());
    }

    public T g() {
        return (T) d(l.f4315c, new q());
    }

    public T h() {
        return (T) c(l.f4315c, new q());
    }

    public T i() {
        return (T) d(l.f4316d, new com.bumptech.glide.load.d.a.j());
    }

    public T j() {
        return (T) c(l.f4316d, new com.bumptech.glide.load.d.a.j());
    }

    final T a(l lVar, m<Bitmap> mVar) {
        if (this.v) {
            return (T) clone().a(lVar, mVar);
        }
        a(lVar);
        return (T) a(mVar, false);
    }

    final T b(l lVar, m<Bitmap> mVar) {
        if (this.v) {
            return (T) clone().b(lVar, mVar);
        }
        a(lVar);
        return (T) a(mVar);
    }

    private T c(l lVar, m<Bitmap> mVar) {
        return (T) a(lVar, mVar, true);
    }

    private T d(l lVar, m<Bitmap> mVar) {
        return (T) a(lVar, mVar, false);
    }

    private T a(l lVar, m<Bitmap> mVar, boolean z) {
        T t;
        if (z) {
            t = (T) b(lVar, mVar);
        } else {
            t = (T) a(lVar, mVar);
        }
        t.y = true;
        return t;
    }

    public T a(m<Bitmap> mVar) {
        return (T) a(mVar, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    T a(m<Bitmap> mVar, boolean z) {
        if (this.v) {
            return (T) clone().a(mVar, z);
        }
        o oVar = new o(mVar, z);
        a(Bitmap.class, mVar, z);
        a(Drawable.class, oVar, z);
        a(BitmapDrawable.class, oVar.a(), z);
        a(com.bumptech.glide.load.d.e.c.class, new com.bumptech.glide.load.d.e.f(mVar), z);
        return (T) a();
    }

    <Y> T a(Class<Y> cls, m<Y> mVar, boolean z) {
        if (this.v) {
            return (T) clone().a(cls, mVar, z);
        }
        com.bumptech.glide.h.j.a(cls);
        com.bumptech.glide.h.j.a(mVar);
        this.r.put(cls, mVar);
        int i = this.f3826a | RecyclerView.f.FLAG_MOVED;
        this.f3826a = i;
        this.n = true;
        int i2 = i | 65536;
        this.f3826a = i2;
        this.y = false;
        if (z) {
            this.f3826a = i2 | 131072;
            this.m = true;
        }
        return (T) a();
    }

    public T b(a<?> aVar) {
        if (this.v) {
            return (T) clone().b(aVar);
        }
        if (b(aVar.f3826a, 2)) {
            this.f3827b = aVar.f3827b;
        }
        if (b(aVar.f3826a, 262144)) {
            this.w = aVar.w;
        }
        if (b(aVar.f3826a, 1048576)) {
            this.z = aVar.z;
        }
        if (b(aVar.f3826a, 4)) {
            this.f3828c = aVar.f3828c;
        }
        if (b(aVar.f3826a, 8)) {
            this.f3829d = aVar.f3829d;
        }
        if (b(aVar.f3826a, 16)) {
            this.e = aVar.e;
            this.f = 0;
            this.f3826a &= -33;
        }
        if (b(aVar.f3826a, 32)) {
            this.f = aVar.f;
            this.e = null;
            this.f3826a &= -17;
        }
        if (b(aVar.f3826a, 64)) {
            this.g = aVar.g;
            this.h = 0;
            this.f3826a &= -129;
        }
        if (b(aVar.f3826a, 128)) {
            this.h = aVar.h;
            this.g = null;
            this.f3826a &= -65;
        }
        if (b(aVar.f3826a, 256)) {
            this.i = aVar.i;
        }
        if (b(aVar.f3826a, 512)) {
            this.k = aVar.k;
            this.j = aVar.j;
        }
        if (b(aVar.f3826a, 1024)) {
            this.l = aVar.l;
        }
        if (b(aVar.f3826a, 4096)) {
            this.s = aVar.s;
        }
        if (b(aVar.f3826a, 8192)) {
            this.o = aVar.o;
            this.p = 0;
            this.f3826a &= -16385;
        }
        if (b(aVar.f3826a, 16384)) {
            this.p = aVar.p;
            this.o = null;
            this.f3826a &= -8193;
        }
        if (b(aVar.f3826a, 32768)) {
            this.u = aVar.u;
        }
        if (b(aVar.f3826a, 65536)) {
            this.n = aVar.n;
        }
        if (b(aVar.f3826a, 131072)) {
            this.m = aVar.m;
        }
        if (b(aVar.f3826a, RecyclerView.f.FLAG_MOVED)) {
            this.r.putAll(aVar.r);
            this.y = aVar.y;
        }
        if (b(aVar.f3826a, 524288)) {
            this.x = aVar.x;
        }
        if (!this.n) {
            this.r.clear();
            int i = this.f3826a & (-2049);
            this.f3826a = i;
            this.m = false;
            this.f3826a = i & (-131073);
            this.y = true;
        }
        this.f3826a |= aVar.f3826a;
        this.q.a(aVar.q);
        return (T) a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(aVar.f3827b, this.f3827b) == 0 && this.f == aVar.f && k.a(this.e, aVar.e) && this.h == aVar.h && k.a(this.g, aVar.g) && this.p == aVar.p && k.a(this.o, aVar.o) && this.i == aVar.i && this.j == aVar.j && this.k == aVar.k && this.m == aVar.m && this.n == aVar.n && this.w == aVar.w && this.x == aVar.x && this.f3828c.equals(aVar.f3828c) && this.f3829d == aVar.f3829d && this.q.equals(aVar.q) && this.r.equals(aVar.r) && this.s.equals(aVar.s) && k.a(this.l, aVar.l) && k.a(this.u, aVar.u);
    }

    public int hashCode() {
        return k.a(this.u, k.a(this.l, k.a(this.s, k.a(this.r, k.a(this.q, k.a(this.f3829d, k.a(this.f3828c, k.a(this.x, k.a(this.w, k.a(this.n, k.a(this.m, k.b(this.k, k.b(this.j, k.a(this.i, k.a(this.o, k.b(this.p, k.a(this.g, k.b(this.h, k.a(this.e, k.b(this.f, k.a(this.f3827b)))))))))))))))))))));
    }

    public T k() {
        this.t = true;
        return (T) K();
    }

    public T l() {
        if (this.t && !this.v) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.v = true;
        return (T) k();
    }

    private T a() {
        if (this.t) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return (T) K();
    }

    public final Map<Class<?>, m<?>> m() {
        return this.r;
    }

    public final boolean n() {
        return this.m;
    }

    public final com.bumptech.glide.load.i o() {
        return this.q;
    }

    public final Class<?> p() {
        return this.s;
    }

    public final j q() {
        return this.f3828c;
    }

    public final Drawable r() {
        return this.e;
    }

    public final int s() {
        return this.f;
    }

    public final int t() {
        return this.h;
    }

    public final Drawable u() {
        return this.g;
    }

    public final int v() {
        return this.p;
    }

    public final Drawable w() {
        return this.o;
    }

    public final Resources.Theme x() {
        return this.u;
    }

    public final boolean y() {
        return this.i;
    }

    public final com.bumptech.glide.load.g z() {
        return this.l;
    }

    public final boolean A() {
        return d(8);
    }

    public final com.bumptech.glide.f B() {
        return this.f3829d;
    }

    public final int C() {
        return this.k;
    }

    public final boolean D() {
        return k.a(this.k, this.j);
    }

    public final int E() {
        return this.j;
    }

    public final float F() {
        return this.f3827b;
    }

    boolean G() {
        return this.y;
    }

    private boolean d(int i) {
        return b(this.f3826a, i);
    }

    public final boolean H() {
        return this.w;
    }

    public final boolean I() {
        return this.z;
    }

    public final boolean J() {
        return this.x;
    }
}
