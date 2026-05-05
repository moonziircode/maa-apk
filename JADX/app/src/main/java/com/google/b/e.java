package com.google.b;

import com.google.b.ab;
import com.google.b.ak;
import com.google.b.bv;
import com.google.crypto.tink.shaded.protobuf.Reader;
import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
abstract class e implements bh {
    /* synthetic */ e(AnonymousClass1 anonymousClass1) {
        this();
    }

    public static e a(ByteBuffer byteBuffer, boolean z) {
        if (byteBuffer.hasArray()) {
            return new a(byteBuffer, z);
        }
        throw new IllegalArgumentException("Direct buffers not yet supported");
    }

    private e() {
    }

    private static final class a extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f9046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f9047b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f9048c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f9049d;
        private int e;
        private int f;
        private int g;

        public a(ByteBuffer byteBuffer, boolean z) {
            super(null);
            this.f9046a = z;
            this.f9047b = byteBuffer.array();
            int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
            this.f9048c = iArrayOffset;
            this.f9049d = iArrayOffset;
            this.e = byteBuffer.arrayOffset() + byteBuffer.limit();
        }

        private boolean v() {
            return this.f9048c == this.e;
        }

        @Override // com.google.b.bh
        public int a() throws IOException {
            if (v()) {
                return Reader.READ_DONE;
            }
            int iW = w();
            this.f = iW;
            return iW == this.g ? Reader.READ_DONE : bv.b(iW);
        }

        @Override // com.google.b.bh
        public int b() {
            return this.f;
        }

        @Override // com.google.b.bh
        public boolean c() throws IOException {
            int i;
            if (v() || (i = this.f) == this.g) {
                return false;
            }
            int iA = bv.a(i);
            if (iA == 0) {
                D();
                return true;
            }
            if (iA == 1) {
                a(8);
                return true;
            }
            if (iA == 2) {
                a(w());
                return true;
            }
            if (iA == 3) {
                F();
                return true;
            }
            if (iA == 5) {
                a(4);
                return true;
            }
            throw ab.f();
        }

        @Override // com.google.b.bh
        public double d() throws IOException {
            c(1);
            return Double.longBitsToDouble(A());
        }

        @Override // com.google.b.bh
        public float e() throws IOException {
            c(5);
            return Float.intBitsToFloat(z());
        }

        @Override // com.google.b.bh
        public long f() throws IOException {
            c(0);
            return u();
        }

        @Override // com.google.b.bh
        public long g() throws IOException {
            c(0);
            return u();
        }

        @Override // com.google.b.bh
        public int h() throws IOException {
            c(0);
            return w();
        }

        @Override // com.google.b.bh
        public long i() throws IOException {
            c(1);
            return A();
        }

        @Override // com.google.b.bh
        public int j() throws IOException {
            c(5);
            return z();
        }

        @Override // com.google.b.bh
        public boolean k() throws IOException {
            c(0);
            return w() != 0;
        }

        @Override // com.google.b.bh
        public String l() throws IOException {
            return a(false);
        }

        @Override // com.google.b.bh
        public String m() throws IOException {
            return a(true);
        }

        public String a(boolean z) throws IOException {
            c(2);
            int iW = w();
            if (iW == 0) {
                return BuildConfig.FLAVOR;
            }
            b(iW);
            if (z) {
                byte[] bArr = this.f9047b;
                int i = this.f9048c;
                if (!bu.a(bArr, i, i + iW)) {
                    throw ab.i();
                }
            }
            String str = new String(this.f9047b, this.f9048c, iW, aa.f8915a);
            this.f9048c += iW;
            return str;
        }

        @Override // com.google.b.bh
        public <T> T a(Class<T> cls, p pVar) throws IOException {
            c(2);
            return (T) c(bd.a().a((Class) cls), pVar);
        }

        @Override // com.google.b.bh
        public <T> T a(bi<T> biVar, p pVar) throws IOException {
            c(2);
            return (T) c(biVar, pVar);
        }

        private <T> T c(bi<T> biVar, p pVar) throws IOException {
            int iW = w();
            b(iW);
            int i = this.e;
            int i2 = this.f9048c + iW;
            this.e = i2;
            try {
                T tA = biVar.a();
                biVar.a(tA, this, pVar);
                biVar.c(tA);
                if (this.f9048c == i2) {
                    return tA;
                }
                throw ab.h();
            } finally {
                this.e = i;
            }
        }

