package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\u0003HÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lid/anteraja/maa/agent/model/DeleteAddressReq;", BuildConfig.FLAVOR, "id", BuildConfig.FLAVOR, "(I)V", "getId", "()I", "component1", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", "toString", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class DeleteAddressReq {

    @c(a = "address_book_id")
    private final int id;

    public static /* synthetic */ DeleteAddressReq copy$default(DeleteAddressReq deleteAddressReq, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = deleteAddressReq.id;
        }
        return deleteAddressReq.copy(i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    public final DeleteAddressReq copy(int id2) {
        return new DeleteAddressReq(id2);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof DeleteAddressReq) {
                if (this.id == ((DeleteAddressReq) other).id) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.id;
    }

    public String toString() {
        return "DeleteAddressReq(id=" + this.id + ")";
    }

    public DeleteAddressReq(int i) {
        this.id = i;
    }

    public final int getId() {
        return this.id;
    }
}
