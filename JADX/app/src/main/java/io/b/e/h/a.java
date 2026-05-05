package io.b.e.h;

/* JADX INFO: loaded from: classes2.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f17267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object[] f17268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Object[] f17269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f17270d;

    public a(int i) {
        this.f17267a = i;
        Object[] objArr = new Object[i + 1];
        this.f17268b = objArr;
        this.f17269c = objArr;
    }

    public void a(T t) {
        int i = this.f17267a;
        int i2 = this.f17270d;
        if (i2 == i) {
            Object[] objArr = new Object[i + 1];
            this.f17269c[i] = objArr;
            this.f17269c = objArr;
            i2 = 0;
        }
        this.f17269c[i2] = t;
        this.f17270d = i2 + 1;
    }

    public void b(T t) {
        this.f17268b[0] = t;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0019, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <U> boolean a(io.b.i<? super U> r5) {
        /*
            r4 = this;
            java.lang.Object[] r0 = r4.f17268b
            int r1 = r4.f17267a
        L4:
            r2 = 0
            if (r0 == 0) goto L20
        L7:
            if (r2 >= r1) goto L19
            r3 = r0[r2]
            if (r3 != 0) goto Le
            goto L19
        Le:
            boolean r3 = io.b.e.h.e.a(r3, r5)
            if (r3 == 0) goto L16
            r5 = 1
            return r5
        L16:
            int r2 = r2 + 1
            goto L7
        L19:
            r0 = r0[r1]
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            goto L4
        L20:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.b.e.h.a.a(io.b.i):boolean");
    }
}
