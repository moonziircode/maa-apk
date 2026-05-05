package id.anteraja.maa.agent.model;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lid/anteraja/maa/agent/model/MaaLeave;", BuildConfig.FLAVOR, "title", BuildConfig.FLAVOR, "status", "date", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDate", "()Ljava/lang/String;", "setDate", "(Ljava/lang/String;)V", "getStatus", "setStatus", "getTitle", "setTitle", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaLeave {
    private String date;
    private String status;
    private String title;

    public MaaLeave(String str, String str2, String str3) {
        j.c(str, "title");
        j.c(str2, "status");
        j.c(str3, "date");
        this.title = str;
        this.status = str2;
        this.date = str3;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(String str) {
        j.c(str, "<set-?>");
        this.title = str;
    }

    public final String getStatus() {
        return this.status;
    }

    public final void setStatus(String str) {
        j.c(str, "<set-?>");
        this.status = str;
    }

    public final String getDate() {
        return this.date;
    }

    public final void setDate(String str) {
        j.c(str, "<set-?>");
        this.date = str;
    }
}
