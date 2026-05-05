package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lid/anteraja/maa/agent/model/response/SummaryResp;", BuildConfig.FLAVOR, "dropoffOrder", BuildConfig.FLAVOR, "handoverOrder", "(II)V", "getDropoffOrder", "()I", "getHandoverOrder", "component1", "component2", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", "toString", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class SummaryResp {
    private final int dropoffOrder;
    private final int handoverOrder;

    public static /* synthetic */ SummaryResp copy$default(SummaryResp summaryResp, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = summaryResp.dropoffOrder;
        }
        if ((i3 & 2) != 0) {
            i2 = summaryResp.handoverOrder;
        }
        return summaryResp.copy(i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDropoffOrder() {
        return this.dropoffOrder;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getHandoverOrder() {
        return this.handoverOrder;
    }

    public final SummaryResp copy(int dropoffOrder, int handoverOrder) {
        return new SummaryResp(dropoffOrder, handoverOrder);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof SummaryResp) {
                SummaryResp summaryResp = (SummaryResp) other;
                if (this.dropoffOrder == summaryResp.dropoffOrder) {
                    if (this.handoverOrder == summaryResp.handoverOrder) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.dropoffOrder * 31) + this.handoverOrder;
    }

    public String toString() {
        return "SummaryResp(dropoffOrder=" + this.dropoffOrder + ", handoverOrder=" + this.handoverOrder + ")";
    }

    public SummaryResp(int i, int i2) {
        this.dropoffOrder = i;
        this.handoverOrder = i2;
    }

    public final int getDropoffOrder() {
        return this.dropoffOrder;
    }

    public final int getHandoverOrder() {
        return this.handoverOrder;
    }
}
