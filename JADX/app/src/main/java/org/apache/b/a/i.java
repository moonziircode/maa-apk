package org.apache.b.a;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class i implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char[] f18242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<a> f18243b;

    private static final class a implements Comparable<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final char f18244a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte f18245b;

        a(byte b2, char c2) {
            this.f18245b = b2;
            this.f18244a = c2;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return this.f18244a - aVar.f18244a;
        }

        public String toString() {
            return "0x" + Integer.toHexString(this.f18244a & 65535) + "->0x" + Integer.toHexString(this.f18245b & 255);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f18244a == aVar.f18244a && this.f18245b == aVar.f18245b;
        }

        public int hashCode() {
            return this.f18244a;
        }
    }

    public i(char[] cArr) {
        char[] cArr2 = (char[]) cArr.clone();
        this.f18242a = cArr2;
        ArrayList arrayList = new ArrayList(cArr2.length);
        byte b2 = 127;
        int i = 0;
        while (true) {
            char[] cArr3 = this.f18242a;
            if (i < cArr3.length) {
                b2 = (byte) (b2 + 1);
                arrayList.add(new a(b2, cArr3[i]));
                i++;
            } else {
                Collections.sort(arrayList);
                this.f18243b = Collections.unmodifiableList(arrayList);
                return;
            }
        }
    }

    public char a(byte b2) {
        return b2 >= 0 ? (char) b2 : this.f18242a[b2 + 128];
    }

    public boolean a(char c2) {
        return (c2 >= 0 && c2 < 128) || b(c2) != null;
    }

    public boolean a(ByteBuffer byteBuffer, char c2) {
        if (c2 >= 0 && c2 < 128) {
            byteBuffer.put((byte) c2);
            return true;
        }
        a aVarB = b(c2);
        if (aVarB == null) {
            return false;
        }
        byteBuffer.put(aVarB.f18245b);
        return true;
    }

    private a b(char c2) {
        int size = this.f18243b.size();
        int i = 0;
        while (size > i) {
            int i2 = ((size - i) / 2) + i;
            a aVar = this.f18243b.get(i2);
            if (aVar.f18244a == c2) {
                return aVar;
            }
            if (aVar.f18244a < c2) {
                i = i2 + 1;
            } else {
                size = i2;
            }
        }
        if (i >= this.f18243b.size()) {
            return null;
        }
        a aVar2 = this.f18243b.get(i);
        if (aVar2.f18244a != c2) {
            return null;
        }
        return aVar2;
    }

    @Override // org.apache.b.a.s
    public boolean a(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (!a(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    @Override // org.apache.b.a.s
    public ByteBuffer b(String str) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(str.length() + 6 + ((str.length() + 1) / 2));
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (byteBufferAllocate.remaining() < 6) {
                byteBufferAllocate = t.a(byteBufferAllocate, byteBufferAllocate.position() + 6);
            }
            if (!a(byteBufferAllocate, cCharAt)) {
                t.a(byteBufferAllocate, cCharAt);
            }
        }
        byteBufferAllocate.limit(byteBufferAllocate.position());
        byteBufferAllocate.rewind();
        return byteBufferAllocate;
    }

    @Override // org.apache.b.a.s
    public String a(byte[] bArr) throws IOException {
        char[] cArr = new char[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            cArr[i] = a(bArr[i]);
        }
        return new String(cArr);
    }
}
