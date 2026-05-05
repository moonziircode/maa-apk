package com.google.firebase.b.b;

import android.util.Base64;
import android.util.JsonWriter;
import com.google.firebase.b.c;
import com.google.firebase.b.d;
import com.google.firebase.b.e;
import com.google.firebase.b.f;
import com.google.firebase.b.g;
import com.google.firebase.b.h;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class b implements f, h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f9573a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9574b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final JsonWriter f9575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Class<?>, e<?>> f9576d;
    private final Map<Class<?>, g<?>> e;
    private final e<Object> f;
    private final boolean g;

    b(Writer writer, Map<Class<?>, e<?>> map, Map<Class<?>, g<?>> map2, e<Object> eVar, boolean z) {
        this.f9575c = new JsonWriter(writer);
        this.f9576d = map;
        this.e = map2;
        this.f = eVar;
        this.g = z;
    }

    public b a(String str, Object obj) throws IOException {
        if (this.g) {
            return c(str, obj);
        }
        return b(str, obj);
    }

    public b a(String str, int i) throws IOException {
        b();
        this.f9575c.name(str);
        return a(i);
    }

    public b a(String str, long j) throws IOException {
        b();
        this.f9575c.name(str);
        return a(j);
    }

    public b a(String str, boolean z) throws IOException {
        b();
        this.f9575c.name(str);
        return a(z);
    }

    @Override // com.google.firebase.b.f
    public f a(d dVar, Object obj) throws IOException {
        return a(dVar.a(), obj);
    }

    @Override // com.google.firebase.b.f
    public f a(d dVar, int i) throws IOException {
        return a(dVar.a(), i);
    }

    @Override // com.google.firebase.b.f
    public f a(d dVar, long j) throws IOException {
        return a(dVar.a(), j);
    }

    @Override // com.google.firebase.b.f
    public f a(d dVar, boolean z) throws IOException {
        return a(dVar.a(), z);
    }

    @Override // com.google.firebase.b.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b a(String str) throws IOException {
        b();
        this.f9575c.value(str);
        return this;
    }

    public b a(int i) throws IOException {
        b();
        this.f9575c.value(i);
        return this;
    }

    public b a(long j) throws IOException {
        b();
        this.f9575c.value(j);
        return this;
    }

    @Override // com.google.firebase.b.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b a(boolean z) throws IOException {
        b();
        this.f9575c.value(z);
        return this;
    }

    public b a(byte[] bArr) throws IOException {
        b();
        if (bArr == null) {
            this.f9575c.nullValue();
        } else {
            this.f9575c.value(Base64.encodeToString(bArr, 2));
        }
        return this;
    }

    b a(Object obj, boolean z) throws IOException {
        int i = 0;
        if (z && a(obj)) {
            Object[] objArr = new Object[1];
            objArr[0] = obj == null ? null : obj.getClass();
            throw new c(String.format("%s cannot be encoded inline", objArr));
        }
        if (obj == null) {
            this.f9575c.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.f9575c.value((Number) obj);
            return this;
        }
        if (obj.getClass().isArray()) {
            if (obj instanceof byte[]) {
                return a((byte[]) obj);
            }
            this.f9575c.beginArray();
            if (obj instanceof int[]) {
                int length = ((int[]) obj).length;
                while (i < length) {
                    this.f9575c.value(r6[i]);
                    i++;
                }
            } else if (obj instanceof long[]) {
                long[] jArr = (long[]) obj;
                int length2 = jArr.length;
                while (i < length2) {
                    a(jArr[i]);
                    i++;
                }
            } else if (obj instanceof double[]) {
                double[] dArr = (double[]) obj;
                int length3 = dArr.length;
                while (i < length3) {
                    this.f9575c.value(dArr[i]);
                    i++;
                }
            } else if (obj instanceof boolean[]) {
                boolean[] zArr = (boolean[]) obj;
                int length4 = zArr.length;
                while (i < length4) {
                    this.f9575c.value(zArr[i]);
                    i++;
                }
            } else if (obj instanceof Number[]) {
                for (Number number : (Number[]) obj) {
                    a((Object) number, false);
                }
            } else {
                for (Object obj2 : (Object[]) obj) {
                    a(obj2, false);
                }
            }
            this.f9575c.endArray();
            return this;
        }
        if (obj instanceof Collection) {
            this.f9575c.beginArray();
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                a(it.next(), false);
            }
            this.f9575c.endArray();
            return this;
        }
        if (obj instanceof Map) {
            this.f9575c.beginObject();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                try {
                    a((String) key, entry.getValue());
                } catch (ClassCastException e) {
                    throw new c(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e);
                }
            }
            this.f9575c.endObject();
            return this;
        }
        e<?> eVar = this.f9576d.get(obj.getClass());
        if (eVar != null) {
            return a(eVar, obj, z);
        }
        g<?> gVar = this.e.get(obj.getClass());
        if (gVar != null) {
            gVar.encode(obj, this);
            return this;
        }
        if (obj instanceof Enum) {
            a(((Enum) obj).name());
            return this;
        }
        return a(this.f, obj, z);
    }

    b a(e<Object> eVar, Object obj, boolean z) throws IOException {
        if (!z) {
            this.f9575c.beginObject();
        }
        eVar.encode(obj, this);
        if (!z) {
            this.f9575c.endObject();
        }
        return this;
    }

    private boolean a(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    void a() throws IOException {
        b();
        this.f9575c.flush();
    }

    private void b() throws IOException {
        if (!this.f9574b) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        b bVar = this.f9573a;
        if (bVar != null) {
            bVar.b();
            this.f9573a.f9574b = false;
            this.f9573a = null;
            this.f9575c.endObject();
        }
    }

    private b b(String str, Object obj) throws c, IOException {
        b();
        this.f9575c.name(str);
        if (obj == null) {
            this.f9575c.nullValue();
            return this;
        }
        return a(obj, false);
    }

    private b c(String str, Object obj) throws c, IOException {
        if (obj == null) {
            return this;
        }
        b();
        this.f9575c.name(str);
        return a(obj, false);
    }
}
