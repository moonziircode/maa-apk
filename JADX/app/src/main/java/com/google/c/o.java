package com.google.c;

import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f9508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private q[] f9510d;
    private final a e;
    private Map<p, Object> f;
    private final long g;

    public o(String str, byte[] bArr, q[] qVarArr, a aVar) {
        this(str, bArr, qVarArr, aVar, System.currentTimeMillis());
    }

    public o(String str, byte[] bArr, q[] qVarArr, a aVar, long j) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, qVarArr, aVar, j);
    }

    public o(String str, byte[] bArr, int i, q[] qVarArr, a aVar, long j) {
        this.f9507a = str;
        this.f9508b = bArr;
        this.f9509c = i;
        this.f9510d = qVarArr;
        this.e = aVar;
        this.f = null;
        this.g = j;
    }

    public String a() {
        return this.f9507a;
    }

    public byte[] b() {
        return this.f9508b;
    }

    public q[] c() {
        return this.f9510d;
    }

    public a d() {
        return this.e;
    }

    public Map<p, Object> e() {
        return this.f;
    }

    public void a(p pVar, Object obj) {
        if (this.f == null) {
            this.f = new EnumMap(p.class);
        }
        this.f.put(pVar, obj);
    }

    public void a(Map<p, Object> map) {
        if (map != null) {
            Map<p, Object> map2 = this.f;
            if (map2 == null) {
                this.f = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    public void a(q[] qVarArr) {
        q[] qVarArr2 = this.f9510d;
        if (qVarArr2 == null) {
            this.f9510d = qVarArr;
            return;
        }
        if (qVarArr == null || qVarArr.length <= 0) {
            return;
        }
        q[] qVarArr3 = new q[qVarArr2.length + qVarArr.length];
        System.arraycopy(qVarArr2, 0, qVarArr3, 0, qVarArr2.length);
        System.arraycopy(qVarArr, 0, qVarArr3, qVarArr2.length, qVarArr.length);
        this.f9510d = qVarArr3;
    }

    public String toString() {
        return this.f9507a;
    }
}
