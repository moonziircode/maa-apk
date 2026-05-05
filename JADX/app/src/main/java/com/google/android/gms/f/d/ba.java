package com.google.android.gms.f.d;

import com.google.android.gms.f.d.bd;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class ba<FieldDescriptorType extends bd<FieldDescriptorType>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ba f5412d = new ba(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f5415c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dn<FieldDescriptorType, Object> f5413a = dn.a(16);

    private ba() {
    }

    private ba(boolean z) {
        c();
    }

    static int a(er erVar, int i, Object obj) {
        int iE = ap.e(i);
        if (erVar == er.j) {
            bl.a((cs) obj);
            iE <<= 1;
        }
        return iE + b(erVar, obj);
    }

    public static <T extends bd<T>> ba<T> a() {
        return f5412d;
    }

    private final Object a(FieldDescriptorType fielddescriptortype) {
        Object obj = this.f5413a.get(fielddescriptortype);
        return obj instanceof bu ? bu.a() : obj;
    }

    private static Object a(Object obj) {
        if (obj instanceof cz) {
            return ((cz) obj).a();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    static void a(ap apVar, er erVar, int i, Object obj) throws IOException {
        if (erVar == er.j) {
            cs csVar = (cs) obj;
            bl.a(csVar);
            apVar.a(i, 3);
            csVar.a(apVar);
            apVar.a(i, 4);
        }
        apVar.a(i, erVar.b());
        switch (bb.f5417b[erVar.ordinal()]) {
            case 1:
                apVar.a(((Double) obj).doubleValue());
                break;
            case 2:
                apVar.a(((Float) obj).floatValue());
                break;
            case 3:
                apVar.a(((Long) obj).longValue());
                break;
            case 4:
                apVar.a(((Long) obj).longValue());
                break;
            case 5:
                apVar.a(((Integer) obj).intValue());
                break;
            case 6:
                apVar.c(((Long) obj).longValue());
                break;
            case 7:
                apVar.d(((Integer) obj).intValue());
                break;
            case 8:
                apVar.a(((Boolean) obj).booleanValue());
                break;
            case 9:
                ((cs) obj).a(apVar);
                break;
            case 10:
                apVar.a((cs) obj);
                break;
            case 11:
                if (!(obj instanceof ad)) {
                    apVar.a((String) obj);
                } else {
                    apVar.a((ad) obj);
                }
                break;
            case 12:
                if (!(obj instanceof ad)) {
                    byte[] bArr = (byte[]) obj;
                    apVar.c(bArr, 0, bArr.length);
                } else {
                    apVar.a((ad) obj);
                }
                break;
            case 13:
                apVar.b(((Integer) obj).intValue());
                break;
            case 14:
                apVar.d(((Integer) obj).intValue());
                break;
            case 15:
                apVar.c(((Long) obj).longValue());
                break;
            case 16:
                apVar.c(((Integer) obj).intValue());
                break;
            case 17:
                apVar.b(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof bm)) {
                    apVar.a(((Integer) obj).intValue());
                } else {
                    apVar.a(((bm) obj).a());
                }
                break;
        }
    }

    private final void a(FieldDescriptorType fielddescriptortype, Object obj) {
        if (!fielddescriptortype.d()) {
            a(fielddescriptortype.b(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            ArrayList arrayList2 = arrayList;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList2.get(i);
                i++;
                a(fielddescriptortype.b(), obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof bu) {
            this.f5415c = true;
        }
        this.f5413a.put(fielddescriptortype, obj);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0011. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(com.google.android.gms.f.d.er r2, java.lang.Object r3) {
        /*
            com.google.android.gms.f.d.bl.a(r3)
            int[] r0 = com.google.android.gms.f.d.bb.f5416a
            com.google.android.gms.f.d.ew r2 = r2.a()
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            r1 = 0
            switch(r2) {
                case 1: goto L41;
                case 2: goto L3e;
                case 3: goto L3b;
                case 4: goto L38;
                case 5: goto L35;
                case 6: goto L32;
                case 7: goto L29;
                case 8: goto L20;
                case 9: goto L15;
                default: goto L14;
            }
        L14:
            goto L44
        L15:
            boolean r2 = r3 instanceof com.google.android.gms.f.d.cs
            if (r2 != 0) goto L43
            boolean r2 = r3 instanceof com.google.android.gms.f.d.bu
            if (r2 == 0) goto L1e
            goto L43
        L1e:
            r0 = 0
            goto L43
        L20:
            boolean r2 = r3 instanceof java.lang.Integer
            if (r2 != 0) goto L43
            boolean r2 = r3 instanceof com.google.android.gms.f.d.bm
            if (r2 == 0) goto L1e
            goto L43
        L29:
            boolean r2 = r3 instanceof com.google.android.gms.f.d.ad
            if (r2 != 0) goto L43
            boolean r2 = r3 instanceof byte[]
            if (r2 == 0) goto L1e
            goto L43
        L32:
            boolean r0 = r3 instanceof java.lang.String
            goto L43
        L35:
            boolean r0 = r3 instanceof java.lang.Boolean
            goto L43
        L38:
            boolean r0 = r3 instanceof java.lang.Double
            goto L43
        L3b:
            boolean r0 = r3 instanceof java.lang.Float
            goto L43
        L3e:
            boolean r0 = r3 instanceof java.lang.Long
            goto L43
        L41:
            boolean r0 = r3 instanceof java.lang.Integer
        L43:
            r1 = r0
        L44:
            if (r1 == 0) goto L47
            return
        L47:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Wrong object type used with protocol message reflection."
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.f.d.ba.a(com.google.android.gms.f.d.er, java.lang.Object):void");
    }

    private static boolean a(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        if (key.c() == ew.MESSAGE) {
            boolean zD = key.d();
            Object value = entry.getValue();
            if (zD) {
                Iterator it = ((List) value).iterator();
                while (it.hasNext()) {
                    if (!((cs) it.next()).d()) {
                        return false;
                    }
                }
            } else {
                if (!(value instanceof cs)) {
                    if (value instanceof bu) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((cs) value).d()) {
                    return false;
                }
            }
        }
        return true;
    }

    private static int b(bd<?> bdVar, Object obj) {
        er erVarB = bdVar.b();
        int iA = bdVar.a();
        if (!bdVar.d()) {
            return a(erVarB, iA, obj);
        }
        int iA2 = 0;
        List list = (List) obj;
        if (bdVar.e()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iA2 += b(erVarB, it.next());
            }
            return ap.e(iA) + iA2 + ap.l(iA2);
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            iA2 += a(erVarB, iA, it2.next());
        }
        return iA2;
    }

    private static int b(er erVar, Object obj) {
        switch (bb.f5417b[erVar.ordinal()]) {
            case 1:
                return ap.b(((Double) obj).doubleValue());
            case 2:
                return ap.b(((Float) obj).floatValue());
            case 3:
                return ap.d(((Long) obj).longValue());
            case 4:
                return ap.e(((Long) obj).longValue());
            case 5:
                return ap.f(((Integer) obj).intValue());
            case 6:
                return ap.g(((Long) obj).longValue());
            case 7:
                return ap.i(((Integer) obj).intValue());
            case 8:
                return ap.b(((Boolean) obj).booleanValue());
            case 9:
                return ap.c((cs) obj);
            case 10:
                return obj instanceof bu ? ap.a((bu) obj) : ap.b((cs) obj);
            case 11:
                return obj instanceof ad ? ap.b((ad) obj) : ap.b((String) obj);
            case 12:
                return obj instanceof ad ? ap.b((ad) obj) : ap.b((byte[]) obj);
            case 13:
                return ap.g(((Integer) obj).intValue());
            case 14:
                return ap.j(((Integer) obj).intValue());
            case 15:
                return ap.h(((Long) obj).longValue());
            case 16:
                return ap.h(((Integer) obj).intValue());
            case 17:
                return ap.f(((Long) obj).longValue());
            case 18:
                return obj instanceof bm ? ap.k(((bm) obj).a()) : ap.k(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    private final void b(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof bu) {
            value = bu.a();
        }
        if (key.d()) {
            Object objA = a((bd) key);
            if (objA == null) {
                objA = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objA).add(a(it.next()));
            }
            this.f5413a.put(key, objA);
            return;
        }
        if (key.c() != ew.MESSAGE) {
            this.f5413a.put(key, a(value));
            return;
        }
        Object objA2 = a((bd) key);
        if (objA2 == null) {
            this.f5413a.put(key, a(value));
        } else {
            this.f5413a.put(key, objA2 instanceof cz ? key.a((cz) objA2, (cz) value) : key.a(((cs) objA2).i(), (cs) value).g());
        }
    }

    private static int c(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (key.c() != ew.MESSAGE || key.d() || key.e()) {
            return b((bd<?>) key, value);
        }
        boolean z = value instanceof bu;
        int iA = entry.getKey().a();
        return z ? ap.b(iA, (bu) value) : ap.d(iA, (cs) value);
    }

    public final void a(ba<FieldDescriptorType> baVar) {
        for (int i = 0; i < baVar.f5413a.c(); i++) {
            b(baVar.f5413a.b(i));
        }
        Iterator it = baVar.f5413a.d().iterator();
        while (it.hasNext()) {
            b((Map.Entry) it.next());
        }
    }

    final boolean b() {
        return this.f5413a.isEmpty();
    }

    public final void c() {
        if (this.f5414b) {
            return;
        }
        this.f5413a.a();
        this.f5414b = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        ba baVar = new ba();
        for (int i = 0; i < this.f5413a.c(); i++) {
            Map.Entry<K, Object> entryB = this.f5413a.b(i);
            baVar.a((bd) entryB.getKey(), entryB.getValue());
        }
        Iterator it = this.f5413a.d().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            baVar.a((bd) entry.getKey(), entry.getValue());
        }
        baVar.f5415c = this.f5415c;
        return baVar;
    }

    public final boolean d() {
        return this.f5414b;
    }

    public final Iterator<Map.Entry<FieldDescriptorType, Object>> e() {
        return this.f5415c ? new bx(this.f5413a.entrySet().iterator()) : this.f5413a.entrySet().iterator();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ba) {
            return this.f5413a.equals(((ba) obj).f5413a);
        }
        return false;
    }

    final Iterator<Map.Entry<FieldDescriptorType, Object>> f() {
        return this.f5415c ? new bx(this.f5413a.e().iterator()) : this.f5413a.e().iterator();
    }

    public final boolean g() {
        for (int i = 0; i < this.f5413a.c(); i++) {
            if (!a((Map.Entry) this.f5413a.b(i))) {
                return false;
            }
        }
        Iterator it = this.f5413a.d().iterator();
        while (it.hasNext()) {
            if (!a((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int h() {
        int iB = 0;
        for (int i = 0; i < this.f5413a.c(); i++) {
            Map.Entry<K, Object> entryB = this.f5413a.b(i);
            iB += b((bd<?>) entryB.getKey(), entryB.getValue());
        }
        Iterator it = this.f5413a.d().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iB += b((bd<?>) entry.getKey(), entry.getValue());
        }
        return iB;
    }

    public final int hashCode() {
        return this.f5413a.hashCode();
    }

    public final int i() {
        int iC = 0;
        for (int i = 0; i < this.f5413a.c(); i++) {
            iC += c(this.f5413a.b(i));
        }
        Iterator it = this.f5413a.d().iterator();
        while (it.hasNext()) {
            iC += c((Map.Entry) it.next());
        }
        return iC;
    }
}
