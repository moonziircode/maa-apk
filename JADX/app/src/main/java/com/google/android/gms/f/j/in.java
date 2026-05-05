package com.google.android.gms.f.j;

import com.google.android.gms.f.j.im;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class in<T extends im<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final in f6043b = new in(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final le<T, Object> f6044a = new kt(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6046d;

    private in() {
    }

    public static <T extends im<T>> in<T> a() {
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void b(T r4, java.lang.Object r5) {
        /*
            com.google.android.gms.f.j.ly r0 = r4.b()
            com.google.android.gms.f.j.jf.a(r5)
            com.google.android.gms.f.j.ly r1 = com.google.android.gms.f.j.ly.DOUBLE
            com.google.android.gms.f.j.lz r1 = com.google.android.gms.f.j.lz.INT
            com.google.android.gms.f.j.lz r0 = r0.a()
            int r0 = r0.ordinal()
            switch(r0) {
                case 0: goto L41;
                case 1: goto L3e;
                case 2: goto L3b;
                case 3: goto L38;
                case 4: goto L35;
                case 5: goto L32;
                case 6: goto L29;
                case 7: goto L20;
                case 8: goto L17;
                default: goto L16;
            }
        L16:
            goto L46
        L17:
            boolean r0 = r5 instanceof com.google.android.gms.f.j.kf
            if (r0 != 0) goto L45
            boolean r0 = r5 instanceof com.google.android.gms.f.j.jj
            if (r0 == 0) goto L46
            goto L45
        L20:
            boolean r0 = r5 instanceof java.lang.Integer
            if (r0 != 0) goto L45
            boolean r0 = r5 instanceof com.google.android.gms.f.j.iz
            if (r0 == 0) goto L46
            goto L45
        L29:
            boolean r0 = r5 instanceof com.google.android.gms.f.j.hu
            if (r0 != 0) goto L45
            boolean r0 = r5 instanceof byte[]
            if (r0 == 0) goto L46
            goto L45
        L32:
            boolean r0 = r5 instanceof java.lang.String
            goto L43
        L35:
            boolean r0 = r5 instanceof java.lang.Boolean
            goto L43
        L38:
            boolean r0 = r5 instanceof java.lang.Double
            goto L43
        L3b:
            boolean r0 = r5 instanceof java.lang.Float
            goto L43
        L3e:
            boolean r0 = r5 instanceof java.lang.Long
            goto L43
        L41:
            boolean r0 = r5 instanceof java.lang.Integer
        L43:
            if (r0 == 0) goto L46
        L45:
            return
        L46:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r1 = 3
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 0
            int r3 = r4.a()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1[r2] = r3
            r2 = 1
            com.google.android.gms.f.j.ly r4 = r4.b()
            com.google.android.gms.f.j.lz r4 = r4.a()
            r1[r2] = r4
            r4 = 2
            java.lang.Class r5 = r5.getClass()
            java.lang.String r5 = r5.getName()
            r1[r4] = r5
            java.lang.String r4 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r4 = java.lang.String.format(r4, r1)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.f.j.in.b(com.google.android.gms.f.j.im, java.lang.Object):void");
    }

    public final void a(T t, Object obj) {
        if (!t.c()) {
            b(t, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                b(t, arrayList.get(i));
            }
            obj = arrayList;
        }
        if (obj instanceof jj) {
            this.f6046d = true;
        }
        this.f6044a.put(t, obj);
    }

    public final void b() {
        if (this.f6045c) {
            return;
        }
        this.f6044a.a();
        this.f6045c = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        in inVar = new in();
        for (int i = 0; i < this.f6044a.b(); i++) {
            Map.Entry<K, Object> entryA = this.f6044a.a(i);
            inVar.a((im) entryA.getKey(), entryA.getValue());
        }
        Iterator it = this.f6044a.c().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            inVar.a((im) entry.getKey(), entry.getValue());
        }
        inVar.f6046d = this.f6046d;
        return inVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof in) {
            return this.f6044a.equals(((in) obj).f6044a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6044a.hashCode();
    }

    private in(boolean z) {
        b();
        b();
    }
}
