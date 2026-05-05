package com.google.android.gms.f.g;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes.dex */
final class aa implements af {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ae f5733b;

    aa(int i, ae aeVar) {
        this.f5732a = i;
        this.f5733b = aeVar;
    }

    @Override // com.google.android.gms.f.g.af
    public final int a() {
        return this.f5732a;
    }

    @Override // java.lang.annotation.Annotation
    public final Class<? extends Annotation> annotationType() {
        return af.class;
    }

    @Override // com.google.android.gms.f.g.af
    public final ae b() {
        return this.f5733b;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof af)) {
            return false;
        }
        af afVar = (af) obj;
        return this.f5732a == afVar.a() && this.f5733b.equals(afVar.b());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f5732a ^ 14552422) + (this.f5733b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f5732a + "intEncoding=" + this.f5733b + ')';
    }
}
