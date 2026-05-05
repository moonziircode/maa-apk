package com.google.android.gms.f.l;

import com.google.firebase.b.d;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class cs implements com.google.firebase.b.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Charset f6434a = Charset.forName("UTF-8");
    private static final com.google.firebase.b.d f;
    private static final com.google.firebase.b.d g;
    private static final com.google.firebase.b.e<Map.Entry<Object, Object>> h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private OutputStream f6435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.b.e<?>> f6436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.b.g<?>> f6437d;
    private final com.google.firebase.b.e<Object> e;

    static {
        d.a aVarB = com.google.firebase.b.d.b("key");
        cm cmVar = new cm();
        cmVar.a(1);
        f = aVarB.a(cmVar.a()).a();
        d.a aVarB2 = com.google.firebase.b.d.b("value");
        cm cmVar2 = new cm();
        cmVar2.a(2);
        g = aVarB2.a(cmVar2.a()).a();
        h = cr.f6433a;
    }

    cs(OutputStream outputStream, Map<Class<?>, com.google.firebase.b.e<?>> map, Map<Class<?>, com.google.firebase.b.g<?>> map2, com.google.firebase.b.e<Object> eVar) {
        this.f6435b = outputStream;
        this.f6436c = map;
        this.f6437d = map2;
        this.e = eVar;
    }

    private static int a(com.google.firebase.b.d dVar) {
        cq cqVar = (cq) dVar.a(cq.class);
        if (cqVar != null) {
            return cqVar.a();
        }
        throw new com.google.firebase.b.c("Field has no @Protobuf config");
    }

    private final <T> long a(com.google.firebase.b.e<T> eVar, T t) throws IOException {
        cn cnVar = new cn();
        try {
            OutputStream outputStream = this.f6435b;
            this.f6435b = cnVar;
            try {
                eVar.encode(t, this);
                this.f6435b = outputStream;
                long jA = cnVar.a();
                cnVar.close();
                return jA;
            } catch (Throwable th) {
                this.f6435b = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                cnVar.close();
            } catch (Throwable th3) {
                ck.a(th2, th3);
            }
            throw th2;
        }
    }

    private final <T> cs a(com.google.firebase.b.e<T> eVar, com.google.firebase.b.d dVar, T t) throws IOException {
        long jA = a(eVar, t);
        if (jA == 0) {
            return this;
        }
        b((a(dVar) << 3) | 2);
        a(jA);
        eVar.encode(t, this);
        return this;
    }

    private final <T> cs a(com.google.firebase.b.g<T> gVar, com.google.firebase.b.d dVar, T t) throws IOException {
        gVar.encode(t, new cw(dVar, this));
        return this;
    }

    private static ByteBuffer a(int i) {
        return ByteBuffer.allocate(i).order(ByteOrder.LITTLE_ENDIAN);
    }

    private final void a(long j) throws IOException {
        while (((-128) & j) != 0) {
            this.f6435b.write((((int) j) & 127) | 128);
            j >>>= 7;
        }
        this.f6435b.write(((int) j) & 127);
    }

    static final /* synthetic */ void a(Map.Entry entry, com.google.firebase.b.f fVar) throws IOException {
        fVar.a(f, entry.getKey());
        fVar.a(g, entry.getValue());
    }

    private static cq b(com.google.firebase.b.d dVar) {
        cq cqVar = (cq) dVar.a(cq.class);
        if (cqVar != null) {
            return cqVar;
        }
        throw new com.google.firebase.b.c("Field has no @Protobuf config");
    }

    private final void b(int i) throws IOException {
        while ((i & (-128)) != 0) {
            this.f6435b.write((i & 127) | 128);
            i >>>= 7;
        }
        this.f6435b.write(i & 127);
    }

    final cs a(Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        com.google.firebase.b.e<?> eVar = this.f6436c.get(obj.getClass());
        if (eVar != null) {
            eVar.encode(obj, this);
            return this;
        }
        String strValueOf = String.valueOf(obj.getClass());
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 15);
        sb.append("No encoder for ");
        sb.append(strValueOf);
        throw new com.google.firebase.b.c(sb.toString());
    }

    public final com.google.firebase.b.f a(com.google.firebase.b.d dVar, double d2) throws IOException {
        if (d2 == 0.0d) {
            return this;
        }
        b((a(dVar) << 3) | 1);
        this.f6435b.write(a(8).putDouble(d2).array());
        return this;
    }

    @Override // com.google.firebase.b.f
    public final /* synthetic */ com.google.firebase.b.f a(com.google.firebase.b.d dVar, int i) throws IOException {
        b(dVar, i);
        return this;
    }

    @Override // com.google.firebase.b.f
    public final /* synthetic */ com.google.firebase.b.f a(com.google.firebase.b.d dVar, long j) throws IOException {
        b(dVar, j);
        return this;
    }

    @Override // com.google.firebase.b.f
    public final /* synthetic */ com.google.firebase.b.f a(com.google.firebase.b.d dVar, boolean z) throws IOException {
        b(dVar, z);
        return this;
    }

    public final cs b(com.google.firebase.b.d dVar, int i) throws IOException {
        if (i == 0) {
            return this;
        }
        cq cqVarB = b(dVar);
        cp cpVar = cp.DEFAULT;
        int iOrdinal = cqVarB.b().ordinal();
        if (iOrdinal == 0) {
            b(cqVarB.a() << 3);
            b(i);
        } else if (iOrdinal == 1) {
            b(cqVarB.a() << 3);
            b((i + i) ^ (i >> 31));
        } else if (iOrdinal == 2) {
            b((cqVarB.a() << 3) | 5);
            this.f6435b.write(a(4).putInt(i).array());
        }
        return this;
    }

    public final cs b(com.google.firebase.b.d dVar, long j) throws IOException {
        if (j == 0) {
            return this;
        }
        cq cqVarB = b(dVar);
        cp cpVar = cp.DEFAULT;
        int iOrdinal = cqVarB.b().ordinal();
        if (iOrdinal == 0) {
            b(cqVarB.a() << 3);
            a(j);
        } else if (iOrdinal == 1) {
            b(cqVarB.a() << 3);
            a((j >> 63) ^ (j + j));
        } else if (iOrdinal == 2) {
            b((cqVarB.a() << 3) | 1);
            this.f6435b.write(a(8).putLong(j).array());
        }
        return this;
    }

    public final cs b(com.google.firebase.b.d dVar, boolean z) throws IOException {
        if (!z) {
            return this;
        }
        b(dVar, 1);
        return this;
    }

    public final com.google.firebase.b.f a(com.google.firebase.b.d dVar, float f2) throws IOException {
        if (f2 == 0.0f) {
            return this;
        }
        b((a(dVar) << 3) | 5);
        this.f6435b.write(a(4).putFloat(f2).array());
        return this;
    }

    @Override // com.google.firebase.b.f
    public final com.google.firebase.b.f a(com.google.firebase.b.d dVar, Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (charSequence.length() == 0) {
                return this;
            }
            b((a(dVar) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f6434a);
            b(bytes.length);
            this.f6435b.write(bytes);
            return this;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                a(dVar, it.next());
            }
            return this;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                a(h, dVar, (Map.Entry) it2.next());
            }
            return this;
        }
        if (obj instanceof Double) {
            a(dVar, ((Double) obj).doubleValue());
            return this;
        }
        if (obj instanceof Float) {
            a(dVar, ((Float) obj).floatValue());
            return this;
        }
        if (obj instanceof Number) {
            b(dVar, ((Number) obj).longValue());
            return this;
        }
        if (obj instanceof Boolean) {
            b(dVar, ((Boolean) obj).booleanValue());
            return this;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length;
            if (length == 0) {
                return this;
            }
            b((a(dVar) << 3) | 2);
            b(length);
            this.f6435b.write(bArr);
            return this;
        }
        com.google.firebase.b.e<?> eVar = this.f6436c.get(obj.getClass());
        if (eVar != null) {
            a(eVar, dVar, obj);
            return this;
        }
        com.google.firebase.b.g<?> gVar = this.f6437d.get(obj.getClass());
        if (gVar != null) {
            a(gVar, dVar, obj);
            return this;
        }
        if (obj instanceof co) {
            b(dVar, ((co) obj).a());
            return this;
        }
        if (obj instanceof Enum) {
            b(dVar, ((Enum) obj).ordinal());
            return this;
        }
        a(this.e, dVar, obj);
        return this;
    }
}
