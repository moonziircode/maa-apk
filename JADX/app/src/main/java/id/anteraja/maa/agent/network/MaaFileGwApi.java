package id.anteraja.maa.agent.network;

import c.c.j;
import c.c.l;
import c.c.o;
import c.c.q;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.CommonResponse;
import io.b.g;
import java.util.Map;
import kotlin.Metadata;
import okhttp3.MultipartBody;

/* JADX INFO: renamed from: id.anteraja.maa.agent.d.h, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\tH'¨\u0006\n"}, d2 = {"Lid/anteraja/maa/agent/network/MaaFileGwApi;", BuildConfig.FLAVOR, "upload", "Lio/reactivex/Observable;", "Lid/anteraja/maa/agent/model/CommonResponse;", "reqHeaders", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "reqFile", "Lokhttp3/MultipartBody$Part;", "agent_release"}, k = 1, mv = {1, 1, 15})
public interface MaaFileGwApi {
    @o(a = "/maa_upload")
    @l
    g<CommonResponse> a(@j Map<String, String> map, @q MultipartBody.c cVar);
}