        @Override // com.google.b.bh
        public <T> T b(Class<T> cls, p pVar) throws IOException {
            c(3);
            return (T) d(bd.a().a((Class) cls), pVar);
        }

        @Override // com.google.b.bh
        public <T> T b(bi<T> biVar, p pVar) throws IOException {
            c(3);
            return (T) d(biVar, pVar);
        }

        private <T> T d(bi<T> biVar, p pVar) throws IOException {
            int i = this.g;
            this.g = bv.a(bv.b(this.f), 4);
            try {
                T tA = biVar.a();
                biVar.a(tA, this, pVar);
                biVar.c(tA);
                if (this.f == this.g) {
                    return tA;
                }
                throw ab.h();
            } finally {
                this.g = i;
            }
        }

        @Override // com.google.b.bh
        public h n() throws IOException {
            h hVarA;
            c(2);
            int iW = w();
            if (iW == 0) {
                return h.f9053a;
            }
            b(iW);
            if (this.f9046a) {
                hVarA = h.b(this.f9047b, this.f9048c, iW);
            } else {
                hVarA = h.a(this.f9047b, this.f9048c, iW);
            }
            this.f9048c += iW;
            return hVarA;
        }

        @Override // com.google.b.bh
        public int o() throws IOException {
            c(0);
            return w();
        }

        @Override // com.google.b.bh
        public int p() throws IOException {
            c(0);
            return w();
        }

        @Override // com.google.b.bh
        public int q() throws IOException {
            c(5);
            return z();
        }

        @Override // com.google.b.bh
        public long r() throws IOException {
            c(1);
            return A();
        }

        @Override // com.google.b.bh
        public int s() throws IOException {
            c(0);
            return i.e(w());
        }

        @Override // com.google.b.bh
        public long t() throws IOException {
            c(0);
            return i.a(u());
        }

        @Override // com.google.b.bh
        public void a(List<Double> list) throws IOException {
            int i;
            int i2;
            if (list instanceof m) {
                m mVar = (m) list;
                int iA = bv.a(this.f);
                if (iA == 1) {
                    do {
                        mVar.a(d());
                        if (v()) {
                            return;
                        } else {
                            i2 = this.f9048c;
                        }
                    } while (w() == this.f);
                    this.f9048c = i2;
                    return;
                }
                if (iA == 2) {
                    int iW = w();
                    d(iW);
                    int i3 = this.f9048c + iW;
                    while (this.f9048c < i3) {
                        mVar.a(Double.longBitsToDouble(C()));
                    }
                    return;
                }
                throw ab.f();
            }
            int iA2 = bv.a(this.f);
            if (iA2 == 1) {
                do {
                    list.add(Double.valueOf(d()));
                    if (v()) {
                        return;
                    } else {
                        i = this.f9048c;
                    }
                } while (w() == this.f);
                this.f9048c = i;
                return;
            }
            if (iA2 == 2) {
                int iW2 = w();
                d(iW2);
                int i4 = this.f9048c + iW2;
                while (this.f9048c < i4) {
                    list.add(Double.valueOf(Double.longBitsToDouble(C())));
                }
                return;
            }
            throw ab.f();
        }

        @Override // com.google.b.bh
        public void b(List<Float> list) throws IOException {
            int i;
            int i2;
            if (list instanceof w) {
                w wVar = (w) list;
                int iA = bv.a(this.f);
                if (iA == 2) {
                    int iW = w();
                    e(iW);
                    int i3 = this.f9048c + iW;
                    while (this.f9048c < i3) {
                        wVar.a(Float.intBitsToFloat(B()));
                    }
                    return;
                }
                if (iA == 5) {
                    do {
                        wVar.a(e());
                        if (v()) {
                            return;
                        } else {
                            i2 = this.f9048c;
                        }
                    } while (w() == this.f);
                    this.f9048c = i2;
                    return;
                }
                throw ab.f();
            }
            int iA2 = bv.a(this.f);
            if (iA2 == 2) {
                int iW2 = w();
                e(iW2);
                int i4 = this.f9048c + iW2;
                while (this.f9048c < i4) {
                    list.add(Float.valueOf(Float.intBitsToFloat(B())));
                }
                return;
            }
            if (iA2 == 5) {
                do {
                    list.add(Float.valueOf(e()));
                    if (v()) {
                        return;
                    } else {
                        i = this.f9048c;
                    }
                } while (w() == this.f);
                this.f9048c = i;
                return;
            }
            throw ab.f();
        }

