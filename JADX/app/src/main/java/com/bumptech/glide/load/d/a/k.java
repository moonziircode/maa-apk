package com.bumptech.glide.load.d.a;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class k implements ImageHeaderParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final byte[] f4308a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f4309b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    private static int a(int i, int i2) {
        return i + 2 + (i2 * 12);
    }

    private static boolean a(int i) {
        return (i & 65496) == 65496 || i == 19789 || i == 18761;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public ImageHeaderParser.ImageType a(InputStream inputStream) throws IOException {
        return a(new d((InputStream) com.bumptech.glide.h.j.a(inputStream)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public ImageHeaderParser.ImageType a(ByteBuffer byteBuffer) throws IOException {
        return a(new a((ByteBuffer) com.bumptech.glide.h.j.a(byteBuffer)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int a(InputStream inputStream, com.bumptech.glide.load.b.a.b bVar) throws IOException {
        return a(new d((InputStream) com.bumptech.glide.h.j.a(inputStream)), (com.bumptech.glide.load.b.a.b) com.bumptech.glide.h.j.a(bVar));
    }

    private ImageHeaderParser.ImageType a(c cVar) throws IOException {
        try {
            int iB = cVar.b();
            if (iB == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int iA = (iB << 8) | cVar.a();
            if (iA == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int iA2 = (iA << 8) | cVar.a();
            if (iA2 == -1991225785) {
                cVar.a(21L);
                try {
                    return cVar.a() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (c.a unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            }
            if (iA2 != 1380533830) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            cVar.a(4L);
            if (((cVar.b() << 16) | cVar.b()) != 1464156752) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int iB2 = (cVar.b() << 16) | cVar.b();
            if ((iB2 & (-256)) != 1448097792) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int i = iB2 & 255;
            if (i == 88) {
                cVar.a(4L);
                return (cVar.a() & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
            }
            if (i == 76) {
                cVar.a(4L);
                return (cVar.a() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
            }
            return ImageHeaderParser.ImageType.WEBP;
        } catch (c.a unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    private int a(c cVar, com.bumptech.glide.load.b.a.b bVar) throws IOException {
        try {
            int iB = cVar.b();
            if (!a(iB)) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + iB);
                }
                return -1;
            }
            int iB2 = b(cVar);
            if (iB2 == -1) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
                }
                return -1;
            }
            byte[] bArr = (byte[]) bVar.a(iB2, byte[].class);
            try {
                return a(cVar, bArr, iB2);
            } finally {
                bVar.a(bArr);
            }
        } catch (c.a unused) {
            return -1;
        }
    }

    private int a(c cVar, byte[] bArr, int i) throws IOException {
        int iA = cVar.a(bArr, i);
        if (iA != i) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i + ", actually read: " + iA);
            }
            return -1;
        }
        if (a(bArr, i)) {
            return a(new b(bArr, i));
        }
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
        }
        return -1;
    }

    private boolean a(byte[] bArr, int i) {
        boolean z = bArr != null && i > f4308a.length;
        if (z) {
            int i2 = 0;
            while (true) {
                byte[] bArr2 = f4308a;
                if (i2 >= bArr2.length) {
                    break;
                }
                if (bArr[i2] != bArr2[i2]) {
                    return false;
                }
                i2++;
            }
        }
        return z;
    }

    private int b(c cVar) throws IOException {
        short sA;
        int iB;
        long j;
        long jA;
        do {
            short sA2 = cVar.a();
            if (sA2 != 255) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Unknown segmentId=" + ((int) sA2));
                }
                return -1;
            }
            sA = cVar.a();
            if (sA == 218) {
                return -1;
            }
            if (sA == 217) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            iB = cVar.b() - 2;
            if (sA == 225) {
                return iB;
            }
            j = iB;
            jA = cVar.a(j);
        } while (jA == j);
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to skip enough data, type: " + ((int) sA) + ", wanted to skip: " + iB + ", but actually skipped: " + jA);
        }
        return -1;
    }

    private static int a(b bVar) {
        ByteOrder byteOrder;
        short sB = bVar.b(6);
        if (sB == 18761) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else {
            if (sB != 19789 && Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unknown endianness = " + ((int) sB));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        bVar.a(byteOrder);
        int iA = bVar.a(10) + 6;
        short sB2 = bVar.b(iA);
        for (int i = 0; i < sB2; i++) {
            int iA2 = a(iA, i);
            short sB3 = bVar.b(iA2);
            if (sB3 == 274) {
                short sB4 = bVar.b(iA2 + 2);
                if (sB4 < 1 || sB4 > 12) {
                    if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        Log.d("DfltImageHeaderParser", "Got invalid format code = " + ((int) sB4));
                    }
                } else {
                    int iA3 = bVar.a(iA2 + 4);
                    if (iA3 < 0) {
                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Negative tiff component count");
                        }
                    } else {
                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got tagIndex=" + i + " tagType=" + ((int) sB3) + " formatCode=" + ((int) sB4) + " componentCount=" + iA3);
                        }
                        int i2 = iA3 + f4309b[sB4];
                        if (i2 > 4) {
                            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                Log.d("DfltImageHeaderParser", "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) sB4));
                            }
                        } else {
                            int i3 = iA2 + 8;
                            if (i3 < 0 || i3 > bVar.a()) {
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Illegal tagValueOffset=" + i3 + " tagType=" + ((int) sB3));
                                }
                            } else if (i2 < 0 || i2 + i3 > bVar.a()) {
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Illegal number of bytes for TI tag data tagType=" + ((int) sB3));
                                }
                            } else {
                                return bVar.b(i3);
                            }
                        }
                    }
                }
            }
        }
        return -1;
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f4311a;

        b(byte[] bArr, int i) {
            this.f4311a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }

        void a(ByteOrder byteOrder) {
            this.f4311a.order(byteOrder);
        }

        int a() {
            return this.f4311a.remaining();
        }

        int a(int i) {
            if (a(i, 4)) {
                return this.f4311a.getInt(i);
            }
            return -1;
        }

        short b(int i) {
            if (a(i, 2)) {
                return this.f4311a.getShort(i);
            }
            return (short) -1;
        }

        private boolean a(int i, int i2) {
            return this.f4311a.remaining() - i >= i2;
        }
    }

    private interface c {
        int a(byte[] bArr, int i) throws IOException;

        long a(long j) throws IOException;

        short a() throws IOException;

        int b() throws IOException;

        public static final class a extends IOException {
            a() {
                super("Unexpectedly reached end of a file");
            }
        }
    }

    private static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f4310a;

        a(ByteBuffer byteBuffer) {
            this.f4310a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.load.d.a.k.c
        public short a() throws c.a {
            if (this.f4310a.remaining() < 1) {
                throw new c.a();
            }
            return (short) (this.f4310a.get() & 255);
        }

        @Override // com.bumptech.glide.load.d.a.k.c
        public int b() throws c.a {
            return (a() << 8) | a();
        }

        @Override // com.bumptech.glide.load.d.a.k.c
        public int a(byte[] bArr, int i) {
            int iMin = Math.min(i, this.f4310a.remaining());
            if (iMin == 0) {
                return -1;
            }
            this.f4310a.get(bArr, 0, iMin);
            return iMin;
        }

        @Override // com.bumptech.glide.load.d.a.k.c
        public long a(long j) {
            int iMin = (int) Math.min(this.f4310a.remaining(), j);
            ByteBuffer byteBuffer = this.f4310a;
            byteBuffer.position(byteBuffer.position() + iMin);
            return iMin;
        }
    }

    private static final class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InputStream f4312a;

        d(InputStream inputStream) {
            this.f4312a = inputStream;
        }

        @Override // com.bumptech.glide.load.d.a.k.c
        public short a() throws IOException {
            int i = this.f4312a.read();
            if (i != -1) {
                return (short) i;
            }
            throw new c.a();
        }

        @Override // com.bumptech.glide.load.d.a.k.c
        public int b() throws IOException {
            return (a() << 8) | a();
        }

        @Override // com.bumptech.glide.load.d.a.k.c
        public int a(byte[] bArr, int i) throws IOException {
            int i2 = 0;
            int i3 = 0;
            while (i2 < i && (i3 = this.f4312a.read(bArr, i2, i - i2)) != -1) {
                i2 += i3;
            }
            if (i2 == 0 && i3 == -1) {
                throw new c.a();
            }
            return i2;
        }

        @Override // com.bumptech.glide.load.d.a.k.c
        public long a(long j) throws IOException {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long jSkip = this.f4312a.skip(j2);
                if (jSkip <= 0) {
                    if (this.f4312a.read() == -1) {
                        break;
                    }
                    jSkip = 1;
                }
                j2 -= jSkip;
            }
            return j - j2;
        }
    }
}
