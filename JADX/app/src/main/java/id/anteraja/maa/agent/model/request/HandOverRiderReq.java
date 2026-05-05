package id.anteraja.maa.agent.model.request;

import com.karumi.dexter.BuildConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lid/anteraja/maa/agent/model/request/HandOverRiderReq;", BuildConfig.FLAVOR, "taskNo", BuildConfig.FLAVOR, "listTitipPickupAwb", BuildConfig.FLAVOR, "listDropoffAwb", "extInfo", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getExtInfo", "()Ljava/lang/String;", "getListDropoffAwb", "()Ljava/util/List;", "getListTitipPickupAwb", "getTaskNo", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class HandOverRiderReq {
    private final String extInfo;
    private final List<String> listDropoffAwb;
    private final List<String> listTitipPickupAwb;
    private final String taskNo;

    public HandOverRiderReq(String str, List<String> list, List<String> list2, String str2) {
        j.c(str, "taskNo");
        j.c(list, "listTitipPickupAwb");
        j.c(list2, "listDropoffAwb");
        j.c(str2, "extInfo");
        this.taskNo = str;
        this.listTitipPickupAwb = list;
        this.listDropoffAwb = list2;
        this.extInfo = str2;
    }

    public final String getTaskNo() {
        return this.taskNo;
    }

    public final List<String> getListTitipPickupAwb() {
        return this.listTitipPickupAwb;
    }

    public final List<String> getListDropoffAwb() {
        return this.listDropoffAwb;
    }

    public final String getExtInfo() {
        return this.extInfo;
    }
}
