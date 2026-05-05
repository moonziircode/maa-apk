package com.google.android.gms.f.l;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes.dex */
final class cl implements cq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cp f6425b;

    cl(int i, cp cpVar) {
        this.f6424a = i;
        this.f6425b = cpVar;
    }

    @Override // com.google.android.gms.f.l.cq
    public final int a() {
        return this.f6424a;
    }

    @Override // java.lang.annotation.Annotation
    public final Class<? extends Annotation> annotationType() {
        return cq.class;
    }

    @Override // com.google.android.gms.f.l.cq
    public final cp b() {
        return this.f6425b;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cq)) {
            return false;
        }
        cq cqVar = (cq) obj;
        return this.f6424a == cqVar.a() && this.f6425b.equals(cqVar.b());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f6424a ^ 14552422) + (this.f6425b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f6424a + "intEncoding=" + this.f6425b + ')';
    }
}