        @Override // com.google.b.bh
        public void c(List<Long> list) throws IOException {
            int i;
            int i2;
            if (list instanceof ai) {
                ai aiVar = (ai) list;
                int iA = bv.a(this.f);
                if (iA == 0) {
                    do {
                        aiVar.a(f());
                        if (v()) {
                            return;
                        } else {
                            i2 = this.f9048c;
                        }
                    } while (w() == this.f);
                    this.f9048c = i2;
                    return;
                }
                if (iA == 2) {
                    int iW = this.f9048c + w();
                    while (this.f9048c < iW) {
                        aiVar.a(u());
                    }
                    f(iW);
                    return;
                }
                throw ab.f();
            }
            int iA2 = bv.a(this.f);
            if (iA2 == 0) {
                do {
                    list.add(Long.valueOf(f()));
                    if (v()) {
                        return;
                    } else {
                        i = this.f9048c;
                    }
                } while (w() == this.f);
                this.f9048c = i;
                return;
            }
            if (iA2 == 2) {
                int iW2 = this.f9048c + w();
                while (this.f9048c < iW2) {
                    list.add(Long.valueOf(u()));
                }
                f(iW2);
                return;
            }
            throw ab.f();
        }

        @Override // com.google.b.bh
        public void d(List<Long> list) throws IOException {
            int i;
            int i2;
            if (list instanceof ai) {
                ai aiVar = (ai) list;
                int iA = bv.a(this.f);
                if (iA == 0) {
                    do {
                        aiVar.a(g());
                        if (v()) {
                            return;
                        } else {
                            i2 = this.f9048c;
                        }
                    } while (w() == this.f);
                    this.f9048c = i2;
                    return;
                }
                if (iA == 2) {
                    int iW = this.f9048c + w();
                    while (this.f9048c < iW) {
                        aiVar.a(u());
                    }
                    f(iW);
                    return;
                }
                throw ab.f();
            }
            int iA2 = bv.a(this.f);
            if (iA2 == 0) {
                do {
                    list.add(Long.valueOf(g()));
                    if (v()) {
                        return;
                    } else {
                        i = this.f9048c;
                    }
                } while (w() == this.f);
                this.f9048c = i;
                return;
            }
            if (iA2 == 2) {
                int iW2 = this.f9048c + w();
                while (this.f9048c < iW2) {
                    list.add(Long.valueOf(u()));
                }
                f(iW2);
                return;
            }
            throw ab.f();
        }

        @Override // com.google.b.bh
        public void e(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (list instanceof z) {
                z zVar = (z) list;
                int iA = bv.a(this.f);
                if (iA == 0) {
                    do {
                        zVar.d(h());
                        if (v()) {
                            return;
                        } else {
                            i2 = this.f9048c;
                        }
                    } while (w() == this.f);
                    this.f9048c = i2;
                    return;
                }
                if (iA == 2) {
                    int iW = this.f9048c + w();
                    while (this.f9048c < iW) {
                        zVar.d(w());
                    }
                    f(iW);
                    return;
                }
                throw ab.f();
            }
            int iA2 = bv.a(this.f);
            if (iA2 == 0) {
                do {
                    list.add(Integer.valueOf(h()));
                    if (v()) {
                        return;
                    } else {
                        i = this.f9048c;
                    }
                } while (w() == this.f);
                this.f9048c = i;
                return;
            }
            if (iA2 == 2) {
                int iW2 = this.f9048c + w();
                while (this.f9048c < iW2) {
                    list.add(Integer.valueOf(w()));
                }
                f(iW2);
                return;
            }
            throw ab.f();
        }

