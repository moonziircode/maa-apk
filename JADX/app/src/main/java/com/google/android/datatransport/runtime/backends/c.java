package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class c extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.e.a f4720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.e.a f4721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f4722d;

    c(Context context, com.google.android.datatransport.runtime.e.a aVar, com.google.android.datatransport.runtime.e.a aVar2, String str) {
        Objects.requireNonNull(context, "Null applicationContext");
        this.f4719a = context;
        Objects.requireNonNull(aVar, "Null wallClock");
        this.f4720b = aVar;
        Objects.requireNonNull(aVar2, "Null monotonicClock");
        this.f4721c = aVar2;
        Objects.requireNonNull(str, "Null backendName");
        this.f4722d = str;
    }

    @Override // com.google.android.datatransport.runtime.backends.h
    public Context a() {
        return this.f4719a;
    }

    @Override // com.google.android.datatransport.runtime.backends.h
    public com.google.android.datatransport.runtime.e.a b() {
        return this.f4720b;
    }

    @Override // com.google.android.datatransport.runtime.backends.h
    public com.google.android.datatransport.runtime.e.a c() {
        return this.f4721c;
    }

    @Override // com.google.android.datatransport.runtime.backends.h
    public String d() {
        return this.f4722d;
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f4719a + ", wallClock=" + this.f4720b + ", monotonicClock=" + this.f4721c + ", backendName=" + this.f4722d + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f4719a.equals(hVar.a()) && this.f4720b.equals(hVar.b()) && this.f4721c.equals(hVar.c()) && this.f4722d.equals(hVar.d());
    }

    public int hashCode() {
        return ((((((this.f4719a.hashCode() ^ 1000003) * 1000003) ^ this.f4720b.hashCode()) * 1000003) ^ this.f4721c.hashCode()) * 1000003) ^ this.f4722d.hashCode();
    }
}
