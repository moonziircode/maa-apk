package id.anteraja.maa.agent.model.request;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lid/anteraja/maa/agent/model/request/DailyCommReqBody;", BuildConfig.FLAVOR, "agentNik", BuildConfig.FLAVOR, "stPeriod", "endPeriod", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAgentNik", "()Ljava/lang/String;", "getEndPeriod", "getStPeriod", "component1", "component2", "component3", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class DailyCommReqBody {

    @c(a = "agent_nik")
    private final String agentNik;

    @c(a = "period_end_dt")
    private final String endPeriod;

    @c(a = "period_start_dt")
    private final String stPeriod;

    public static /* synthetic */ DailyCommReqBody copy$default(DailyCommReqBody dailyCommReqBody, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dailyCommReqBody.agentNik;
        }
        if ((i & 2) != 0) {
            str2 = dailyCommReqBody.stPeriod;
        }
        if ((i & 4) != 0) {
            str3 = dailyCommReqBody.endPeriod;
        }
        return dailyCommReqBody.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAgentNik() {
        return this.agentNik;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStPeriod() {
        return this.stPeriod;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEndPeriod() {
        return this.endPeriod;
    }

    public final DailyCommReqBody copy(String agentNik, String stPeriod, String endPeriod) {
        j.c(agentNik, "agentNik");
        j.c(stPeriod, "stPeriod");
        j.c(endPeriod, "endPeriod");
        return new DailyCommReqBody(agentNik, stPeriod, endPeriod);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyCommReqBody)) {
            return false;
        }
        DailyCommReqBody dailyCommReqBody = (DailyCommReqBody) other;
        return j.a((Object) this.agentNik, (Object) dailyCommReqBody.agentNik) && j.a((Object) this.stPeriod, (Object) dailyCommReqBody.stPeriod) && j.a((Object) this.endPeriod, (Object) dailyCommReqBody.endPeriod);
    }

    public int hashCode() {
        String str = this.agentNik;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.stPeriod;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.endPeriod;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "DailyCommReqBody(agentNik=" + this.agentNik + ", stPeriod=" + this.stPeriod + ", endPeriod=" + this.endPeriod + ")";
    }

    public DailyCommReqBody(String str, String str2, String str3) {
        j.c(str, "agentNik");
        j.c(str2, "stPeriod");
        j.c(str3, "endPeriod");
        this.agentNik = str;
        this.stPeriod = str2;
        this.endPeriod = str3;
    }

    public final String getAgentNik() {
        return this.agentNik;
    }

    public final String getStPeriod() {
        return this.stPeriod;
    }

    public final String getEndPeriod() {
        return this.endPeriod;
    }
}
