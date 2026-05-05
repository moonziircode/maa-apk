package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lid/anteraja/maa/agent/model/BulkyTask;", BuildConfig.FLAVOR, "waybill", BuildConfig.FLAVOR, "clientCode", "(Ljava/lang/String;Ljava/lang/String;)V", "getClientCode", "()Ljava/lang/String;", "getWaybill", "component1", "component2", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class BulkyTask {

    @c(a = "client_code")
    private final String clientCode;
    private final String waybill;

    public static /* synthetic */ BulkyTask copy$default(BulkyTask bulkyTask, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bulkyTask.waybill;
        }
        if ((i & 2) != 0) {
            str2 = bulkyTask.clientCode;
        }
        return bulkyTask.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWaybill() {
        return this.waybill;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getClientCode() {
        return this.clientCode;
    }

    public final BulkyTask copy(String waybill, String clientCode) {
        j.c(waybill, "waybill");
        j.c(clientCode, "clientCode");
        return new BulkyTask(waybill, clientCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BulkyTask)) {
            return false;
        }
        BulkyTask bulkyTask = (BulkyTask) other;
        return j.a((Object) this.waybill, (Object) bulkyTask.waybill) && j.a((Object) this.clientCode, (Object) bulkyTask.clientCode);
    }

    public int hashCode() {
        String str = this.waybill;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.clientCode;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "BulkyTask(waybill=" + this.waybill + ", clientCode=" + this.clientCode + ")";
    }

    public BulkyTask(String str, String str2) {
        j.c(str, "waybill");
        j.c(str2, "clientCode");
        this.waybill = str;
        this.clientCode = str2;
    }

    public final String getWaybill() {
        return this.waybill;
    }

    public final String getClientCode() {
        return this.clientCode;
    }
}
