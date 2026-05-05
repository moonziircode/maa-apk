package kotlin.ranges;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.internal.c;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: renamed from: kotlin.i.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0016\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B\u001f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0002\u0010\u0006J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0002H\u0016J\b\u0010\u0012\u001a\u00020\u000eH\u0016J\t\u0010\u0013\u001a\u00020\u0014H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0011\u0010\u0007\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lkotlin/ranges/IntProgression;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "start", "endInclusive", "step", "(III)V", "first", "getFirst", "()I", "last", "getLast", "getStep", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", "isEmpty", "iterator", "Lkotlin/collections/IntIterator;", "toString", BuildConfig.FLAVOR, "Companion", "kotlin-stdlib"}, k = 1, mv = {1, 4, 1})
public class IntProgression implements Iterable<Integer>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17411a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f17412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f17413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f17414d;

    public IntProgression(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i3 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f17412b = i;
        this.f17413c = c.a(i, i2, i3);
        this.f17414d = i3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getF17412b() {
        return this.f17412b;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getF17413c() {
        return this.f17413c;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getF17414d() {
        return this.f17414d;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public IntIterator iterator() {
        return new IntProgressionIterator(this.f17412b, this.f17413c, this.f17414d);
    }

    public boolean e() {
        if (this.f17414d > 0) {
            if (this.f17412b > this.f17413c) {
                return true;
            }
        } else if (this.f17412b < this.f17413c) {
            return true;
        }
        return false;
    }

    public boolean equals(Object other) {
        if (other instanceof IntProgression) {
            if (!e() || !((IntProgression) other).e()) {
                IntProgression intProgression = (IntProgression) other;
                if (this.f17412b != intProgression.f17412b || this.f17413c != intProgression.f17413c || this.f17414d != intProgression.f17414d) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (e()) {
            return -1;
        }
        return (((this.f17412b * 31) + this.f17413c) * 31) + this.f17414d;
    }

    public String toString() {
        StringBuilder sb;
        int i;
        if (this.f17414d > 0) {
            sb = new StringBuilder();
            sb.append(this.f17412b);
            sb.append("..");
            sb.append(this.f17413c);
            sb.append(" step ");
            i = this.f17414d;
        } else {
            sb = new StringBuilder();
            sb.append(this.f17412b);
            sb.append(" downTo ");
            sb.append(this.f17413c);
            sb.append(" step ");
            i = -this.f17414d;
        }
        sb.append(i);
        return sb.toString();
    }

    /* JADX INFO: renamed from: kotlin.i.a$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¨\u0006\t"}, d2 = {"Lkotlin/ranges/IntProgression$Companion;", BuildConfig.FLAVOR, "()V", "fromClosedRange", "Lkotlin/ranges/IntProgression;", "rangeStart", BuildConfig.FLAVOR, "rangeEnd", "step", "kotlin-stdlib"}, k = 1, mv = {1, 4, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final IntProgression a(int i, int i2, int i3) {
            return new IntProgression(i, i2, i3);
        }
    }
}
