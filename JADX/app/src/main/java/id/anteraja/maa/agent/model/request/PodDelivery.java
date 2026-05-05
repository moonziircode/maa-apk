package id.anteraja.maa.agent.model.request;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lid/anteraja/maa/agent/model/request/PodDelivery;", BuildConfig.FLAVOR, "ext", BuildConfig.FLAVOR, "fileName", "picType", "zoneCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getExt", "()Ljava/lang/String;", "getFileName", "getPicType", "getZoneCode", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PodDelivery {
    private final String ext;
    private final String fileName;
    private final String picType;
    private final String zoneCode;

    public PodDelivery(String str, String str2, String str3, String str4) {
        j.c(str, "ext");
        j.c(str2, "fileName");
        j.c(str3, "picType");
        j.c(str4, "zoneCode");
        this.ext = str;
        this.fileName = str2;
        this.picType = str3;
        this.zoneCode = str4;
    }

    public final String getExt() {
        return this.ext;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final String getPicType() {
        return this.picType;
    }

    public final String getZoneCode() {
        return this.zoneCode;
    }
}
