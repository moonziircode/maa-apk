package com.github.gcacace.signaturepad.a;

/* JADX INFO: loaded from: classes.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Integer f4587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Integer f4588b;

    public e(f fVar) {
        this.f4587a = Integer.valueOf(Math.round(fVar.f4589a));
        this.f4588b = Integer.valueOf(Math.round(fVar.f4590b));
    }

    public e(int i, int i2) {
        this.f4587a = Integer.valueOf(i);
        this.f4588b = Integer.valueOf(i2);
    }

    public String a() {
        return this.f4587a + "," + this.f4588b;
    }

    public String a(e eVar) {
        return new e(this.f4587a.intValue() - eVar.f4587a.intValue(), this.f4588b.intValue() - eVar.f4588b.intValue()).toString();
    }

    public String toString() {
        return a();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f4587a.equals(eVar.f4587a)) {
            return this.f4588b.equals(eVar.f4588b);
        }
        return false;
    }

    public int hashCode() {
        return (this.f4587a.hashCode() * 31) + this.f4588b.hashCode();
    }
}
