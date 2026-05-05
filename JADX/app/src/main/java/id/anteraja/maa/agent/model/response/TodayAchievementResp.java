package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lid/anteraja/maa/agent/model/response/TodayAchievementResp;", BuildConfig.FLAVOR, "status", BuildConfig.FLAVOR, "info", BuildConfig.FLAVOR, "content", "Lid/anteraja/maa/agent/model/response/TodayAchievement;", "(ILjava/lang/String;Lid/anteraja/maa/agent/model/response/TodayAchievement;)V", "getContent", "()Lid/anteraja/maa/agent/model/response/TodayAchievement;", "getInfo", "()Ljava/lang/String;", "getStatus", "()I", "component1", "component2", "component3", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class TodayAchievementResp {
    private final TodayAchievement content;
    private final String info;
    private final int status;

    public static /* synthetic */ TodayAchievementResp copy$default(TodayAchievementResp todayAchievementResp, int i, String str, TodayAchievement todayAchievement, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = todayAchievementResp.status;
        }
        if ((i2 & 2) != 0) {
            str = todayAchievementResp.info;
        }
        if ((i2 & 4) != 0) {
            todayAchievement = todayAchievementResp.content;
        }
        return todayAchievementResp.copy(i, str, todayAchievement);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInfo() {
        return this.info;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TodayAchievement getContent() {
        return this.content;
    }

    public final TodayAchievementResp copy(int status, String info, TodayAchievement content) {
        j.c(info, "info");
        j.c(content, "content");
        return new TodayAchievementResp(status, info, content);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof TodayAchievementResp) {
                TodayAchievementResp todayAchievementResp = (TodayAchievementResp) other;
                if (!(this.status == todayAchievementResp.status) || !j.a((Object) this.info, (Object) todayAchievementResp.info) || !j.a(this.content, todayAchievementResp.content)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.status * 31;
        String str = this.info;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        TodayAchievement todayAchievement = this.content;
        return iHashCode + (todayAchievement != null ? todayAchievement.hashCode() : 0);
    }

    public String toString() {
        return "TodayAchievementResp(status=" + this.status + ", info=" + this.info + ", content=" + this.content + ")";
    }

    public TodayAchievementResp(int i, String str, TodayAchievement todayAchievement) {
        j.c(str, "info");
        j.c(todayAchievement, "content");
        this.status = i;
        this.info = str;
        this.content = todayAchievement;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getInfo() {
        return this.info;
    }

    public final TodayAchievement getContent() {
        return this.content;
    }
}
