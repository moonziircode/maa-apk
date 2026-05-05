package androidx.camera.a.a.a;

import androidx.camera.a.a.a.e;
import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f extends FilterOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f931a = "Exif\u0000\u0000".getBytes(d.f909a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ByteBuffer f934d;
    private int e;
    private int f;
    private int g;

    static final class a {
        public static boolean a(short s) {
            return (s < -64 || s > -49 || s == -60 || s == -56 || s == -52) ? false : true;
        }
    }

    public f(OutputStream outputStream, e eVar) {
        super(new BufferedOutputStream(outputStream, 65536));
        this.f933c = new byte[1];
        this.f934d = ByteBuffer.allocate(4);
        this.e = 0;
        this.f932b = eVar;
    }

    private int a(int i, byte[] bArr, int i2, int i3) {
        int iMin = Math.min(i3, i - this.f934d.position());
        this.f934d.put(bArr, i2, iMin);
        return iMin;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0106, code lost:
    
        if (r9 <= 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0108, code lost:
    
        r6.out.write(r7, r8, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x010d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return;
     */
    @Override // java.io.FilterOutputStream, java.io.OutputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void write(byte[] r7, int r8, int r9) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.a.a.a.f.write(byte[], int, int):void");
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.f933c;
        bArr[0] = (byte) (i & 255);
        write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    private void a(androidx.camera.a.a.a.a aVar) throws IOException {
        int[] iArr = new int[e.f915c.length];
        int[] iArr2 = new int[e.f915c.length];
        for (g gVar : e.f914b) {
            for (int i = 0; i < e.f915c.length; i++) {
                this.f932b.a(i).remove(gVar.f936b);
            }
        }
        if (!this.f932b.a(1).isEmpty()) {
            this.f932b.a(0).put(e.f914b[1].f936b, d.a(0L, this.f932b.a()));
        }
        if (!this.f932b.a(2).isEmpty()) {
            this.f932b.a(0).put(e.f914b[2].f936b, d.a(0L, this.f932b.a()));
        }
        if (!this.f932b.a(3).isEmpty()) {
            this.f932b.a(1).put(e.f914b[3].f936b, d.a(0L, this.f932b.a()));
        }
        for (int i2 = 0; i2 < e.f915c.length; i2++) {
            Iterator<Map.Entry<String, d>> it = this.f932b.a(i2).entrySet().iterator();
            int i3 = 0;
            while (it.hasNext()) {
                int iA = it.next().getValue().a();
                if (iA > 4) {
                    i3 += iA;
                }
            }
            iArr2[i2] = iArr2[i2] + i3;
        }
        int size = 8;
        for (int i4 = 0; i4 < e.f915c.length; i4++) {
            if (!this.f932b.a(i4).isEmpty()) {
                iArr[i4] = size;
                size += (this.f932b.a(i4).size() * 12) + 2 + 4 + iArr2[i4];
            }
        }
        int i5 = size + 8;
        if (!this.f932b.a(1).isEmpty()) {
            this.f932b.a(0).put(e.f914b[1].f936b, d.a(iArr[1], this.f932b.a()));
        }
        if (!this.f932b.a(2).isEmpty()) {
            this.f932b.a(0).put(e.f914b[2].f936b, d.a(iArr[2], this.f932b.a()));
        }
        if (!this.f932b.a(3).isEmpty()) {
            this.f932b.a(1).put(e.f914b[3].f936b, d.a(iArr[3], this.f932b.a()));
        }
        aVar.c(i5);
        aVar.write(f931a);
        aVar.a(this.f932b.a() == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        aVar.a(this.f932b.a());
        aVar.c(42);
        aVar.a(8L);
        for (int i6 = 0; i6 < e.f915c.length; i6++) {
            if (!this.f932b.a(i6).isEmpty()) {
                aVar.c(this.f932b.a(i6).size());
                int size2 = iArr[i6] + 2 + (this.f932b.a(i6).size() * 12) + 4;
                for (Map.Entry<String, d> entry : this.f932b.a(i6).entrySet()) {
                    int i7 = ((g) androidx.core.f.f.a(e.a.f919a.get(i6).get(entry.getKey()), "Tag not supported: " + entry.getKey() + ". Tag needs to be ported from ExifInterface to ExifData.")).f935a;
                    d value = entry.getValue();
                    int iA2 = value.a();
                    aVar.c(i7);
                    aVar.c(value.e);
                    aVar.b(value.f);
                    if (iA2 > 4) {
                        aVar.a(size2);
                        size2 += iA2;
                    } else {
                        aVar.write(value.h);
                        if (iA2 < 4) {
                            while (iA2 < 4) {
                                aVar.a(0);
                                iA2++;
                            }
                        }
                    }
                }
                aVar.a(0L);
                Iterator<Map.Entry<String, d>> it2 = this.f932b.a(i6).entrySet().iterator();
                while (it2.hasNext()) {
                    d value2 = it2.next().getValue();
                    if (value2.h.length > 4) {
                        aVar.write(value2.h, 0, value2.h.length);
                    }
                }
            }
        }
        aVar.a(ByteOrder.BIG_ENDIAN);
    }
}
