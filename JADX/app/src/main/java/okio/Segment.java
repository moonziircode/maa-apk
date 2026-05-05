package okio;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.collections.d;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: b.x, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B/\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bJ\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u0000J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0000J\u0006\u0010\u0013\u001a\u00020\u0000J\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0006J\u0006\u0010\u0016\u001a\u00020\u0000J\u0016\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0006R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lokio/Segment;", BuildConfig.FLAVOR, "()V", "data", BuildConfig.FLAVOR, "pos", BuildConfig.FLAVOR, "limit", "shared", BuildConfig.FLAVOR, "owner", "([BIIZZ)V", "next", "prev", "compact", BuildConfig.FLAVOR, "pop", "push", "segment", "sharedCopy", "split", "byteCount", "unsharedCopy", "writeTo", "sink", "Companion", "okio"}, k = 1, mv = {1, 4, 0})
public final class Segment {
    public static final a h = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f3442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3445d;
    public boolean e;
    public Segment f;
    public Segment g;

    public Segment() {
        this.f3442a = new byte[8192];
        this.e = true;
        this.f3445d = false;
    }

    public Segment(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        j.d(bArr, "data");
        this.f3442a = bArr;
        this.f3443b = i;
        this.f3444c = i2;
        this.f3445d = z;
        this.e = z2;
    }

    public final Segment a() {
        this.f3445d = true;
        return new Segment(this.f3442a, this.f3443b, this.f3444c, true, false);
    }

    public final Segment b() {
        Segment segment = this.f;
        if (segment == this) {
            segment = null;
        }
        Segment segment2 = this.g;
        j.a(segment2);
        segment2.f = this.f;
        Segment segment3 = this.f;
        j.a(segment3);
        segment3.g = this.g;
        Segment segment4 = (Segment) null;
        this.f = segment4;
        this.g = segment4;
        return segment;
    }

    public final Segment a(Segment segment) {
        j.d(segment, "segment");
        segment.g = this;
        segment.f = this.f;
        Segment segment2 = this.f;
        j.a(segment2);
        segment2.g = segment;
        this.f = segment;
        return segment;
    }

    public final Segment a(int i) {
        Segment segmentA;
        if (!(i > 0 && i <= this.f3444c - this.f3443b)) {
            throw new IllegalArgumentException("byteCount out of range".toString());
        }
        if (i >= 1024) {
            segmentA = a();
        } else {
            segmentA = SegmentPool.a();
            byte[] bArr = this.f3442a;
            byte[] bArr2 = segmentA.f3442a;
            int i2 = this.f3443b;
            d.a(bArr, bArr2, 0, i2, i2 + i, 2, (Object) null);
        }
        segmentA.f3444c = segmentA.f3443b + i;
        this.f3443b += i;
        Segment segment = this.g;
        j.a(segment);
        segment.a(segmentA);
        return segmentA;
    }

    public final void c() {
        Segment segment = this.g;
        int i = 0;
        if (!(segment != this)) {
            throw new IllegalStateException("cannot compact".toString());
        }
        j.a(segment);
        if (segment.e) {
            int i2 = this.f3444c - this.f3443b;
            Segment segment2 = this.g;
            j.a(segment2);
            int i3 = 8192 - segment2.f3444c;
            Segment segment3 = this.g;
            j.a(segment3);
            if (!segment3.f3445d) {
                Segment segment4 = this.g;
                j.a(segment4);
                i = segment4.f3443b;
            }
            if (i2 > i3 + i) {
                return;
            }
            Segment segment5 = this.g;
            j.a(segment5);
            a(segment5, i2);
            b();
            SegmentPool.a(this);
        }
    }

    public final void a(Segment segment, int i) {
        j.d(segment, "sink");
        if (!segment.e) {
            throw new IllegalStateException("only owner can write".toString());
        }
        int i2 = segment.f3444c;
        if (i2 + i > 8192) {
            if (segment.f3445d) {
                throw new IllegalArgumentException();
            }
            int i3 = segment.f3443b;
            if ((i2 + i) - i3 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = segment.f3442a;
            d.a(bArr, bArr, 0, i3, i2, 2, (Object) null);
            segment.f3444c -= segment.f3443b;
            segment.f3443b = 0;
        }
        byte[] bArr2 = this.f3442a;
        byte[] bArr3 = segment.f3442a;
        int i4 = segment.f3444c;
        int i5 = this.f3443b;
        d.a(bArr2, bArr3, i4, i5, i5 + i);
        segment.f3444c += i;
        this.f3443b += i;
    }

    /* JADX INFO: renamed from: b.x$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lokio/Segment$Companion;", BuildConfig.FLAVOR, "()V", "SHARE_MINIMUM", BuildConfig.FLAVOR, "SIZE", "okio"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
