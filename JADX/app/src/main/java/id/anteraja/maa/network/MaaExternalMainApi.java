package id.anteraja.maa.network;

import c.b;
import c.c.a;
import c.c.j;
import c.c.o;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.model.VersionResponse;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.d.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J:\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0001\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H'¨\u0006\t"}, d2 = {"Lid/anteraja/maa/network/MaaExternalMainApi;", BuildConfig.FLAVOR, "getVersion", "Lretrofit2/Call;", "Lid/anteraja/maa/model/VersionResponse;", "requestBody", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "reqHeaders", "app_release"}, k = 1, mv = {1, 1, 15})
public interface MaaExternalMainApi {
    @o(a = "common/config")
    b<VersionResponse> a(@a Map<String, String> map, @j Map<String, String> map2);
}
