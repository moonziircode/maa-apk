package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f¢\u0006\u0002\u0010\rJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u0019\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fHÆ\u0003J_\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011R*\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lid/anteraja/maa/agent/model/MaaTaskList;", "Ljava/io/Serializable;", "orderSource", BuildConfig.FLAVOR, "client", "clientName", "group", "ownerName", "ownerPhone", "tasks", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTask;", "Lkotlin/collections/ArrayList;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "getClient", "()Ljava/lang/String;", "setClient", "(Ljava/lang/String;)V", "getClientName", "setClientName", "getGroup", "setGroup", "getOrderSource", "setOrderSource", "getOwnerName", "setOwnerName", "getOwnerPhone", "setOwnerPhone", "getTasks", "()Ljava/util/ArrayList;", "setTasks", "(Ljava/util/ArrayList;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class MaaTaskList implements Serializable {

    @c(a = "client")
    private String client;

    @c(a = "client_name")
    private String clientName;
    private String group;

    @c(a = "order_source")
    private String orderSource;

    @c(a = "ownership_name")
    private String ownerName;

    @c(a = "ownership_phone")
    private String ownerPhone;
    private ArrayList<MaaTask> tasks;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MaaTaskList copy$default(MaaTaskList maaTaskList, String str, String str2, String str3, String str4, String str5, String str6, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            str = maaTaskList.orderSource;
        }
        if ((i & 2) != 0) {
            str2 = maaTaskList.client;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = maaTaskList.clientName;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = maaTaskList.group;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = maaTaskList.ownerName;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = maaTaskList.ownerPhone;
        }
        String str11 = str6;
        if ((i & 64) != 0) {
            arrayList = maaTaskList.tasks;
        }
        return maaTaskList.copy(str, str7, str8, str9, str10, str11, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderSource() {
        return this.orderSource;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getClient() {
        return this.client;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getClientName() {
        return this.clientName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGroup() {
        return this.group;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOwnerName() {
        return this.ownerName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOwnerPhone() {
        return this.ownerPhone;
    }

    public final ArrayList<MaaTask> component7() {
        return this.tasks;
    }

    public final MaaTaskList copy(String orderSource, String client, String clientName, String group, String ownerName, String ownerPhone, ArrayList<MaaTask> tasks) {
        j.c(orderSource, "orderSource");
        j.c(client, "client");
        j.c(clientName, "clientName");
        j.c(group, "group");
        j.c(ownerName, "ownerName");
        j.c(ownerPhone, "ownerPhone");
        j.c(tasks, "tasks");
        return new MaaTaskList(orderSource, client, clientName, group, ownerName, ownerPhone, tasks);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MaaTaskList)) {
            return false;
        }
        MaaTaskList maaTaskList = (MaaTaskList) other;
        return j.a((Object) this.orderSource, (Object) maaTaskList.orderSource) && j.a((Object) this.client, (Object) maaTaskList.client) && j.a((Object) this.clientName, (Object) maaTaskList.clientName) && j.a((Object) this.group, (Object) maaTaskList.group) && j.a((Object) this.ownerName, (Object) maaTaskList.ownerName) && j.a((Object) this.ownerPhone, (Object) maaTaskList.ownerPhone) && j.a(this.tasks, maaTaskList.tasks);
    }

    public int hashCode() {
        String str = this.orderSource;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.client;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.clientName;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.group;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.ownerName;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.ownerPhone;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        ArrayList<MaaTask> arrayList = this.tasks;
        return iHashCode6 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        return "MaaTaskList(orderSource=" + this.orderSource + ", client=" + this.client + ", clientName=" + this.clientName + ", group=" + this.group + ", ownerName=" + this.ownerName + ", ownerPhone=" + this.ownerPhone + ", tasks=" + this.tasks + ")";
    }

    public MaaTaskList(String str, String str2, String str3, String str4, String str5, String str6, ArrayList<MaaTask> arrayList) {
        j.c(str, "orderSource");
        j.c(str2, "client");
        j.c(str3, "clientName");
        j.c(str4, "group");
        j.c(str5, "ownerName");
        j.c(str6, "ownerPhone");
        j.c(arrayList, "tasks");
        this.orderSource = str;
        this.client = str2;
        this.clientName = str3;
        this.group = str4;
        this.ownerName = str5;
        this.ownerPhone = str6;
        this.tasks = arrayList;
    }

    public final String getOrderSource() {
        return this.orderSource;
    }

    public final void setOrderSource(String str) {
        j.c(str, "<set-?>");
        this.orderSource = str;
    }

    public final String getClient() {
        return this.client;
    }

    public final void setClient(String str) {
        j.c(str, "<set-?>");
        this.client = str;
    }

    public final String getClientName() {
        return this.clientName;
    }

    public final void setClientName(String str) {
        j.c(str, "<set-?>");
        this.clientName = str;
    }

    public final String getGroup() {
        return this.group;
    }

    public final void setGroup(String str) {
        j.c(str, "<set-?>");
        this.group = str;
    }

    public final String getOwnerName() {
        return this.ownerName;
    }

    public final void setOwnerName(String str) {
        j.c(str, "<set-?>");
        this.ownerName = str;
    }

    public final String getOwnerPhone() {
        return this.ownerPhone;
    }

    public final void setOwnerPhone(String str) {
        j.c(str, "<set-?>");
        this.ownerPhone = str;
    }

    public final ArrayList<MaaTask> getTasks() {
        return this.tasks;
    }

    public final void setTasks(ArrayList<MaaTask> arrayList) {
        j.c(arrayList, "<set-?>");
        this.tasks = arrayList;
    }
}
