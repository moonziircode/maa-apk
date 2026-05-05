package id.anteraja.maa.agent.model.request;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lid/anteraja/maa/agent/model/request/MaaChangePasswordRequestBody;", "Ljava/io/Serializable;", "login", BuildConfig.FLAVOR, "oldPassword", "newPassword", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLogin", "()Ljava/lang/String;", "getNewPassword", "getOldPassword", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaChangePasswordRequestBody implements Serializable {
    private final String login;
    private final String newPassword;
    private final String oldPassword;

    public MaaChangePasswordRequestBody(String str, String str2, String str3) {
        j.c(str, "login");
        j.c(str2, "oldPassword");
        j.c(str3, "newPassword");
        this.login = str;
        this.oldPassword = str2;
        this.newPassword = str3;
    }

    public final String getLogin() {
        return this.login;
    }

    public final String getOldPassword() {
        return this.oldPassword;
    }

    public final String getNewPassword() {
        return this.newPassword;
    }
}
