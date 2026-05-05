package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lid/anteraja/maa/agent/model/BizaClientInfoReqBody;", "Ljava/io/Serializable;", "clientCode", BuildConfig.FLAVOR, "groupCode", "(Ljava/lang/String;Ljava/lang/String;)V", "getClientCode", "()Ljava/lang/String;", "getGroupCode", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class BizaClientInfoReqBody implements Serializable {

    @c(a = "client_code")
    private final String clientCode;

    @c(a = "group_code")
    private final String groupCode;

    public BizaClientInfoReqBody() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public BizaClientInfoReqBody(String str, String str2) {
        j.c(str, "clientCode");
        j.c(str2, "groupCode");
        this.clientCode = str;
        this.groupCode = str2;
    }

    public final String getClientCode() {
        return this.clientCode;
    }

    public /* synthetic */ BizaClientInfoReqBody(String str, String str2, int i, g gVar) {
        this((i & 1) != 0 ? BuildConfig.FLAVOR : str, (i & 2) != 0 ? BuildConfig.FLAVOR : str2);
    }

    public final String getGroupCode() {
        return this.groupCode;
    }
}
