package com.google.android.gms.f.l;

import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
final class ar extends ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ at f6381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NullableDecl
    private final Object f6382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6383c;

    ar(at atVar, int i) {
        this.f6381a = atVar;
        this.f6382b = atVar.f6387b[i];
        this.f6383c = i;
    }

    private final void a() {
        int i = this.f6383c;
        if (i == -1 || i >= this.f6381a.size() || !n.a(this.f6382b, this.f6381a.f6387b[this.f6383c])) {
            this.f6383c = this.f6381a.a(this.f6382b);
        }
    }

    @Override // com.google.android.gms.f.l.ah, java.util.Map.Entry
    @NullableDecl
    public final Object getKey() {
        return this.f6382b;
    }

    @Override // com.google.android.gms.f.l.ah, java.util.Map.Entry
    @NullableDecl
    public final Object getValue() {
        Map mapB = this.f6381a.b();
        if (mapB != null) {
            return mapB.get(this.f6382b);
        }
        a();
        int i = this.f6383c;
        if (i == -1) {
            return null;
        }
        return this.f6381a.f6388c[i];
    }

    @Override // com.google.android.gms.f.l.ah, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Map mapB = this.f6381a.b();
        if (mapB != null) {
            return mapB.put(this.f6382b, obj);
        }
        a();
        int i = this.f6383c;
        if (i == -1) {
            this.f6381a.put(this.f6382b, obj);
            return null;
        }
        Object[] objArr = this.f6381a.f6388c;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }
}
