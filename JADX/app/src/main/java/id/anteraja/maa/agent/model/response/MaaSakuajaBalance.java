package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010¨\u0006\u0015"}, d2 = {"Lid/anteraja/maa/agent/model/response/MaaSakuajaBalance;", "Ljava/io/Serializable;", "walletCode", BuildConfig.FLAVOR, "walletId", "currency", "balance", BuildConfig.FLAVOR, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getBalance", "()I", "setBalance", "(I)V", "getCurrency", "()Ljava/lang/String;", "setCurrency", "(Ljava/lang/String;)V", "getWalletCode", "setWalletCode", "getWalletId", "setWalletId", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSakuajaBalance implements Serializable {
    private int balance;
    private String currency;
    private String walletCode;
    private String walletId;

    public MaaSakuajaBalance(String str, String str2, String str3, int i) {
        j.c(str, "walletCode");
        j.c(str2, "walletId");
        j.c(str3, "currency");
        this.walletCode = str;
        this.walletId = str2;
        this.currency = str3;
        this.balance = i;
    }

    public final String getWalletCode() {
        return this.walletCode;
    }

    public final void setWalletCode(String str) {
        j.c(str, "<set-?>");
        this.walletCode = str;
    }

    public final String getWalletId() {
        return this.walletId;
    }

    public final void setWalletId(String str) {
        j.c(str, "<set-?>");
        this.walletId = str;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final void setCurrency(String str) {
        j.c(str, "<set-?>");
        this.currency = str;
    }

    public final int getBalance() {
        return this.balance;
    }

    public final void setBalance(int i) {
        this.balance = i;
    }
}
