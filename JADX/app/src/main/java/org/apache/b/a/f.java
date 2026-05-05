package org.apache.b.a;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f18233a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f18234b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f18235c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f18236d = false;

    public boolean a() {
        return this.f18233a;
    }

    public void a(boolean z) {
        this.f18233a = z;
    }

    public void b(boolean z) {
        this.f18234b = z;
    }

    public boolean b() {
        return this.f18235c;
    }

    public void c(boolean z) {
        this.f18235c = z;
    }

    public void d(boolean z) {
        this.f18236d = z;
        if (z) {
            c(true);
        }
    }

    public void a(byte[] bArr, int i) {
        z.a((this.f18234b ? 8 : 0) | (this.f18233a ? RecyclerView.f.FLAG_MOVED : 0) | (this.f18235c ? 1 : 0) | (this.f18236d ? 64 : 0), bArr, i);
    }

    public static f b(byte[] bArr, int i) {
        int iA = z.a(bArr, i);
        f fVar = new f();
        fVar.b((iA & 8) != 0);
        fVar.a((iA & RecyclerView.f.FLAG_MOVED) != 0);
        fVar.d((iA & 64) != 0);
        fVar.c((iA & 1) != 0);
        return fVar;
    }

    public int hashCode() {
        return (((((((this.f18235c ? 1 : 0) * 17) + (this.f18236d ? 1 : 0)) * 13) + (this.f18233a ? 1 : 0)) * 7) + (this.f18234b ? 1 : 0)) * 3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return fVar.f18235c == this.f18235c && fVar.f18236d == this.f18236d && fVar.f18233a == this.f18233a && fVar.f18234b == this.f18234b;
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("GeneralPurposeBit is not Cloneable?", e);
        }
    }
}
