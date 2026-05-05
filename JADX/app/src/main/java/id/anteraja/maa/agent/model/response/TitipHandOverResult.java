package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J/\u0010\u0011\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lid/anteraja/maa/agent/model/response/TitipHandOverResult;", BuildConfig.FLAVOR, "failedAirWaybills", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/response/TitipAwbStatus;", "totalSuccessAwb", BuildConfig.FLAVOR, "totalFailedAwb", "(Ljava/util/List;II)V", "getFailedAirWaybills", "()Ljava/util/List;", "getTotalFailedAwb", "()I", "getTotalSuccessAwb", "component1", "component2", "component3", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", "toString", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class TitipHandOverResult {
    private final List<TitipAwbStatus> failedAirWaybills;
    private final int totalFailedAwb;
    private final int totalSuccessAwb;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TitipHandOverResult copy$default(TitipHandOverResult titipHandOverResult, List list, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = titipHandOverResult.failedAirWaybills;
        }
        if ((i3 & 2) != 0) {
            i = titipHandOverResult.totalSuccessAwb;
        }
        if ((i3 & 4) != 0) {
            i2 = titipHandOverResult.totalFailedAwb;
        }
        return titipHandOverResult.copy(list, i, i2);
    }

    public final List<TitipAwbStatus> component1() {
        return this.failedAirWaybills;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotalSuccessAwb() {
        return this.totalSuccessAwb;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotalFailedAwb() {
        return this.totalFailedAwb;
    }

    public final TitipHandOverResult copy(List<TitipAwbStatus> failedAirWaybills, int totalSuccessAwb, int totalFailedAwb) {
        return new TitipHandOverResult(failedAirWaybills, totalSuccessAwb, totalFailedAwb);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof TitipHandOverResult) {
                TitipHandOverResult titipHandOverResult = (TitipHandOverResult) other;
                if (j.a(this.failedAirWaybills, titipHandOverResult.failedAirWaybills)) {
                    if (this.totalSuccessAwb == titipHandOverResult.totalSuccessAwb) {
                        if (this.totalFailedAwb == titipHandOverResult.totalFailedAwb) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        List<TitipAwbStatus> list = this.failedAirWaybills;
        return ((((list != null ? list.hashCode() : 0) * 31) + this.totalSuccessAwb) * 31) + this.totalFailedAwb;
    }

    public String toString() {
        return "TitipHandOverResult(failedAirWaybills=" + this.failedAirWaybills + ", totalSuccessAwb=" + this.totalSuccessAwb + ", totalFailedAwb=" + this.totalFailedAwb + ")";
    }

    public TitipHandOverResult(List<TitipAwbStatus> list, int i, int i2) {
        this.failedAirWaybills = list;
        this.totalSuccessAwb = i;
        this.totalFailedAwb = i2;
    }

    public final List<TitipAwbStatus> getFailedAirWaybills() {
        return this.failedAirWaybills;
    }

    public final int getTotalSuccessAwb() {
        return this.totalSuccessAwb;
    }

    public final int getTotalFailedAwb() {
        return this.totalFailedAwb;
    }
}
