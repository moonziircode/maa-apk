package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lid/anteraja/maa/agent/model/response/MaaSummary;", "Ljava/io/Serializable;", "totalSuccessfullTask", BuildConfig.FLAVOR, "totalFailedTask", "totalWeight", "(III)V", "getTotalFailedTask", "()I", "getTotalSuccessfullTask", "getTotalWeight", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSummary implements Serializable {
    private final int totalFailedTask;
    private final int totalSuccessfullTask;
    private final int totalWeight;

    public MaaSummary(int i, int i2, int i3) {
        this.totalSuccessfullTask = i;
        this.totalFailedTask = i2;
        this.totalWeight = i3;
    }

    public final int getTotalSuccessfullTask() {
        return this.totalSuccessfullTask;
    }

    public final int getTotalFailedTask() {
        return this.totalFailedTask;
    }

    public final int getTotalWeight() {
        return this.totalWeight;
    }
}
