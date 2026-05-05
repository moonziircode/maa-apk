package okio;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.util.List;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.g;

/* JADX INFO: renamed from: b.s, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004:\u0001\u0015B\u001f\b\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0011\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u000eH\u0096\u0002R\u001e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0006X\u0080\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lokio/Options;", "Lkotlin/collections/AbstractList;", "Lokio/ByteString;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "byteStrings", BuildConfig.FLAVOR, "trie", BuildConfig.FLAVOR, "([Lokio/ByteString;[I)V", "getByteStrings$okio", "()[Lokio/ByteString;", "[Lokio/ByteString;", "size", BuildConfig.FLAVOR, "getSize", "()I", "getTrie$okio", "()[I", "get", "index", "Companion", "okio"}, k = 1, mv = {1, 4, 0})
public final class Options extends AbstractList<ByteString> implements RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f3426b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ByteString[] f3427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f3428d;

    public /* synthetic */ Options(ByteString[] byteStringArr, int[] iArr, g gVar) {
        this(byteStringArr, iArr);
    }

    public boolean a(ByteString byteString) {
        return super.contains(byteString);
    }

    public int b(ByteString byteString) {
        return super.indexOf(byteString);
    }

    public int c(ByteString byteString) {
        return super.lastIndexOf(byteString);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj instanceof ByteString) {
            return a((ByteString) obj);
        }
        return false;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof ByteString) {
            return b((ByteString) obj);
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj instanceof ByteString) {
            return c((ByteString) obj);
        }
        return -1;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ByteString[] getF3427c() {
        return this.f3427c;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int[] getF3428d() {
        return this.f3428d;
    }

    private Options(ByteString[] byteStringArr, int[] iArr) {
        this.f3427c = byteStringArr;
        this.f3428d = iArr;
    }

    @Override // kotlin.collections.AbstractCollection
    /* JADX INFO: renamed from: a */
    public int getF17325b() {
        return this.f3427c.length;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ByteString get(int i) {
        return this.f3427c[i];
    }

    /* JADX INFO: renamed from: b.s$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JT\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0002J!\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u0016\"\u00020\u0010H\u0007¢\u0006\u0002\u0010\u0017R\u0018\u0010\u0003\u001a\u00020\u0004*\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lokio/Options$Companion;", BuildConfig.FLAVOR, "()V", "intCount", BuildConfig.FLAVOR, "Lokio/Buffer;", "getIntCount", "(Lokio/Buffer;)J", "buildTrieRecursive", BuildConfig.FLAVOR, "nodeOffset", "node", "byteStringOffset", BuildConfig.FLAVOR, "byteStrings", BuildConfig.FLAVOR, "Lokio/ByteString;", "fromIndex", "toIndex", "indexes", "of", "Lokio/Options;", BuildConfig.FLAVOR, "([Lokio/ByteString;)Lokio/Options;", "okio"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:55:0x00fc, code lost:
        
            continue;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final okio.Options a(okio.ByteString... r18) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 344
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.Options.a.a(b.i[]):b.s");
        }

        static /* synthetic */ void a(a aVar, long j, Buffer buffer, int i, List list, int i2, int i3, List list2, int i4, Object obj) throws IOException {
            aVar.a((i4 & 1) != 0 ? 0L : j, buffer, (i4 & 4) != 0 ? 0 : i, list, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? list.size() : i3, list2);
        }

        private final void a(long j, Buffer buffer, int i, List<? extends ByteString> list, int i2, int i3, List<Integer> list2) throws IOException {
            int i4;
            int i5;
            int i6;
            int i7;
            Buffer buffer2;
            int i8 = i;
            if (!(i2 < i3)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            for (int i9 = i2; i9 < i3; i9++) {
                if (!(list.get(i9).j() >= i8)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
            ByteString byteString = list.get(i2);
            ByteString byteString2 = list.get(i3 - 1);
            if (i8 == byteString.j()) {
                int iIntValue = list2.get(i2).intValue();
                int i10 = i2 + 1;
                ByteString byteString3 = list.get(i10);
                i4 = i10;
                i5 = iIntValue;
                byteString = byteString3;
            } else {
                i4 = i2;
                i5 = -1;
            }
            if (byteString.c(i8) != byteString2.c(i8)) {
                int i11 = 1;
                for (int i12 = i4 + 1; i12 < i3; i12++) {
                    if (list.get(i12 - 1).c(i8) != list.get(i12).c(i8)) {
                        i11++;
                    }
                }
                a aVar = this;
                long jA = j + aVar.a(buffer) + ((long) 2) + ((long) (i11 * 2));
                buffer.g(i11);
                buffer.g(i5);
                for (int i13 = i4; i13 < i3; i13++) {
                    byte bC = list.get(i13).c(i8);
                    if (i13 == i4 || bC != list.get(i13 - 1).c(i8)) {
                        buffer.g(bC & 255);
                    }
                }
                Buffer buffer3 = new Buffer();
                int i14 = i4;
                while (i14 < i3) {
                    byte bC2 = list.get(i14).c(i8);
                    int i15 = i14 + 1;
                    int i16 = i15;
                    while (true) {
                        if (i16 >= i3) {
                            i6 = i3;
                            break;
                        } else {
                            if (bC2 != list.get(i16).c(i8)) {
                                i6 = i16;
                                break;
                            }
                            i16++;
                        }
                    }
                    if (i15 == i6 && i8 + 1 == list.get(i14).j()) {
                        buffer.g(list2.get(i14).intValue());
                        i7 = i6;
                        buffer2 = buffer3;
                    } else {
                        buffer.g(((int) (jA + aVar.a(buffer3))) * (-1));
                        i7 = i6;
                        buffer2 = buffer3;
                        aVar.a(jA, buffer3, i8 + 1, list, i14, i6, list2);
                    }
                    i14 = i7;
                    buffer3 = buffer2;
                }
                buffer.a((Source) buffer3);
                return;
            }
            int iMin = Math.min(byteString.j(), byteString2.j());
            int i17 = 0;
            for (int i18 = i8; i18 < iMin && byteString.c(i18) == byteString2.c(i18); i18++) {
                i17++;
            }
            a aVar2 = this;
            long jA2 = 1 + j + aVar2.a(buffer) + ((long) 2) + ((long) i17);
            buffer.g(-i17);
            buffer.g(i5);
            int i19 = i8 + i17;
            while (i8 < i19) {
                buffer.g(byteString.c(i8) & 255);
                i8++;
            }
            if (i4 + 1 == i3) {
                if (!(i19 == list.get(i4).j())) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                buffer.g(list2.get(i4).intValue());
            } else {
                Buffer buffer4 = new Buffer();
                buffer.g(((int) (aVar2.a(buffer4) + jA2)) * (-1));
                aVar2.a(jA2, buffer4, i19, list, i4, i3, list2);
                buffer.a((Source) buffer4);
            }
        }

        private final long a(Buffer buffer) {
            return buffer.getF3405b() / ((long) 4);
        }
    }
}
