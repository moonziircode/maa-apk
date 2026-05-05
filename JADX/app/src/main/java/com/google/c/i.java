package com.google.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9496b;

    public abstract byte[] a();

    public abstract byte[] a(int i, byte[] bArr);

    public boolean b() {
        return false;
    }

    protected i(int i, int i2) {
        this.f9495a = i;
        this.f9496b = i2;
    }

    public final int e() {
        return this.f9495a;
    }

    public final int f() {
        return this.f9496b;
    }

    public i c() {
        return new h(this);
    }

    public i d() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    public final String toString() {
        int i = this.f9495a;
        byte[] bArrA = new byte[i];
        StringBuilder sb = new StringBuilder(this.f9496b * (i + 1));
        for (int i2 = 0; i2 < this.f9496b; i2++) {
            bArrA = a(i2, bArrA);
            for (int i3 = 0; i3 < this.f9495a; i3++) {
                int i4 = bArrA[i3] & 255;
                sb.append(i4 < 64 ? '#' : i4 < 128 ? '+' : i4 < 192 ? '.' : ' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
