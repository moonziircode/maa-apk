package org.apache.b.a;

import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final z f18237a = new z(51966);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final z f18238b = new z(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f18239c = new byte[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final g f18240d = new g();

    @Override // org.apache.b.a.v
    public z a() {
        return f18237a;
    }

    @Override // org.apache.b.a.v
    public z f() {
        return f18238b;
    }

    @Override // org.apache.b.a.v
    public z d() {
        return f18238b;
    }

    @Override // org.apache.b.a.v
    public byte[] e() {
        return f18239c;
    }

    @Override // org.apache.b.a.v
    public byte[] c() {
        return f18239c;
    }

    @Override // org.apache.b.a.v
    public void a(byte[] bArr, int i, int i2) throws ZipException {
        if (i2 != 0) {
            throw new ZipException("JarMarker doesn't expect any data");
        }
    }
}
