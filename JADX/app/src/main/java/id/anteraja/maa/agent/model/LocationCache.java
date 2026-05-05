package id.anteraja.maa.agent.model;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Lid/anteraja/maa/agent/model/LocationCache;", BuildConfig.FLAVOR, "()V", "latitude", BuildConfig.FLAVOR, "getLatitude", "()Ljava/lang/Double;", "setLatitude", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "longitude", "getLongitude", "setLongitude", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class LocationCache {
    public static final LocationCache INSTANCE = new LocationCache();
    private static Double latitude;
    private static Double longitude;

    private LocationCache() {
    }

    public final Double getLatitude() {
        return latitude;
    }

    public final void setLatitude(Double d2) {
        latitude = d2;
    }

    public final Double getLongitude() {
        return longitude;
    }

    public final void setLongitude(Double d2) {
        longitude = d2;
    }
}
