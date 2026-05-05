package com.google.b;

import com.google.b.aa;
import com.google.b.ad;
import com.google.b.ar;
import com.google.b.bv;
import com.google.b.u.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class u<T extends a<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final u f9101d = new u(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final bl<T, Object> f9102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9104c;

    public interface a<T extends a<T>> extends Comparable<T> {
        int a();

        ar.a a(ar.a aVar, ar arVar);

        bv.a b();

        bv.b c();

        boolean d();

        boolean e();
    }

    private u() {
        this.f9102a = bl.a(16);
    }

    private u(boolean z) {
        this(bl.a(0));
        d();
    }

    private u(bl<T, Object> blVar) {
        this.f9102a = blVar;
        d();
    }

    public static <T extends a<T>> u<T> a() {
        return new u<>();
    }

    public static <T extends a<T>> u<T> b() {
        return f9101d;
    }

    boolean c() {
        return this.f9102a.isEmpty();
    }

    public void d() {
        if (this.f9103b) {
            return;
        }
        this.f9102a.a();
        this.f9103b = true;
    }

    public boolean e() {
        return this.f9103b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u) {
            return this.f9102a.equals(((u) obj).f9102a);
        }
        return false;
    }

    public int hashCode() {
        return this.f9102a.hashCode();
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public u<T> clone() {
        u<T> uVarA = a();
        for (int i = 0; i < this.f9102a.c(); i++) {
            Map.Entry<K, Object> entryB = this.f9102a.b(i);
            uVarA.a((a) entryB.getKey(), entryB.getValue());
        }
        Iterator it = this.f9102a.e().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            uVarA.a((a) entry.getKey(), entry.getValue());
        }
        uVarA.f9104c = this.f9104c;
        return uVarA;
    }

    public Iterator<Map.Entry<T, Object>> g() {
        if (this.f9104c) {
            return new ad.b(this.f9102a.entrySet().iterator());
        }
        return this.f9102a.entrySet().iterator();
    }

    Iterator<Map.Entry<T, Object>> h() {
        if (this.f9104c) {
            return new ad.b(this.f9102a.f().iterator());
        }
        return this.f9102a.f().iterator();
    }

    public Object a(T t) {
        Object obj = this.f9102a.get(t);
        return obj instanceof ad ? ((ad) obj).a() : obj;
    }

    public void a(T t, Object obj) {
        if (t.d()) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                b(t.b(), it.next());
            }
            obj = arrayList;
        } else {
            b(t.b(), obj);
        }
        if (obj instanceof ad) {
            this.f9104c = true;
        }
        this.f9102a.put(t, obj);
    }

    public void b(T t, Object obj) {
        List arrayList;
        if (!t.d()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        b(t.b(), obj);
        Object objA = a((a) t);
        if (objA == null) {
            arrayList = new ArrayList();
            this.f9102a.put(t, arrayList);
        } else {
            arrayList = (List) objA;
        }
        arrayList.add(obj);
    }

    private void b(bv.a aVar, Object obj) {
        if (!c(aVar, obj)) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    private static boolean c(bv.a aVar, Object obj) {
        aa.a(obj);
        switch (AnonymousClass1.f9105a[aVar.a().ordinal()]) {
            case 1:
                return obj instanceof Integer;
            case 2:
                return obj instanceof Long;
            case 3:
                return obj instanceof Float;
            case 4:
                return obj instanceof Double;
            case 5:
                return obj instanceof Boolean;
            case 6:
                return obj instanceof String;
            case 7:
                return (obj instanceof h) || (obj instanceof byte[]);
            case 8:
                return (obj instanceof Integer) || (obj instanceof aa.c);
            case 9:
                return (obj instanceof ar) || (obj instanceof ad);
            default:
                return false;
        }
    }

    public boolean i() {
        for (int i = 0; i < this.f9102a.c(); i++) {
            if (!a((Map.Entry) this.f9102a.b(i))) {
                return false;
            }
        }
        Iterator it = this.f9102a.e().iterator();
        while (it.hasNext()) {
            if (!a((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private static <T extends a<T>> boolean a(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.c() == bv.b.MESSAGE) {
            if (key.d()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((ar) it.next()).F()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (value instanceof ar) {
                    if (!((ar) value).F()) {
                        return false;
                    }
                } else {
                    if (value instanceof ad) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
            }
        }
        return true;
    }

    static int a(bv.a aVar, boolean z) {
        if (z) {
            return 2;
        }
        return aVar.b();
    }

    public void a(u<T> uVar) {
        for (int i = 0; i < uVar.f9102a.c(); i++) {
            b(uVar.f9102a.b(i));
        }
        Iterator it = uVar.f9102a.e().iterator();
        while (it.hasNext()) {
            b((Map.Entry) it.next());
        }
    }

    private static Object a(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private void b(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof ad) {
            value = ((ad) value).a();
        }
        if (key.d()) {
            Object objA = a((a) key);
            if (objA == null) {
                objA = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objA).add(a(it.next()));
            }
            this.f9102a.put(key, objA);
            return;
        }
        if (key.c() == bv.b.MESSAGE) {
            Object objA2 = a((a) key);
            if (objA2 == null) {
                this.f9102a.put(key, a(value));
                return;
            } else {
                this.f9102a.put(key, key.a(((ar) objA2).L(), (ar) value).q());
                return;
            }
        }
        this.f9102a.put(key, a(value));
    }

    static void a(k kVar, bv.a aVar, int i, Object obj) throws IOException {
        if (aVar == bv.a.j) {
            kVar.d(i, (ar) obj);
        } else {
            kVar.a(i, a(aVar, false));
            a(kVar, aVar, obj);
        }
    }

    /* JADX INFO: renamed from: com.google.b.u$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9105a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f9106b;

        static {
            int[] iArr = new int[bv.a.values().length];
            f9106b = iArr;
            try {
                iArr[bv.a.f9031a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9106b[bv.a.f9032b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9106b[bv.a.f9033c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9106b[bv.a.f9034d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9106b[bv.a.e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9106b[bv.a.f.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9106b[bv.a.g.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9106b[bv.a.h.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9106b[bv.a.j.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f9106b[bv.a.k.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f9106b[bv.a.i.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f9106b[bv.a.l.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f9106b[bv.a.m.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f9106b[bv.a.o.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f9106b[bv.a.p.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f9106b[bv.a.q.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f9106b[bv.a.r.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f9106b[bv.a.n.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[bv.b.values().length];
            f9105a = iArr2;
            try {
                iArr2[bv.b.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f9105a[bv.b.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f9105a[bv.b.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f9105a[bv.b.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f9105a[bv.b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f9105a[bv.b.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f9105a[bv.b.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f9105a[bv.b.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f9105a[bv.b.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    static void a(k kVar, bv.a aVar, Object obj) throws IOException {
        switch (AnonymousClass1.f9106b[aVar.ordinal()]) {
            case 1:
                kVar.a(((Double) obj).doubleValue());
                break;
            case 2:
                kVar.a(((Float) obj).floatValue());
                break;
            case 3:
                kVar.a(((Long) obj).longValue());
                break;
            case 4:
                kVar.b(((Long) obj).longValue());
                break;
            case 5:
                kVar.a(((Integer) obj).intValue());
                break;
            case 6:
                kVar.d(((Long) obj).longValue());
                break;
            case 7:
                kVar.d(((Integer) obj).intValue());
                break;
            case 8:
                kVar.a(((Boolean) obj).booleanValue());
                break;
            case 9:
                kVar.c((ar) obj);
                break;
            case 10:
                kVar.a((ar) obj);
                break;
            case 11:
                if (obj instanceof h) {
                    kVar.a((h) obj);
                } else {
                    kVar.a((String) obj);
                }
                break;
            case 12:
                if (obj instanceof h) {
                    kVar.a((h) obj);
                } else {
                    kVar.b((byte[]) obj);
                }
                break;
            case 13:
                kVar.b(((Integer) obj).intValue());
                break;
            case 14:
                kVar.e(((Integer) obj).intValue());
                break;
            case 15:
                kVar.e(((Long) obj).longValue());
                break;
            case 16:
                kVar.c(((Integer) obj).intValue());
                break;
            case 17:
                kVar.c(((Long) obj).longValue());
                break;
            case 18:
                if (obj instanceof aa.c) {
                    kVar.f(((aa.c) obj).a());
                } else {
                    kVar.f(((Integer) obj).intValue());
                }
                break;
        }
    }

    public int j() {
        int iC = 0;
        for (int i = 0; i < this.f9102a.c(); i++) {
            Map.Entry<K, Object> entryB = this.f9102a.b(i);
            iC += c((a<?>) entryB.getKey(), entryB.getValue());
        }
        Iterator it = this.f9102a.e().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iC += c((a<?>) entry.getKey(), entry.getValue());
        }
        return iC;
    }

    public int k() {
        int iC = 0;
        for (int i = 0; i < this.f9102a.c(); i++) {
            iC += c(this.f9102a.b(i));
        }
        Iterator it = this.f9102a.e().iterator();
        while (it.hasNext()) {
            iC += c((Map.Entry) it.next());
        }
        return iC;
    }

    private int c(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.c() == bv.b.MESSAGE && !key.d() && !key.e()) {
            if (value instanceof ad) {
                return k.b(entry.getKey().a(), (ad) value);
            }
            return k.c(entry.getKey().a(), (ar) value);
        }
        return c((a<?>) key, value);
    }

    static int a(bv.a aVar, int i, Object obj) {
        int iG = k.g(i);
        if (aVar == bv.a.j) {
            iG *= 2;
        }
        return iG + a(aVar, obj);
    }

    static int a(bv.a aVar, Object obj) {
        switch (AnonymousClass1.f9106b[aVar.ordinal()]) {
            case 1:
                return k.b(((Double) obj).doubleValue());
            case 2:
                return k.b(((Float) obj).floatValue());
            case 3:
                return k.f(((Long) obj).longValue());
            case 4:
                return k.g(((Long) obj).longValue());
            case 5:
                return k.h(((Integer) obj).intValue());
            case 6:
                return k.i(((Long) obj).longValue());
            case 7:
                return k.k(((Integer) obj).intValue());
            case 8:
                return k.b(((Boolean) obj).booleanValue());
            case 9:
                return k.d((ar) obj);
            case 10:
                if (obj instanceof ad) {
                    return k.a((ad) obj);
                }
                return k.b((ar) obj);
            case 11:
                if (obj instanceof h) {
                    return k.b((h) obj);
                }
                return k.b((String) obj);
            case 12:
                if (obj instanceof h) {
                    return k.b((h) obj);
                }
                return k.c((byte[]) obj);
            case 13:
                return k.i(((Integer) obj).intValue());
            case 14:
                return k.l(((Integer) obj).intValue());
            case 15:
                return k.j(((Long) obj).longValue());
            case 16:
                return k.j(((Integer) obj).intValue());
            case 17:
                return k.h(((Long) obj).longValue());
            case 18:
                if (obj instanceof aa.c) {
                    return k.m(((aa.c) obj).a());
                }
                return k.m(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int c(a<?> aVar, Object obj) {
        bv.a aVarB = aVar.b();
        int iA = aVar.a();
        if (aVar.d()) {
            int iA2 = 0;
            if (aVar.e()) {
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    iA2 += a(aVarB, it.next());
                }
                return k.g(iA) + iA2 + k.p(iA2);
            }
            Iterator it2 = ((List) obj).iterator();
            while (it2.hasNext()) {
                iA2 += a(aVarB, iA, it2.next());
            }
            return iA2;
        }
        return a(aVarB, iA, obj);
    }
}
