package id.anteraja.maa.agent.model;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Lid/anteraja/maa/agent/model/MaaDataQrCode;", "Ljava/io/Serializable;", "k1", BuildConfig.FLAVOR, "k2", "k3", "k4", "k5", "k6", "k7", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getK1", "()Ljava/lang/String;", "getK2", "getK3", "getK4", "getK5", "getK6", "getK7", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDataQrCode implements Serializable {
    private final String k1;
    private final String k2;
    private final String k3;
    private final String k4;
    private final String k5;
    private final String k6;
    private final String k7;

    public MaaDataQrCode(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        j.c(str, "k1");
        j.c(str2, "k2");
        j.c(str3, "k3");
        j.c(str4, "k4");
        j.c(str5, "k5");
        j.c(str6, "k6");
        j.c(str7, "k7");
        this.k1 = str;
        this.k2 = str2;
        this.k3 = str3;
        this.k4 = str4;
        this.k5 = str5;
        this.k6 = str6;
        this.k7 = str7;
    }

    public final String getK1() {
        return this.k1;
    }

    public final String getK2() {
        return this.k2;
    }

    public final String getK3() {
        return this.k3;
    }

    public final String getK4() {
        return this.k4;
    }

    public final String getK5() {
        return this.k5;
    }

    public final String getK6() {
        return this.k6;
    }

    public final String getK7() {
        return this.k7;
    }
}
