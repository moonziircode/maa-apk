package id.anteraja.maa.agent.model.request;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lid/anteraja/maa/agent/model/request/TodayAchievementReqBody;", BuildConfig.FLAVOR, "agentNik", BuildConfig.FLAVOR, "(Ljava/lang/String;)V", "getAgentNik", "()Ljava/lang/String;", "component1", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class TodayAchievementReqBody {

    @c(a = "p_agent_nik")
    private final String agentNik;

    public static /* synthetic */ TodayAchievementReqBody copy$default(TodayAchievementReqBody todayAchievementReqBody, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = todayAchievementReqBody.agentNik;
        }
        return todayAchievementReqBody.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAgentNik() {
        return this.agentNik;
    }

    public final TodayAchievementReqBody copy(String agentNik) {
        j.c(agentNik, "agentNik");
        return new TodayAchievementReqBody(agentNik);
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof TodayAchievementReqBody) && j.a((Object) this.agentNik, (Object) ((TodayAchievementReqBody) other).agentNik);
        }
        return true;
    }

    public int hashCode() {
        String str = this.agentNik;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "TodayAchievementReqBody(agentNik=" + this.agentNik + ")";
    }

    public TodayAchievementReqBody(String str) {
        j.c(str, "agentNik");
        this.agentNik = str;
    }

    public final String getAgentNik() {
        return this.agentNik;
    }
}
