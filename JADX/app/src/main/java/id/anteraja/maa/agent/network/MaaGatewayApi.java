package id.anteraja.maa.agent.network;

import c.c.a;
import c.c.j;
import c.c.o;
import c.m;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.MaaUserResponse;
import io.b.g;
import java.util.Map;
import kotlin.Metadata;
import kotlinx.coroutines.Deferred;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: id.anteraja.maa.agent.d.i, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J:\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0001\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H'J:\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0001\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H'J@\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\n2\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0001\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H'J:\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0001\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H'¨\u0006\u000f"}, d2 = {"Lid/anteraja/maa/agent/network/MaaGatewayApi;", BuildConfig.FLAVOR, "getToken", "Lio/reactivex/Observable;", "Lid/anteraja/maa/agent/model/MaaUserResponse;", "reqBody", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "reqHeaders", "getTokenDef", "Lkotlinx/coroutines/Deferred;", "updatePushTokenAsync", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "updateToken", "agent_release"}, k = 1, mv = {1, 1, 15})
public interface MaaGatewayApi {
    @o(a = "user/cas/login")
    Deferred<MaaUserResponse> a(@a Map<String, String> map, @j Map<String, String> map2);

    @o(a = "resource/device/pushToken/update")
    g<MaaUserResponse> b(@a Map<String, String> map, @j Map<String, String> map2);

    @o(a = "resource/device/pushToken/update")
    Deferred<m<ResponseBody>> c(@a Map<String, String> map, @j Map<String, String> map2);
}