        @Override // com.google.b.bh
        public void f(List<Long> list) throws IOException {
            int i;
            int i2;
            if (list instanceof ai) {
                ai aiVar = (ai) list;
                int iA = bv.a(this.f);
                if (iA == 1) {
                    do {
                        aiVar.a(i());
                        if (v()) {
                            return;
                        } else {
                            i2 = this.f9048c;
                        }
                    } while (w() == this.f);
                    this.f9048c = i2;
                    return;
                }
                if (iA == 2) {
                    int iW = w();
                    d(iW);
                    int i3 = this.f9048c + iW;
                    while (this.f9048c < i3) {
                        aiVar.a(C());
                    }
                    return;
                }
                throw ab.f();
            }
            int iA2 = bv.a(this.f);
            if (iA2 == 1) {
                do {
                    list.add(Long.valueOf(i()));
                    if (v()) {
                        return;
                    } else {
                        i = this.f9048c;
                    }
                } while (w() == this.f);
                this.f9048c = i;
                return;
            }
            if (iA2 == 2) {
                int iW2 = w();
                d(iW2);
                int i4 = this.f9048c + iW2;
                while (this.f9048c < i4) {
                    list.add(Long.valueOf(C()));
                }
                return;
            }
            throw ab.f();
        }

        @Override // com.google.b.bh
        public void g(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (list instanceof z) {
                z zVar = (z) list;
                int iA = bv.a(this.f);
                if (iA == 2) {
                    int iW = w();
                    e(iW);
                    int i3 = this.f9048c + iW;
                    while (this.f9048c < i3) {
                        zVar.d(B());
                    }
                    return;
                }
                if (iA == 5) {
                    do {
                        zVar.d(j());
                        if (v()) {
                            return;
                        } else {
                            i2 = this.f9048c;
                        }
                    } while (w() == this.f);
                    this.f9048c = i2;
                    return;
                }
                throw ab.f();
            }
            int iA2 = bv.a(this.f);
            if (iA2 == 2) {
                int iW2 = w();
                e(iW2);
                int i4 = this.f9048c + iW2;
                while (this.f9048c < i4) {
                    list.add(Integer.valueOf(B()));
                }
                return;
            }
            if (iA2 == 5) {
                do {
                    list.add(Integer.valueOf(j()));
                    if (v()) {
                        return;
                    } else {
                        i = this.f9048c;
                    }
                } while (w() == this.f);
                this.f9048c = i;
                return;
            }
            throw ab.f();
        }

        @Override // com.google.b.bh
        public void h(List<Boolean> list) throws IOException {
            int i;
            int i2;
            if (list instanceof f) {
                f fVar = (f) list;
                int iA = bv.a(this.f);
                if (iA != 0) {
                    if (iA == 2) {
                        int iW = this.f9048c + w();
                        while (this.f9048c < iW) {
                            fVar.a(w() != 0);
                        }
                        f(iW);
                        return;
                    }
                    throw ab.f();
                }
                do {
                    fVar.a(k());
                    if (v()) {
                        return;
                    } else {
                        i2 = this.f9048c;
                    }
                } while (w() == this.f);
                this.f9048c = i2;
                return;
            }
            int iA2 = bv.a(this.f);
            if (iA2 != 0) {
                if (iA2 == 2) {
                    int iW2 = this.f9048c + w();
                    while (this.f9048c < iW2) {
                        list.add(Boolean.valueOf(w() != 0));
                    }
                    f(iW2);
                    return;
                }
                throw ab.f();
            }
            do {
                list.add(Boolean.valueOf(k()));
                if (v()) {
                    return;
                } else {
                    i = this.f9048c;
                }
            } while (w() == this.f);
            this.f9048c = i;
        }

        @Override // com.google.b.bh
        public void i(List<String> list) throws IOException {
            a(list, false);
        }

        @Override // com.google.b.bh
        public void j(List<String> list) throws IOException {
            a(list, true);
        }

