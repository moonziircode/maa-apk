package com.google.android.gms.f.d;

/* JADX INFO: loaded from: classes.dex */
public final class fc implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final fd f5575a = new fd();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f5577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private fd[] f5578d;
    private int e;

    fc() {
        this(10);
    }

    private fc(int i) {
        this.f5576b = false;
        int i2 = i << 2;
        int i3 = 4;
        while (true) {
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (i2 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 4;
        this.f5577c = new int[i5];
        this.f5578d = new fd[i5];
        this.e = 0;
    }

    final int a() {
        return this.e;
    }

    final fd a(int i) {
        return this.f5578d[i];
    }

    public final boolean b() {
        return this.e == 0;
    }

    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        int i = this.e;
        fc fcVar = new fc(i);
        System.arraycopy(this.f5577c, 0, fcVar.f5577c, 0, i);
        for (int i2 = 0; i2 < i; i2++) {
            fd[] fdVarArr = this.f5578d;
            if (fdVarArr[i2] != null) {
                fcVar.f5578d[i2] = (fd) fdVarArr[i2].clone();
            }
        }
        fcVar.e = i;
        return fcVar;
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fc)) {
            return false;
        }
        fc fcVar = (fc) obj;
        int i = this.e;
        if (i != fcVar.e) {
            return false;
        }
        int[] iArr = this.f5577c;
        int[] iArr2 = fcVar.f5577c;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                z = true;
                break;
            }
            if (iArr[i2] != iArr2[i2]) {
                z = false;
                break;
            }
            i2++;
        }
        if (z) {
            fd[] fdVarArr = this.f5578d;
            fd[] fdVarArr2 = fcVar.f5578d;
            int i3 = this.e;
            int i4 = 0;
            while (true) {
                if (i4 >= i3) {
                    z2 = true;
                    break;
                }
                if (!fdVarArr[i4].equals(fdVarArr2[i4])) {
                    z2 = false;
                    break;
                }
                i4++;
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 17;
        for (int i = 0; i < this.e; i++) {
            iHashCode = (((iHashCode * 31) + this.f5577c[i]) * 31) + this.f5578d[i].hashCode();
        }
        return iHashCode;
    }
}
