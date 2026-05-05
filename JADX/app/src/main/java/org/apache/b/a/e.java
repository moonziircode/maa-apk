package org.apache.b.a;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
class e implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18232a;

    @Override // org.apache.b.a.s
    public boolean a(String str) {
        return true;
    }

    public e() {
        this.f18232a = null;
    }

    public e(String str) {
        this.f18232a = str;
    }

    @Override // org.apache.b.a.s
    public ByteBuffer b(String str) throws IOException {
        String str2 = this.f18232a;
        if (str2 == null) {
            return ByteBuffer.wrap(str.getBytes());
        }
        return ByteBuffer.wrap(str.getBytes(str2));
    }

    @Override // org.apache.b.a.s
    public String a(byte[] bArr) throws IOException {
        if (this.f18232a == null) {
            return new String(bArr);
        }
        return new String(bArr, this.f18232a);
    }
}
