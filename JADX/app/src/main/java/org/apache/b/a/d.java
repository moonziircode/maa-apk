package org.apache.b.a;

import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<z, Class<?>> f18227a = new ConcurrentHashMap();

    static {
        a((Class<?>) b.class);
        a((Class<?>) g.class);
        a((Class<?>) k.class);
        a((Class<?>) j.class);
        a((Class<?>) o.class);
    }

    public static void a(Class<?> cls) {
        try {
            f18227a.put(((v) cls.newInstance()).a(), cls);
        } catch (ClassCastException unused) {
            throw new RuntimeException(cls + " doesn't implement ZipExtraField");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException(cls + "'s no-arg constructor is not public");
        } catch (InstantiationException unused3) {
            throw new RuntimeException(cls + " is not a concrete class");
        }
    }

    public static v a(z zVar) throws IllegalAccessException, InstantiationException {
        Class<?> cls = f18227a.get(zVar);
        if (cls != null) {
            return (v) cls.newInstance();
        }
        m mVar = new m();
        mVar.a(zVar);
        return mVar;
    }

    public static v[] a(byte[] bArr, boolean z, a aVar) throws ZipException {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            if (i > bArr.length - 4) {
                break;
            }
            z zVar = new z(bArr, i);
            int iB = new z(bArr, i + 2).b();
            int i2 = i + 4;
            if (i2 + iB > bArr.length) {
                int iA = aVar.a();
                if (iA == 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("bad extra field starting at ");
                    sb.append(i);
                    sb.append(".  Block length of ");
                    sb.append(iB);
                    sb.append(" bytes exceeds remaining data of ");
                    sb.append((bArr.length - i) - 4);
                    sb.append(" bytes.");
                    throw new ZipException(sb.toString());
                }
                if (iA != 1) {
                    if (iA == 2) {
                        l lVar = new l();
                        if (z) {
                            lVar.a(bArr, i, bArr.length - i);
                        } else {
                            lVar.b(bArr, i, bArr.length - i);
                        }
                        arrayList.add(lVar);
                    } else {
                        throw new ZipException("unknown UnparseableExtraField key: " + aVar.a());
                    }
                }
            } else {
                try {
                    v vVarA = a(zVar);
                    if (z || !(vVarA instanceof c)) {
                        vVarA.a(bArr, i2, iB);
                    } else {
                        ((c) vVarA).b(bArr, i2, iB);
                    }
                    arrayList.add(vVarA);
                    i += iB + 4;
                } catch (IllegalAccessException e) {
                    throw new ZipException(e.getMessage());
                } catch (InstantiationException e2) {
                    throw new ZipException(e2.getMessage());
                }
            }
        }
        return (v[]) arrayList.toArray(new v[arrayList.size()]);
    }

    public static byte[] a(v[] vVarArr) {
        boolean z = vVarArr.length > 0 && (vVarArr[vVarArr.length - 1] instanceof l);
        int length = vVarArr.length;
        if (z) {
            length--;
        }
        int iB = length * 4;
        for (v vVar : vVarArr) {
            iB += vVar.f().b();
        }
        byte[] bArr = new byte[iB];
        int length2 = 0;
        for (int i = 0; i < length; i++) {
            System.arraycopy(vVarArr[i].a().a(), 0, bArr, length2, 2);
            System.arraycopy(vVarArr[i].f().a(), 0, bArr, length2 + 2, 2);
            byte[] bArrE = vVarArr[i].e();
            System.arraycopy(bArrE, 0, bArr, length2 + 4, bArrE.length);
            length2 += bArrE.length + 4;
        }
        if (z) {
            byte[] bArrE2 = vVarArr[vVarArr.length - 1].e();
            System.arraycopy(bArrE2, 0, bArr, length2, bArrE2.length);
        }
        return bArr;
    }

    public static byte[] b(v[] vVarArr) {
        boolean z = vVarArr.length > 0 && (vVarArr[vVarArr.length - 1] instanceof l);
        int length = vVarArr.length;
        if (z) {
            length--;
        }
        int iB = length * 4;
        for (v vVar : vVarArr) {
            iB += vVar.d().b();
        }
        byte[] bArr = new byte[iB];
        int length2 = 0;
        for (int i = 0; i < length; i++) {
            System.arraycopy(vVarArr[i].a().a(), 0, bArr, length2, 2);
            System.arraycopy(vVarArr[i].d().a(), 0, bArr, length2 + 2, 2);
            byte[] bArrC = vVarArr[i].c();
            System.arraycopy(bArrC, 0, bArr, length2 + 4, bArrC.length);
            length2 += bArrC.length + 4;
        }
        if (z) {
            byte[] bArrC2 = vVarArr[vVarArr.length - 1].c();
            System.arraycopy(bArrC2, 0, bArr, length2, bArrC2.length);
        }
        return bArr;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f18228a = new a(0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f18229b = new a(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f18230c = new a(2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f18231d;

        private a(int i) {
            this.f18231d = i;
        }

        public int a() {
            return this.f18231d;
        }
    }
}
