package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lid/anteraja/maa/agent/model/response/DisplayOutInfo;", BuildConfig.FLAVOR, "agentId", BuildConfig.FLAVOR, "toggleDisplayOut", BuildConfig.FLAVOR, "(Ljava/lang/String;Z)V", "getAgentId", "()Ljava/lang/String;", "getToggleDisplayOut", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class DisplayOutInfo {

    @c(a = "agent_id")
    private final String agentId;

    @c(a = "toggle_display_out")
    private final boolean toggleDisplayOut;

    public static /* synthetic */ DisplayOutInfo copy$default(DisplayOutInfo displayOutInfo, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = displayOutInfo.agentId;
        }
        if ((i & 2) != 0) {
            z = displayOutInfo.toggleDisplayOut;
        }
        return displayOutInfo.copy(str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAgentId() {
        return this.agentId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getToggleDisplayOut() {
        return this.toggleDisplayOut;
    }

    public final DisplayOutInfo copy(String agentId, boolean toggleDisplayOut) {
        j.c(agentId, "agentId");
        return new DisplayOutInfo(agentId, toggleDisplayOut);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof DisplayOutInfo) {
                DisplayOutInfo displayOutInfo = (DisplayOutInfo) other;
                if (j.a((Object) this.agentId, (Object) displayOutInfo.agentId)) {
                    if (this.toggleDisplayOut == displayOutInfo.toggleDisplayOut) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        String str = this.agentId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        boolean z = this.toggleDisplayOut;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public String toString() {
        return "DisplayOutInfo(agentId=" + this.agentId + ", toggleDisplayOut=" + this.toggleDisplayOut + ")";
    }

    public DisplayOutInfo(String str, boolean z) {
        j.c(str, "agentId");
        this.agentId = str;
        this.toggleDisplayOut = z;
    }

    public final String getAgentId() {
        return this.agentId;
    }

    public final boolean getToggleDisplayOut() {
        return this.toggleDisplayOut;
    }
}
