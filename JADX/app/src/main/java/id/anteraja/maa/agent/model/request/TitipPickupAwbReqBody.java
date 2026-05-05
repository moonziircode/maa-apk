package id.anteraja.maa.agent.model.request;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lid/anteraja/maa/agent/model/request/TitipPickupAwbReqBody;", BuildConfig.FLAVOR, "courierId", BuildConfig.FLAVOR, "(Ljava/lang/String;)V", "getCourierId", "()Ljava/lang/String;", "component1", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class TitipPickupAwbReqBody {
    private final String courierId;

    public static /* synthetic */ TitipPickupAwbReqBody copy$default(TitipPickupAwbReqBody titipPickupAwbReqBody, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = titipPickupAwbReqBody.courierId;
        }
        return titipPickupAwbReqBody.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCourierId() {
        return this.courierId;
    }

    public final TitipPickupAwbReqBody copy(String courierId) {
        j.c(courierId, "courierId");
        return new TitipPickupAwbReqBody(courierId);
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof TitipPickupAwbReqBody) && j.a((Object) this.courierId, (Object) ((TitipPickupAwbReqBody) other).courierId);
        }
        return true;
    }

    public int hashCode() {
        String str = this.courierId;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "TitipPickupAwbReqBody(courierId=" + this.courierId + ")";
    }

    public TitipPickupAwbReqBody(String str) {
        j.c(str, "courierId");
        this.courierId = str;
    }

    public final String getCourierId() {
        return this.courierId;
    }
}
