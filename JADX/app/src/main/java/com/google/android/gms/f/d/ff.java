package com.google.android.gms.f.d;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ff {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected volatile int f5585b = -1;

    public static final void a(ff ffVar, byte[] bArr, int i, int i2) {
        try {
            ey eyVarA = ey.a(bArr, 0, i2);
            ffVar.a(eyVarA);
            eyVarA.a();
        } catch (IOException e) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    protected int a() {
        return 0;
    }

    public void a(ey eyVar) throws IOException {
    }

    @Override // 
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public ff clone() throws CloneNotSupportedException {
        return (ff) super.clone();
    }

    public final int d() {
        int iA = a();
        this.f5585b = iA;
        return iA;
    }

    public String toString() {
        return fh.a(this);
    }
}
