package com.journeyapps.barcodescanner;

/* JADX INFO: loaded from: classes2.dex */
public class o implements Comparable<o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11056b;

    public o(int i, int i2) {
        this.f11055a = i;
        this.f11056b = i2;
    }

    public o a() {
        return new o(this.f11056b, this.f11055a);
    }

    public o a(o oVar) {
        int i = this.f11055a;
        int i2 = oVar.f11056b;
        int i3 = i * i2;
        int i4 = oVar.f11055a;
        int i5 = this.f11056b;
        if (i3 >= i4 * i5) {
            return new o(i4, (i5 * i4) / i);
        }
        return new o((i * i2) / i5, i2);
    }

    public o b(o oVar) {
        int i = this.f11055a;
        int i2 = oVar.f11056b;
        int i3 = i * i2;
        int i4 = oVar.f11055a;
        int i5 = this.f11056b;
        if (i3 <= i4 * i5) {
            return new o(i4, (i5 * i4) / i);
        }
        return new o((i * i2) / i5, i2);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(o oVar) {
        int i = this.f11056b * this.f11055a;
        int i2 = oVar.f11056b * oVar.f11055a;
        if (i2 < i) {
            return 1;
        }
        return i2 > i ? -1 : 0;
    }

    public String toString() {
        return this.f11055a + "x" + this.f11056b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        return this.f11055a == oVar.f11055a && this.f11056b == oVar.f11056b;
    }

    public int hashCode() {
        return (this.f11055a * 31) + this.f11056b;
    }
}
