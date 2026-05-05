package id.anteraja.maa.agent.network;

import c.c.f;
import c.c.j;
import c.c.o;
import c.c.s;
import c.c.t;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.BizaClientInfoReqBody;
import id.anteraja.maa.agent.model.BizaQrCode;
import id.anteraja.maa.agent.model.BulkyTask;
import id.anteraja.maa.agent.model.ClaimBulkyResponse;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.PodEmailReqBody;
import id.anteraja.maa.agent.model.UpdateBulkyResponse;
import id.anteraja.maa.agent.model.request.MaaClaimTaskRequestBody;
import id.anteraja.maa.agent.model.request.MaaCreateBizaTaskReqBody;
import id.anteraja.maa.agent.model.request.MaaCreateTaskRequestBody;
import id.anteraja.maa.agent.model.request.MaaSendEmailRequestBody;
import id.anteraja.maa.agent.model.request.MaaSetRemarksRequestBody;
import id.anteraja.maa.agent.model.request.RemoveTaskReqBody;
import id.anteraja.maa.agent.model.request.UpdateBulkyTaskReqBody;
import id.anteraja.maa.agent.model.response.BizaClientInfoResponseBody;
import id.anteraja.maa.agent.model.response.BulkyResponseBody;
import id.anteraja.maa.agent.model.response.DeliverySummaryRespBody;
import id.anteraja.maa.agent.model.response.MaaClaimTaskResponseBody;
import id.anteraja.maa.agent.model.response.MaaCreateTaskResponseBody;
import id.anteraja.maa.agent.model.response.MaaGetLabelResponseBody;
import id.anteraja.maa.agent.model.response.MaaHistoryTaskResponseBody;
import id.anteraja.maa.agent.model.response.MaaInsuranceFeeResponseBody;
import id.anteraja.maa.agent.model.response.MaaItemCategoriesResponseBody;
import id.anteraja.maa.agent.model.response.MaaResponseBody;
import id.anteraja.maa.agent.model.response.MaaSearchTaskResponseBody;
import id.anteraja.maa.agent.model.response.MaaSendEmailResponseBody;
import id.anteraja.maa.agent.model.response.MaaTariffResponseBody;
import id.anteraja.maa.agent.model.response.MaaTaskListResponseBody;
import id.anteraja.maa.agent.model.response.MaaTrackingResponseBody;
import id.anteraja.maa.agent.model.response.PaymentTaskDetailResponse;
import id.anteraja.maa.agent.model.response.TasklistResponse;
import io.b.g;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: id.anteraja.maa.agent.d.g, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009a\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\bH'J8\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0001\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\u0005\u001a\u00020\r2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J8\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0001\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\u0005\u001a\u00020\r2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J8\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0013\u001a\u00020\f2\b\b\u0001\u0010\u0014\u001a\u00020\f2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J>\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00032\u0018\b\u0001\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u00192\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J>\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00032\u0018\b\u0001\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u00192\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J>\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00032\u0018\b\u0001\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u001d0\u0017j\b\u0012\u0004\u0012\u00020\u001d`\u00192\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J>\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00032\u0018\b\u0001\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u001f0\u0017j\b\u0012\u0004\u0012\u00020\u001f`\u00192\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J>\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u00032\u0018\b\u0001\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u001d0\u0017j\b\u0012\u0004\u0012\u00020\u001d`\u00192\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'JB\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00032\b\b\u0001\u0010\u0013\u001a\u00020\f2\b\b\u0001\u0010\u0014\u001a\u00020\f2\b\b\u0001\u0010$\u001a\u00020\f2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J.\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00032\b\b\u0001\u0010'\u001a\u00020\f2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J5\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u00032\n\b\u0003\u0010*\u001a\u0004\u0018\u00010+2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'¢\u0006\u0002\u0010,J:\u0010-\u001a\b\u0012\u0004\u0012\u00020)0\u00032\b\b\u0001\u0010.\u001a\u00020/2\n\b\u0001\u00100\u001a\u0004\u0018\u00010\f2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'Jb\u00101\u001a\b\u0012\u0004\u0012\u0002020\u00032\b\b\u0001\u00103\u001a\u00020\f2\n\b\u0003\u00104\u001a\u0004\u0018\u00010\f2\b\b\u0001\u00105\u001a\u00020\f2\b\b\u0001\u00106\u001a\u00020/2\b\b\u0001\u00107\u001a\u00020\f2\b\b\u0001\u00108\u001a\u00020\f2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J.\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u00032\b\b\u0001\u0010;\u001a\u00020\f2\b\b\u0001\u0010<\u001a\u00020+2\n\b\u0003\u0010=\u001a\u0004\u0018\u00010\fH'J$\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\u00032\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J.\u0010@\u001a\b\u0012\u0004\u0012\u00020A0\u00032\b\b\u0001\u0010B\u001a\u00020\f2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J.\u0010C\u001a\b\u0012\u0004\u0012\u00020D0\u00032\b\b\u0001\u0010'\u001a\u00020\f2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J\u008d\u0001\u0010E\u001a\b\u0012\u0004\u0012\u00020F0\u00032\b\b\u0001\u0010G\u001a\u00020\f2\b\b\u0001\u0010H\u001a\u00020\f2\b\b\u0001\u0010I\u001a\u00020\f2\b\b\u0001\u0010J\u001a\u00020\f2\n\b\u0001\u0010K\u001a\u0004\u0018\u00010\f2\n\b\u0001\u0010L\u001a\u0004\u0018\u00010M2\n\b\u0001\u0010N\u001a\u0004\u0018\u00010M2\n\b\u0001\u0010O\u001a\u0004\u0018\u00010M2\n\b\u0001\u0010B\u001a\u0004\u0018\u00010\f2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'¢\u0006\u0002\u0010PJk\u0010Q\u001a\b\u0012\u0004\u0012\u00020F0\u00032\b\b\u0001\u0010G\u001a\u00020\f2\b\b\u0001\u0010H\u001a\u00020\f2\b\b\u0001\u0010I\u001a\u00020\f2\n\b\u0001\u0010L\u001a\u0004\u0018\u00010M2\n\b\u0001\u0010N\u001a\u0004\u0018\u00010M2\n\b\u0001\u0010O\u001a\u0004\u0018\u00010M2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'¢\u0006\u0002\u0010RJX\u0010S\u001a\b\u0012\u0004\u0012\u00020T0\u00032\b\b\u0003\u0010U\u001a\u00020\f2\b\b\u0003\u00103\u001a\u00020\f2\n\b\u0003\u00104\u001a\u0004\u0018\u00010\f2\b\b\u0001\u00107\u001a\u00020+2\b\b\u0001\u00108\u001a\u00020+2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J8\u0010V\u001a\b\u0012\u0004\u0012\u00020T0\u00032\b\b\u0001\u00103\u001a\u00020\f2\b\b\u0001\u00108\u001a\u00020\f2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J8\u0010W\u001a\b\u0012\u0004\u0012\u00020X0\u00032\b\b\u0001\u0010K\u001a\u00020\f2\b\b\u0001\u0010Y\u001a\u00020\f2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'JX\u0010Z\u001a\b\u0012\u0004\u0012\u0002020\u00032\b\b\u0001\u00106\u001a\u00020/2\b\b\u0001\u00103\u001a\u00020\f2\n\b\u0003\u00104\u001a\u0004\u0018\u00010\f2\b\b\u0001\u00107\u001a\u00020\f2\b\b\u0001\u00108\u001a\u00020\f2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J8\u0010[\u001a\b\u0012\u0004\u0012\u00020#0\u00032\b\b\u0001\u0010\u0013\u001a\u00020\f2\b\b\u0001\u0010\u0014\u001a\u00020\f2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J8\u0010\\\u001a\b\u0012\u0004\u0012\u00020#0\u00032\b\b\u0001\u0010\u0013\u001a\u00020\f2\b\b\u0001\u0010\u0014\u001a\u00020\f2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J.\u0010]\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00032\b\b\u0001\u0010\u0005\u001a\u00020^2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J8\u0010_\u001a\b\u0012\u0004\u0012\u00020!0\u00032\b\b\u0001\u0010`\u001a\u00020\f2\b\b\u0001\u0010\u0014\u001a\u00020\f2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J8\u0010a\u001a\b\u0012\u0004\u0012\u00020!0\u00032\b\b\u0001\u0010`\u001a\u00020\f2\b\b\u0001\u0010\u0014\u001a\u00020\f2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J\"\u0010b\u001a\b\u0012\u0004\u0012\u00020c0\u00032\b\b\u0001\u0010K\u001a\u00020\f2\b\b\u0001\u0010\u0005\u001a\u00020dH'J.\u0010e\u001a\b\u0012\u0004\u0012\u00020D0\u00032\b\b\u0001\u0010\u0005\u001a\u00020f2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J8\u0010g\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00032\b\b\u0001\u0010K\u001a\u00020\f2\b\b\u0001\u0010\u0005\u001a\u00020h2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J8\u0010i\u001a\b\u0012\u0004\u0012\u00020j0\u00032\b\b\u0001\u0010k\u001a\u00020\f2\b\b\u0001\u0010\u0005\u001a\u00020l2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J8\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010K\u001a\u00020\f2\b\b\u0001\u0010\u0005\u001a\u00020\u001d2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J8\u0010n\u001a\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010K\u001a\u00020\f2\b\b\u0001\u0010\u0005\u001a\u00020\u001f2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J8\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010K\u001a\u00020\f2\b\b\u0001\u0010\u0005\u001a\u00020\u001d2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'J.\u0010p\u001a\b\u0012\u0004\u0012\u00020q0\u00032\b\b\u0001\u0010K\u001a\u00020\f2\b\b\u0001\u0010\u0014\u001a\u00020\f2\n\b\u0001\u0010r\u001a\u0004\u0018\u00010sH'J,\u0010t\u001a\b\u0012\u0004\u0012\u00020q0\u00032\b\b\u0001\u0010K\u001a\u00020\f2\b\b\u0001\u0010\u0014\u001a\u00020\f2\b\b\u0001\u0010\u0005\u001a\u00020uH'J.\u0010v\u001a\b\u0012\u0004\u0012\u00020w0\u00032\b\b\u0001\u0010x\u001a\u00020\f2\u0014\b\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fH'¨\u0006y"}, d2 = {"Lid/anteraja/maa/agent/network/MaaDropoffApi;", BuildConfig.FLAVOR, "bizaClientInfo", "Lio/reactivex/Observable;", "Lid/anteraja/maa/agent/model/response/BizaClientInfoResponseBody;", "reqBody", "Lid/anteraja/maa/agent/model/BizaClientInfoReqBody;", "bizaClientInfoQr", "Lid/anteraja/maa/agent/model/BizaQrCode;", "claimTask", "Lid/anteraja/maa/agent/model/response/MaaClaimTaskResponseBody;", "number", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/request/MaaClaimTaskRequestBody;", "reqHeaders", BuildConfig.FLAVOR, "claimTaskVer2", "completeTask", "Lid/anteraja/maa/agent/model/response/MaaCreateTaskResponseBody;", "awb", "agentStaffId", "completeTaskBulky", "Lid/anteraja/maa/agent/model/response/BulkyResponseBody;", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/BulkyTask;", "Lkotlin/collections/ArrayList;", "completeTaskBulkyVer2", "createTask", "Lid/anteraja/maa/agent/model/CommonResponse;", "Lid/anteraja/maa/agent/model/request/MaaCreateTaskRequestBody;", "createTaskBiza", "Lid/anteraja/maa/agent/model/request/MaaCreateBizaTaskReqBody;", "createTaskNew", "Lid/anteraja/maa/agent/model/response/MaaSearchTaskResponseBody;", "getAddressDetailsTracking", "Lid/anteraja/maa/agent/model/response/MaaTrackingResponseBody;", "ownerProof", "getDeliverySummary", "Lid/anteraja/maa/agent/model/response/DeliverySummaryRespBody;", "type", "getDropoffOnhold", "Lid/anteraja/maa/agent/model/response/TasklistResponse;", "backDay", BuildConfig.FLAVOR, "(Ljava/lang/Integer;Ljava/util/Map;)Lio/reactivex/Observable;", "getDropoffVer2", "delay", BuildConfig.FLAVOR, "paidStatus", "getInformasiOrder", "Lid/anteraja/maa/agent/model/response/MaaTaskListResponseBody;", "state", "key", "group", "grouped", "page", "size", "getInsuranceFee", "Lid/anteraja/maa/agent/model/response/MaaInsuranceFeeResponseBody;", "itemCategory", "itemPrice", "cmdmCode", "getItemCategories", "Lid/anteraja/maa/agent/model/response/MaaItemCategoriesResponseBody;", "getLabel", "Lid/anteraja/maa/agent/model/response/MaaGetLabelResponseBody;", "clientCode", "getPodReport", "Lokhttp3/ResponseBody;", "getRateWithProductCode", "Lid/anteraja/maa/agent/model/response/MaaTariffResponseBody;", "origin", "destination", "weight", "productCode", "taskCode", "width", BuildConfig.FLAVOR, "height", "length", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/util/Map;)Lio/reactivex/Observable;", "getRates", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/Map;)Lio/reactivex/Observable;", "getSerahList", "Lid/anteraja/maa/agent/model/response/MaaHistoryTaskResponseBody;", "status", "getTaskByAwb", "getTaskDetail", "Lid/anteraja/maa/agent/model/response/PaymentTaskDetailResponse;", "bookingId", "getTaskList", "getTracking", "getTrackingAddressDetail", "removeUnpaidTask", "Lid/anteraja/maa/agent/model/request/RemoveTaskReqBody;", "searchTask", "phoneNumber", "searchTaskVer2", "sendEmail", "Lid/anteraja/maa/agent/model/response/MaaSendEmailResponseBody;", "Lid/anteraja/maa/agent/model/request/MaaSendEmailRequestBody;", "sendPodEmail", "Lid/anteraja/maa/agent/model/PodEmailReqBody;", "setRemarks", "Lid/anteraja/maa/agent/model/request/MaaSetRemarksRequestBody;", "updateBulkyTask", "Lid/anteraja/maa/agent/model/UpdateBulkyResponse;", "waybill", "Lid/anteraja/maa/agent/model/request/UpdateBulkyTaskReqBody;", "updateTask", "updateTaskBiza", "updateTaskTokopedia", "uploadImage", "Lid/anteraja/maa/agent/model/response/MaaResponseBody;", "file", "Lokhttp3/MultipartBody$Part;", "uploadImage1", "Lokhttp3/RequestBody;", "validateTask", "Lid/anteraja/maa/agent/model/ClaimBulkyResponse;", "bookingid", "agent_release"}, k = 1, mv = {1, 1, 15})
public interface MaaDropoffApi {
    @o(a = "biza/clientInformation")
    g<BizaClientInfoResponseBody> a(@c.c.a BizaClientInfoReqBody bizaClientInfoReqBody);

    @o(a = "biza/clientInformation/qrCode")
    g<BizaClientInfoResponseBody> a(@c.c.a BizaQrCode bizaQrCode);

    @o(a = "order/report/jobEmailRequest")
    g<ResponseBody> a(@c.c.a PodEmailReqBody podEmailReqBody, @j Map<String, String> map);

    @o(a = "task/v2/void")
    g<CommonResponse> a(@c.c.a RemoveTaskReqBody removeTaskReqBody, @j Map<String, String> map);

    @f(a = "order/v2/task/dropoff/on-hold")
    g<TasklistResponse> a(@t(a = "back_day") Integer num, @j Map<String, String> map);

    @f(a = "insurance")
    g<MaaInsuranceFeeResponseBody> a(@t(a = "item_category") String str, @t(a = "item_price") int i, @t(a = "cmdm_code") String str2);

    @o(a = "order/claim/{number}")
    g<MaaClaimTaskResponseBody> a(@s(a = "number") String str, @c.c.a MaaClaimTaskRequestBody maaClaimTaskRequestBody, @j Map<String, String> map);

    @o(a = "tokopedia/dropoff/{taskCode}")
    g<MaaCreateTaskResponseBody> a(@s(a = "taskCode") String str, @c.c.a MaaCreateTaskRequestBody maaCreateTaskRequestBody, @j Map<String, String> map);

    @o(a = "dropoff/{taskCode}/email")
    g<MaaSendEmailResponseBody> a(@s(a = "taskCode") String str, @c.c.a MaaSendEmailRequestBody maaSendEmailRequestBody);

    @o(a = "task/dropoff/{taskCode}/remark")
    g<CommonResponse> a(@s(a = "taskCode") String str, @c.c.a MaaSetRemarksRequestBody maaSetRemarksRequestBody, @j Map<String, String> map);

    @o(a = "taskBulky/dropoff/{waybill}")
    g<UpdateBulkyResponse> a(@s(a = "waybill") String str, @c.c.a UpdateBulkyTaskReqBody updateBulkyTaskReqBody, @j Map<String, String> map);

    @f(a = "task/dropoff")
    g<MaaHistoryTaskResponseBody> a(@t(a = "status") String str, @t(a = "state") String str2, @t(a = "key") String str3, @t(a = "page") int i, @t(a = "size") int i2, @j Map<String, String> map);

    @f(a = "rates")
    g<MaaTariffResponseBody> a(@t(a = "origin") String str, @t(a = "destination") String str2, @t(a = "weight") String str3, @t(a = "width") Double d2, @t(a = "height") Double d3, @t(a = "length") Double d4, @j Map<String, String> map);

    @f(a = "rates")
    g<MaaTariffResponseBody> a(@t(a = "origin") String str, @t(a = "destination") String str2, @t(a = "weight") String str3, @t(a = "product_code") String str4, @t(a = "task_code") String str5, @t(a = "width") Double d2, @t(a = "height") Double d3, @t(a = "length") Double d4, @t(a = "client_code") String str6, @j Map<String, String> map);

    @f(a = "tracking")
    g<MaaTrackingResponseBody> a(@t(a = "waybill") String str, @t(a = "agent_staff_id") String str2, @t(a = "ownership_proof") String str3, @j Map<String, String> map);

    @f(a = "order/v2/task/dropoff/detail")
    g<PaymentTaskDetailResponse> a(@t(a = "task_code") String str, @t(a = "booking_id") String str2, @j Map<String, String> map);

    @o(a = "task/dropoff/{taskCode}/remark/image")
    g<MaaResponseBody> a(@s(a = "taskCode") String str, @t(a = "agent_staff_id") String str2, @c.c.a RequestBody requestBody);

    @f(a = "order/search/{bookingid}/bulky")
    g<ClaimBulkyResponse> a(@s(a = "bookingid") String str, @j Map<String, String> map);

    @o(a = "task/dropoff")
    g<CommonResponse> a(@c.c.a ArrayList<MaaCreateTaskRequestBody> arrayList, @j Map<String, String> map);

    @f(a = "insurance/item/category")
    g<MaaItemCategoriesResponseBody> a(@j Map<String, String> map);

    @f(a = "task/dropoff")
    g<MaaTaskListResponseBody> a(@t(a = "grouped") boolean z, @t(a = "state") String str, @t(a = "key") String str2, @t(a = "page") String str3, @t(a = "size") String str4, @j Map<String, String> map);

    @f(a = "order/v2/task/dropoff")
    g<TasklistResponse> a(@t(a = "delay") boolean z, @t(a = "paidStatus") String str, @j Map<String, String> map);

    @o(a = "order/v2/claim/{number}")
    g<MaaClaimTaskResponseBody> b(@s(a = "number") String str, @c.c.a MaaClaimTaskRequestBody maaClaimTaskRequestBody, @j Map<String, String> map);

    @o(a = "order/v2/dropoff/{taskCode}")
    g<MaaCreateTaskResponseBody> b(@s(a = "taskCode") String str, @c.c.a MaaCreateTaskRequestBody maaCreateTaskRequestBody, @j Map<String, String> map);

    @f(a = "order/search/{phoneNumber}")
    g<MaaSearchTaskResponseBody> b(@s(a = "phoneNumber") String str, @t(a = "agent_staff_id") String str2, @j Map<String, String> map);

    @f(a = "task/dropoff/{clientCode}/label")
    g<MaaGetLabelResponseBody> b(@s(a = "clientCode") String str, @j Map<String, String> map);

    @o(a = "task/dropoff")
    g<MaaSearchTaskResponseBody> b(@c.c.a ArrayList<MaaCreateTaskRequestBody> arrayList, @j Map<String, String> map);

    @f(a = "order/v2/search/{phoneNumber}")
    g<MaaSearchTaskResponseBody> c(@s(a = "phoneNumber") String str, @t(a = "agent_staff_id") String str2, @j Map<String, String> map);

    @f(a = "order/report/shippingDetail/{waybill}")
    g<DeliverySummaryRespBody> c(@s(a = "waybill") String str, @j Map<String, String> map);

    @o(a = "task/dropoff/biza")
    g<CommonResponse> c(@c.c.a ArrayList<MaaCreateBizaTaskReqBody> arrayList, @j Map<String, String> map);

    @o(a = "task-complete/dropoff")
    g<MaaCreateTaskResponseBody> d(@t(a = "waybill") String str, @t(a = "agent_staff_id") String str2, @j Map<String, String> map);

    @f(a = "order/report/proofOfDelivery/{waybill}")
    g<ResponseBody> d(@s(a = "waybill") String str, @j Map<String, String> map);

    @o(a = "task-complete/bulky")
    g<BulkyResponseBody> d(@c.c.a ArrayList<BulkyTask> arrayList, @j Map<String, String> map);

    @f(a = "task/dropoff")
    g<MaaHistoryTaskResponseBody> e(@t(a = "state") String str, @t(a = "waybill_no") String str2, @j Map<String, String> map);

    @o(a = "task/v2/task-complete/bulky")
    g<BulkyResponseBody> e(@c.c.a ArrayList<BulkyTask> arrayList, @j Map<String, String> map);

    @f(a = "tracking")
    g<MaaTrackingResponseBody> f(@t(a = "waybill") String str, @t(a = "agent_staff_id") String str2, @j Map<String, String> map);

    /* JADX INFO: renamed from: id.anteraja.maa.agent.d.g$a */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 15})
    public static final class a {
        public static /* synthetic */ g a(MaaDropoffApi maaDropoffApi, String str, String str2, String str3, int i, int i2, Map map, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSerahList");
            }
            if ((i3 & 1) != 0) {
                str = "WAITING_FOR_HANDOVER_SERAH";
            }
            String str4 = str;
            if ((i3 & 2) != 0) {
                str2 = "ACTIVE";
            }
            String str5 = str2;
            if ((i3 & 4) != 0) {
                str3 = (String) null;
            }
            return maaDropoffApi.a(str4, str5, str3, i, i2, (Map<String, String>) map);
        }
    }
}
