package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lid/anteraja/maa/agent/model/PodEmailReqBody;", "Ljava/io/Serializable;", "emailTo", BuildConfig.FLAVOR, "waybill", "(Ljava/lang/String;Ljava/lang/String;)V", "getEmailTo", "()Ljava/lang/String;", "getWaybill", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PodEmailReqBody implements Serializable {

    @c(a = "email_to")
    private final String emailTo;

    @c(a = "waybill")
    private final String waybill;

    public PodEmailReqBody(String str, String str2) {
        j.c(str, "emailTo");
        j.c(str2, "waybill");
        this.emailTo = str;
        this.waybill = str2;
    }

    public final String getEmailTo() {
        return this.emailTo;
    }

    public final String getWaybill() {
        return this.waybill;
    }
}
