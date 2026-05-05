package androidx.core.graphics;

import android.graphics.Insets;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f2120a = new b(0, 0, 0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2123d;
    public final int e;

    private b(int i, int i2, int i3, int i4) {
        this.f2121b = i;
        this.f2122c = i2;
        this.f2123d = i3;
        this.e = i4;
    }

    public static b a(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return f2120a;
        }
        return new b(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.e == bVar.e && this.f2121b == bVar.f2121b && this.f2123d == bVar.f2123d && this.f2122c == bVar.f2122c;
    }

    public int hashCode() {
        return (((((this.f2121b * 31) + this.f2122c) * 31) + this.f2123d) * 31) + this.e;
    }

    public String toString() {
        return "Insets{left=" + this.f2121b + ", top=" + this.f2122c + ", right=" + this.f2123d + ", bottom=" + this.e + '}';
    }

    public static b a(Insets insets) {
        return a(insets.left, insets.top, insets.right, insets.bottom);
    }

    public Insets a() {
        return Insets.of(this.f2121b, this.f2122c, this.f2123d, this.e);
    }
}
