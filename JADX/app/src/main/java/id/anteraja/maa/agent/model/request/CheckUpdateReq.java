package id.anteraja.maa.agent.model.request;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lid/anteraja/maa/agent/model/request/CheckUpdateReq;", BuildConfig.FLAVOR, "appType", BuildConfig.FLAVOR, "packageName", "versionCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppType", "()Ljava/lang/String;", "getPackageName", "getVersionCode", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class CheckUpdateReq {
    private final String appType;
    private final String packageName;
    private final String versionCode;

    public CheckUpdateReq(String str, String str2, String str3) {
        j.c(str, "appType");
        j.c(str2, "packageName");
        j.c(str3, "versionCode");
        this.appType = str;
        this.packageName = str2;
        this.versionCode = str3;
    }

    public final String getAppType() {
        return this.appType;
    }

    public /* synthetic */ CheckUpdateReq(String str, String str2, String str3, int i, g gVar) {
        this((i & 1) != 0 ? "2" : str, (i & 2) != 0 ? "id.anteraja.maa.sit" : str2, str3);
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getVersionCode() {
        return this.versionCode;
    }
}
