package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, d2 = {"Lid/anteraja/maa/agent/model/response/CompleteBulkyResponse;", "Ljava/io/Serializable;", "clientCode", BuildConfig.FLAVOR, "waybill", "status", "message", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getClientCode", "()Ljava/lang/String;", "getMessage", "getStatus", "getWaybill", "component1", "component2", "component3", "component4", "copy", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class CompleteBulkyResponse implements Serializable {

    @c(a = "client_code")
    private final String clientCode;
    private final String message;

    @c(a = "claim_status")
    private final String status;
    private final String waybill;

    public static /* synthetic */ CompleteBulkyResponse copy$default(CompleteBulkyResponse completeBulkyResponse, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = completeBulkyResponse.clientCode;
        }
        if ((i & 2) != 0) {
            str2 = completeBulkyResponse.waybill;
        }
        if ((i & 4) != 0) {
            str3 = completeBulkyResponse.status;
        }
        if ((i & 8) != 0) {
            str4 = completeBulkyResponse.message;
        }
        return completeBulkyResponse.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClientCode() {
        return this.clientCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWaybill() {
        return this.waybill;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final CompleteBulkyResponse copy(String clientCode, String waybill, String status, String message) {
        j.c(clientCode, "clientCode");
        j.c(waybill, "waybill");
        j.c(status, "status");
        j.c(message, "message");
        return new CompleteBulkyResponse(clientCode, waybill, status, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompleteBulkyResponse)) {
            return false;
        }
        CompleteBulkyResponse completeBulkyResponse = (CompleteBulkyResponse) other;
        return j.a((Object) this.clientCode, (Object) completeBulkyResponse.clientCode) && j.a((Object) this.waybill, (Object) completeBulkyResponse.waybill) && j.a((Object) this.status, (Object) completeBulkyResponse.status) && j.a((Object) this.message, (Object) completeBulkyResponse.message);
    }

    public int hashCode() {
        String str = this.clientCode;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.waybill;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.status;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.message;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "CompleteBulkyResponse(clientCode=" + this.clientCode + ", waybill=" + this.waybill + ", status=" + this.status + ", message=" + this.message + ")";
    }

    public CompleteBulkyResponse(String str, String str2, String str3, String str4) {
        j.c(str, "clientCode");
        j.c(str2, "waybill");
        j.c(str3, "status");
        j.c(str4, "message");
        this.clientCode = str;
        this.waybill = str2;
        this.status = str3;
        this.message = str4;
    }

    public final String getClientCode() {
        return this.clientCode;
    }

    public final String getWaybill() {
        return this.waybill;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getMessage() {
        return this.message;
    }
}
