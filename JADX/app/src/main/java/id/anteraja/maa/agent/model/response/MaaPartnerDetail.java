package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lid/anteraja/maa/agent/model/response/MaaPartnerDetail;", "Ljava/io/Serializable;", "totalComission", BuildConfig.FLAVOR, "currentDate", BuildConfig.FLAVOR, "sopUrl", "mouUrl", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCurrentDate", "()Ljava/lang/String;", "setCurrentDate", "(Ljava/lang/String;)V", "getMouUrl", "setMouUrl", "getSopUrl", "setSopUrl", "getTotalComission", "()D", "setTotalComission", "(D)V", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPartnerDetail implements Serializable {

    @c(a = "current_commision_date")
    private String currentDate;

    @c(a = "mou_url")
    private String mouUrl;

    @c(a = "work_instruction_url")
    private String sopUrl;

    @c(a = "current_total_commision")
    private double totalComission;

    public MaaPartnerDetail(double d2, String str, String str2, String str3) {
        j.c(str, "currentDate");
        j.c(str2, "sopUrl");
        j.c(str3, "mouUrl");
        this.totalComission = d2;
        this.currentDate = str;
        this.sopUrl = str2;
        this.mouUrl = str3;
    }

    public final double getTotalComission() {
        return this.totalComission;
    }

    public final void setTotalComission(double d2) {
        this.totalComission = d2;
    }

    public final String getCurrentDate() {
        return this.currentDate;
    }

    public final void setCurrentDate(String str) {
        j.c(str, "<set-?>");
        this.currentDate = str;
    }

    public final String getSopUrl() {
        return this.sopUrl;
    }

    public final void setSopUrl(String str) {
        j.c(str, "<set-?>");
        this.sopUrl = str;
    }

    public final String getMouUrl() {
        return this.mouUrl;
    }

    public final void setMouUrl(String str) {
        j.c(str, "<set-?>");
        this.mouUrl = str;
    }
}
