package com.google.c.f.a.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.c.f.a.b f9320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.c.f.a.b f9321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.c.f.a.c f9322c;

    b(com.google.c.f.a.b bVar, com.google.c.f.a.b bVar2, com.google.c.f.a.c cVar) {
        this.f9320a = bVar;
        this.f9321b = bVar2;
        this.f9322c = cVar;
    }

    com.google.c.f.a.b a() {
        return this.f9320a;
    }

    com.google.c.f.a.b b() {
        return this.f9321b;
    }

    com.google.c.f.a.c c() {
        return this.f9322c;
    }

    boolean d() {
        return this.f9321b == null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ ");
        sb.append(this.f9320a);
        sb.append(" , ");
        sb.append(this.f9321b);
        sb.append(" : ");
        com.google.c.f.a.c cVar = this.f9322c;
        sb.append(cVar == null ? "null" : Integer.valueOf(cVar.a()));
        sb.append(" ]");
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Objects.equals(this.f9320a, bVar.f9320a) && Objects.equals(this.f9321b, bVar.f9321b) && Objects.equals(this.f9322c, bVar.f9322c);
    }

    public int hashCode() {
        return (Objects.hashCode(this.f9320a) ^ Objects.hashCode(this.f9321b)) ^ Objects.hashCode(this.f9322c);
    }
}
