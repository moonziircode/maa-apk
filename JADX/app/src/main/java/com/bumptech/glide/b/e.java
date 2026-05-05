package com.bumptech.glide.b;

import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.b.a;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3761a = "e";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f3762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f3763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a.InterfaceC0092a f3764d;
    private ByteBuffer e;
    private byte[] f;
    private short[] g;
    private byte[] h;
    private byte[] i;
    private byte[] j;
    private int[] k;
    private int l;
    private c m;
    private Bitmap n;
    private boolean o;
    private int p;
    private int q;
    private int r;
    private int s;
    private Boolean t;
    private Bitmap.Config u;

    public e(a.InterfaceC0092a interfaceC0092a, c cVar, ByteBuffer byteBuffer, int i) {
        this(interfaceC0092a);
        a(cVar, byteBuffer, i);
    }

    public e(a.InterfaceC0092a interfaceC0092a) {
        this.f3763c = new int[256];
        this.u = Bitmap.Config.ARGB_8888;
        this.f3764d = interfaceC0092a;
        this.m = new c();
    }

    @Override // com.bumptech.glide.b.a
    public ByteBuffer a() {
        return this.e;
    }

    @Override // com.bumptech.glide.b.a
    public void b() {
        this.l = (this.l + 1) % this.m.f3755c;
    }

    public int a(int i) {
        if (i < 0 || i >= this.m.f3755c) {
            return -1;
        }
        return this.m.e.get(i).i;
    }

    @Override // com.bumptech.glide.b.a
    public int c() {
        int i;
        if (this.m.f3755c <= 0 || (i = this.l) < 0) {
            return 0;
        }
        return a(i);
    }

    @Override // com.bumptech.glide.b.a
    public int d() {
        return this.m.f3755c;
    }

    @Override // com.bumptech.glide.b.a
    public int e() {
        return this.l;
    }

    @Override // com.bumptech.glide.b.a
    public void f() {
        this.l = -1;
    }

    @Override // com.bumptech.glide.b.a
    public int g() {
        return this.e.limit() + this.j.length + (this.k.length * 4);
    }

    @Override // com.bumptech.glide.b.a
    public synchronized Bitmap h() {
        if (this.m.f3755c <= 0 || this.l < 0) {
            String str = f3761a;
            if (Log.isLoggable(str, 3)) {
                Log.d(str, "Unable to decode frame, frameCount=" + this.m.f3755c + ", framePointer=" + this.l);
            }
            this.p = 1;
        }
        int i = this.p;
        if (i != 1 && i != 2) {
            this.p = 0;
            if (this.f == null) {
                this.f = this.f3764d.a(255);
            }
            b bVar = this.m.e.get(this.l);
            int i2 = this.l - 1;
            b bVar2 = i2 >= 0 ? this.m.e.get(i2) : null;
            int[] iArr = bVar.k != null ? bVar.k : this.m.f3753a;
            this.f3762b = iArr;
            if (iArr == null) {
                String str2 = f3761a;
                if (Log.isLoggable(str2, 3)) {
                    Log.d(str2, "No valid color table found for frame #" + this.l);
                }
                this.p = 1;
                return null;
            }
            if (bVar.f) {
                int[] iArr2 = this.f3762b;
                System.arraycopy(iArr2, 0, this.f3763c, 0, iArr2.length);
                int[] iArr3 = this.f3763c;
                this.f3762b = iArr3;
                iArr3[bVar.h] = 0;
                if (bVar.g == 2 && this.l == 0) {
                    this.t = true;
                }
            }
            return a(bVar, bVar2);
        }
        String str3 = f3761a;
        if (Log.isLoggable(str3, 3)) {
            Log.d(str3, "Unable to decode frame, status=" + this.p);
        }
        return null;
    }

    @Override // com.bumptech.glide.b.a
    public void i() {
        this.m = null;
        byte[] bArr = this.j;
        if (bArr != null) {
            this.f3764d.a(bArr);
        }
        int[] iArr = this.k;
        if (iArr != null) {
            this.f3764d.a(iArr);
        }
        Bitmap bitmap = this.n;
        if (bitmap != null) {
            this.f3764d.a(bitmap);
        }
        this.n = null;
        this.e = null;
        this.t = null;
        byte[] bArr2 = this.f;
        if (bArr2 != null) {
            this.f3764d.a(bArr2);
        }
    }

    public synchronized void a(c cVar, ByteBuffer byteBuffer, int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
        }
        int iHighestOneBit = Integer.highestOneBit(i);
        this.p = 0;
        this.m = cVar;
        this.l = -1;
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.e = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.e.order(ByteOrder.LITTLE_ENDIAN);
        this.o = false;
        Iterator<b> it = cVar.e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (it.next().g == 3) {
                this.o = true;
                break;
            }
        }
        this.q = iHighestOneBit;
        this.s = cVar.f / iHighestOneBit;
        this.r = cVar.g / iHighestOneBit;
        this.j = this.f3764d.a(cVar.f * cVar.g);
        this.k = this.f3764d.b(this.s * this.r);
    }

    @Override // com.bumptech.glide.b.a
    public void a(Bitmap.Config config) {
        if (config != Bitmap.Config.ARGB_8888 && config != Bitmap.Config.RGB_565) {
            throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
        }
        this.u = config;
    }

    private Bitmap a(b bVar, b bVar2) {
        Bitmap bitmap;
        int[] iArr = this.k;
        int i = 0;
        if (bVar2 == null) {
            Bitmap bitmap2 = this.n;
            if (bitmap2 != null) {
                this.f3764d.a(bitmap2);
            }
            this.n = null;
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && bVar2.g == 3 && this.n == null) {
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && bVar2.g > 0) {
            if (bVar2.g == 2) {
                if (!bVar.f) {
                    int i2 = this.m.l;
                    if (bVar.k == null || this.m.j != bVar.h) {
                        i = i2;
                    }
                }
                int i3 = bVar2.f3752d / this.q;
                int i4 = bVar2.f3750b / this.q;
                int i5 = bVar2.f3751c / this.q;
                int i6 = bVar2.f3749a / this.q;
                int i7 = this.s;
                int i8 = (i4 * i7) + i6;
                int i9 = (i3 * i7) + i8;
                while (i8 < i9) {
                    int i10 = i8 + i5;
                    for (int i11 = i8; i11 < i10; i11++) {
                        iArr[i11] = i;
                    }
                    i8 += this.s;
                }
            } else if (bVar2.g == 3 && (bitmap = this.n) != null) {
                int i12 = this.s;
                bitmap.getPixels(iArr, 0, i12, 0, 0, i12, this.r);
            }
        }
        c(bVar);
        if (bVar.e || this.q != 1) {
            b(bVar);
        } else {
            a(bVar);
        }
        if (this.o && (bVar.g == 0 || bVar.g == 1)) {
            if (this.n == null) {
                this.n = l();
            }
            Bitmap bitmap3 = this.n;
            int i13 = this.s;
            bitmap3.setPixels(iArr, 0, i13, 0, 0, i13, this.r);
        }
        Bitmap bitmapL = l();
        int i14 = this.s;
        bitmapL.setPixels(iArr, 0, i14, 0, 0, i14, this.r);
        return bitmapL;
    }

    private void a(b bVar) {
        b bVar2 = bVar;
        int[] iArr = this.k;
        int i = bVar2.f3752d;
        int i2 = bVar2.f3750b;
        int i3 = bVar2.f3751c;
        int i4 = bVar2.f3749a;
        boolean z = this.l == 0;
        int i5 = this.s;
        byte[] bArr = this.j;
        int[] iArr2 = this.f3762b;
        int i6 = 0;
        byte b2 = -1;
        while (i6 < i) {
            int i7 = (i6 + i2) * i5;
            int i8 = i7 + i4;
            int i9 = i8 + i3;
            int i10 = i7 + i5;
            if (i10 < i9) {
                i9 = i10;
            }
            int i11 = bVar2.f3751c * i6;
            int i12 = i8;
            while (i12 < i9) {
                byte b3 = bArr[i11];
                int i13 = i;
                int i14 = b3 & 255;
                if (i14 != b2) {
                    int i15 = iArr2[i14];
                    if (i15 != 0) {
                        iArr[i12] = i15;
                    } else {
                        b2 = b3;
                    }
                }
                i11++;
                i12++;
                i = i13;
            }
            i6++;
            bVar2 = bVar;
        }
        Boolean bool = this.t;
        this.t = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.t == null && z && b2 != -1));
    }

    private void b(b bVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int[] iArr = this.k;
        int i6 = bVar.f3752d / this.q;
        int i7 = bVar.f3750b / this.q;
        int i8 = bVar.f3751c / this.q;
        int i9 = bVar.f3749a;
        int i10 = this.q;
        int i11 = i9 / i10;
        boolean z = this.l == 0;
        int i12 = this.s;
        int i13 = this.r;
        byte[] bArr = this.j;
        int[] iArr2 = this.f3762b;
        Boolean bool = this.t;
        int i14 = 8;
        int i15 = 0;
        int i16 = 0;
        int i17 = 1;
        while (i15 < i6) {
            Boolean bool2 = bool;
            if (bVar.e) {
                if (i16 >= i6) {
                    i = i6;
                    int i18 = i17 + 1;
                    if (i18 == 2) {
                        i17 = i18;
                        i16 = 4;
                    } else if (i18 == 3) {
                        i17 = i18;
                        i16 = 2;
                        i14 = 4;
                    } else if (i18 != 4) {
                        i17 = i18;
                    } else {
                        i17 = i18;
                        i16 = 1;
                        i14 = 2;
                    }
                } else {
                    i = i6;
                }
                i2 = i16 + i14;
            } else {
                i = i6;
                i2 = i16;
                i16 = i15;
            }
            int i19 = i16 + i7;
            boolean z2 = i10 == 1;
            if (i19 < i13) {
                int i20 = i19 * i12;
                int i21 = i20 + i11;
                int i22 = i21 + i8;
                int i23 = i20 + i12;
                if (i23 < i22) {
                    i22 = i23;
                }
                i3 = i2;
                int i24 = i15 * i10 * bVar.f3751c;
                if (z2) {
                    int i25 = i21;
                    while (i25 < i22) {
                        int i26 = i7;
                        int i27 = iArr2[bArr[i24] & 255];
                        if (i27 != 0) {
                            iArr[i25] = i27;
                        } else if (z && bool2 == null) {
                            bool2 = true;
                        }
                        i24 += i10;
                        i25++;
                        i7 = i26;
                    }
                } else {
                    i5 = i7;
                    int i28 = ((i22 - i21) * i10) + i24;
                    int i29 = i21;
                    while (true) {
                        i4 = i8;
                        if (i29 < i22) {
                            int iA = a(i24, i28, bVar.f3751c);
                            if (iA != 0) {
                                iArr[i29] = iA;
                            } else if (z && bool2 == null) {
                                bool2 = true;
                            }
                            i24 += i10;
                            i29++;
                            i8 = i4;
                        }
                    }
                    bool = bool2;
                    i15++;
                    i7 = i5;
                    i8 = i4;
                    i6 = i;
                    i16 = i3;
                }
            } else {
                i3 = i2;
            }
            i5 = i7;
            i4 = i8;
            bool = bool2;
            i15++;
            i7 = i5;
            i8 = i4;
            i6 = i;
            i16 = i3;
        }
        Boolean bool3 = bool;
        if (this.t == null) {
            this.t = Boolean.valueOf(bool3 == null ? false : bool3.booleanValue());
        }
    }

    private int a(int i, int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = i; i9 < this.q + i; i9++) {
            byte[] bArr = this.j;
            if (i9 >= bArr.length || i9 >= i2) {
                break;
            }
            int i10 = this.f3762b[bArr[i9] & 255];
            if (i10 != 0) {
                i4 += (i10 >> 24) & 255;
                i5 += (i10 >> 16) & 255;
                i6 += (i10 >> 8) & 255;
                i7 += i10 & 255;
                i8++;
            }
        }
        int i11 = i + i3;
        for (int i12 = i11; i12 < this.q + i11; i12++) {
            byte[] bArr2 = this.j;
            if (i12 >= bArr2.length || i12 >= i2) {
                break;
            }
            int i13 = this.f3762b[bArr2[i12] & 255];
            if (i13 != 0) {
                i4 += (i13 >> 24) & 255;
                i5 += (i13 >> 16) & 255;
                i6 += (i13 >> 8) & 255;
                i7 += i13 & 255;
                i8++;
            }
        }
        if (i8 == 0) {
            return 0;
        }
        return ((i4 / i8) << 24) | ((i5 / i8) << 16) | ((i6 / i8) << 8) | (i7 / i8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v16, types: [short] */
    /* JADX WARN: Type inference failed for: r7v18 */
    private void c(b bVar) {
        short s;
        e eVar = this;
        if (bVar != null) {
            eVar.e.position(bVar.j);
        }
        int i = bVar == null ? eVar.m.f * eVar.m.g : bVar.f3752d * bVar.f3751c;
        byte[] bArr = eVar.j;
        if (bArr == null || bArr.length < i) {
            eVar.j = eVar.f3764d.a(i);
        }
        byte[] bArr2 = eVar.j;
        if (eVar.g == null) {
            eVar.g = new short[4096];
        }
        short[] sArr = eVar.g;
        if (eVar.h == null) {
            eVar.h = new byte[4096];
        }
        byte[] bArr3 = eVar.h;
        if (eVar.i == null) {
            eVar.i = new byte[4097];
        }
        byte[] bArr4 = eVar.i;
        int iJ = j();
        int i2 = 1 << iJ;
        int i3 = i2 + 1;
        int i4 = i2 + 2;
        int i5 = iJ + 1;
        int i6 = (1 << i5) - 1;
        int i7 = 0;
        for (int i8 = 0; i8 < i2; i8++) {
            sArr[i8] = 0;
            bArr3[i8] = (byte) i8;
        }
        byte[] bArr5 = eVar.f;
        int i9 = i5;
        int i10 = i4;
        int i11 = i6;
        int iK = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = -1;
        int i17 = 0;
        int i18 = 0;
        while (true) {
            if (i7 >= i) {
                break;
            }
            if (iK == 0) {
                iK = k();
                if (iK <= 0) {
                    eVar.p = 3;
                    break;
                }
                i12 = 0;
            }
            i14 += (bArr5[i12] & 255) << i13;
            i12++;
            iK--;
            int i19 = i13 + 8;
            int i20 = i10;
            int i21 = i16;
            int i22 = i9;
            int i23 = i5;
            int i24 = i18;
            while (true) {
                if (i19 < i22) {
                    i9 = i22;
                    i10 = i20;
                    i13 = i19;
                    eVar = this;
                    i18 = i24;
                    i5 = i23;
                    i16 = i21;
                    break;
                }
                int i25 = i4;
                int i26 = i14 & i11;
                i14 >>= i22;
                i19 -= i22;
                if (i26 == i2) {
                    i11 = i6;
                    i22 = i23;
                    i20 = i25;
                    i4 = i20;
                    i21 = -1;
                } else {
                    if (i26 == i3) {
                        i13 = i19;
                        i18 = i24;
                        i10 = i20;
                        i5 = i23;
                        i4 = i25;
                        i9 = i22;
                        i16 = i21;
                        eVar = this;
                        break;
                    }
                    if (i21 == -1) {
                        bArr2[i15] = bArr3[i26];
                        i15++;
                        i7++;
                        i24 = i26;
                        i21 = i24;
                        i4 = i25;
                        i19 = i19;
                    } else {
                        if (i26 >= i20) {
                            bArr4[i17] = (byte) i24;
                            i17++;
                            s = i21;
                        } else {
                            s = i26;
                        }
                        while (s >= i2) {
                            bArr4[i17] = bArr3[s];
                            i17++;
                            s = sArr[s];
                        }
                        i24 = bArr3[s] & 255;
                        byte b2 = (byte) i24;
                        bArr2[i15] = b2;
                        while (true) {
                            i15++;
                            i7++;
                            if (i17 <= 0) {
                                break;
                            }
                            i17--;
                            bArr2[i15] = bArr4[i17];
                        }
                        byte[] bArr6 = bArr4;
                        if (i20 < 4096) {
                            sArr[i20] = (short) i21;
                            bArr3[i20] = b2;
                            i20++;
                            if ((i20 & i11) == 0 && i20 < 4096) {
                                i22++;
                                i11 += i20;
                            }
                        }
                        i21 = i26;
                        i4 = i25;
                        i19 = i19;
                        bArr4 = bArr6;
                    }
                }
            }
        }
        Arrays.fill(bArr2, i15, i, (byte) 0);
    }

    private int j() {
        return this.e.get() & 255;
    }

    private int k() {
        int iJ = j();
        if (iJ <= 0) {
            return iJ;
        }
        ByteBuffer byteBuffer = this.e;
        byteBuffer.get(this.f, 0, Math.min(iJ, byteBuffer.remaining()));
        return iJ;
    }

    private Bitmap l() {
        Boolean bool = this.t;
        Bitmap bitmapA = this.f3764d.a(this.s, this.r, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.u);
        bitmapA.setHasAlpha(true);
        return bitmapA;
    }
}
