package rx.d;

import rx.a.b;
import rx.c.a.c;
import rx.e;

/* JADX INFO: loaded from: classes2.dex */
public class a<T> implements e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e<? super T> f18443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f18444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f18445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C0290a f18446d;

    /* JADX INFO: renamed from: rx.d.a$a, reason: collision with other inner class name */
    static final class C0290a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object[] f18447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f18448b;

        C0290a() {
        }

        public void a(Object obj) {
            int i = this.f18448b;
            Object[] objArr = this.f18447a;
            if (objArr == null) {
                objArr = new Object[16];
                this.f18447a = objArr;
            } else if (i == objArr.length) {
                Object[] objArr2 = new Object[(i >> 2) + i];
                System.arraycopy(objArr, 0, objArr2, 0, i);
                this.f18447a = objArr2;
                objArr = objArr2;
            }
            objArr[i] = obj;
            this.f18448b = i + 1;
        }
    }

    public a(e<? super T> eVar) {
        this.f18443a = eVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x002d, code lost:
    
        continue;
     */
    @Override // rx.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(T r7) {
        /*
            r6 = this;
            boolean r0 = r6.f18445c
            if (r0 == 0) goto L5
            return
        L5:
            monitor-enter(r6)
            boolean r0 = r6.f18445c     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto Lc
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L6f
            return
        Lc:
            boolean r0 = r6.f18444b     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto L24
            rx.d.a$a r0 = r6.f18446d     // Catch: java.lang.Throwable -> L6f
            if (r0 != 0) goto L1b
            rx.d.a$a r0 = new rx.d.a$a     // Catch: java.lang.Throwable -> L6f
            r0.<init>()     // Catch: java.lang.Throwable -> L6f
            r6.f18446d = r0     // Catch: java.lang.Throwable -> L6f
        L1b:
            java.lang.Object r7 = rx.c.a.c.a(r7)     // Catch: java.lang.Throwable -> L6f
            r0.a(r7)     // Catch: java.lang.Throwable -> L6f
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L6f
            return
        L24:
            r0 = 1
            r6.f18444b = r0     // Catch: java.lang.Throwable -> L6f
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L6f
            rx.e<? super T> r1 = r6.f18443a     // Catch: java.lang.Throwable -> L66
            r1.b(r7)     // Catch: java.lang.Throwable -> L66
        L2d:
            monitor-enter(r6)
            rx.d.a$a r1 = r6.f18446d     // Catch: java.lang.Throwable -> L63
            r2 = 0
            if (r1 != 0) goto L37
            r6.f18444b = r2     // Catch: java.lang.Throwable -> L63
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L63
            return
        L37:
            r3 = 0
            r6.f18446d = r3     // Catch: java.lang.Throwable -> L63
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L63
            java.lang.Object[] r1 = r1.f18447a
            int r3 = r1.length
        L3e:
            if (r2 >= r3) goto L2d
            r4 = r1[r2]
            if (r4 != 0) goto L45
            goto L2d
        L45:
            rx.e<? super T> r5 = r6.f18443a     // Catch: java.lang.Throwable -> L53
            boolean r4 = rx.c.a.c.a(r5, r4)     // Catch: java.lang.Throwable -> L53
            if (r4 == 0) goto L50
            r6.f18445c = r0     // Catch: java.lang.Throwable -> L53
            return
        L50:
            int r2 = r2 + 1
            goto L3e
        L53:
            r1 = move-exception
            r6.f18445c = r0
            rx.a.b.a(r1)
            rx.e<? super T> r0 = r6.f18443a
            java.lang.Throwable r7 = rx.a.g.a(r1, r7)
            r0.a(r7)
            return
        L63:
            r7 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L63
            throw r7
        L66:
            r1 = move-exception
            r6.f18445c = r0
            rx.e<? super T> r0 = r6.f18443a
            rx.a.b.a(r1, r0, r7)
            return
        L6f:
            r7 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L6f
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: rx.d.a.b(java.lang.Object):void");
    }

    @Override // rx.e
    public void a(Throwable th) {
        b.a(th);
        if (this.f18445c) {
            return;
        }
        synchronized (this) {
            if (this.f18445c) {
                return;
            }
            this.f18445c = true;
            if (this.f18444b) {
                C0290a c0290a = this.f18446d;
                if (c0290a == null) {
                    c0290a = new C0290a();
                    this.f18446d = c0290a;
                }
                c0290a.a(c.a(th));
                return;
            }
            this.f18444b = true;
            this.f18443a.a(th);
        }
    }

    @Override // rx.e
    public void ah_() {
        if (this.f18445c) {
            return;
        }
        synchronized (this) {
            if (this.f18445c) {
                return;
            }
            this.f18445c = true;
            if (this.f18444b) {
                C0290a c0290a = this.f18446d;
                if (c0290a == null) {
                    c0290a = new C0290a();
                    this.f18446d = c0290a;
                }
                c0290a.a(c.a());
                return;
            }
            this.f18444b = true;
            this.f18443a.ah_();
        }
    }
}
