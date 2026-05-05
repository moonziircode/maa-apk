package id.anteraja.maa.agent.model;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lid/anteraja/maa/agent/model/Commission;", "Ljava/io/Serializable;", "date", BuildConfig.FLAVOR, "countAwb", BuildConfig.FLAVOR, "totalCommission", BuildConfig.FLAVOR, "(Ljava/lang/String;ID)V", "getCountAwb", "()I", "getDate", "()Ljava/lang/String;", "getTotalCommission", "()D", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class Commission implements Serializable {
    private final int countAwb;
    private final String date;
    private final double totalCommission;

    public Commission(String str, int i, double d2) {
        j.c(str, "date");
        this.date = str;
        this.countAwb = i;
        this.totalCommission = d2;
    }

    public final String getDate() {
        return this.date;
    }

    public final int getCountAwb() {
        return this.countAwb;
    }

    public final double getTotalCommission() {
        return this.totalCommission;
    }
}
