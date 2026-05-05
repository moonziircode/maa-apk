package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006\u0015"}, d2 = {"Lid/anteraja/maa/agent/model/response/MaaEnableTransactionResp;", "Ljava/io/Serializable;", "closedTime", BuildConfig.FLAVOR, "disableCreateOrderClosedTime", "pendingContractTermination", "hasChangedPassword", "addressBookEnabled", "(ZZZZZ)V", "getAddressBookEnabled", "()Z", "setAddressBookEnabled", "(Z)V", "getClosedTime", "setClosedTime", "getDisableCreateOrderClosedTime", "setDisableCreateOrderClosedTime", "getHasChangedPassword", "setHasChangedPassword", "getPendingContractTermination", "setPendingContractTermination", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaEnableTransactionResp implements Serializable {

    @c(a = "address_book_enabled")
    private boolean addressBookEnabled;

    @c(a = "already_closing_time")
    private boolean closedTime;

    @c(a = "no_order_after_closing_time")
    private boolean disableCreateOrderClosedTime;

    @c(a = "has_change_password")
    private boolean hasChangedPassword;

    @c(a = "pending_contract_termination")
    private boolean pendingContractTermination;

    public MaaEnableTransactionResp(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.closedTime = z;
        this.disableCreateOrderClosedTime = z2;
        this.pendingContractTermination = z3;
        this.hasChangedPassword = z4;
        this.addressBookEnabled = z5;
    }

    public final boolean getClosedTime() {
        return this.closedTime;
    }

    public final void setClosedTime(boolean z) {
        this.closedTime = z;
    }

    public final boolean getDisableCreateOrderClosedTime() {
        return this.disableCreateOrderClosedTime;
    }

    public final void setDisableCreateOrderClosedTime(boolean z) {
        this.disableCreateOrderClosedTime = z;
    }

    public final boolean getPendingContractTermination() {
        return this.pendingContractTermination;
    }

    public final void setPendingContractTermination(boolean z) {
        this.pendingContractTermination = z;
    }

    public final boolean getHasChangedPassword() {
        return this.hasChangedPassword;
    }

    public final void setHasChangedPassword(boolean z) {
        this.hasChangedPassword = z;
    }

    public final boolean getAddressBookEnabled() {
        return this.addressBookEnabled;
    }

    public final void setAddressBookEnabled(boolean z) {
        this.addressBookEnabled = z;
    }
}
