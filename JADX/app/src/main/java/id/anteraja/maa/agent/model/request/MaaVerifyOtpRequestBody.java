package id.anteraja.maa.agent.model.request;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lid/anteraja/maa/agent/model/request/MaaVerifyOtpRequestBody;", "Ljava/io/Serializable;", "nia", BuildConfig.FLAVOR, "otp", "(Ljava/lang/String;Ljava/lang/String;)V", "getNia", "()Ljava/lang/String;", "getOtp", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaVerifyOtpRequestBody implements Serializable {
    private final String nia;
    private final String otp;

    public MaaVerifyOtpRequestBody(String str, String str2) {
        j.c(str, "nia");
        j.c(str2, "otp");
        this.nia = str;
        this.otp = str2;
    }

    public final String getNia() {
        return this.nia;
    }

    public final String getOtp() {
        return this.otp;
    }
}
