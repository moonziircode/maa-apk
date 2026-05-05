package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0012\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lid/anteraja/maa/agent/model/response/PlatformInfo;", "Ljava/io/Serializable;", "clientCode", BuildConfig.FLAVOR, "clientName", "groupCode", "groupName", "cmdmCode", "insuranceFlag", BuildConfig.FLAVOR, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getClientCode", "()Ljava/lang/String;", "setClientCode", "(Ljava/lang/String;)V", "getClientName", "setClientName", "getCmdmCode", "setCmdmCode", "getGroupCode", "setGroupCode", "getGroupName", "setGroupName", "getInsuranceFlag", "()Ljava/lang/Object;", "setInsuranceFlag", "(Ljava/lang/Object;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PlatformInfo implements Serializable {

    @c(a = "client_code")
    private String clientCode;

    @c(a = "client_name")
    private String clientName;

    @c(a = "cmdm_code")
    private String cmdmCode;

    @c(a = "group_code")
    private String groupCode;

    @c(a = "group_name")
    private String groupName;

    @c(a = "insurance_flag")
    private Object insuranceFlag;

    public PlatformInfo(String str, String str2, String str3, String str4, String str5, Object obj) {
        j.c(str, "clientCode");
        j.c(str2, "clientName");
        j.c(str3, "groupCode");
        j.c(str4, "groupName");
        j.c(str5, "cmdmCode");
        j.c(obj, "insuranceFlag");
        this.clientCode = str;
        this.clientName = str2;
        this.groupCode = str3;
        this.groupName = str4;
        this.cmdmCode = str5;
        this.insuranceFlag = obj;
    }

    public final String getClientCode() {
        return this.clientCode;
    }

    public final void setClientCode(String str) {
        j.c(str, "<set-?>");
        this.clientCode = str;
    }

    public final String getClientName() {
        return this.clientName;
    }

    public final void setClientName(String str) {
        j.c(str, "<set-?>");
        this.clientName = str;
    }

    public final String getGroupCode() {
        return this.groupCode;
    }

    public final void setGroupCode(String str) {
        j.c(str, "<set-?>");
        this.groupCode = str;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final void setGroupName(String str) {
        j.c(str, "<set-?>");
        this.groupName = str;
    }

    public final String getCmdmCode() {
        return this.cmdmCode;
    }

    public final void setCmdmCode(String str) {
        j.c(str, "<set-?>");
        this.cmdmCode = str;
    }

    public final Object getInsuranceFlag() {
        return this.insuranceFlag;
    }

    public final void setInsuranceFlag(Object obj) {
        j.c(obj, "<set-?>");
        this.insuranceFlag = obj;
    }
}
