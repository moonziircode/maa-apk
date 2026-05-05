package id.anteraja.maa.agent.model.request;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u000bj\b\u0012\u0004\u0012\u00020\u0003`\f¢\u0006\u0002\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR!\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u000bj\b\u0012\u0004\u0012\u00020\u0003`\f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006\u0018"}, d2 = {"Lid/anteraja/maa/agent/model/request/ConfirmExceptionReqBody;", BuildConfig.FLAVOR, "handler", BuildConfig.FLAVOR, "agentStaffId", "waybillNo", "exceptionRemark", "exceptionInfo", "rescheduleStartTm", "rescheduleEndTm", "listImage", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "getAgentStaffId", "()Ljava/lang/String;", "getExceptionInfo", "getExceptionRemark", "getHandler", "getListImage", "()Ljava/util/ArrayList;", "getRescheduleEndTm", "getRescheduleStartTm", "getWaybillNo", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ConfirmExceptionReqBody {
    private final String agentStaffId;
    private final String exceptionInfo;
    private final String exceptionRemark;
    private final String handler;
    private final ArrayList<String> listImage;
    private final String rescheduleEndTm;
    private final String rescheduleStartTm;
    private final String waybillNo;

    public ConfirmExceptionReqBody(String str, String str2, String str3, String str4, String str5, String str6, String str7, ArrayList<String> arrayList) {
        j.c(str, "handler");
        j.c(str2, "agentStaffId");
        j.c(str3, "waybillNo");
        j.c(str4, "exceptionRemark");
        j.c(str5, "exceptionInfo");
        j.c(str6, "rescheduleStartTm");
        j.c(str7, "rescheduleEndTm");
        j.c(arrayList, "listImage");
        this.handler = str;
        this.agentStaffId = str2;
        this.waybillNo = str3;
        this.exceptionRemark = str4;
        this.exceptionInfo = str5;
        this.rescheduleStartTm = str6;
        this.rescheduleEndTm = str7;
        this.listImage = arrayList;
    }

    public final String getHandler() {
        return this.handler;
    }

    public final String getAgentStaffId() {
        return this.agentStaffId;
    }

    public final String getWaybillNo() {
        return this.waybillNo;
    }

    public final String getExceptionRemark() {
        return this.exceptionRemark;
    }

    public final String getExceptionInfo() {
        return this.exceptionInfo;
    }

    public final String getRescheduleStartTm() {
        return this.rescheduleStartTm;
    }

    public final String getRescheduleEndTm() {
        return this.rescheduleEndTm;
    }

    public final ArrayList<String> getListImage() {
        return this.listImage;
    }
}
