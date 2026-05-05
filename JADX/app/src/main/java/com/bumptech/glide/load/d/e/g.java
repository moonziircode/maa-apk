package com.bumptech.glide.load.d.e;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bumptech.glide.h.k;
import com.bumptech.glide.load.m;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.bumptech.glide.j f4376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.b.a f4377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f4378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<b> f4379d;
    private final com.bumptech.glide.load.b.a.e e;
    private boolean f;
    private boolean g;
    private boolean h;
    private com.bumptech.glide.i<Bitmap> i;
    private a j;
    private boolean k;
    private a l;
    private Bitmap m;
    private m<Bitmap> n;
    private a o;
    private d p;
    private int q;
    private int r;
    private int s;

    public interface b {
        void f();
    }

    interface d {
        void a();
    }

    g(com.bumptech.glide.b bVar, com.bumptech.glide.b.a aVar, int i, int i2, m<Bitmap> mVar, Bitmap bitmap) {
        this(bVar.a(), com.bumptech.glide.b.b(bVar.c()), aVar, null, a(com.bumptech.glide.b.b(bVar.c()), i, i2), mVar, bitmap);
    }

    g(com.bumptech.glide.load.b.a.e eVar, com.bumptech.glide.j jVar, com.bumptech.glide.b.a aVar, Handler handler, com.bumptech.glide.i<Bitmap> iVar, m<Bitmap> mVar, Bitmap bitmap) {
        this.f4379d = new ArrayList();
        this.f4376a = jVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.e = eVar;
        this.f4378c = handler;
        this.i = iVar;
        this.f4377b = aVar;
        a(mVar, bitmap);
    }

    void a(m<Bitmap> mVar, Bitmap bitmap) {
        this.n = (m) com.bumptech.glide.h.j.a(mVar);
        this.m = (Bitmap) com.bumptech.glide.h.j.a(bitmap);
        this.i = this.i.a((com.bumptech.glide.f.a<?>) new com.bumptech.glide.f.f().a(mVar));
        this.q = k.a(bitmap);
        this.r = bitmap.getWidth();
        this.s = bitmap.getHeight();
    }

    Bitmap a() {
        return this.m;
    }

    void a(b bVar) {
        if (this.k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.f4379d.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.f4379d.isEmpty();
        this.f4379d.add(bVar);
        if (zIsEmpty) {
            j();
        }
    }

    void b(b bVar) {
        this.f4379d.remove(bVar);
        if (this.f4379d.isEmpty()) {
            k();
        }
    }

    int b() {
        return this.r;
    }

    int c() {
        return this.s;
    }

    int d() {
        return this.f4377b.g() + this.q;
    }

    int e() {
        a aVar = this.j;
        if (aVar != null) {
            return aVar.f4380a;
        }
        return -1;
    }

    ByteBuffer f() {
        return this.f4377b.a().asReadOnlyBuffer();
    }

    int g() {
        return this.f4377b.d();
    }

    private void j() {
        if (this.f) {
            return;
        }
        this.f = true;
        this.k = false;
        l();
    }

    private void k() {
        this.f = false;
    }

    void h() {
        this.f4379d.clear();
        m();
        k();
        a aVar = this.j;
        if (aVar != null) {
            this.f4376a.a(aVar);
            this.j = null;
        }
        a aVar2 = this.l;
        if (aVar2 != null) {
            this.f4376a.a(aVar2);
            this.l = null;
        }
        a aVar3 = this.o;
        if (aVar3 != null) {
            this.f4376a.a(aVar3);
            this.o = null;
        }
        this.f4377b.i();
        this.k = true;
    }

    Bitmap i() {
        a aVar = this.j;
        return aVar != null ? aVar.f_() : this.m;
    }

    private void l() {
        if (!this.f || this.g) {
            return;
        }
        if (this.h) {
            com.bumptech.glide.h.j.a(this.o == null, "Pending target must be null when starting from the first frame");
            this.f4377b.f();
            this.h = false;
        }
        a aVar = this.o;
        if (aVar != null) {
            this.o = null;
            a(aVar);
            return;
        }
        this.g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.f4377b.c());
        this.f4377b.b();
        this.l = new a(this.f4378c, this.f4377b.e(), jUptimeMillis);
        this.i.a((com.bumptech.glide.f.a<?>) com.bumptech.glide.f.f.b(n())).a(this.f4377b).a(this.l);
    }

    private void m() {
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            this.e.a(bitmap);
            this.m = null;
        }
    }

    void a(a aVar) {
        d dVar = this.p;
        if (dVar != null) {
            dVar.a();
        }
        this.g = false;
        if (this.k) {
            this.f4378c.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f) {
            this.o = aVar;
            return;
        }
        if (aVar.f_() != null) {
            m();
            a aVar2 = this.j;
            this.j = aVar;
            for (int size = this.f4379d.size() - 1; size >= 0; size--) {
                this.f4379d.get(size).f();
            }
            if (aVar2 != null) {
                this.f4378c.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        l();
    }

    private class c implements Handler.Callback {
        c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                g.this.a((a) message.obj);
                return true;
            }
            if (message.what != 2) {
                return false;
            }
            g.this.f4376a.a((a) message.obj);
            return false;
        }
    }

    static class a extends com.bumptech.glide.f.a.c<Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f4380a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Handler f4381b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f4382c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Bitmap f4383d;

        @Override // com.bumptech.glide.f.a.h
        public /* bridge */ /* synthetic */ void a(Object obj, com.bumptech.glide.f.b.d dVar) {
            a((Bitmap) obj, (com.bumptech.glide.f.b.d<? super Bitmap>) dVar);
        }

        a(Handler handler, int i, long j) {
            this.f4381b = handler;
            this.f4380a = i;
            this.f4382c = j;
        }

        Bitmap f_() {
            return this.f4383d;
        }

        public void a(Bitmap bitmap, com.bumptech.glide.f.b.d<? super Bitmap> dVar) {
            this.f4383d = bitmap;
            this.f4381b.sendMessageAtTime(this.f4381b.obtainMessage(1, this), this.f4382c);
        }

        @Override // com.bumptech.glide.f.a.h
        public void a(Drawable drawable) {
            this.f4383d = null;
        }
    }

    private static com.bumptech.glide.i<Bitmap> a(com.bumptech.glide.j jVar, int i, int i2) {
        return jVar.h().a((com.bumptech.glide.f.a<?>) com.bumptech.glide.f.f.b(com.bumptech.glide.load.b.j.f4102b).a(true).b(true).a(i, i2));
    }

    private static com.bumptech.glide.load.g n() {
        return new com.bumptech.glide.g.d(Double.valueOf(Math.random()));
    }
}
