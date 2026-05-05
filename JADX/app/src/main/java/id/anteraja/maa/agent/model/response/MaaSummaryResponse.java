package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lid/anteraja/maa/agent/model/response/MaaSummaryResponse;", "Ljava/io/Serializable;", "dropoff", BuildConfig.FLAVOR, "pickup", "delivery", "(III)V", "getDelivery", "()I", "getDropoff", "getPickup", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSummaryResponse implements Serializable {

    @c(a = "DELIVERY")
    private final int delivery;

    @c(a = "DROPOFF")
    private final int dropoff;

    @c(a = "PICKUP")
    private final int pickup;

    public MaaSummaryResponse(int i, int i2, int i3) {
        this.dropoff = i;
        this.pickup = i2;
        this.delivery = i3;
    }

    public final int getDropoff() {
        return this.dropoff;
    }

    public final int getPickup() {
        return this.pickup;
    }

    public final int getDelivery() {
        return this.delivery;
    }
}
