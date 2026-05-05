package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lid/anteraja/maa/agent/model/MaaHistoryTracking;", BuildConfig.FLAVOR, "message", BuildConfig.FLAVOR, "trackingCode", BuildConfig.FLAVOR, "timestamp", "(Ljava/lang/String;ILjava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "getTimestamp", "setTimestamp", "getTrackingCode", "()I", "setTrackingCode", "(I)V", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaHistoryTracking {
    private String message;
    private String timestamp;

    @c(a = "tracking_code")
    private int trackingCode;

    public MaaHistoryTracking(String str, int i, String str2) {
        j.c(str, "message");
        j.c(str2, "timestamp");
        this.message = str;
        this.trackingCode = i;
        this.timestamp = str2;
    }

    public final String getMessage() {
        return this.message;
    }

    public final void setMessage(String str) {
        j.c(str, "<set-?>");
        this.message = str;
    }

    public final int getTrackingCode() {
        return this.trackingCode;
    }

    public final void setTrackingCode(int i) {
        this.trackingCode = i;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public final void setTimestamp(String str) {
        j.c(str, "<set-?>");
        this.timestamp = str;
    }
}
