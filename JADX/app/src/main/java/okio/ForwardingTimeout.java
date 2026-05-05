package okio;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: b.l, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0001H\u0016J\b\u0010\u0007\u001a\u00020\u0001H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\b\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001J\b\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\tH\u0016R\u001c\u0010\u0002\u001a\u00020\u00018\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0004\"\u0004\b\u0005\u0010\u0003¨\u0006\u0012"}, d2 = {"Lokio/ForwardingTimeout;", "Lokio/Timeout;", "delegate", "(Lokio/Timeout;)V", "()Lokio/Timeout;", "setDelegate", "clearDeadline", "clearTimeout", "deadlineNanoTime", BuildConfig.FLAVOR, "hasDeadline", BuildConfig.FLAVOR, "throwIfReached", BuildConfig.FLAVOR, "timeout", "unit", "Ljava/util/concurrent/TimeUnit;", "timeoutNanos", "okio"}, k = 1, mv = {1, 4, 0})
public class ForwardingTimeout extends Timeout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Timeout f3414a;

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Timeout getF3414a() {
        return this.f3414a;
    }

    public ForwardingTimeout(Timeout timeout) {
        j.d(timeout, "delegate");
        this.f3414a = timeout;
    }

    public final ForwardingTimeout a(Timeout timeout) {
        j.d(timeout, "delegate");
        this.f3414a = timeout;
        return this;
    }

    @Override // okio.Timeout
    public Timeout a(long j, TimeUnit timeUnit) {
        j.d(timeUnit, "unit");
        return this.f3414a.a(j, timeUnit);
    }

    @Override // okio.Timeout
    /* JADX INFO: renamed from: aa_ */
    public long getE() {
        return this.f3414a.getE();
    }

    @Override // okio.Timeout
    /* JADX INFO: renamed from: ad_ */
    public boolean getF3396a() {
        return this.f3414a.getF3396a();
    }

    @Override // okio.Timeout
    public long c() {
        return this.f3414a.c();
    }

    @Override // okio.Timeout
    public Timeout a(long j) {
        return this.f3414a.a(j);
    }

    @Override // okio.Timeout
    public Timeout d() {
        return this.f3414a.d();
    }

    @Override // okio.Timeout
    public Timeout ab_() {
        return this.f3414a.ab_();
    }

    @Override // okio.Timeout
    public void ac_() throws IOException {
        this.f3414a.ac_();
    }
}
