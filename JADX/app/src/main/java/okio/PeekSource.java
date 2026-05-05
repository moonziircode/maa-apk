package okio;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: b.u, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u000eH\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lokio/PeekSource;", "Lokio/Source;", "upstream", "Lokio/BufferedSource;", "(Lokio/BufferedSource;)V", "buffer", "Lokio/Buffer;", "closed", BuildConfig.FLAVOR, "expectedPos", BuildConfig.FLAVOR, "expectedSegment", "Lokio/Segment;", "pos", BuildConfig.FLAVOR, "close", BuildConfig.FLAVOR, "read", "sink", "byteCount", "timeout", "Lokio/Timeout;", "okio"}, k = 1, mv = {1, 4, 0})
public final class PeekSource implements Source {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Buffer f3431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Segment f3432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3434d;
    private long e;
    private final BufferedSource f;

    public PeekSource(BufferedSource bufferedSource) {
        j.d(bufferedSource, "upstream");
        this.f = bufferedSource;
        Buffer bufferC = bufferedSource.c();
        this.f3431a = bufferC;
        this.f3432b = bufferC.f3404a;
        Segment segment = bufferC.f3404a;
        this.f3433c = segment != null ? segment.f3443b : -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    @Override // okio.Source
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long a(okio.Buffer r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.j.d(r9, r0)
            r0 = 0
            r1 = 0
            r3 = 1
            int r4 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r4 < 0) goto Lf
            r5 = 1
            goto L10
        Lf:
            r5 = 0
        L10:
            if (r5 == 0) goto L97
            boolean r5 = r8.f3434d
            r5 = r5 ^ r3
            if (r5 == 0) goto L89
            b.x r5 = r8.f3432b
            if (r5 == 0) goto L2e
            b.f r6 = r8.f3431a
            b.x r6 = r6.f3404a
            if (r5 != r6) goto L2f
            int r5 = r8.f3433c
            b.f r6 = r8.f3431a
            b.x r6 = r6.f3404a
            kotlin.jvm.internal.j.a(r6)
            int r6 = r6.f3443b
            if (r5 != r6) goto L2f
        L2e:
            r0 = 1
        L2f:
            if (r0 == 0) goto L7b
            if (r4 != 0) goto L34
            return r1
        L34:
            b.h r0 = r8.f
            long r1 = r8.e
            r3 = 1
            long r1 = r1 + r3
            boolean r0 = r0.c(r1)
            if (r0 != 0) goto L44
            r9 = -1
            return r9
        L44:
            b.x r0 = r8.f3432b
            if (r0 != 0) goto L5f
            b.f r0 = r8.f3431a
            b.x r0 = r0.f3404a
            if (r0 == 0) goto L5f
            b.f r0 = r8.f3431a
            b.x r0 = r0.f3404a
            r8.f3432b = r0
            b.f r0 = r8.f3431a
            b.x r0 = r0.f3404a
            kotlin.jvm.internal.j.a(r0)
            int r0 = r0.f3443b
            r8.f3433c = r0
        L5f:
            b.f r0 = r8.f3431a
            long r0 = r0.getF3405b()
            long r2 = r8.e
            long r0 = r0 - r2
            long r10 = java.lang.Math.min(r10, r0)
            b.f r2 = r8.f3431a
            long r4 = r8.e
            r3 = r9
            r6 = r10
            r2.a(r3, r4, r6)
            long r0 = r8.e
            long r0 = r0 + r10
            r8.e = r0
            return r10
        L7b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            throw r9
        L89:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            throw r9
        L97:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r0 = "byteCount < 0: "
            r9.append(r0)
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.PeekSource.a(b.f, long):long");
    }

    @Override // okio.Source
    /* JADX INFO: renamed from: a */
    public Timeout getF3424b() {
        return this.f.getF3424b();
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f3434d = true;
    }
}
