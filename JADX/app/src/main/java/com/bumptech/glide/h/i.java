package com.bumptech.glide.h;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class<?> f3908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Class<?> f3909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Class<?> f3910c;

    public i() {
    }

    public i(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        a(cls, cls2, cls3);
    }

    public void a(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        this.f3908a = cls;
        this.f3909b = cls2;
        this.f3910c = cls3;
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f3908a + ", second=" + this.f3909b + '}';
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return this.f3908a.equals(iVar.f3908a) && this.f3909b.equals(iVar.f3909b) && k.a(this.f3910c, iVar.f3910c);
    }

    public int hashCode() {
        int iHashCode = ((this.f3908a.hashCode() * 31) + this.f3909b.hashCode()) * 31;
        Class<?> cls = this.f3910c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }
}
