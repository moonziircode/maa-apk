package okhttp3.internal.http2;

import com.google.crypto.tink.shaded.protobuf.Reader;
import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.d;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Source;
import okio.p;

/* JADX INFO: renamed from: okhttp3.internal.g.d, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005J\u0014\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0019\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001a"}, d2 = {"Lokhttp3/internal/http2/Hpack;", BuildConfig.FLAVOR, "()V", "NAME_TO_FIRST_INDEX", BuildConfig.FLAVOR, "Lokio/ByteString;", BuildConfig.FLAVOR, "getNAME_TO_FIRST_INDEX", "()Ljava/util/Map;", "PREFIX_4_BITS", "PREFIX_5_BITS", "PREFIX_6_BITS", "PREFIX_7_BITS", "SETTINGS_HEADER_TABLE_SIZE", "SETTINGS_HEADER_TABLE_SIZE_LIMIT", "STATIC_HEADER_TABLE", BuildConfig.FLAVOR, "Lokhttp3/internal/http2/Header;", "getSTATIC_HEADER_TABLE", "()[Lokhttp3/internal/http2/Header;", "[Lokhttp3/internal/http2/Header;", "checkLowercase", "name", "nameToFirstIndex", "Reader", "Writer", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class Hpack {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hpack f17950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Header[] f17951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<ByteString, Integer> f17952c;

    static {
        Hpack hpack = new Hpack();
        f17950a = hpack;
        f17951b = new Header[]{new Header(Header.i, BuildConfig.FLAVOR), new Header(Header.f, "GET"), new Header(Header.f, "POST"), new Header(Header.g, "/"), new Header(Header.g, "/index.html"), new Header(Header.h, "http"), new Header(Header.h, "https"), new Header(Header.e, "200"), new Header(Header.e, "204"), new Header(Header.e, "206"), new Header(Header.e, "304"), new Header(Header.e, "400"), new Header(Header.e, "404"), new Header(Header.e, "500"), new Header("accept-charset", BuildConfig.FLAVOR), new Header("accept-encoding", "gzip, deflate"), new Header("accept-language", BuildConfig.FLAVOR), new Header("accept-ranges", BuildConfig.FLAVOR), new Header("accept", BuildConfig.FLAVOR), new Header("access-control-allow-origin", BuildConfig.FLAVOR), new Header("age", BuildConfig.FLAVOR), new Header("allow", BuildConfig.FLAVOR), new Header("authorization", BuildConfig.FLAVOR), new Header("cache-control", BuildConfig.FLAVOR), new Header("content-disposition", BuildConfig.FLAVOR), new Header("content-encoding", BuildConfig.FLAVOR), new Header("content-language", BuildConfig.FLAVOR), new Header("content-length", BuildConfig.FLAVOR), new Header("content-location", BuildConfig.FLAVOR), new Header("content-range", BuildConfig.FLAVOR), new Header("content-type", BuildConfig.FLAVOR), new Header("cookie", BuildConfig.FLAVOR), new Header("date", BuildConfig.FLAVOR), new Header("etag", BuildConfig.FLAVOR), new Header("expect", BuildConfig.FLAVOR), new Header("expires", BuildConfig.FLAVOR), new Header("from", BuildConfig.FLAVOR), new Header("host", BuildConfig.FLAVOR), new Header("if-match", BuildConfig.FLAVOR), new Header("if-modified-since", BuildConfig.FLAVOR), new Header("if-none-match", BuildConfig.FLAVOR), new Header("if-range", BuildConfig.FLAVOR), new Header("if-unmodified-since", BuildConfig.FLAVOR), new Header("last-modified", BuildConfig.FLAVOR), new Header("link", BuildConfig.FLAVOR), new Header("location", BuildConfig.FLAVOR), new Header("max-forwards", BuildConfig.FLAVOR), new Header("proxy-authenticate", BuildConfig.FLAVOR), new Header("proxy-authorization", BuildConfig.FLAVOR), new Header("range", BuildConfig.FLAVOR), new Header("referer", BuildConfig.FLAVOR), new Header("refresh", BuildConfig.FLAVOR), new Header("retry-after", BuildConfig.FLAVOR), new Header("server", BuildConfig.FLAVOR), new Header("set-cookie", BuildConfig.FLAVOR), new Header("strict-transport-security", BuildConfig.FLAVOR), new Header("transfer-encoding", BuildConfig.FLAVOR), new Header("user-agent", BuildConfig.FLAVOR), new Header("vary", BuildConfig.FLAVOR), new Header("via", BuildConfig.FLAVOR), new Header("www-authenticate", BuildConfig.FLAVOR)};
        f17952c = hpack.c();
    }

    private Hpack() {
    }

    public final Header[] a() {
        return f17951b;
    }

    public final Map<ByteString, Integer> b() {
        return f17952c;
    }

    /* JADX INFO: renamed from: okhttp3.internal.g.d$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u001aJ\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u0018\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\nH\u0002J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u0006\u0010\u0006\u001a\u00020\u0005J\b\u0010!\u001a\u00020\u0005H\u0002J\u0006\u0010\"\u001a\u00020\u001cJ\u0006\u0010#\u001a\u00020\u0013J\u0010\u0010$\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u0016\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005J\u0010\u0010(\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u0005H\u0002J\b\u0010*\u001a\u00020\u0013H\u0002J\u0010\u0010+\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\b\u0010,\u001a\u00020\u0013H\u0002R\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lokhttp3/internal/http2/Hpack$Reader;", BuildConfig.FLAVOR, "source", "Lokio/Source;", "headerTableSizeSetting", BuildConfig.FLAVOR, "maxDynamicTableByteCount", "(Lokio/Source;II)V", "dynamicTable", BuildConfig.FLAVOR, "Lokhttp3/internal/http2/Header;", "[Lokhttp3/internal/http2/Header;", "dynamicTableByteCount", "headerCount", "headerList", BuildConfig.FLAVOR, "nextHeaderIndex", "Lokio/BufferedSource;", "adjustDynamicTableByteCount", BuildConfig.FLAVOR, "clearDynamicTable", "dynamicTableIndex", "index", "evictToRecoverBytes", "bytesToRecover", "getAndResetHeaderList", BuildConfig.FLAVOR, "getName", "Lokio/ByteString;", "insertIntoDynamicTable", "entry", "isStaticHeader", BuildConfig.FLAVOR, "readByte", "readByteString", "readHeaders", "readIndexedHeader", "readInt", "firstByte", "prefixMask", "readLiteralHeaderWithIncrementalIndexingIndexedName", "nameIndex", "readLiteralHeaderWithIncrementalIndexingNewName", "readLiteralHeaderWithoutIndexingIndexedName", "readLiteralHeaderWithoutIndexingNewName", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Header[] f17953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f17954b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f17955c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<Header> f17956d;
        private final BufferedSource e;
        private int f;
        private final int g;
        private int h;

        public a(Source source, int i, int i2) {
            j.d(source, "source");
            this.g = i;
            this.h = i2;
            this.f17956d = new ArrayList();
            this.e = p.a(source);
            this.f17953a = new Header[8];
            this.f = r2.length - 1;
        }

        public /* synthetic */ a(Source source, int i, int i2, int i3, g gVar) {
            this(source, i, (i3 & 4) != 0 ? i : i2);
        }

        public final List<Header> a() {
            List<Header> listC = kotlin.collections.j.c((Iterable) this.f17956d);
            this.f17956d.clear();
            return listC;
        }

        private final void d() {
            int i = this.h;
            int i2 = this.f17955c;
            if (i < i2) {
                if (i == 0) {
                    e();
                } else {
                    a(i2 - i);
                }
            }
        }

        private final void e() {
            d.a(this.f17953a, null, 0, 0, 6, null);
            this.f = this.f17953a.length - 1;
            this.f17954b = 0;
            this.f17955c = 0;
        }

        private final int a(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.f17953a.length;
                while (true) {
                    length--;
                    i2 = this.f;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    Header header = this.f17953a[length];
                    j.a(header);
                    i -= header.f17947a;
                    this.f17955c -= header.f17947a;
                    this.f17954b--;
                    i3++;
                }
                Header[] headerArr = this.f17953a;
                System.arraycopy(headerArr, i2 + 1, headerArr, i2 + 1 + i3, this.f17954b);
                this.f += i3;
            }
            return i3;
        }

        public final void b() throws IOException {
            while (!this.e.g()) {
                int iA = okhttp3.internal.b.a(this.e.k(), 255);
                if (iA == 128) {
                    throw new IOException("index == 0");
                }
                if ((iA & 128) == 128) {
                    b(a(iA, 127) - 1);
                } else if (iA == 64) {
                    g();
                } else if ((iA & 64) == 64) {
                    e(a(iA, 63) - 1);
                } else if ((iA & 32) == 32) {
                    int iA2 = a(iA, 31);
                    this.h = iA2;
                    if (iA2 < 0 || iA2 > this.g) {
                        throw new IOException("Invalid dynamic table size update " + this.h);
                    }
                    d();
                } else if (iA == 16 || iA == 0) {
                    f();
                } else {
                    d(a(iA, 15) - 1);
                }
            }
        }

        private final void b(int i) throws IOException {
            if (g(i)) {
                this.f17956d.add(Hpack.f17950a.a()[i]);
                return;
            }
            int iC = c(i - Hpack.f17950a.a().length);
            if (iC >= 0) {
                Header[] headerArr = this.f17953a;
                if (iC < headerArr.length) {
                    List<Header> list = this.f17956d;
                    Header header = headerArr[iC];
                    j.a(header);
                    list.add(header);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private final int c(int i) {
            return this.f + 1 + i;
        }

        private final void d(int i) throws IOException {
            this.f17956d.add(new Header(f(i), c()));
        }

        private final void f() throws IOException {
            this.f17956d.add(new Header(Hpack.f17950a.a(c()), c()));
        }

        private final void e(int i) throws IOException {
            a(-1, new Header(f(i), c()));
        }

        private final void g() throws IOException {
            a(-1, new Header(Hpack.f17950a.a(c()), c()));
        }

        private final ByteString f(int i) throws IOException {
            if (g(i)) {
                return Hpack.f17950a.a()[i].f17948b;
            }
            int iC = c(i - Hpack.f17950a.a().length);
            if (iC >= 0) {
                Header[] headerArr = this.f17953a;
                if (iC < headerArr.length) {
                    Header header = headerArr[iC];
                    j.a(header);
                    return header.f17948b;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private final boolean g(int i) {
            return i >= 0 && i <= Hpack.f17950a.a().length - 1;
        }

        private final void a(int i, Header header) {
            this.f17956d.add(header);
            int i2 = header.f17947a;
            if (i != -1) {
                Header header2 = this.f17953a[c(i)];
                j.a(header2);
                i2 -= header2.f17947a;
            }
            int i3 = this.h;
            if (i2 > i3) {
                e();
                return;
            }
            int iA = a((this.f17955c + i2) - i3);
            if (i == -1) {
                int i4 = this.f17954b + 1;
                Header[] headerArr = this.f17953a;
                if (i4 > headerArr.length) {
                    Header[] headerArr2 = new Header[headerArr.length * 2];
                    System.arraycopy(headerArr, 0, headerArr2, headerArr.length, headerArr.length);
                    this.f = this.f17953a.length - 1;
                    this.f17953a = headerArr2;
                }
                int i5 = this.f;
                this.f = i5 - 1;
                this.f17953a[i5] = header;
                this.f17954b++;
            } else {
                this.f17953a[i + c(i) + iA] = header;
            }
            this.f17955c += i2;
        }

        private final int h() throws IOException {
            return okhttp3.internal.b.a(this.e.k(), 255);
        }

        public final int a(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int iH = h();
                if ((iH & 128) == 0) {
                    return i2 + (iH << i4);
                }
                i2 += (iH & 127) << i4;
                i4 += 7;
            }
        }

        public final ByteString c() throws IOException {
            int iH = h();
            boolean z = (iH & 128) == 128;
            long jA = a(iH, 127);
            if (z) {
                Buffer buffer = new Buffer();
                Huffman.f18051a.a(this.e, jA, buffer);
                return buffer.r();
            }
            return this.e.e(jA);
        }
    }

    private final Map<ByteString, Integer> c() {
        Header[] headerArr = f17951b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(headerArr.length);
        int length = headerArr.length;
        for (int i = 0; i < length; i++) {
            Header[] headerArr2 = f17951b;
            if (!linkedHashMap.containsKey(headerArr2[i].f17948b)) {
                linkedHashMap.put(headerArr2[i].f17948b, Integer.valueOf(i));
            }
        }
        Map<ByteString, Integer> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        j.b(mapUnmodifiableMap, "Collections.unmodifiableMap(result)");
        return mapUnmodifiableMap;
    }

    /* JADX INFO: renamed from: okhttp3.internal.g.d$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003H\u0002J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u000bH\u0002J\u000e\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001dJ\u0014\u0010\u001e\u001a\u00020\u00142\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0 J\u001e\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0003R\u001c\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\fR\u0012\u0010\r\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lokhttp3/internal/http2/Hpack$Writer;", BuildConfig.FLAVOR, "headerTableSizeSetting", BuildConfig.FLAVOR, "useCompression", BuildConfig.FLAVOR, "out", "Lokio/Buffer;", "(IZLokio/Buffer;)V", "dynamicTable", BuildConfig.FLAVOR, "Lokhttp3/internal/http2/Header;", "[Lokhttp3/internal/http2/Header;", "dynamicTableByteCount", "emitDynamicTableSizeUpdate", "headerCount", "maxDynamicTableByteCount", "nextHeaderIndex", "smallestHeaderTableSizeSetting", "adjustDynamicTableByteCount", BuildConfig.FLAVOR, "clearDynamicTable", "evictToRecoverBytes", "bytesToRecover", "insertIntoDynamicTable", "entry", "resizeHeaderTable", "writeByteString", "data", "Lokio/ByteString;", "writeHeaders", "headerBlock", BuildConfig.FLAVOR, "writeInt", "value", "prefixMask", "bits", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f17957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Header[] f17958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f17959c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f17960d;
        public int e;
        private int f;
        private boolean g;
        private int h;
        private final boolean i;
        private final Buffer j;

        public b(int i, boolean z, Buffer buffer) {
            j.d(buffer, "out");
            this.e = i;
            this.i = z;
            this.j = buffer;
            this.f = Reader.READ_DONE;
            this.f17957a = i;
            this.f17958b = new Header[8];
            this.h = r2.length - 1;
        }

        public /* synthetic */ b(int i, boolean z, Buffer buffer, int i2, g gVar) {
            this((i2 & 1) != 0 ? 4096 : i, (i2 & 2) != 0 ? true : z, buffer);
        }

        private final void a() {
            d.a(this.f17958b, null, 0, 0, 6, null);
            this.h = this.f17958b.length - 1;
            this.f17959c = 0;
            this.f17960d = 0;
        }

        private final int b(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.f17958b.length;
                while (true) {
                    length--;
                    i2 = this.h;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    Header header = this.f17958b[length];
                    j.a(header);
                    i -= header.f17947a;
                    int i4 = this.f17960d;
                    Header header2 = this.f17958b[length];
                    j.a(header2);
                    this.f17960d = i4 - header2.f17947a;
                    this.f17959c--;
                    i3++;
                }
                Header[] headerArr = this.f17958b;
                System.arraycopy(headerArr, i2 + 1, headerArr, i2 + 1 + i3, this.f17959c);
                Header[] headerArr2 = this.f17958b;
                int i5 = this.h;
                Arrays.fill(headerArr2, i5 + 1, i5 + 1 + i3, (Object) null);
                this.h += i3;
            }
            return i3;
        }

        private final void a(Header header) {
            int i = header.f17947a;
            int i2 = this.f17957a;
            if (i > i2) {
                a();
                return;
            }
            b((this.f17960d + i) - i2);
            int i3 = this.f17959c + 1;
            Header[] headerArr = this.f17958b;
            if (i3 > headerArr.length) {
                Header[] headerArr2 = new Header[headerArr.length * 2];
                System.arraycopy(headerArr, 0, headerArr2, headerArr.length, headerArr.length);
                this.h = this.f17958b.length - 1;
                this.f17958b = headerArr2;
            }
            int i4 = this.h;
            this.h = i4 - 1;
            this.f17958b[i4] = header;
            this.f17959c++;
            this.f17960d += i;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x007e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void a(java.util.List<okhttp3.internal.http2.Header> r14) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 273
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Hpack.b.a(java.util.List):void");
        }

        public final void a(int i, int i2, int i3) {
            if (i < i2) {
                this.j.c(i | i3);
                return;
            }
            this.j.c(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.j.c(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.j.c(i4);
        }

        public final void a(ByteString byteString) throws IOException {
            j.d(byteString, "data");
            if (this.i && Huffman.f18051a.a(byteString) < byteString.j()) {
                Buffer buffer = new Buffer();
                Huffman.f18051a.a(byteString, buffer);
                ByteString byteStringR = buffer.r();
                a(byteStringR.j(), 127, 128);
                this.j.b(byteStringR);
                return;
            }
            a(byteString.j(), 127, 0);
            this.j.b(byteString);
        }

        public final void a(int i) {
            this.e = i;
            int iMin = Math.min(i, 16384);
            int i2 = this.f17957a;
            if (i2 == iMin) {
                return;
            }
            if (iMin < i2) {
                this.f = Math.min(this.f, iMin);
            }
            this.g = true;
            this.f17957a = iMin;
            b();
        }

        private final void b() {
            int i = this.f17957a;
            int i2 = this.f17960d;
            if (i < i2) {
                if (i == 0) {
                    a();
                } else {
                    b(i2 - i);
                }
            }
        }
    }

    public final ByteString a(ByteString byteString) throws IOException {
        j.d(byteString, "name");
        int iJ = byteString.j();
        for (int i = 0; i < iJ; i++) {
            byte b2 = (byte) 65;
            byte b3 = (byte) 90;
            byte bC = byteString.c(i);
            if (b2 <= bC && b3 >= bC) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + byteString.c());
            }
        }
        return byteString;
    }
}
