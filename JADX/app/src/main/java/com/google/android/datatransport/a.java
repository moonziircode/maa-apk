package com.google.android.datatransport;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class a<T> extends c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f4598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f4599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f4600c;

    a(Integer num, T t, d dVar) {
        this.f4598a = num;
        Objects.requireNonNull(t, "Null payload");
        this.f4599b = t;
        Objects.requireNonNull(dVar, "Null priority");
        this.f4600c = dVar;
    }

    @Override // com.google.android.datatransport.c
    public Integer a() {
        return this.f4598a;
    }

    @Override // com.google.android.datatransport.c
    public T b() {
        return this.f4599b;
    }

    @Override // com.google.android.datatransport.c
    public d c() {
        return this.f4600c;
    }

    public String toString() {
        return "Event{code=" + this.f4598a + ", payload=" + this.f4599b + ", priority=" + this.f4600c + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        Integer num = this.f4598a;
        if (num != null ? num.equals(cVar.a()) : cVar.a() == null) {
            if (this.f4599b.equals(cVar.b()) && this.f4600c.equals(cVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f4598a;
        return (((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f4599b.hashCode()) * 1000003) ^ this.f4600c.hashCode();
    }
}
