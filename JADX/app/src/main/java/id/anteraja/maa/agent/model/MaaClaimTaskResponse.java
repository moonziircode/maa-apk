package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006\u0015"}, d2 = {"Lid/anteraja/maa/agent/model/MaaClaimTaskResponse;", "Ljava/io/Serializable;", "orderSource", BuildConfig.FLAVOR, "bookingId", "taskCode", "status", "error", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBookingId", "()Ljava/lang/String;", "setBookingId", "(Ljava/lang/String;)V", "getError", "setError", "getOrderSource", "setOrderSource", "getStatus", "setStatus", "getTaskCode", "setTaskCode", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaClaimTaskResponse implements Serializable {

    @c(a = "claim_key")
    private String bookingId;
    private String error;

    @c(a = "order_source")
    private String orderSource;
    private String status;

    @c(a = "task_code")
    private String taskCode;

    public MaaClaimTaskResponse(String str, String str2, String str3, String str4, String str5) {
        this.orderSource = str;
        this.bookingId = str2;
        this.taskCode = str3;
        this.status = str4;
        this.error = str5;
    }

    public final String getOrderSource() {
        return this.orderSource;
    }

    public final void setOrderSource(String str) {
        this.orderSource = str;
    }

    public final String getBookingId() {
        return this.bookingId;
    }

    public final void setBookingId(String str) {
        this.bookingId = str;
    }

    public final String getTaskCode() {
        return this.taskCode;
    }

    public final void setTaskCode(String str) {
        this.taskCode = str;
    }

    public final String getStatus() {
        return this.status;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final String getError() {
        return this.error;
    }

    public final void setError(String str) {
        this.error = str;
    }
}
