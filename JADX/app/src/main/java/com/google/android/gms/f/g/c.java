package com.google.android.gms.f.g;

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
final class c implements com.google.firebase.b.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Charset f5742a = Charset.forName("UTF-8");
    private static final com.google.firebase.b.d g;
    private static final com.google.firebase.b.d h;
    private static final com.google.firebase.b.e<Map.Entry<Object, Object>> i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private OutputStream f5743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.b.e<?>> f5744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.b.g<?>> f5745d;
    private final com.google.firebase.b.e<Object> e;
    private final g f = new g(this);

    static {
        d.a aVarB = com.google.firebase.b.d.b("key");
        ab abVar = new ab();
        abVar.a(1);
        g = aVarB.a(abVar.a()).a();
        d.a aVarB2 = com.google.firebase.b.d.b("value");
        ab abVar2 = new ab();
        abVar2.a(2);
        h = aVarB2.a(abVar2.a()).a();
        i = b.f5741a;
    }

    c(OutputStream outputStream, Map<Class<?>, com.google.firebase.b.e<?>> map, Map<Class<?>, com.google.firebase.b.g<?>> map2, com.google.firebase.b.e<Object> eVar) {
        this.f5743b = outputStream;
        this.f5744c = map;
        this.f5745d = map2;
        this.e = eVar;
    }

    private static int a(com.google.firebase.b.d dVar) {
        af afVar = (af) dVar.a(af.class);
        if (afVar != null) {
            return afVar.a();
        }
        throw new com.google.firebase.b.c("Field has no @Protobuf config");
    }

    private final <T> long a(com.google.firebase.b.e<T> eVar, T t) throws IOException {
        ac acVar = new ac();
        try {
            OutputStream outputStream = this.f5743b;
            this.f5743b = acVar;
            try {
                eVar.encode(t, this);
                this.f5743b = outputStream;
                long jA = acVar.a();
                acVar.close();
                return jA;
            } catch (Throwable th) {
                this.f5743b = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                acVar.close();
            } catch (Throwable th3) {
                z.a(th2, th3);
            }
            throw th2;
        }
    }

    private final <T> c a(com.google.firebase.b.e<T> eVar, com.google.firebase.b.d dVar, T t, boolean z) throws IOException {
        long jA = a(eVar, t);
        if (z && jA == 0) {
            return this;
        }
        b((a(dVar) << 3) | 2);
        a(jA);
        eVar.encode(t, this);
        return this;
    }

    private final <T> c a(com.google.firebase.b.g<T> gVar, com.google.firebase.b.d dVar, T t, boolean z) throws IOException {
        this.f.a(dVar, z);
        gVar.encode(t, this.f);
        return this;
    }

    private static ByteBuffer a(int i2) {
        return ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
    }

    private final void a(long j) throws IOException {
        while (((-128) & j) != 0) {
            this.f5743b.write((((int) j) & 127) | 128);
            j >>>= 7;
        }
        this.f5743b.write(((int) j) & 127);
    }

    static final /* synthetic */ void a(Map.Entry entry, com.google.firebase.b.f fVar) throws IOException {
        fVar.a(g, entry.getKey());
        fVar.a(h, entry.getValue());
    }

    private static af b(com.google.firebase.b.d dVar) {
        af afVar = (af) dVar.a(af.class);
        if (afVar != null) {
            return afVar;
        }
        throw new com.google.firebase.b.c("Field has no @Protobuf config");
    }

    private final void b(int i2) throws IOException {
        while ((i2 & (-128)) != 0) {
            this.f5743b.write((i2 & 127) | 128);
            i2 >>>= 7;
        }
        this.f5743b.write(i2 & 127);
    }

    final c a(com.google.firebase.b.d dVar, int i2, boolean z) throws IOException {
        if (z && i2 == 0) {
            return this;
        }
        af afVarB = b(dVar);
        ae aeVar = ae.DEFAULT;
        int iOrdinal = afVarB.b().ordinal();
        if (iOrdinal == 0) {
            b(afVarB.a() << 3);
            b(i2);
        } else if (iOrdinal == 1) {
            b(afVarB.a() << 3);
            b((i2 + i2) ^ (i2 >> 31));
        } else if (iOrdinal == 2) {
            b((afVarB.a() << 3) | 5);
            this.f5743b.write(a(4).putInt(i2).array());
        }
        return this;
    }

    final c a(com.google.firebase.b.d dVar, long j, boolean z) throws IOException {
        if (z && j == 0) {
            return this;
        }
        af afVarB = b(dVar);
        ae aeVar = ae.DEFAULT;
        int iOrdinal = afVarB.b().ordinal();
        if (iOrdinal == 0) {
            b(afVarB.a() << 3);
            a(j);
        } else if (iOrdinal == 1) {
            b(afVarB.a() << 3);
            a((j >> 63) ^ (j + j));
        } else if (iOrdinal == 2) {
            b((afVarB.a() << 3) | 1);
            this.f5743b.write(a(8).putLong(j).array());
        }
        return this;
    }

    final c a(Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        com.google.firebase.b.e<?> eVar = this.f5744c.get(obj.getClass());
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

    final com.google.firebase.b.f a(com.google.firebase.b.d dVar, double d2, boolean z) throws IOException {
        if (z && d2 == 0.0d) {
            return this;
        }
        b((a(dVar) << 3) | 1);
        this.f5743b.write(a(8).putDouble(d2).array());
        return this;
    }

    final com.google.firebase.b.f a(com.google.firebase.b.d dVar, float f, boolean z) throws IOException {
        if (z && f == 0.0f) {
            return this;
        }
        b((a(dVar) << 3) | 5);
        this.f5743b.write(a(4).putFloat(f).array());
        return this;
    }

    final com.google.firebase.b.f a(com.google.firebase.b.d dVar, Object obj, boolean z) throws IOException {
        if (obj == null) {
            return this;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z && charSequence.length() == 0) {
                return this;
            }
            b((a(dVar) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f5742a);
            b(bytes.length);
            this.f5743b.write(bytes);
            return this;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                a(dVar, it.next(), false);
            }
            return this;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                a((com.google.firebase.b.e<Map.Entry>) i, dVar, (Map.Entry) it2.next(), false);
            }
            return this;
        }
        if (obj instanceof Double) {
            a(dVar, ((Double) obj).doubleValue(), z);
            return this;
        }
        if (obj instanceof Float) {
            a(dVar, ((Float) obj).floatValue(), z);
            return this;
        }
        if (obj instanceof Number) {
            a(dVar, ((Number) obj).longValue(), z);
            return this;
        }
        if (obj instanceof Boolean) {
            a(dVar, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            return this;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z && bArr.length == 0) {
                return this;
            }
            b((a(dVar) << 3) | 2);
            b(bArr.length);
            this.f5743b.write(bArr);
            return this;
        }
        com.google.firebase.b.e<?> eVar = this.f5744c.get(obj.getClass());
        if (eVar != null) {
            a(eVar, dVar, obj, z);
            return this;
        }
        com.google.firebase.b.g<?> gVar = this.f5745d.get(obj.getClass());
        if (gVar != null) {
            a(gVar, dVar, obj, z);
            return this;
        }
        if (obj instanceof ad) {
            a(dVar, ((ad) obj).a(), true);
            return this;
        }
        if (obj instanceof Enum) {
            a(dVar, ((Enum) obj).ordinal(), true);
            return this;
        }
        a(this.e, dVar, obj, z);
        return this;
    }

    @Override // com.google.firebase.b.f
    public final /* bridge */ /* synthetic */ com.google.firebase.b.f a(com.google.firebase.b.d dVar, int i2) throws IOException {
        a(dVar, i2, true);
        return this;
    }

    @Override // com.google.firebase.b.f
    public final /* bridge */ /* synthetic */ com.google.firebase.b.f a(com.google.firebase.b.d dVar, long j) throws IOException {
        a(dVar, j, true);
        return this;
    }

    @Override // com.google.firebase.b.f
    public final com.google.firebase.b.f a(com.google.firebase.b.d dVar, Object obj) throws IOException {
        a(dVar, obj, true);
        return this;
    }

    @Override // com.google.firebase.b.f
    public final /* bridge */ /* synthetic */ com.google.firebase.b.f a(com.google.firebase.b.d dVar, boolean z) throws IOException {
        a(dVar, z ? 1 : 0, true);
        return this;
    }
}
