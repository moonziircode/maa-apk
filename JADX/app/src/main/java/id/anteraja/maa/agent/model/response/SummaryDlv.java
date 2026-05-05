package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lid/anteraja/maa/agent/model/response/SummaryDlv;", BuildConfig.FLAVOR, "count", BuildConfig.FLAVOR, "shipperName", BuildConfig.FLAVOR, "(ILjava/lang/String;)V", "getCount", "()I", "getShipperName", "()Ljava/lang/String;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class SummaryDlv {
    private final int count;

    @c(a = "shipper_name")
    private final String shipperName;

    public SummaryDlv(int i, String str) {
        j.c(str, "shipperName");
        this.count = i;
        this.shipperName = str;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getShipperName() {
        return this.shipperName;
    }
}
