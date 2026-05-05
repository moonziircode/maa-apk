package com.bumptech.glide.b;

import android.util.Log;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f3758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f3759c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f3757a = new byte[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3760d = 0;

    public d a(ByteBuffer byteBuffer) {
        c();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f3758b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f3758b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    public void a() {
        this.f3758b = null;
        this.f3759c = null;
    }

    private void c() {
        this.f3758b = null;
        Arrays.fill(this.f3757a, (byte) 0);
        this.f3759c = new c();
        this.f3760d = 0;
    }

    public c b() {
        if (this.f3758b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (o()) {
            return this.f3759c;
        }
        h();
        if (!o()) {
            d();
            if (this.f3759c.f3755c < 0) {
                this.f3759c.f3754b = 1;
            }
        }
        return this.f3759c;
    }

    private void d() {
        a(Reader.READ_DONE);
    }

    private void a(int i) {
        boolean z = false;
        while (!z && !o() && this.f3759c.f3755c <= i) {
            int iM = m();
            if (iM == 33) {
                int iM2 = m();
                if (iM2 == 1) {
                    k();
                } else if (iM2 == 249) {
                    this.f3759c.f3756d = new b();
                    e();
                } else if (iM2 == 254) {
                    k();
                } else if (iM2 == 255) {
                    l();
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < 11; i2++) {
                        sb.append((char) this.f3757a[i2]);
                    }
                    if (sb.toString().equals("NETSCAPE2.0")) {
                        g();
                    } else {
                        k();
                    }
                } else {
                    k();
                }
            } else if (iM == 44) {
                if (this.f3759c.f3756d == null) {
                    this.f3759c.f3756d = new b();
                }
                f();
            } else if (iM != 59) {
                this.f3759c.f3754b = 1;
            } else {
                z = true;
            }
        }
    }

    private void e() {
        m();
        int iM = m();
        this.f3759c.f3756d.g = (iM & 28) >> 2;
        if (this.f3759c.f3756d.g == 0) {
            this.f3759c.f3756d.g = 1;
        }
        this.f3759c.f3756d.f = (iM & 1) != 0;
        int iN = n();
        if (iN < 2) {
            iN = 10;
        }
        this.f3759c.f3756d.i = iN * 10;
        this.f3759c.f3756d.h = m();
        m();
    }

    private void f() {
        this.f3759c.f3756d.f3749a = n();
        this.f3759c.f3756d.f3750b = n();
        this.f3759c.f3756d.f3751c = n();
        this.f3759c.f3756d.f3752d = n();
        int iM = m();
        boolean z = (iM & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iM & 7) + 1);
        this.f3759c.f3756d.e = (iM & 64) != 0;
        if (z) {
            this.f3759c.f3756d.k = b(iPow);
        } else {
            this.f3759c.f3756d.k = null;
        }
        this.f3759c.f3756d.j = this.f3758b.position();
        j();
        if (o()) {
            return;
        }
        this.f3759c.f3755c++;
        this.f3759c.e.add(this.f3759c.f3756d);
    }

    private void g() {
        do {
            l();
            byte[] bArr = this.f3757a;
            if (bArr[0] == 1) {
                this.f3759c.m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f3760d <= 0) {
                return;
            }
        } while (!o());
    }

    private void h() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) m());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.f3759c.f3754b = 1;
            return;
        }
        i();
        if (!this.f3759c.h || o()) {
            return;
        }
        c cVar = this.f3759c;
        cVar.f3753a = b(cVar.i);
        c cVar2 = this.f3759c;
        cVar2.l = cVar2.f3753a[this.f3759c.j];
    }

    private void i() {
        this.f3759c.f = n();
        this.f3759c.g = n();
        this.f3759c.h = (m() & 128) != 0;
        this.f3759c.i = (int) Math.pow(2.0d, (r0 & 7) + 1);
        this.f3759c.j = m();
        this.f3759c.k = m();
    }

    private int[] b(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.f3758b.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = i3 + 1;
                int i5 = i4 + 1;
                int i6 = i5 + 1;
                int i7 = i2 + 1;
                iArr[i2] = ((bArr[i3] & 255) << 16) | (-16777216) | ((bArr[i4] & 255) << 8) | (bArr[i5] & 255);
                i3 = i6;
                i2 = i7;
            }
        } catch (BufferUnderflowException e) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e);
            }
            this.f3759c.f3754b = 1;
        }
        return iArr;
    }

    private void j() {
        m();
        k();
    }

    private void k() {
        int iM;
        do {
            iM = m();
            this.f3758b.position(Math.min(this.f3758b.position() + iM, this.f3758b.limit()));
        } while (iM > 0);
    }

    private void l() {
        int iM = m();
        this.f3760d = iM;
        if (iM <= 0) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                i2 = this.f3760d;
                if (i >= i2) {
                    return;
                }
                i2 -= i;
                this.f3758b.get(this.f3757a, i, i2);
                i += i2;
            } catch (Exception e) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    Log.d("GifHeaderParser", "Error Reading Block n: " + i + " count: " + i2 + " blockSize: " + this.f3760d, e);
                }
                this.f3759c.f3754b = 1;
                return;
            }
        }
    }

    private int m() {
        try {
            return this.f3758b.get() & 255;
        } catch (Exception unused) {
            this.f3759c.f3754b = 1;
            return 0;
        }
    }

    private int n() {
        return this.f3758b.getShort();
    }

    private boolean o() {
        return this.f3759c.f3754b != 0;
    }
}
