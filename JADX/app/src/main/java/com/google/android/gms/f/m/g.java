package com.google.android.gms.f.m;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes.dex */
final class g implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f7289b;

    g(int i, k kVar) {
        this.f7288a = i;
        this.f7289b = kVar;
    }

    @Override // com.google.android.gms.f.m.l
    public final int a() {
        return this.f7288a;
    }

    @Override // java.lang.annotation.Annotation
    public final Class<? extends Annotation> annotationType() {
        return l.class;
    }

    @Override // com.google.android.gms.f.m.l
    public final k b() {
        return this.f7289b;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f7288a == lVar.a() && this.f7289b.equals(lVar.b());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f7288a ^ 14552422) + (this.f7289b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f7288a + "intEncoding=" + this.f7289b + ')';
    }
}
