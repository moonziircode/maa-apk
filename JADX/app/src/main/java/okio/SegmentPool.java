package okio;

import com.karumi.dexter.BuildConfig;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: b.y, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000eH\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006H\u0007J\b\u0010\u0014\u001a\u00020\u0006H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u001e\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000e0\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f¨\u0006\u0015"}, d2 = {"Lokio/SegmentPool;", BuildConfig.FLAVOR, "()V", "HASH_BUCKET_COUNT", BuildConfig.FLAVOR, "LOCK", "Lokio/Segment;", "MAX_SIZE", "getMAX_SIZE", "()I", "byteCount", "getByteCount", "hashBuckets", BuildConfig.FLAVOR, "Ljava/util/concurrent/atomic/AtomicReference;", "[Ljava/util/concurrent/atomic/AtomicReference;", "firstRef", "recycle", BuildConfig.FLAVOR, "segment", "take", "okio"}, k = 1, mv = {1, 4, 0})
public final class SegmentPool {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SegmentPool f3446a = new SegmentPool();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f3447b = 65536;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Segment f3448c = new Segment(new byte[0], 0, 0, false, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f3449d;
    private static final AtomicReference<Segment>[] e;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f3449d = iHighestOneBit;
        AtomicReference<Segment>[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference<>();
        }
        e = atomicReferenceArr;
    }

    private SegmentPool() {
    }

    public static final Segment a() {
        AtomicReference<Segment> atomicReferenceB = f3446a.b();
        Segment segment = f3448c;
        Segment andSet = atomicReferenceB.getAndSet(segment);
        if (andSet == segment) {
            return new Segment();
        }
        if (andSet == null) {
            atomicReferenceB.set(null);
            return new Segment();
        }
        atomicReferenceB.set(andSet.f);
        andSet.f = (Segment) null;
        andSet.f3444c = 0;
        return andSet;
    }

    public static final void a(Segment segment) {
        AtomicReference<Segment> atomicReferenceB;
        Segment segment2;
        j.d(segment, "segment");
        if (!(segment.f == null && segment.g == null)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (segment.f3445d || (segment2 = (atomicReferenceB = f3446a.b()).get()) == f3448c) {
            return;
        }
        int i = segment2 != null ? segment2.f3444c : 0;
        if (i >= f3447b) {
            return;
        }
        segment.f = segment2;
        segment.f3443b = 0;
        segment.f3444c = i + 8192;
        if (atomicReferenceB.compareAndSet(segment2, segment)) {
            return;
        }
        segment.f = (Segment) null;
    }

    private final AtomicReference<Segment> b() {
        Thread threadCurrentThread = Thread.currentThread();
        j.b(threadCurrentThread, "Thread.currentThread()");
        return e[(int) (threadCurrentThread.getId() & (((long) f3449d) - 1))];
    }
}