        public void a(List<String> list, boolean z) throws IOException {
            int i;
            int i2;
            if (bv.a(this.f) != 2) {
                throw ab.f();
            }
            if ((list instanceof ag) && !z) {
                ag agVar = (ag) list;
                do {
                    agVar.a(n());
                    if (v()) {
                        return;
                    } else {
                        i2 = this.f9048c;
                    }
                } while (w() == this.f);
                this.f9048c = i2;
                return;
            }
            do {
                list.add(a(z));
                if (v()) {
                    return;
                } else {
                    i = this.f9048c;
                }
            } while (w() == this.f);
            this.f9048c = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.b.bh
        public <T> void a(List<T> list, bi<T> biVar, p pVar) throws IOException {
            int i;
            if (bv.a(this.f) != 2) {
                throw ab.f();
            }
            int i2 = this.f;
            do {
                list.add(c(biVar, pVar));
                if (v()) {
                    return;
                } else {
                    i = this.f9048c;
                }
            } while (w() == i2);
            this.f9048c = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.b.bh
        public <T> void b(List<T> list, bi<T> biVar, p pVar) throws IOException {
            int i;
            if (bv.a(this.f) != 3) {
                throw ab.f();
            }
            int i2 = this.f;
            do {
                list.add(d(biVar, pVar));
                if (v()) {
                    return;
                } else {
                    i = this.f9048c;
                }
            } while (w() == i2);
            this.f9048c = i;
        }

        @Override // com.google.b.bh
        public void k(List<h> list) throws IOException {
            int i;
            if (bv.a(this.f) != 2) {
                throw ab.f();
            }
            do {
                list.add(n());
                if (v()) {
                    return;
                } else {
                    i = this.f9048c;
                }
            } while (w() == this.f);
            this.f9048c = i;
        }

        @Override // com.google.b.bh
        public void l(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (list instanceof z) {
                z zVar = (z) list;
                int iA = bv.a(this.f);
                if (iA != 0) {
                    if (iA == 2) {
                        int iW = this.f9048c + w();
                        while (this.f9048c < iW) {
                            zVar.d(w());
                        }
                        return;
                    }
                    throw ab.f();
                }
                do {
                    zVar.d(o());
                    if (v()) {
                        return;
                    } else {
                        i2 = this.f9048c;
                    }
                } while (w() == this.f);
                this.f9048c = i2;
                return;
            }
            int iA2 = bv.a(this.f);
            if (iA2 != 0) {
                if (iA2 == 2) {
                    int iW2 = this.f9048c + w();
                    while (this.f9048c < iW2) {
                        list.add(Integer.valueOf(w()));
                    }
                    return;
                }
                throw ab.f();
            }
            do {
                list.add(Integer.valueOf(o()));
                if (v()) {
                    return;
                } else {
                    i = this.f9048c;
                }
            } while (w() == this.f);
            this.f9048c = i;
        }

        @Override // com.google.b.bh
        public void m(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (list instanceof z) {
                z zVar = (z) list;
                int iA = bv.a(this.f);
                if (iA != 0) {
                    if (iA == 2) {
                        int iW = this.f9048c + w();
                        while (this.f9048c < iW) {
                            zVar.d(w());
                        }
                        return;
                    }
                    throw ab.f();
                }
                do {
                    zVar.d(p());
                    if (v()) {
                        return;
                    } else {
                        i2 = this.f9048c;
                    }
                } while (w() == this.f);
                this.f9048c = i2;
                return;
            }
            int iA2 = bv.a(this.f);
            if (iA2 != 0) {
                if (iA2 == 2) {
                    int iW2 = this.f9048c + w();
                    while (this.f9048c < iW2) {
                        list.add(Integer.valueOf(w()));
                    }
                    return;
                }
                throw ab.f();
            }
            do {
                list.add(Integer.valueOf(p()));
                if (v()) {
                    return;
                } else {
                    i = this.f9048c;
                }
            } while (w() == this.f);
            this.f9048c = i;
        }

        @Override // com.google.b.bh
        public void n(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (list instanceof z) {
                z zVar = (z) list;
                int iA = bv.a(this.f);
                if (iA == 2) {
                    int iW = w();
                    e(iW);
                    int i3 = this.f9048c + iW;
                    while (this.f9048c < i3) {
                        zVar.d(B());
                    }
                    return;
                }
                if (iA == 5) {
                    do {
                        zVar.d(q());
                        if (v()) {
                            return;
                        } else {
                            i2 = this.f9048c;
                        }
                    } while (w() == this.f);
                    this.f9048c = i2;
                    return;
                }
                throw ab.f();
            }
            int iA2 = bv.a(this.f);
            if (iA2 == 2) {
                int iW2 = w();
                e(iW2);
                int i4 = this.f9048c + iW2;
                while (this.f9048c < i4) {
                    list.add(Integer.valueOf(B()));
                }
                return;
            }
            if (iA2 == 5) {
                do {
                    list.add(Integer.valueOf(q()));
                    if (v()) {
                        return;
                    } else {
                        i = this.f9048c;
                    }
                } while (w() == this.f);
                this.f9048c = i;
                return;
            }
            throw ab.f();
        }

        @Override // com.google.b.bh
        public void o(List<Long> list) throws IOException {
            int i;
            int i2;
            if (list instanceof ai) {
                ai aiVar = (ai) list;
                int iA = bv.a(this.f);
                if (iA == 1) {
                    do {
                        aiVar.a(r());
                        if (v()) {
                            return;
                        } else {
                            i2 = this.f9048c;
                        }
                    } while (w() == this.f);
                    this.f9048c = i2;
                    return;
                }
                if (iA == 2) {
                    int iW = w();
                    d(iW);
                    int i3 = this.f9048c + iW;
                    while (this.f9048c < i3) {
                        aiVar.a(C());
                    }
                    return;
                }
                throw ab.f();
            }
            int iA2 = bv.a(this.f);
            if (iA2 == 1) {
                do {
                    list.add(Long.valueOf(r()));
                    if (v()) {
                        return;
                    } else {
                        i = this.f9048c;
                    }
                } while (w() == this.f);
                this.f9048c = i;
                return;
            }
            if (iA2 == 2) {
                int iW2 = w();
                d(iW2);
                int i4 = this.f9048c + iW2;
                while (this.f9048c < i4) {
                    list.add(Long.valueOf(C()));
                }
                return;
            }
            throw ab.f();
        }

        @Override // com.google.b.bh
        public void p(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (list instanceof z) {
                z zVar = (z) list;
                int iA = bv.a(this.f);
                if (iA != 0) {
                    if (iA == 2) {
                        int iW = this.f9048c + w();
                        while (this.f9048c < iW) {
                            zVar.d(i.e(w()));
                        }
                        return;
                    }
                    throw ab.f();
                }
                do {
                    zVar.d(s());
                    if (v()) {
                        return;
                    } else {
                        i2 = this.f9048c;
                    }
                } while (w() == this.f);
                this.f9048c = i2;
                return;
            }
            int iA2 = bv.a(this.f);
            if (iA2 != 0) {
                if (iA2 == 2) {
                    int iW2 = this.f9048c + w();
                    while (this.f9048c < iW2) {
                        list.add(Integer.valueOf(i.e(w())));
                    }
                    return;
                }
                throw ab.f();
            }
            do {
                list.add(Integer.valueOf(s()));
                if (v()) {
                    return;
                } else {
                    i = this.f9048c;
                }
            } while (w() == this.f);
            this.f9048c = i;
        }

        @Override // com.google.b.bh
        public void q(List<Long> list) throws IOException {
            int i;
            int i2;
            if (list instanceof ai) {
                ai aiVar = (ai) list;
                int iA = bv.a(this.f);
                if (iA != 0) {
                    if (iA == 2) {
                        int iW = this.f9048c + w();
                        while (this.f9048c < iW) {
                            aiVar.a(i.a(u()));
                        }
                        return;
                    }
                    throw ab.f();
                }
                do {
                    aiVar.a(t());
                    if (v()) {
                        return;
                    } else {
                        i2 = this.f9048c;
                    }
                } while (w() == this.f);
                this.f9048c = i2;
                return;
            }
            int iA2 = bv.a(this.f);
            if (iA2 != 0) {
                if (iA2 == 2) {
                    int iW2 = this.f9048c + w();
                    while (this.f9048c < iW2) {
                        list.add(Long.valueOf(i.a(u())));
                    }
                    return;
                }
                throw ab.f();
            }
            do {
                list.add(Long.valueOf(t()));
                if (v()) {
                    return;
                } else {
                    i = this.f9048c;
                }
            } while (w() == this.f);
            this.f9048c = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.b.bh
        public <K, V> void a(Map<K, V> map, ak.a<K, V> aVar, p pVar) throws IOException {
            c(2);
            int iW = w();
            b(iW);
            int i = this.e;
            this.e = this.f9048c + iW;
            try {
                Object objA = aVar.f8949b;
                Object objA2 = aVar.f8951d;
                while (true) {
                    int iA = a();
                    if (iA == Integer.MAX_VALUE) {
                        map.put(objA, objA2);
                        return;
                    }
                    if (iA == 1) {
                        objA = a(aVar.f8948a, (Class<?>) null, (p) null);
                    } else if (iA == 2) {
                        objA2 = a(aVar.f8950c, aVar.f8951d.getClass(), pVar);
                    } else {
                        try {
                            if (!c()) {
                                throw new ab("Unable to parse map entry.");
                            }
                        } catch (ab.a unused) {
                            if (!c()) {
                                throw new ab("Unable to parse map entry.");
                            }
                        }
                    }
                }
            } finally {
                this.e = i;
            }
        }

        private Object a(bv.a aVar, Class<?> cls, p pVar) throws IOException {
            switch (AnonymousClass1.f9045a[aVar.ordinal()]) {
                case 1:
                    return Boolean.valueOf(k());
                case 2:
                    return n();
                case 3:
                    return Double.valueOf(d());
                case 4:
                    return Integer.valueOf(p());
                case 5:
                    return Integer.valueOf(j());
                case 6:
                    return Long.valueOf(i());
                case 7:
                    return Float.valueOf(e());
                case 8:
                    return Integer.valueOf(h());
                case 9:
                    return Long.valueOf(g());
                case 10:
                    return a(cls, pVar);
                case 11:
                    return Integer.valueOf(q());
                case 12:
                    return Long.valueOf(r());
                case 13:
                    return Integer.valueOf(s());
                case 14:
                    return Long.valueOf(t());
                case 15:
                    return m();
                case 16:
                    return Integer.valueOf(o());
                case 17:
                    return Long.valueOf(f());
                default:
                    throw new RuntimeException("unsupported field type.");
            }
        }

        private int w() throws IOException {
            int i;
            int i2 = this.f9048c;
            int i3 = this.e;
            if (i3 == i2) {
                throw ab.a();
            }
            byte[] bArr = this.f9047b;
            int i4 = i2 + 1;
            byte b2 = bArr[i2];
            if (b2 >= 0) {
                this.f9048c = i4;
                return b2;
            }
            if (i3 - i4 < 9) {
                return (int) x();
            }
            int i5 = i4 + 1;
            int i6 = b2 ^ (bArr[i4] << 7);
            if (i6 < 0) {
                i = i6 ^ (-128);
            } else {
                int i7 = i5 + 1;
                int i8 = i6 ^ (bArr[i5] << 14);
                if (i8 >= 0) {
                    i = i8 ^ 16256;
                } else {
                    i5 = i7 + 1;
                    int i9 = i8 ^ (bArr[i7] << 21);
                    if (i9 < 0) {
                        i = i9 ^ (-2080896);
                    } else {
                        i7 = i5 + 1;
                        byte b3 = bArr[i5];
                        i = (i9 ^ (b3 << 28)) ^ 266354560;
                        if (b3 < 0) {
                            i5 = i7 + 1;
                            if (bArr[i7] < 0) {
                                i7 = i5 + 1;
                                if (bArr[i5] < 0) {
                                    i5 = i7 + 1;
                                    if (bArr[i7] < 0) {
                                        i7 = i5 + 1;
                                        if (bArr[i5] < 0) {
                                            i5 = i7 + 1;
                                            if (bArr[i7] < 0) {
                                                throw ab.c();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                i5 = i7;
            }
            this.f9048c = i5;
            return i;
        }

        public long u() throws IOException {
            long j;
            long j2;
            long j3;
            int i;
            int i2 = this.f9048c;
            int i3 = this.e;
            if (i3 == i2) {
                throw ab.a();
            }
            byte[] bArr = this.f9047b;
            int i4 = i2 + 1;
            byte b2 = bArr[i2];
            if (b2 >= 0) {
                this.f9048c = i4;
                return b2;
            }
            if (i3 - i4 < 9) {
                return x();
            }
            int i5 = i4 + 1;
            int i6 = b2 ^ (bArr[i4] << 7);
            if (i6 >= 0) {
                int i7 = i5 + 1;
                int i8 = i6 ^ (bArr[i5] << 14);
                if (i8 >= 0) {
                    i5 = i7;
                    j = i8 ^ 16256;
                } else {
                    i5 = i7 + 1;
                    int i9 = i8 ^ (bArr[i7] << 21);
                    if (i9 < 0) {
                        i = i9 ^ (-2080896);
                    } else {
                        long j4 = i9;
                        int i10 = i5 + 1;
                        long j5 = j4 ^ (((long) bArr[i5]) << 28);
                        if (j5 >= 0) {
                            j3 = 266354560;
                        } else {
                            i5 = i10 + 1;
                            long j6 = j5 ^ (((long) bArr[i10]) << 35);
                            if (j6 < 0) {
                                j2 = -34093383808L;
                            } else {
                                i10 = i5 + 1;
                                j5 = j6 ^ (((long) bArr[i5]) << 42);
                                if (j5 >= 0) {
                                    j3 = 4363953127296L;
                                } else {
                                    i5 = i10 + 1;
                                    j6 = j5 ^ (((long) bArr[i10]) << 49);
                                    if (j6 < 0) {
                                        j2 = -558586000294016L;
                                    } else {
                                        int i11 = i5 + 1;
                                        long j7 = (j6 ^ (((long) bArr[i5]) << 56)) ^ 71499008037633920L;
                                        if (j7 < 0) {
                                            i5 = i11 + 1;
                                            if (bArr[i11] < 0) {
                                                throw ab.c();
                                            }
                                        } else {
                                            i5 = i11;
                                        }
                                        j = j7;
                                    }
                                }
                            }
                            j = j6 ^ j2;
                        }
                        j = j5 ^ j3;
                        i5 = i10;
                    }
                }
                this.f9048c = i5;
                return j;
            }
            i = i6 ^ (-128);
            j = i;
            this.f9048c = i5;
            return j;
        }

        private long x() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte bY = y();
                j |= ((long) (bY & 127)) << i;
                if ((bY & 128) == 0) {
                    return j;
                }
            }
            throw ab.c();
        }

        private byte y() throws IOException {
            int i = this.f9048c;
            if (i == this.e) {
                throw ab.a();
            }
            byte[] bArr = this.f9047b;
            this.f9048c = i + 1;
            return bArr[i];
        }

        private int z() throws IOException {
            b(4);
            return B();
        }

        private long A() throws IOException {
            b(8);
            return C();
        }

        private int B() {
            int i = this.f9048c;
            byte[] bArr = this.f9047b;
            this.f9048c = i + 4;
            return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        }

        private long C() {
            int i = this.f9048c;
            byte[] bArr = this.f9047b;
            this.f9048c = i + 8;
            return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
        }

        private void D() throws IOException {
            int i = this.e;
            int i2 = this.f9048c;
            if (i - i2 >= 10) {
                byte[] bArr = this.f9047b;
                int i3 = 0;
                while (i3 < 10) {
                    int i4 = i2 + 1;
                    if (bArr[i2] >= 0) {
                        this.f9048c = i4;
                        return;
                    } else {
                        i3++;
                        i2 = i4;
                    }
                }
            }
            E();
        }

        private void E() throws IOException {
            for (int i = 0; i < 10; i++) {
                if (y() >= 0) {
                    return;
                }
            }
            throw ab.c();
        }

        private void a(int i) throws IOException {
            b(i);
            this.f9048c += i;
        }

        private void F() throws IOException {
            int i = this.g;
            this.g = bv.a(bv.b(this.f), 4);
            while (a() != Integer.MAX_VALUE && c()) {
            }
            if (this.f != this.g) {
                throw ab.h();
            }
            this.g = i;
        }

        private void b(int i) throws IOException {
            if (i < 0 || i > this.e - this.f9048c) {
                throw ab.a();
            }
        }

        private void c(int i) throws IOException {
            if (bv.a(this.f) != i) {
                throw ab.f();
            }
        }

        private void d(int i) throws IOException {
            b(i);
            if ((i & 7) != 0) {
                throw ab.h();
            }
        }

        private void e(int i) throws IOException {
            b(i);
            if ((i & 3) != 0) {
                throw ab.h();
            }
        }

        private void f(int i) throws IOException {
            if (this.f9048c != i) {
                throw ab.a();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.b.e$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9045a;

        static {
            int[] iArr = new int[bv.a.values().length];
            f9045a = iArr;
            try {
                iArr[bv.a.h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9045a[bv.a.l.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9045a[bv.a.f9031a.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9045a[bv.a.n.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9045a[bv.a.g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9045a[bv.a.f.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9045a[bv.a.f9032b.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9045a[bv.a.e.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9045a[bv.a.f9033c.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f9045a[bv.a.k.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f9045a[bv.a.o.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f9045a[bv.a.p.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f9045a[bv.a.q.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f9045a[bv.a.r.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f9045a[bv.a.i.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f9045a[bv.a.m.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f9045a[bv.a.f9034d.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }
}
