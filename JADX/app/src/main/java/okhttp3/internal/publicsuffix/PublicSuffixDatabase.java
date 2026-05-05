package okhttp3.internal.publicsuffix;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.io.b;
import kotlin.sequences.g;
import kotlin.text.n;
import kotlin.v;
import okhttp3.internal.platform.Platform;
import okio.BufferedSource;
import okio.GzipSource;
import okio.p;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\fJ\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\u0016\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", BuildConfig.FLAVOR, "()V", "listRead", "Ljava/util/concurrent/atomic/AtomicBoolean;", "publicSuffixExceptionListBytes", BuildConfig.FLAVOR, "publicSuffixListBytes", "readCompleteLatch", "Ljava/util/concurrent/CountDownLatch;", "findMatchingRule", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "domainLabels", "getEffectiveTldPlusOne", "domain", "readTheList", BuildConfig.FLAVOR, "readTheListUninterruptibly", "setListBytes", "splitDomain", "Companion", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class PublicSuffixDatabase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f18127a = new a(null);
    private static final byte[] f = {(byte) 42};
    private static final List<String> g = j.a("*");
    private static final PublicSuffixDatabase h = new PublicSuffixDatabase();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f18128b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CountDownLatch f18129c = new CountDownLatch(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f18130d;
    private byte[] e;

    public final String a(String str) {
        int size;
        int size2;
        kotlin.jvm.internal.j.d(str, "domain");
        String unicode = IDN.toUnicode(str);
        kotlin.jvm.internal.j.b(unicode, "unicodeDomain");
        List<String> listB = b(unicode);
        List<String> listA = a(listB);
        if (listB.size() == listA.size() && listA.get(0).charAt(0) != '!') {
            return null;
        }
        if (listA.get(0).charAt(0) == '!') {
            size = listB.size();
            size2 = listA.size();
        } else {
            size = listB.size();
            size2 = listA.size() + 1;
        }
        return g.a(g.a(j.g((Iterable) b(str)), size - size2), ".", null, null, 0, null, null, 62, null);
    }

    private final List<String> b(String str) {
        List<String> listA = n.a((CharSequence) str, new char[]{'.'}, false, 0, 6, (Object) null);
        return kotlin.jvm.internal.j.a((Object) j.f((List) listA), (Object) BuildConfig.FLAVOR) ? j.b((List) listA, 1) : listA;
    }

    private final List<String> a(List<String> list) {
        String strA;
        String strA2;
        List<String> listA;
        List<String> listA2;
        if (!this.f18128b.get() && this.f18128b.compareAndSet(false, true)) {
            b();
        } else {
            try {
                this.f18129c.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        if (!(this.f18130d != null)) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.".toString());
        }
        int size = list.size();
        byte[][] bArr = new byte[size][];
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            Charset charset = StandardCharsets.UTF_8;
            kotlin.jvm.internal.j.b(charset, "UTF_8");
            Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
            byte[] bytes = str.getBytes(charset);
            kotlin.jvm.internal.j.b(bytes, "(this as java.lang.String).getBytes(charset)");
            bArr[i] = bytes;
        }
        byte[][] bArr2 = bArr;
        String str2 = (String) null;
        int length = bArr2.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                strA = str2;
                break;
            }
            a aVar = f18127a;
            byte[] bArr3 = this.f18130d;
            if (bArr3 == null) {
                kotlin.jvm.internal.j.b("publicSuffixListBytes");
            }
            strA = aVar.a(bArr3, bArr2, i2);
            if (strA != null) {
                break;
            }
            i2++;
        }
        byte[][] bArr4 = bArr2;
        if (bArr4.length > 1) {
            byte[][] bArr5 = (byte[][]) bArr4.clone();
            int length2 = bArr5.length - 1;
            for (int i3 = 0; i3 < length2; i3++) {
                bArr5[i3] = f;
                a aVar2 = f18127a;
                byte[] bArr6 = this.f18130d;
                if (bArr6 == null) {
                    kotlin.jvm.internal.j.b("publicSuffixListBytes");
                }
                strA2 = aVar2.a(bArr6, bArr5, i3);
                if (strA2 != null) {
                    break;
                }
            }
            strA2 = str2;
        } else {
            strA2 = str2;
        }
        if (strA2 != null) {
            int length3 = bArr4.length - 1;
            int i4 = 0;
            while (true) {
                if (i4 >= length3) {
                    break;
                }
                a aVar3 = f18127a;
                byte[] bArr7 = this.e;
                if (bArr7 == null) {
                    kotlin.jvm.internal.j.b("publicSuffixExceptionListBytes");
                }
                String strA3 = aVar3.a(bArr7, bArr2, i4);
                if (strA3 != null) {
                    str2 = strA3;
                    break;
                }
                i4++;
            }
        }
        if (str2 != null) {
            return n.a((CharSequence) ('!' + str2), new char[]{'.'}, false, 0, 6, (Object) null);
        }
        if (strA == null && strA2 == null) {
            return g;
        }
        if (strA == null || (listA = n.a((CharSequence) strA, new char[]{'.'}, false, 0, 6, (Object) null)) == null) {
            listA = j.a();
        }
        if (strA2 == null || (listA2 = n.a((CharSequence) strA2, new char[]{'.'}, false, 0, 6, (Object) null)) == null) {
            listA2 = j.a();
        }
        return listA.size() > listA2.size() ? listA : listA2;
    }

    private final void b() {
        boolean z = false;
        while (true) {
            try {
                try {
                    c();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z = true;
                } catch (IOException e) {
                    Platform.f18119b.a().a("Failed to read public suffix list", 5, e);
                    if (z) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    private final void c() throws IOException {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream == null) {
            return;
        }
        BufferedSource bufferedSourceA = p.a(new GzipSource(p.a(resourceAsStream)));
        Throwable th = (Throwable) null;
        try {
            BufferedSource bufferedSource = bufferedSourceA;
            byte[] bArrH = bufferedSource.h(bufferedSource.m());
            byte[] bArrH2 = bufferedSource.h(bufferedSource.m());
            v vVar = v.f17480a;
            b.a(bufferedSourceA, th);
            synchronized (this) {
                kotlin.jvm.internal.j.a(bArrH);
                this.f18130d = bArrH;
                kotlin.jvm.internal.j.a(bArrH2);
                this.e = bArrH2;
                v vVar2 = v.f17480a;
            }
            this.f18129c.countDown();
        } finally {
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\fJ)\u0010\u000e\u001a\u0004\u0018\u00010\u0007*\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase$Companion;", BuildConfig.FLAVOR, "()V", "EXCEPTION_MARKER", BuildConfig.FLAVOR, "PREVAILING_RULE", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "PUBLIC_SUFFIX_RESOURCE", "WILDCARD_LABEL", BuildConfig.FLAVOR, "instance", "Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "get", "binarySearch", "labels", BuildConfig.FLAVOR, "labelIndex", BuildConfig.FLAVOR, "([B[[BI)Ljava/lang/String;", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final PublicSuffixDatabase a() {
            return PublicSuffixDatabase.h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String a(byte[] bArr, byte[][] bArr2, int i) {
            int i2;
            boolean z;
            int iA;
            int iA2;
            int length = bArr.length;
            String str = (String) null;
            int i3 = 0;
            while (i3 < length) {
                int i4 = (i3 + length) / 2;
                while (i4 > -1 && bArr[i4] != ((byte) 10)) {
                    i4--;
                }
                int i5 = i4 + 1;
                int i6 = 1;
                while (true) {
                    i2 = i5 + i6;
                    if (bArr[i2] == ((byte) 10)) {
                        break;
                    }
                    i6++;
                }
                int i7 = i2 - i5;
                int i8 = i;
                boolean z2 = false;
                int i9 = 0;
                int i10 = 0;
                while (true) {
                    if (z2) {
                        iA = 46;
                        z = false;
                    } else {
                        z = z2;
                        iA = okhttp3.internal.b.a(bArr2[i8][i9], 255);
                    }
                    iA2 = iA - okhttp3.internal.b.a(bArr[i5 + i10], 255);
                    if (iA2 != 0) {
                        break;
                    }
                    i10++;
                    i9++;
                    if (i10 == i7) {
                        break;
                    }
                    if (bArr2[i8].length != i9) {
                        z2 = z;
                    } else {
                        if (i8 == bArr2.length - 1) {
                            break;
                        }
                        i8++;
                        z2 = true;
                        i9 = -1;
                    }
                }
                if (iA2 >= 0) {
                    if (iA2 <= 0) {
                        int i11 = i7 - i10;
                        int length2 = bArr2[i8].length - i9;
                        int length3 = bArr2.length;
                        for (int i12 = i8 + 1; i12 < length3; i12++) {
                            length2 += bArr2[i12].length;
                        }
                        if (length2 >= i11) {
                            if (length2 <= i11) {
                                Charset charset = StandardCharsets.UTF_8;
                                kotlin.jvm.internal.j.b(charset, "UTF_8");
                                return new String(bArr, i5, i7, charset);
                            }
                        }
                    }
                    i3 = i2 + 1;
                }
                length = i5 - 1;
            }
            return str;
        }
    }
}
