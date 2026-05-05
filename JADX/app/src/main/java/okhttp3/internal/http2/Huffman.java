package okhttp3.internal.http2;

import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.collections.d;
import kotlin.jvm.internal.j;
import net.sqlcipher.database.SQLiteDatabase;
import okhttp3.internal.b;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: renamed from: okhttp3.internal.g.k, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002J\u001e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0017R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lokhttp3/internal/http2/Huffman;", BuildConfig.FLAVOR, "()V", "CODES", BuildConfig.FLAVOR, "CODE_BIT_COUNTS", BuildConfig.FLAVOR, "root", "Lokhttp3/internal/http2/Huffman$Node;", "addCode", BuildConfig.FLAVOR, "symbol", BuildConfig.FLAVOR, "code", "codeBitCount", "decode", "source", "Lokio/BufferedSource;", "byteCount", BuildConfig.FLAVOR, "sink", "Lokio/BufferedSink;", "encode", "Lokio/ByteString;", "encodedLength", "bytes", "Node", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class Huffman {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Huffman f18051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f18052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f18053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a f18054d;

    static {
        Huffman huffman = new Huffman();
        f18051a = huffman;
        f18052b = new int[]{8184, 8388568, 268435426, 268435427, 268435428, 268435429, 268435430, 268435431, 268435432, 16777194, 1073741820, 268435433, 268435434, 1073741821, 268435435, 268435436, 268435437, 268435438, 268435439, 268435440, 268435441, 268435442, 1073741822, 268435443, 268435444, 268435445, 268435446, 268435447, 268435448, 268435449, 268435450, 268435451, 20, 1016, 1017, 4090, 8185, 21, 248, 2042, 1018, 1019, 249, 2043, SQLiteDatabase.MAX_SQL_CACHE_SIZE, 22, 23, 24, 0, 1, 2, 25, 26, 27, 28, 29, 30, 31, 92, 251, 32764, 32, 4091, 1020, 8186, 33, 93, 94, 95, 96, 97, 98, 99, 100, R.styleable.AppCompatTheme_textAppearanceListItem, R.styleable.AppCompatTheme_textAppearanceListItemSecondary, R.styleable.AppCompatTheme_textAppearanceListItemSmall, R.styleable.AppCompatTheme_textAppearancePopupMenuHeader, R.styleable.AppCompatTheme_textAppearanceSearchResultSubtitle, R.styleable.AppCompatTheme_textAppearanceSearchResultTitle, R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu, R.styleable.AppCompatTheme_textColorAlertDialogListItem, R.styleable.AppCompatTheme_textColorSearchUrl, R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, R.styleable.AppCompatTheme_toolbarStyle, R.styleable.AppCompatTheme_tooltipForegroundColor, R.styleable.AppCompatTheme_tooltipFrameBackground, R.styleable.AppCompatTheme_viewInflaterClass, 252, R.styleable.AppCompatTheme_windowActionBar, 253, 8187, 524272, 8188, 16380, 34, 32765, 3, 35, 4, 36, 5, 37, 38, 39, 6, R.styleable.AppCompatTheme_windowActionBarOverlay, R.styleable.AppCompatTheme_windowActionModeOverlay, 40, 41, 42, 7, 43, R.styleable.AppCompatTheme_windowFixedHeightMajor, 44, 8, 9, 45, R.styleable.AppCompatTheme_windowFixedHeightMinor, R.styleable.AppCompatTheme_windowFixedWidthMajor, R.styleable.AppCompatTheme_windowFixedWidthMinor, R.styleable.AppCompatTheme_windowMinWidthMajor, R.styleable.AppCompatTheme_windowMinWidthMinor, 32766, 2044, 16381, 8189, 268435452, 1048550, 4194258, 1048551, 1048552, 4194259, 4194260, 4194261, 8388569, 4194262, 8388570, 8388571, 8388572, 8388573, 8388574, 16777195, 8388575, 16777196, 16777197, 4194263, 8388576, 16777198, 8388577, 8388578, 8388579, 8388580, 2097116, 4194264, 8388581, 4194265, 8388582, 8388583, 16777199, 4194266, 2097117, 1048553, 4194267, 4194268, 8388584, 8388585, 2097118, 8388586, 4194269, 4194270, 16777200, 2097119, 4194271, 8388587, 8388588, 2097120, 2097121, 4194272, 2097122, 8388589, 4194273, 8388590, 8388591, 1048554, 4194274, 4194275, 4194276, 8388592, 4194277, 4194278, 8388593, 67108832, 67108833, 1048555, 524273, 4194279, 8388594, 4194280, 33554412, 67108834, 67108835, 67108836, 134217694, 134217695, 67108837, 16777201, 33554413, 524274, 2097123, 67108838, 134217696, 134217697, 67108839, 134217698, 16777202, 2097124, 2097125, 67108840, 67108841, 268435453, 134217699, 134217700, 134217701, 1048556, 16777203, 1048557, 2097126, 4194281, 2097127, 2097128, 8388595, 4194282, 4194283, 33554414, 33554415, 16777204, 16777205, 67108842, 8388596, 67108843, 134217702, 67108844, 67108845, 134217703, 134217704, 134217705, 134217706, 134217707, 268435454, 134217708, 134217709, 134217710, 134217711, 134217712, 67108846};
        byte[] bArr = {13, 23, 28, 28, 28, 28, 28, 28, 28, 24, 30, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 28, 6, 10, 10, 12, 13, 6, 8, 11, 10, 10, 8, 11, 8, 6, 6, 6, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 8, 15, 6, 12, 10, 13, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 7, 8, 13, 19, 13, 14, 6, 15, 5, 6, 5, 6, 5, 6, 6, 6, 5, 7, 7, 6, 6, 6, 5, 6, 7, 6, 5, 5, 6, 7, 7, 7, 7, 7, 15, 11, 14, 13, 28, 20, 22, 20, 20, 22, 22, 22, 23, 22, 23, 23, 23, 23, 23, 24, 23, 24, 24, 22, 23, 24, 23, 23, 23, 23, 21, 22, 23, 22, 23, 23, 24, 22, 21, 20, 22, 22, 23, 23, 21, 23, 22, 22, 24, 21, 22, 23, 23, 21, 21, 22, 21, 23, 22, 23, 23, 20, 22, 22, 22, 23, 22, 22, 23, 26, 26, 20, 19, 22, 23, 22, 25, 26, 26, 26, 27, 27, 26, 24, 25, 19, 21, 26, 27, 27, 26, 27, 24, 21, 21, 26, 26, 28, 27, 27, 27, 20, 24, 20, 21, 22, 21, 21, 23, 22, 22, 25, 25, 24, 24, 26, 23, 26, 27, 26, 26, 27, 27, 27, 27, 27, 28, 27, 27, 27, 27, 27, 26};
        f18053c = bArr;
        f18054d = new a();
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            huffman.a(i, f18052b[i], f18053c[i]);
        }
    }

    private Huffman() {
    }

    public final void a(ByteString byteString, BufferedSink bufferedSink) throws IOException {
        j.d(byteString, "source");
        j.d(bufferedSink, "sink");
        int iJ = byteString.j();
        long j = 0;
        int i = 0;
        for (int i2 = 0; i2 < iJ; i2++) {
            int iA = b.a(byteString.c(i2), 255);
            int i3 = f18052b[iA];
            byte b2 = f18053c[iA];
            j = (j << b2) | ((long) i3);
            i += b2;
            while (i >= 8) {
                i -= 8;
                bufferedSink.c((int) (j >> i));
            }
        }
        if (i > 0) {
            bufferedSink.c((int) ((j << (8 - i)) | (255 >>> i)));
        }
    }

    public final int a(ByteString byteString) {
        j.d(byteString, "bytes");
        int iJ = byteString.j();
        long j = 0;
        for (int i = 0; i < iJ; i++) {
            j += (long) f18053c[b.a(byteString.c(i), 255)];
        }
        return (int) ((j + ((long) 7)) >> 3);
    }

    public final void a(BufferedSource bufferedSource, long j, BufferedSink bufferedSink) throws IOException {
        j.d(bufferedSource, "source");
        j.d(bufferedSink, "sink");
        a aVar = f18054d;
        int iA = 0;
        int f18057c = 0;
        for (long j2 = 0; j2 < j; j2++) {
            iA = (iA << 8) | b.a(bufferedSource.k(), 255);
            f18057c += 8;
            while (f18057c >= 8) {
                int i = f18057c - 8;
                a[] f18055a = aVar.getF18055a();
                j.a(f18055a);
                aVar = f18055a[(iA >>> i) & 255];
                j.a(aVar);
                if (aVar.getF18055a() == null) {
                    bufferedSink.c(aVar.getF18056b());
                    f18057c -= aVar.getF18057c();
                    aVar = f18054d;
                } else {
                    f18057c = i;
                }
            }
        }
        while (f18057c > 0) {
            a[] f18055a2 = aVar.getF18055a();
            j.a(f18055a2);
            a aVar2 = f18055a2[(iA << (8 - f18057c)) & 255];
            j.a(aVar2);
            if (aVar2.getF18055a() != null || aVar2.getF18057c() > f18057c) {
                return;
            }
            bufferedSink.c(aVar2.getF18056b());
            f18057c -= aVar2.getF18057c();
            aVar = f18054d;
        }
    }

    private final void a(int i, int i2, int i3) {
        a aVar = new a(i, i3);
        a aVar2 = f18054d;
        while (i3 > 8) {
            i3 -= 8;
            int i4 = (i2 >>> i3) & 255;
            a[] f18055a = aVar2.getF18055a();
            j.a(f18055a);
            a aVar3 = f18055a[i4];
            if (aVar3 == null) {
                aVar3 = new a();
                f18055a[i4] = aVar3;
            }
            aVar2 = aVar3;
        }
        int i5 = 8 - i3;
        int i6 = (i2 << i5) & 255;
        a[] f18055a2 = aVar2.getF18055a();
        j.a(f18055a2);
        d.a(f18055a2, aVar, i6, (1 << i5) + i6);
    }

    /* JADX INFO: renamed from: okhttp3.internal.g.k$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006R\u001d\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lokhttp3/internal/http2/Huffman$Node;", BuildConfig.FLAVOR, "()V", "symbol", BuildConfig.FLAVOR, "bits", "(II)V", "children", BuildConfig.FLAVOR, "getChildren", "()[Lokhttp3/internal/http2/Huffman$Node;", "[Lokhttp3/internal/http2/Huffman$Node;", "getSymbol", "()I", "terminalBitCount", "getTerminalBitCount", "okhttp"}, k = 1, mv = {1, 4, 0})
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a[] f18055a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f18056b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f18057c;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a[] getF18055a() {
            return this.f18055a;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getF18056b() {
            return this.f18056b;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getF18057c() {
            return this.f18057c;
        }

        public a() {
            this.f18055a = new a[256];
            this.f18056b = 0;
            this.f18057c = 0;
        }

        public a(int i, int i2) {
            this.f18055a = (a[]) null;
            this.f18056b = i;
            int i3 = i2 & 7;
            this.f18057c = i3 == 0 ? 8 : i3;
        }
    }
}
