package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.BulkyTask;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.MaaClaimTaskResponse;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.MaaTariff;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.model.PaymentStateReq;
import id.anteraja.maa.agent.model.PaymentStateResp;
import id.anteraja.maa.agent.model.PaymentStateRespBody;
import id.anteraja.maa.agent.model.request.MaaCreateTaskRequestBody;
import id.anteraja.maa.agent.model.response.BulkyResponseBody;
import id.anteraja.maa.agent.model.response.CompleteBulkyResponse;
import id.anteraja.maa.agent.model.response.MaaClaimTaskResponseBody;
import id.anteraja.maa.agent.model.response.MaaCreateTaskResponseBody;
import id.anteraja.maa.agent.model.response.MaaSearchTaskResponseBody;
import id.anteraja.maa.agent.model.response.MaaTariffResponseBody;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.agent.network.MaaTaskApi;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.t, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J.\u0010b\u001a\u00020c2\u0006\u0010d\u001a\u00020[2\u0006\u0010e\u001a\u00020[2\u0006\u0010f\u001a\u00020[2\u0006\u0010g\u001a\u00020[2\u0006\u0010h\u001a\u00020\u0006J&\u0010i\u001a\u00020c2\u0016\u0010j\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\u0006\u0010k\u001a\u00020\u0010J\u0006\u0010l\u001a\u00020cJ\u0006\u0010m\u001a\u00020cJ.\u0010n\u001a\u00020c2\u0006\u0010d\u001a\u00020[2\u0006\u0010e\u001a\u00020[2\u0006\u0010f\u001a\u00020[2\u0006\u0010g\u001a\u00020[2\u0006\u0010h\u001a\u00020\u0006J.\u0010o\u001a\u00020c2\u0006\u0010d\u001a\u00020[2\u0006\u0010e\u001a\u00020[2\u0006\u0010f\u001a\u00020[2\u0006\u0010g\u001a\u00020[2\u0006\u0010h\u001a\u00020\u0006J\u001e\u0010p\u001a\u00020c2\u0016\u0010j\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007J\u0006\u0010q\u001a\u00020cJ\u0010\u0010r\u001a\u00020\u00142\u0006\u0010s\u001a\u00020\u0010H\u0002J\u0006\u0010t\u001a\u00020\u0014J\u000e\u0010u\u001a\u00020c2\u0006\u0010v\u001a\u00020wJ\u000e\u0010x\u001a\u00020c2\u0006\u0010y\u001a\u00020zJ\u000e\u0010{\u001a\u00020c2\u0006\u0010v\u001a\u00020wJ&\u0010|\u001a\u00020c2\u0006\u0010y\u001a\u00020}2\u0016\u0010j\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007J\u0010\u0010~\u001a\u00020c2\u0006\u0010v\u001a\u00020wH\u0002J\u0011\u0010\u007f\u001a\u00020c2\u0007\u0010y\u001a\u00030\u0080\u0001H\u0002J\u000f\u0010\u0081\u0001\u001a\u00020c2\u0006\u0010v\u001a\u00020wJ\u0010\u0010\u0082\u0001\u001a\u00020c2\u0007\u0010y\u001a\u00030\u0083\u0001J\u000f\u0010\u0084\u0001\u001a\u00020c2\u0006\u0010v\u001a\u00020wJ\u0010\u0010\u0085\u0001\u001a\u00020c2\u0007\u0010y\u001a\u00030\u0086\u0001J\u0011\u0010\u0087\u0001\u001a\u00020c2\u0006\u0010v\u001a\u00020wH\u0002J\u001b\u0010\u0088\u0001\u001a\u00020c2\u0007\u0010y\u001a\u00030\u0089\u00012\u0007\u0010\u008a\u0001\u001a\u00020\u0010H\u0002J\u0007\u0010\u008b\u0001\u001a\u00020cJ\u000f\u0010\u008c\u0001\u001a\u00020c2\u0006\u0010s\u001a\u00020\u0010J\u0007\u0010\u008d\u0001\u001a\u00020cJ\u000f\u0010\u008e\u0001\u001a\u00020c2\u0006\u0010s\u001a\u00020\u0010J\u000f\u0010\u008f\u0001\u001a\u00020c2\u0006\u0010s\u001a\u00020\u0010J\u0019\u0010\u0090\u0001\u001a\u00020c2\u0007\u0010\u0091\u0001\u001a\u00020\u00102\u0007\u0010\u0092\u0001\u001a\u00020\u0014J\u0010\u0010\u0093\u0001\u001a\u00020c2\u0007\u0010\u0094\u0001\u001a\u00020\rJ\u000e\u0010^\u001a\u00020c2\u0006\u0010h\u001a\u00020\u0006R'\u0010\u0003\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00070\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR'\u0010\n\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00070\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\tR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0005j\b\u0012\u0004\u0012\u00020\u0012`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\tR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\tR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\tR\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\tR'\u0010&\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00120\u0005j\b\u0012\u0004\u0012\u00020\u0012`\u00070\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\tR \u0010(\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\t\"\u0004\b)\u0010*R \u0010+\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\t\"\u0004\b,\u0010*R'\u0010-\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00100.0\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\tR \u0010/\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\t\"\u0004\b0\u0010*R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\tR \u00102\u001a\b\u0012\u0004\u0012\u00020\r0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\t\"\u0004\b4\u0010*R'\u00105\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00140.0\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\tR*\u00107\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00100.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R*\u0010<\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\u00100.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u00109\"\u0004\b>\u0010;R\u0010\u0010?\u001a\u0004\u0018\u00010@X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010A\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001a\u0010G\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0017\u0010L\u001a\b\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\tR\u0017\u0010N\u001a\b\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\tR\u001a\u0010P\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u001a\u0010U\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010R\"\u0004\bW\u0010TR\u0017\u0010X\u001a\b\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\b\n\u0000\u001a\u0004\bY\u0010\tR\"\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010[0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\t\"\u0004\b]\u0010*R\u0017\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n\u0000\u001a\u0004\b_\u0010\tR'\u0010`\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00070\u0004¢\u0006\b\n\u0000\u001a\u0004\ba\u0010\t¨\u0006\u0095\u0001"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/DropoffClaimViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "aaTasks", "Landroidx/lifecycle/MutableLiveData;", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTask;", "Lkotlin/collections/ArrayList;", "getAaTasks", "()Landroidx/lifecycle/MutableLiveData;", "aaTasksTemp", "getAaTasksTemp", "activeTabs", BuildConfig.FLAVOR, "getActiveTabs", "agentStaffId", BuildConfig.FLAVOR, "bulkyList", "Lid/anteraja/maa/agent/model/BulkyTask;", "completeStat", BuildConfig.FLAVOR, "getCompleteStat", "disposable", "Lio/reactivex/disposables/Disposable;", "dropoffApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "getDropoffApi", "()Lid/anteraja/maa/agent/network/MaaDropoffApi;", "setDropoffApi", "(Lid/anteraja/maa/agent/network/MaaDropoffApi;)V", "errHeight", "getErrHeight", "errLength", "getErrLength", "errWeight", "getErrWeight", "errWidth", "getErrWidth", "failedClaimTask", "getFailedClaimTask", "isPaymentChecking", "setPaymentChecking", "(Landroidx/lifecycle/MutableLiveData;)V", "isProgressRunning", "setProgressRunning", "isRemove", "Lkotlin/Pair;", "isRetrySuccess", "setRetrySuccess", "isSearchRunning", "retrySearchCount", "getRetrySearchCount", "setRetrySearchCount", "scanState", "getScanState", "selectId", "getSelectId", "()Lkotlin/Pair;", "setSelectId", "(Lkotlin/Pair;)V", "selectPost", "getSelectPost", "setSelectPost", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "taskApi", "Lid/anteraja/maa/agent/network/MaaTaskApi;", "getTaskApi", "()Lid/anteraja/maa/agent/network/MaaTaskApi;", "setTaskApi", "(Lid/anteraja/maa/agent/network/MaaTaskApi;)V", "tempFailedMsg", "getTempFailedMsg", "()Ljava/lang/String;", "setTempFailedMsg", "(Ljava/lang/String;)V", "tempPrice", "getTempPrice", "totalAnterajaApp", "getTotalAnterajaApp", "totalFailed", "getTotalFailed", "()I", "setTotalFailed", "(I)V", "totalSuccess", "getTotalSuccess", "setTotalSuccess", "totalValid", "getTotalValid", "updatePrice", BuildConfig.FLAVOR, "getUpdatePrice", "setUpdatePrice", "updateTask", "getUpdateTask", "validTasks", "getValidTasks", "checkRates", BuildConfig.FLAVOR, "weight", "width", "height", "length", "task", "claimAca", "tasks", "phone", "completeBulky", "completeBulkyMock", "editAcaTask", "editCoreTask", "filterAmaTask", "initReclaim", "isOrderDuplicate", "code", "isOrderEmpty", "onCheckRatesFailed", "e", BuildConfig.FLAVOR, "onCheckRatesSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaTariffResponseBody;", "onClaimFailed", "onClaimSuccess", "Lid/anteraja/maa/agent/model/response/MaaClaimTaskResponseBody;", "onCompleteTaskFailed", "onCompleteTaskSuccess", "Lid/anteraja/maa/agent/model/response/BulkyResponseBody;", "onEditCoreFailed", "onEditCoreSuccess", "Lid/anteraja/maa/agent/model/response/MaaCreateTaskResponseBody;", "onRefreshFailed", "onRefreshSuccess", "Lid/anteraja/maa/agent/model/PaymentStateRespBody;", "onSearchFailed", "onSearchSuccess", "Lid/anteraja/maa/agent/model/response/MaaSearchTaskResponseBody;", "awb", "paymentCheck", "processTask", "removeOrder", "retrySearch", "searchTask", "setScanState", "note", "flag", "setTab", "key", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class DropoffClaimViewModel extends MaaAgentViewModel {
    private final String G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaDropoffApi f12640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaTaskApi f12641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.b.b.a f12642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.b.b.b f12643d;
    private int k;
    private int l;
    private final w<Integer> e = new w<>(0);
    private final w<Integer> f = new w<>(0);
    private final w<ArrayList<MaaTask>> g = new w<>(new ArrayList());
    private final w<ArrayList<MaaTask>> h = new w<>(new ArrayList());
    private final w<ArrayList<MaaTask>> i = new w<>(new ArrayList());
    private final ArrayList<BulkyTask> j = new ArrayList<>();
    private final w<ArrayList<BulkyTask>> m = new w<>(new ArrayList());
    private String n = "Error, order is expired";
    private final w<Integer> o = new w<>(0);
    private final w<Integer> p = new w<>(0);
    private w<Boolean> q = new w<>(false);
    private w<Boolean> r = new w<>(false);
    private final w<Boolean> s = new w<>(false);
    private w<Integer> t = new w<>(0);
    private w<Boolean> u = new w<>();
    private final w<Pair<String, Boolean>> v = new w<>(new Pair(null, null));
    private final w<Pair<Boolean, String>> w = new w<>(new Pair(null, null));
    private Pair<String, String> x = new Pair<>(null, null);
    private Pair<Integer, String> y = new Pair<>(null, null);
    private final w<Boolean> z = new w<>();
    private final w<String> A = new w<>();
    private final w<String> B = new w<>();
    private final w<String> C = new w<>();
    private final w<String> D = new w<>();
    private final w<MaaTask> E = new w<>();
    private w<Double> F = new w<>(null);

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.t$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/MaaTask;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class c extends Lambda implements Function1<MaaTask, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaTask f12646a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(MaaTask maaTask) {
            super(1);
            this.f12646a = maaTask;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Boolean a(MaaTask maaTask) {
            return Boolean.valueOf(a2(maaTask));
        }

        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
        public final boolean a2(MaaTask maaTask) {
            kotlin.jvm.internal.j.c(maaTask, "it");
            return kotlin.jvm.internal.j.a((Object) maaTask.getSourceOrderNo(), (Object) this.f12646a.getSourceOrderNo());
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.t$l */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/MaaTask;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class l extends Lambda implements Function1<MaaTask, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Set f12656a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(Set set) {
            super(1);
            this.f12656a = set;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Boolean a(MaaTask maaTask) {
            return Boolean.valueOf(a2(maaTask));
        }

        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
        public final boolean a2(MaaTask maaTask) {
            kotlin.jvm.internal.j.c(maaTask, "it");
            return kotlin.collections.j.a((Iterable<? extends String>) this.f12656a, maaTask.getWaybillNo());
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.t$m */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/MaaTask;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class m extends Lambda implements Function1<MaaTask, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaTask f12657a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(MaaTask maaTask) {
            super(1);
            this.f12657a = maaTask;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Boolean a(MaaTask maaTask) {
            return Boolean.valueOf(a2(maaTask));
        }

        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
        public final boolean a2(MaaTask maaTask) {
            kotlin.jvm.internal.j.c(maaTask, "it");
            return kotlin.jvm.internal.j.a((Object) maaTask.getSourceOrderNo(), (Object) this.f12657a.getSourceOrderNo());
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.t$p */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/MaaTask;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class p extends Lambda implements Function1<MaaTask, Boolean> {
        p() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Boolean a(MaaTask maaTask) {
            return Boolean.valueOf(a2(maaTask));
        }

        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
        public final boolean a2(MaaTask maaTask) {
            kotlin.jvm.internal.j.c(maaTask, "it");
            return kotlin.jvm.internal.j.a((Object) maaTask.getWaybillNo(), (Object) DropoffClaimViewModel.this.o().a());
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.t$q */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/MaaTask;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class q extends Lambda implements Function1<MaaTask, Boolean> {
        q() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Boolean a(MaaTask maaTask) {
            return Boolean.valueOf(a2(maaTask));
        }

        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
        public final boolean a2(MaaTask maaTask) {
            kotlin.jvm.internal.j.c(maaTask, "it");
            return kotlin.jvm.internal.j.a((Object) maaTask.getSourceOrderNo(), (Object) DropoffClaimViewModel.this.o().a());
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.t$r */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/MaaTask;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class r extends Lambda implements Function1<MaaTask, Boolean> {
        r() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Boolean a(MaaTask maaTask) {
            return Boolean.valueOf(a2(maaTask));
        }

        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
        public final boolean a2(MaaTask maaTask) {
            kotlin.jvm.internal.j.c(maaTask, "it");
            return kotlin.jvm.internal.j.a((Object) maaTask.getSourceOrderNo(), (Object) DropoffClaimViewModel.this.o().a());
        }
    }

    public DropoffClaimViewModel() {
        String agentStaffId;
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        this.G = (maaUserA == null || (agentStaffId = maaUserA.getAgentStaffId()) == null) ? BuildConfig.FLAVOR : agentStaffId;
    }

    public final w<Integer> b() {
        return this.e;
    }

    public final w<Integer> c() {
        return this.f;
    }

    public final w<ArrayList<MaaTask>> e() {
        return this.g;
    }

    public final w<ArrayList<MaaTask>> f() {
        return this.h;
    }

    public final w<ArrayList<MaaTask>> g() {
        return this.i;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getK() {
        return this.k;
    }

    public final w<Integer> i() {
        return this.o;
    }

    public final w<Boolean> j() {
        return this.q;
    }

    public final w<Boolean> k() {
        return this.r;
    }

    public final w<Boolean> l() {
        return this.s;
    }

    public final w<Pair<String, Boolean>> m() {
        return this.v;
    }

    public final w<Pair<Boolean, String>> n() {
        return this.w;
    }

    public final void a(Pair<String, String> pair) {
        kotlin.jvm.internal.j.c(pair, "<set-?>");
        this.x = pair;
    }

    public final Pair<String, String> o() {
        return this.x;
    }

    public final void b(Pair<Integer, String> pair) {
        kotlin.jvm.internal.j.c(pair, "<set-?>");
        this.y = pair;
    }

    public final Pair<Integer, String> p() {
        return this.y;
    }

    public final w<Boolean> q() {
        return this.z;
    }

    public final w<MaaTask> r() {
        return this.E;
    }

    public final w<Double> s() {
        return this.F;
    }

    public final void a(int i2) {
        this.o.b(Integer.valueOf(i2));
    }

    public final void t() {
        Set setE;
        ArrayList arrayList;
        List listB;
        ArrayList arrayList2 = null;
        if (this.m.a() != null) {
            ArrayList<BulkyTask> arrayListA = this.m.a();
            if (arrayListA != null) {
                ArrayList<BulkyTask> arrayList3 = arrayListA;
                ArrayList arrayList4 = new ArrayList(kotlin.collections.j.a((Iterable) arrayList3, 10));
                Iterator<T> it = arrayList3.iterator();
                while (it.hasNext()) {
                    arrayList4.add(((BulkyTask) it.next()).getWaybill());
                }
                setE = kotlin.collections.j.e((Iterable) arrayList4);
            } else {
                setE = null;
            }
            if (setE != null) {
                ArrayList<MaaTask> arrayListA2 = this.g.a();
                if (arrayListA2 != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj : arrayListA2) {
                        if (kotlin.collections.j.a((Iterable<? extends String>) setE, ((MaaTask) obj).getWaybillNo())) {
                            arrayList5.add(obj);
                        }
                    }
                    arrayList = arrayList5;
                } else {
                    arrayList = null;
                }
                ArrayList<MaaTask> arrayListA3 = this.i.a();
                if (arrayListA3 != null) {
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj2 : arrayListA3) {
                        if (kotlin.collections.j.a((Iterable<? extends String>) setE, ((MaaTask) obj2).getWaybillNo())) {
                            arrayList6.add(obj2);
                        }
                    }
                    listB = kotlin.collections.j.b((Collection) arrayList6);
                } else {
                    listB = null;
                }
                ArrayList<MaaTask> arrayListA4 = this.i.a();
                if (arrayListA4 != null) {
                    ArrayList arrayList7 = new ArrayList();
                    for (Object obj3 : arrayListA4) {
                        if (!kotlin.jvm.internal.j.a((Object) ((MaaTask) obj3).getPaymentStatus(), (Object) "PAID")) {
                            arrayList7.add(obj3);
                        }
                    }
                    arrayList2 = arrayList7;
                }
                if (arrayList2 != null && listB != null) {
                    listB.addAll(arrayList2);
                }
                if (arrayList != null) {
                    this.g.b(arrayList);
                }
                if (listB != null) {
                    this.i.b((ArrayList<MaaTask>) listB);
                }
            }
        } else {
            this.g.b(new ArrayList<>());
            ArrayList<MaaTask> arrayListA5 = this.i.a();
            if (arrayListA5 != null) {
                ArrayList arrayList8 = new ArrayList();
                for (Object obj4 : arrayListA5) {
                    if (!kotlin.jvm.internal.j.a((Object) ((MaaTask) obj4).getPaymentStatus(), (Object) "PAID")) {
                        arrayList8.add(obj4);
                    }
                }
                arrayList2 = arrayList8;
            }
            if (arrayList2 != null) {
                this.i.b(arrayList2);
            }
        }
        w<Integer> wVar = this.e;
        ArrayList<MaaTask> arrayListA6 = this.g.a();
        wVar.b(arrayListA6 != null ? Integer.valueOf(arrayListA6.size()) : 0);
        w<Integer> wVar2 = this.f;
        ArrayList<MaaTask> arrayListA7 = this.i.a();
        wVar2.b(arrayListA7 != null ? Integer.valueOf(arrayListA7.size()) : 0);
    }

    public final void u() {
        if (kotlin.jvm.internal.j.a((Object) this.x.b(), (Object) "CORE")) {
            ArrayList<MaaTask> arrayListA = this.g.a();
            if (arrayListA != null) {
                kotlin.collections.j.a((List) arrayListA, (Function1) new p());
            }
            ArrayList<MaaTask> arrayListA2 = this.g.a();
            if (arrayListA2 != null) {
                kotlin.collections.j.a((List) arrayListA2, (Function1) new q());
            }
            w<ArrayList<MaaTask>> wVar = this.g;
            wVar.b(wVar.a());
            w<Integer> wVar2 = this.e;
            ArrayList<MaaTask> arrayListA3 = this.g.a();
            wVar2.b(arrayListA3 != null ? Integer.valueOf(arrayListA3.size()) : 0);
        } else {
            ArrayList<MaaTask> arrayListA4 = this.i.a();
            if (arrayListA4 != null) {
                kotlin.collections.j.a((List) arrayListA4, (Function1) new r());
            }
            w<ArrayList<MaaTask>> wVar3 = this.i;
            wVar3.b(wVar3.a());
            w<Integer> wVar4 = this.f;
            ArrayList<MaaTask> arrayListA5 = this.i.a();
            wVar4.b(arrayListA5 != null ? Integer.valueOf(arrayListA5.size()) : 0);
        }
        this.s.b(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x004e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.util.ArrayList<id.anteraja.maa.agent.model.MaaTask> r9, java.lang.String r10) {
        /*
            Method dump skipped, instruction units count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.viewmodel.DropoffClaimViewModel.a(java.util.ArrayList, java.lang.String):void");
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.t$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaClaimTaskResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<MaaClaimTaskResponseBody> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f12648b;

        d(ArrayList arrayList) {
            this.f12648b = arrayList;
        }

        @Override // io.b.d.d
        public final void a(MaaClaimTaskResponseBody maaClaimTaskResponseBody) {
            DropoffClaimViewModel dropoffClaimViewModel = DropoffClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaClaimTaskResponseBody, "it");
            dropoffClaimViewModel.a(maaClaimTaskResponseBody, this.f12648b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.t$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<Throwable> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            DropoffClaimViewModel dropoffClaimViewModel = DropoffClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            dropoffClaimViewModel.a(th);
        }
    }

    public final void a(MaaClaimTaskResponseBody maaClaimTaskResponseBody, ArrayList<MaaTask> arrayList) {
        kotlin.jvm.internal.j.c(maaClaimTaskResponseBody, "response");
        kotlin.jvm.internal.j.c(arrayList, "tasks");
        if (maaClaimTaskResponseBody.getStatus() == 0) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = arrayList.iterator();
            while (true) {
                boolean z = true;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                MaaTask maaTask = (MaaTask) next;
                List<MaaClaimTaskResponse> content = maaClaimTaskResponseBody.getContent();
                if ((content instanceof Collection) && content.isEmpty()) {
                    z = false;
                } else {
                    for (MaaClaimTaskResponse maaClaimTaskResponse : content) {
                        if (kotlin.jvm.internal.j.a((Object) maaClaimTaskResponse.getBookingId(), (Object) maaTask.getSourceOrderNo()) && kotlin.jvm.internal.j.a((Object) maaClaimTaskResponse.getStatus(), (Object) "CLAIMED")) {
                            break;
                        }
                    }
                    z = false;
                }
                if (z) {
                    arrayList2.add(next);
                }
            }
            ArrayList<MaaTask> arrayList3 = arrayList2;
            for (MaaTask maaTask2 : arrayList3) {
                for (MaaClaimTaskResponse maaClaimTaskResponse2 : maaClaimTaskResponseBody.getContent()) {
                    if (kotlin.jvm.internal.j.a((Object) maaClaimTaskResponse2.getBookingId(), (Object) maaTask2.getSourceOrderNo())) {
                        String taskCode = maaTask2.getTaskCode();
                        if (taskCode == null || taskCode.length() == 0) {
                            maaTask2.setTaskCode(maaClaimTaskResponse2.getTaskCode());
                        }
                    }
                }
            }
            ArrayList arrayList4 = arrayList3;
            if (!arrayList4.isEmpty()) {
                ArrayList<MaaTask> arrayListA = this.i.a();
                if (arrayListA != null) {
                    arrayListA.addAll(arrayList4);
                }
                w<ArrayList<MaaTask>> wVar = this.i;
                wVar.b(wVar.a());
                this.v.b(new Pair<>(null, true));
            } else {
                w<Pair<String, Boolean>> wVar2 = this.v;
                String error = ((MaaClaimTaskResponse) kotlin.collections.j.d((List) maaClaimTaskResponseBody.getContent())).getError();
                if (error == null) {
                    error = "Gagal klaim!";
                }
                wVar2.b(new Pair<>(error, false));
            }
            w<Integer> wVar3 = this.f;
            ArrayList<MaaTask> arrayListA2 = this.i.a();
            wVar3.b(arrayListA2 != null ? Integer.valueOf(arrayListA2.size()) : 0);
            this.h.b(new ArrayList<>());
            a(1);
        }
        this.q.b(false);
    }

    public final void a(Throwable th) {
        String info;
        kotlin.jvm.internal.j.c(th, "e");
        String strA = id.anteraja.maa.common.utils.n.a(th);
        if (th instanceof c.h) {
            try {
                ResponseBody responseBodyF = ((c.h) th).c().f();
                if (responseBodyF == null) {
                    kotlin.jvm.internal.j.a();
                }
                Object objA = new com.google.gson.f().a(responseBodyF.f(), (Class<Object>) CommonResponse.class);
                if (objA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.CommonResponse");
                }
                CommonResponse commonResponse = (CommonResponse) objA;
                if (commonResponse.getStatus() == -1) {
                    if (commonResponse.getInfo().length() > 10) {
                        StringBuilder sb = new StringBuilder();
                        String info2 = commonResponse.getInfo();
                        if (info2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        String strSubstring = info2.substring(0, 9);
                        kotlin.jvm.internal.j.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        sb.append(strSubstring);
                        sb.append("…");
                        info = sb.toString();
                    } else {
                        info = commonResponse.getInfo();
                    }
                    a(info, false);
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } else {
            if (strA == null) {
                strA = th.getMessage();
            }
            if (strA == null) {
                strA = BuildConfig.FLAVOR;
            }
            a(strA, false);
        }
        this.q.b(false);
    }

    public final void v() {
        List listB;
        if (kotlin.jvm.internal.j.a((Object) this.r.a(), (Object) false)) {
            this.r.b(true);
            HashMap map = new HashMap();
            ArrayList<MaaTask> arrayListA = this.i.a();
            if (arrayListA != null) {
                ArrayList<MaaTask> arrayList = arrayListA;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.j.a((Iterable) arrayList, 10));
                Iterator<T> it = arrayList.iterator();
                while (it.hasNext()) {
                    String sourceOrderNo = ((MaaTask) it.next()).getSourceOrderNo();
                    if (sourceOrderNo == null) {
                        sourceOrderNo = BuildConfig.FLAVOR;
                    }
                    arrayList2.add(new PaymentStateReq(sourceOrderNo));
                }
                listB = kotlin.collections.j.b((Collection) arrayList2);
            } else {
                listB = null;
            }
            if (listB == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<id.anteraja.maa.agent.model.PaymentStateReq> /* = java.util.ArrayList<id.anteraja.maa.agent.model.PaymentStateReq> */");
            }
            ArrayList<PaymentStateReq> arrayList3 = (ArrayList) listB;
            MaaTaskApi maaTaskApi = this.f12641b;
            if (maaTaskApi == null) {
                kotlin.jvm.internal.j.b("taskApi");
            }
            io.b.b.b bVarA = maaTaskApi.a(arrayList3, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new n(), new o());
            this.f12643d = bVarA;
            io.b.b.a aVar = this.f12642c;
            if (aVar != null) {
                if (bVarA == null) {
                    kotlin.jvm.internal.j.a();
                }
                aVar.a(bVarA);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.t$n */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/PaymentStateRespBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class n<T> implements io.b.d.d<PaymentStateRespBody> {
        n() {
        }

        @Override // io.b.d.d
        public final void a(PaymentStateRespBody paymentStateRespBody) {
            DropoffClaimViewModel dropoffClaimViewModel = DropoffClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) paymentStateRespBody, "it");
            dropoffClaimViewModel.a(paymentStateRespBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.t$o */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class o<T> implements io.b.d.d<Throwable> {
        o() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            DropoffClaimViewModel dropoffClaimViewModel = DropoffClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            dropoffClaimViewModel.b(th);
        }
    }

    public final void a(PaymentStateRespBody paymentStateRespBody) {
        kotlin.jvm.internal.j.c(paymentStateRespBody, "response");
        if (kotlin.jvm.internal.j.a((Object) paymentStateRespBody.getInfo(), (Object) "OK")) {
            ArrayList<MaaTask> arrayListA = this.i.a();
            if (arrayListA != null) {
                for (MaaTask maaTask : arrayListA) {
                    for (PaymentStateResp paymentStateResp : paymentStateRespBody.getContent()) {
                        if (kotlin.jvm.internal.j.a((Object) paymentStateResp.getBookingId(), (Object) maaTask.getSourceOrderNo())) {
                            maaTask.setPaymentStatus(paymentStateResp.getStatus());
                            maaTask.setWaybillNo(paymentStateResp.getWaybillNo());
                        }
                    }
                }
            }
            w<ArrayList<MaaTask>> wVar = this.i;
            wVar.b(wVar.a());
            w<Integer> wVar2 = this.f;
            ArrayList<MaaTask> arrayListA2 = this.i.a();
            wVar2.b(arrayListA2 != null ? Integer.valueOf(arrayListA2.size()) : 0);
        } else {
            a(paymentStateRespBody.getInfo(), false);
        }
        this.r.b(false);
    }

    public final void b(Throwable th) {
        Object objA;
        String info;
        kotlin.jvm.internal.j.c(th, "e");
        String strA = id.anteraja.maa.common.utils.n.a(th);
        if (th instanceof c.h) {
            try {
                ResponseBody responseBodyF = ((c.h) th).c().f();
                if (responseBodyF == null) {
                    kotlin.jvm.internal.j.a();
                }
                objA = new com.google.gson.f().a(responseBodyF.f(), (Class<Object>) CommonResponse.class);
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            if (objA == null) {
                throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.CommonResponse");
            }
            CommonResponse commonResponse = (CommonResponse) objA;
            if (commonResponse.getStatus() == -1) {
                if (commonResponse.getInfo().length() > 10) {
                    StringBuilder sb = new StringBuilder();
                    String info2 = commonResponse.getInfo();
                    if (info2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    String strSubstring = info2.substring(0, 9);
                    kotlin.jvm.internal.j.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    sb.append(strSubstring);
                    sb.append("…");
                    info = sb.toString();
                } else {
                    info = commonResponse.getInfo();
                }
                a(info, false);
            }
            this.r.b(false);
            return;
        }
        if (strA == null) {
            strA = th.getMessage();
        }
        this.u.b(false);
        this.t.b(0);
        this.r.b(false);
        if (strA == null) {
            strA = BuildConfig.FLAVOR;
        }
        a(strA, false);
    }

    public final void a(String str) {
        kotlin.jvm.internal.j.c(str, "code");
        this.s.b(true);
        if ((str.length() == 0) || e(str)) {
            this.s.b(false);
        } else {
            c(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean e(java.lang.String r8) {
        /*
            r7 = this;
            androidx.lifecycle.w<java.util.ArrayList<id.anteraja.maa.agent.model.MaaTask>> r0 = r7.g
            java.lang.Object r0 = r0.a()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r1 = 1
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            r3 = 0
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto L40
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r5 = r0 instanceof java.util.Collection
            if (r5 == 0) goto L24
            r5 = r0
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L24
            goto L40
        L24:
            java.util.Iterator r0 = r0.iterator()
        L28:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L40
            java.lang.Object r5 = r0.next()
            id.anteraja.maa.agent.model.MaaTask r5 = (id.anteraja.maa.agent.model.MaaTask) r5
            java.lang.String r5 = r5.getSourceOrderNo()
            boolean r5 = kotlin.jvm.internal.j.a(r5, r8)
            if (r5 == 0) goto L28
            r0 = 1
            goto L41
        L40:
            r0 = 0
        L41:
            java.lang.String r5 = "CORE"
            if (r0 != r1) goto L5c
            kotlin.n r0 = new kotlin.n
            r0.<init>(r8, r5)
            r7.x = r0
            androidx.lifecycle.w<kotlin.n<java.lang.Boolean, java.lang.String>> r0 = r7.w
            kotlin.n r3 = new kotlin.n
            r3.<init>(r2, r8)
            r0.b(r3)
            androidx.lifecycle.w<java.lang.Boolean> r8 = r7.s
            r8.b(r4)
            return r1
        L5c:
            androidx.lifecycle.w<java.util.ArrayList<id.anteraja.maa.agent.model.MaaTask>> r0 = r7.g
            java.lang.Object r0 = r0.a()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L92
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r6 = r0 instanceof java.util.Collection
            if (r6 == 0) goto L76
            r6 = r0
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L76
            goto L92
        L76:
            java.util.Iterator r0 = r0.iterator()
        L7a:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L92
            java.lang.Object r6 = r0.next()
            id.anteraja.maa.agent.model.MaaTask r6 = (id.anteraja.maa.agent.model.MaaTask) r6
            java.lang.String r6 = r6.getWaybillNo()
            boolean r6 = kotlin.jvm.internal.j.a(r6, r8)
            if (r6 == 0) goto L7a
            r0 = 1
            goto L93
        L92:
            r0 = 0
        L93:
            if (r0 != r1) goto Lac
            kotlin.n r0 = new kotlin.n
            r0.<init>(r8, r5)
            r7.x = r0
            androidx.lifecycle.w<kotlin.n<java.lang.Boolean, java.lang.String>> r0 = r7.w
            kotlin.n r3 = new kotlin.n
            r3.<init>(r2, r8)
            r0.b(r3)
            androidx.lifecycle.w<java.lang.Boolean> r8 = r7.s
            r8.b(r4)
            return r1
        Lac:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.viewmodel.DropoffClaimViewModel.e(java.lang.String):boolean");
    }

    public final boolean w() {
        ArrayList<MaaTask> arrayListA = this.g.a();
        if (!(arrayListA == null || arrayListA.isEmpty())) {
            return false;
        }
        ArrayList<MaaTask> arrayListA2 = this.i.a();
        return arrayListA2 == null || arrayListA2.isEmpty();
    }

    public final void c(String str) {
        kotlin.jvm.internal.j.c(str, "code");
        String str2 = str;
        if (str2.length() == 0) {
            return;
        }
        this.s.b(true);
        this.h.b(new ArrayList<>());
        this.v.b(new Pair<>(null, null));
        w<Integer> wVar = this.t;
        Integer numA = wVar.a();
        wVar.b(numA != null ? Integer.valueOf(numA.intValue() + 1) : null);
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12640a;
        if (maaDropoffApi == null) {
            kotlin.jvm.internal.j.b("dropoffApi");
        }
        io.b.b.b bVarA = maaDropoffApi.c(kotlin.text.n.b((CharSequence) str2).toString(), this.G, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new s(str), new t());
        this.f12643d = bVarA;
        io.b.b.a aVar = this.f12642c;
        if (aVar != null) {
            if (bVarA == null) {
                kotlin.jvm.internal.j.a();
            }
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.t$s */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaSearchTaskResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class s<T> implements io.b.d.d<MaaSearchTaskResponseBody> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f12664b;

        s(String str) {
            this.f12664b = str;
        }

        @Override // io.b.d.d
        public final void a(MaaSearchTaskResponseBody maaSearchTaskResponseBody) throws InterruptedException {
            DropoffClaimViewModel dropoffClaimViewModel = DropoffClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaSearchTaskResponseBody, "it");
            dropoffClaimViewModel.a(maaSearchTaskResponseBody, this.f12664b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.t$t */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class t<T> implements io.b.d.d<Throwable> {
        t() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            DropoffClaimViewModel dropoffClaimViewModel = DropoffClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            dropoffClaimViewModel.e(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaSearchTaskResponseBody maaSearchTaskResponseBody, String str) throws InterruptedException {
        boolean z;
        if (kotlin.jvm.internal.j.a((Object) maaSearchTaskResponseBody.getInfo(), (Object) "OK")) {
            if (maaSearchTaskResponseBody.getContent().size() < 1) {
                d(str);
            } else {
                Integer numA = this.t.a();
                if (numA == null) {
                    numA = 0;
                }
                if (kotlin.jvm.internal.j.a(numA.intValue(), 0) > 0) {
                    this.u.b(true);
                    this.t.b(0);
                }
                if (kotlin.jvm.internal.j.a((Object) ((MaaTask) kotlin.collections.j.d((List) maaSearchTaskResponseBody.getContent())).getOrderSource(), (Object) "ACA")) {
                    ArrayList<MaaTask> arrayListA = this.i.a();
                    if (arrayListA != null) {
                        for (MaaTask maaTask : arrayListA) {
                            ArrayList<MaaTask> content = maaSearchTaskResponseBody.getContent();
                            if ((content instanceof Collection) && content.isEmpty()) {
                                z = false;
                            } else {
                                Iterator<T> it = content.iterator();
                                while (it.hasNext()) {
                                    if (kotlin.jvm.internal.j.a((Object) ((MaaTask) it.next()).getSourceOrderNo(), (Object) maaTask.getSourceOrderNo())) {
                                        z = true;
                                        break;
                                    }
                                }
                                z = false;
                            }
                            if (z) {
                                kotlin.collections.j.a((List) maaSearchTaskResponseBody.getContent(), (Function1) new m(maaTask));
                            }
                        }
                    }
                    ArrayList<MaaTask> arrayListA2 = this.h.a();
                    if (arrayListA2 != null) {
                        arrayListA2.addAll(maaSearchTaskResponseBody.getContent());
                    }
                    w<ArrayList<MaaTask>> wVar = this.h;
                    wVar.b(wVar.a());
                } else if (!e(str)) {
                    ArrayList arrayListA3 = this.g.a();
                    if (arrayListA3 != null) {
                        arrayListA3.add(kotlin.collections.j.d((List) maaSearchTaskResponseBody.getContent()));
                    }
                    w<ArrayList<MaaTask>> wVar2 = this.g;
                    wVar2.b(wVar2.a());
                    w<Integer> wVar3 = this.e;
                    ArrayList<MaaTask> arrayListA4 = this.g.a();
                    wVar3.b(arrayListA4 != null ? Integer.valueOf(arrayListA4.size()) : 0);
                    a(0);
                    a(str + " berhasil di-scan", true);
                }
            }
        } else {
            this.u.b(false);
            this.t.b(0);
            a(maaSearchTaskResponseBody.getInfo(), false);
        }
        this.s.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(Throwable th) {
        String info;
        String strA = id.anteraja.maa.common.utils.n.a(th);
        if (th instanceof c.h) {
            try {
                ResponseBody responseBodyF = ((c.h) th).c().f();
                if (responseBodyF == null) {
                    kotlin.jvm.internal.j.a();
                }
                Object objA = new com.google.gson.f().a(responseBodyF.f(), (Class<Object>) CommonResponse.class);
                if (objA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.CommonResponse");
                }
                CommonResponse commonResponse = (CommonResponse) objA;
                if (commonResponse.getInfo().length() > 46) {
                    StringBuilder sb = new StringBuilder();
                    String info2 = commonResponse.getInfo();
                    if (info2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    String strSubstring = info2.substring(0, 46);
                    kotlin.jvm.internal.j.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    sb.append(strSubstring);
                    sb.append("…");
                    info = sb.toString();
                } else {
                    info = commonResponse.getInfo();
                }
                a(info, false);
                return;
            } catch (IOException e2) {
                e2.printStackTrace();
                return;
            }
        }
        if (strA == null) {
            strA = th.getMessage();
        }
        this.u.b(false);
        this.t.b(0);
        if (strA == null) {
            strA = BuildConfig.FLAVOR;
        }
        a(strA, false);
    }

    public final void d(String str) throws InterruptedException {
        kotlin.jvm.internal.j.c(str, "code");
        Thread.sleep(500L);
        Integer numA = this.t.a();
        if (numA == null) {
            numA = 0;
        }
        if (kotlin.jvm.internal.j.a(3, numA.intValue()) >= 0) {
            this.s.b(false);
            c(str);
        } else {
            this.u.b(false);
            this.t.b(0);
            this.s.b(false);
            a("Order tidak ditemukan", false);
        }
    }

    public final void a(double d2, double d3, double d4, double d5, MaaTask maaTask) {
        kotlin.jvm.internal.j.c(maaTask, "task");
        Boolean boolA = this.q.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.q.b(true);
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12640a;
        if (maaDropoffApi == null) {
            kotlin.jvm.internal.j.b("dropoffApi");
        }
        io.b.b.b bVarA = maaDropoffApi.a(maaTask.getShipperInfo().getDistrictCode(), maaTask.getRecipientInfo().getDistrictCode(), String.valueOf(d2), maaTask.getProductCode(), String.valueOf(maaTask.getTaskCode()), Double.valueOf(d3), Double.valueOf(d4), Double.valueOf(d5), null, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
        this.f12643d = bVarA;
        io.b.b.a aVar = this.f12642c;
        if (aVar != null) {
            if (bVarA == null) {
                kotlin.jvm.internal.j.a();
            }
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.t$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaTariffResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements io.b.d.d<MaaTariffResponseBody> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(MaaTariffResponseBody maaTariffResponseBody) {
            DropoffClaimViewModel dropoffClaimViewModel = DropoffClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaTariffResponseBody, "it");
            dropoffClaimViewModel.a(maaTariffResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.t$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            DropoffClaimViewModel dropoffClaimViewModel = DropoffClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            dropoffClaimViewModel.c(th);
        }
    }

    public final void a(MaaTariffResponseBody maaTariffResponseBody) {
        kotlin.jvm.internal.j.c(maaTariffResponseBody, "response");
        if (maaTariffResponseBody.getStatus() == 0) {
            this.q.b(false);
            if (!maaTariffResponseBody.getContent().isEmpty()) {
                this.F.b(Double.valueOf(((MaaTariff) kotlin.collections.j.d((List) maaTariffResponseBody.getContent())).getDeliveryPrice()));
            } else {
                this.v.b(new Pair<>("Service Unavailable", false));
            }
        }
    }

    public final void c(Throwable th) {
        String info;
        kotlin.jvm.internal.j.c(th, "e");
        String strA = id.anteraja.maa.common.utils.n.a(th);
        if (th instanceof c.h) {
            try {
                ResponseBody responseBodyF = ((c.h) th).c().f();
                if (responseBodyF == null) {
                    kotlin.jvm.internal.j.a();
                }
                Object objA = new com.google.gson.f().a(responseBodyF.f(), (Class<Object>) CommonResponse.class);
                if (objA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.CommonResponse");
                }
                CommonResponse commonResponse = (CommonResponse) objA;
                if (commonResponse.getStatus() == -1) {
                    if (commonResponse.getInfo().length() > 46) {
                        StringBuilder sb = new StringBuilder();
                        String info2 = commonResponse.getInfo();
                        if (info2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        String strSubstring = info2.substring(0, 46);
                        kotlin.jvm.internal.j.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        sb.append(strSubstring);
                        sb.append("…");
                        info = sb.toString();
                    } else {
                        info = commonResponse.getInfo();
                    }
                    a(info, false);
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } else {
            if (strA == null) {
                strA = th.getMessage();
            }
            if (strA == null) {
                strA = BuildConfig.FLAVOR;
            }
            a(strA, false);
        }
        this.q.b(false);
    }

    public final void b(double d2, double d3, double d4, double d5, MaaTask maaTask) {
        kotlin.jvm.internal.j.c(maaTask, "task");
        if (kotlin.jvm.internal.j.a((Object) this.q.a(), (Object) false) || this.q.a() == null) {
            boolean z = true;
            this.q.b(true);
            HashMap map = new HashMap();
            MaaDropoffItem maaDropoffItem = new MaaDropoffItem(((MaaDropoffItem) kotlin.collections.j.d((List) maaTask.getItems())).getItemName(), ((MaaDropoffItem) kotlin.collections.j.d((List) maaTask.getItems())).getItemDesc(), ((MaaDropoffItem) kotlin.collections.j.d((List) maaTask.getItems())).getItemCategory(), ((MaaDropoffItem) kotlin.collections.j.d((List) maaTask.getItems())).getDeclaredValue(), d2, Double.valueOf(d3), Double.valueOf(d4), Double.valueOf(d5), ((MaaDropoffItem) kotlin.collections.j.d((List) maaTask.getItems())).getFragile());
            String productCode = maaTask.getProductCode();
            Double dA = this.F.a();
            if (dA == null) {
                dA = Double.valueOf(maaTask.getDeliveryPrice());
            }
            MaaCreateTaskRequestBody maaCreateTaskRequestBody = new MaaCreateTaskRequestBody(productCode, dA.doubleValue(), d2, this.G, maaTask.getShipperInfo(), maaTask.getRecipientInfo(), kotlin.collections.j.d(maaDropoffItem), null, null, null, null, null, null, null, null, 32640, null);
            String taskCode = maaTask.getTaskCode();
            if (taskCode != null && !kotlin.text.n.a((CharSequence) taskCode)) {
                z = false;
            }
            if (!z) {
                MaaDropoffApi maaDropoffApi = this.f12640a;
                if (maaDropoffApi == null) {
                    kotlin.jvm.internal.j.b("dropoffApi");
                }
                String taskCode2 = maaTask.getTaskCode();
                if (taskCode2 == null) {
                    taskCode2 = BuildConfig.FLAVOR;
                }
                io.b.g<MaaCreateTaskResponseBody> gVarB = maaDropoffApi.b(taskCode2, maaCreateTaskRequestBody, map);
                d.a.a.a(">>>EditAca").c("pass", new Object[0]);
                io.b.b.b bVarA = gVarB.a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new h(), new i());
                kotlin.jvm.internal.j.a((Object) bVarA, "updateTask\n             …) }\n                    )");
                io.b.b.a aVar = this.f12642c;
                if (aVar != null) {
                    aVar.a(bVarA);
                    return;
                }
                return;
            }
            this.v.b(new Pair<>("taskcode is null", false));
            this.q.b(false);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.t$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaCreateTaskResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements io.b.d.d<MaaCreateTaskResponseBody> {
        h() {
        }

        @Override // io.b.d.d
        public final void a(MaaCreateTaskResponseBody maaCreateTaskResponseBody) {
            DropoffClaimViewModel dropoffClaimViewModel = DropoffClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaCreateTaskResponseBody, "it");
            dropoffClaimViewModel.a(maaCreateTaskResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.t$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements io.b.d.d<Throwable> {
        i() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            DropoffClaimViewModel dropoffClaimViewModel = DropoffClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            dropoffClaimViewModel.d(th);
        }
    }

    public final void c(double d2, double d3, double d4, double d5, MaaTask maaTask) {
        kotlin.jvm.internal.j.c(maaTask, "task");
        if (kotlin.jvm.internal.j.a((Object) this.q.a(), (Object) false)) {
            this.q.b(true);
            MaaCreateTaskRequestBody maaCreateTaskRequestBody = new MaaCreateTaskRequestBody(maaTask.getProductCode(), maaTask.getDeliveryPrice(), maaTask.getParcelTotalWeight(), this.G, maaTask.getShipperInfo(), maaTask.getRecipientInfo(), kotlin.collections.j.d(new MaaDropoffItem(((MaaDropoffItem) kotlin.collections.j.d((List) maaTask.getItems())).getItemName(), ((MaaDropoffItem) kotlin.collections.j.d((List) maaTask.getItems())).getItemDesc(), ((MaaDropoffItem) kotlin.collections.j.d((List) maaTask.getItems())).getItemCategory(), ((MaaDropoffItem) kotlin.collections.j.d((List) maaTask.getItems())).getDeclaredValue(), d2, Double.valueOf(d3), Double.valueOf(d4), Double.valueOf(d5), ((MaaDropoffItem) kotlin.collections.j.d((List) maaTask.getItems())).getFragile())), null, null, null, null, null, null, null, null, 32640, null);
            HashMap map = new HashMap();
            MaaDropoffApi maaDropoffApi = this.f12640a;
            if (maaDropoffApi == null) {
                kotlin.jvm.internal.j.b("dropoffApi");
            }
            String taskCode = maaTask.getTaskCode();
            if (taskCode == null) {
                taskCode = BuildConfig.FLAVOR;
            }
            io.b.b.b bVarA = maaDropoffApi.b(taskCode, maaCreateTaskRequestBody, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new j(), new k());
            this.f12643d = bVarA;
            io.b.b.a aVar = this.f12642c;
            if (aVar != null) {
                if (bVarA == null) {
                    kotlin.jvm.internal.j.a();
                }
                aVar.a(bVarA);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.t$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaCreateTaskResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements io.b.d.d<MaaCreateTaskResponseBody> {
        j() {
        }

        @Override // io.b.d.d
        public final void a(MaaCreateTaskResponseBody maaCreateTaskResponseBody) {
            DropoffClaimViewModel dropoffClaimViewModel = DropoffClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaCreateTaskResponseBody, "it");
            dropoffClaimViewModel.a(maaCreateTaskResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.t$k */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class k<T> implements io.b.d.d<Throwable> {
        k() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            DropoffClaimViewModel dropoffClaimViewModel = DropoffClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            dropoffClaimViewModel.d(th);
        }
    }

    public final void a(MaaCreateTaskResponseBody maaCreateTaskResponseBody) {
        kotlin.jvm.internal.j.c(maaCreateTaskResponseBody, "response");
        if (maaCreateTaskResponseBody.getStatus() == 0) {
            this.E.b(maaCreateTaskResponseBody.getContent());
            this.F.b((Double) null);
        } else {
            a(maaCreateTaskResponseBody.getInfo(), false);
        }
        this.q.b(false);
    }

    public final void d(Throwable th) {
        String info;
        kotlin.jvm.internal.j.c(th, "e");
        String strA = id.anteraja.maa.common.utils.n.a(th);
        if (th instanceof c.h) {
            try {
                ResponseBody responseBodyF = ((c.h) th).c().f();
                if (responseBodyF == null) {
                    kotlin.jvm.internal.j.a();
                }
                Object objA = new com.google.gson.f().a(responseBodyF.f(), (Class<Object>) CommonResponse.class);
                if (objA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.CommonResponse");
                }
                CommonResponse commonResponse = (CommonResponse) objA;
                if (commonResponse.getStatus() == -1) {
                    if (commonResponse.getInfo().length() > 46) {
                        StringBuilder sb = new StringBuilder();
                        String info2 = commonResponse.getInfo();
                        if (info2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        String strSubstring = info2.substring(0, 46);
                        kotlin.jvm.internal.j.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        sb.append(strSubstring);
                        sb.append("…");
                        info = sb.toString();
                    } else {
                        info = commonResponse.getInfo();
                    }
                    a(info, false);
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } else {
            if (strA == null) {
                strA = th.getMessage();
            }
            if (strA == null) {
                strA = BuildConfig.FLAVOR;
            }
            a(strA, false);
        }
        this.q.b(false);
    }

    public final void a(MaaTask maaTask) {
        kotlin.jvm.internal.j.c(maaTask, "task");
        Integer numA = this.y.a();
        if (numA != null) {
            int iIntValue = numA.intValue();
            if (kotlin.jvm.internal.j.a((Object) this.y.b(), (Object) "CORE")) {
                ArrayList<MaaTask> arrayListA = this.g.a();
                if (arrayListA != null) {
                    arrayListA.set(iIntValue, maaTask);
                }
                w<ArrayList<MaaTask>> wVar = this.g;
                wVar.b(wVar.a());
                return;
            }
            ArrayList<MaaTask> arrayListA2 = this.i.a();
            if (arrayListA2 != null) {
                arrayListA2.set(iIntValue, maaTask);
            }
            w<ArrayList<MaaTask>> wVar2 = this.i;
            wVar2.b(wVar2.a());
        }
    }

    public final void x() {
        ArrayList<BulkyTask> arrayListA;
        if (kotlin.jvm.internal.j.a((Object) this.q.a(), (Object) false)) {
            this.q.b(true);
            this.j.clear();
            if (this.m.a() == null || ((arrayListA = this.m.a()) != null && arrayListA.isEmpty())) {
                ArrayList<MaaTask> arrayListA2 = this.g.a();
                if (arrayListA2 != null) {
                    kotlin.jvm.internal.j.a((Object) arrayListA2, "taskValid");
                    for (MaaTask maaTask : arrayListA2) {
                        ArrayList<BulkyTask> arrayList = this.j;
                        String waybillNo = maaTask.getWaybillNo();
                        if (waybillNo == null) {
                            waybillNo = BuildConfig.FLAVOR;
                        }
                        arrayList.add(new BulkyTask(waybillNo, maaTask.getClientCode()));
                    }
                }
                ArrayList<MaaTask> arrayListA3 = this.i.a();
                if (arrayListA3 != null) {
                    kotlin.jvm.internal.j.a((Object) arrayListA3, "taskAA");
                    for (MaaTask maaTask2 : arrayListA3) {
                        if (maaTask2.getWaybillNo() != null) {
                            ArrayList<BulkyTask> arrayList2 = this.j;
                            String waybillNo2 = maaTask2.getWaybillNo();
                            if (waybillNo2 == null) {
                                waybillNo2 = BuildConfig.FLAVOR;
                            }
                            arrayList2.add(new BulkyTask(waybillNo2, maaTask2.getClientCode()));
                        }
                    }
                }
            } else {
                ArrayList<BulkyTask> arrayList3 = this.j;
                ArrayList<BulkyTask> arrayListA4 = this.m.a();
                if (arrayListA4 == null) {
                    arrayListA4 = new ArrayList<>();
                }
                arrayList3.addAll(arrayListA4);
            }
            if (!this.j.isEmpty()) {
                HashMap map = new HashMap();
                MaaDropoffApi maaDropoffApi = this.f12640a;
                if (maaDropoffApi == null) {
                    kotlin.jvm.internal.j.b("dropoffApi");
                }
                io.b.b.b bVarA = maaDropoffApi.e(this.j, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new f(), new g());
                this.f12643d = bVarA;
                io.b.b.a aVar = this.f12642c;
                if (aVar != null) {
                    if (bVarA == null) {
                        kotlin.jvm.internal.j.a();
                    }
                    aVar.a(bVarA);
                }
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.t$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/BulkyResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements io.b.d.d<BulkyResponseBody> {
        f() {
        }

        @Override // io.b.d.d
        public final void a(BulkyResponseBody bulkyResponseBody) {
            DropoffClaimViewModel dropoffClaimViewModel = DropoffClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) bulkyResponseBody, "it");
            dropoffClaimViewModel.a(bulkyResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.t$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements io.b.d.d<Throwable> {
        g() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            DropoffClaimViewModel dropoffClaimViewModel = DropoffClaimViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            dropoffClaimViewModel.f(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(BulkyResponseBody bulkyResponseBody) {
        this.k = bulkyResponseBody.getContent().getTotSuccessTask();
        this.l = bulkyResponseBody.getContent().getTotFailTask();
        this.z.b(Boolean.valueOf(bulkyResponseBody.getContent().getTotFailTask() == 0));
        if (this.l > 0) {
            w<ArrayList<BulkyTask>> wVar = this.m;
            ArrayList<CompleteBulkyResponse> orders = bulkyResponseBody.getContent().getOrders();
            ArrayList arrayList = new ArrayList();
            for (Object obj : orders) {
                if (kotlin.jvm.internal.j.a((Object) ((CompleteBulkyResponse) obj).getStatus(), (Object) "FAILED")) {
                    arrayList.add(obj);
                }
            }
            ArrayList<CompleteBulkyResponse> arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(kotlin.collections.j.a((Iterable) arrayList2, 10));
            for (CompleteBulkyResponse completeBulkyResponse : arrayList2) {
                arrayList3.add(new BulkyTask(completeBulkyResponse.getWaybill(), completeBulkyResponse.getClientCode()));
            }
            wVar.b((ArrayList<BulkyTask>) kotlin.collections.j.a((Iterable) arrayList3, new ArrayList()));
        } else {
            this.m.b((ArrayList<BulkyTask>) null);
            ArrayList<CompleteBulkyResponse> orders2 = bulkyResponseBody.getContent().getOrders();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : orders2) {
                if (kotlin.jvm.internal.j.a((Object) ((CompleteBulkyResponse) obj2).getStatus(), (Object) "SUCCESS")) {
                    arrayList4.add(obj2);
                }
            }
            ArrayList arrayList5 = arrayList4;
            ArrayList arrayList6 = new ArrayList(kotlin.collections.j.a((Iterable) arrayList5, 10));
            Iterator it = arrayList5.iterator();
            while (it.hasNext()) {
                arrayList6.add(((CompleteBulkyResponse) it.next()).getWaybill());
            }
            Set setE = kotlin.collections.j.e((Iterable) arrayList6);
            ArrayList<MaaTask> arrayListA = this.i.a();
            if (arrayListA != null) {
                kotlin.collections.j.a((List) arrayListA, (Function1) new l(setE));
            }
        }
        this.q.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        if (th instanceof c.h) {
            try {
                ResponseBody responseBodyF = ((c.h) th).c().f();
                if (responseBodyF == null) {
                    kotlin.jvm.internal.j.a();
                }
                Object objA = new com.google.gson.f().a(responseBodyF.f(), (Class<Object>) CommonResponse.class);
                if (objA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.CommonResponse");
                }
                CommonResponse commonResponse = (CommonResponse) objA;
                if (commonResponse.getStatus() == -1) {
                    a(commonResponse.getInfo(), false);
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } else {
            if (strA == null) {
                strA = th.getMessage();
            }
            if (strA == null) {
                strA = BuildConfig.FLAVOR;
            }
            a(strA, false);
        }
        this.q.b(false);
    }

    public final void a(String str, boolean z) {
        kotlin.jvm.internal.j.c(str, "note");
        this.v.b(new Pair<>(str, Boolean.valueOf(z)));
        this.s.b(false);
    }
}
