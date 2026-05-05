package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.network.MaaHistoryApi;
import id.anteraja.maa.agent.network.MaaTaskApi;
import id.anteraja.maa.common.model.MaaPaymentMethod;
import id.anteraja.maa.common.model.MaaService;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.g;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.dk, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 w2\u00020\u0001:\u0001wB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010b\u001a\u00020cJ\u0006\u0010d\u001a\u00020\u000bJ\u0006\u0010e\u001a\u00020\u000bJ\u0006\u00107\u001a\u00020\u0004J\u0006\u0010f\u001a\u00020cJ\u0010\u0010g\u001a\u00020c2\u0006\u0010h\u001a\u00020iH\u0002J\u0010\u0010j\u001a\u00020c2\u0006\u0010k\u001a\u00020lH\u0002J\u0006\u0010m\u001a\u00020cJ\u0006\u0010n\u001a\u00020cJ\u0006\u0010o\u001a\u00020cJ\u0006\u0010p\u001a\u00020cJJ\u0010q\u001a\u00020c2\b\u0010r\u001a\u0004\u0018\u00010\u00142\b\u0010s\u001a\u0004\u0018\u00010\u00142\u001a\u0010t\u001a\u0016\u0012\u0004\u0012\u00020L\u0018\u00010\u000fj\n\u0012\u0004\u0012\u00020L\u0018\u0001`\u00112\b\u0010u\u001a\u0004\u0018\u00010\u00142\b\u0010v\u001a\u0004\u0018\u00010\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR'\u0010\u000e\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u00110\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u0019\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\rR*\u0010\u001c\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010\"\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R\u0019\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\rR'\u0010'\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u00110\n¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\rR\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\rR\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\rR\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\rR\u001a\u0010/\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\rR\u001a\u00104\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00100\"\u0004\b5\u00102R\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\rR\u0017\u00108\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\rR\u001e\u0010:\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R0\u0010@\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020A0\u000fj\b\u0012\u0004\u0012\u00020A`\u00110\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\r\"\u0004\bC\u0010DR'\u0010E\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u00110\n¢\u0006\b\n\u0000\u001a\u0004\bF\u0010\rR'\u0010G\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00140\u000fj\b\u0012\u0004\u0012\u00020\u0014`\u00110\n¢\u0006\b\n\u0000\u001a\u0004\bH\u0010\rR\u0017\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010\rR0\u0010K\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020L0\u000fj\b\u0012\u0004\u0012\u00020L`\u00110\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\r\"\u0004\bN\u0010DR\u0010\u0010O\u001a\u0004\u0018\u00010PX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010Q\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u001a\u0010W\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010\u0006\"\u0004\bY\u0010\bR\u0019\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\n¢\u0006\b\n\u0000\u001a\u0004\b[\u0010\rR\u0019\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\n¢\u0006\b\n\u0000\u001a\u0004\b]\u0010\rR\u0019\u0010^\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\n¢\u0006\b\n\u0000\u001a\u0004\b_\u0010\rR'\u0010`\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u00110\n¢\u0006\b\n\u0000\u001a\u0004\ba\u0010\r¨\u0006x"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/SudahSerahViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "currentPage", BuildConfig.FLAVOR, "getCurrentPage", "()I", "setCurrentPage", "(I)V", "dataNotFound", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getDataNotFound", "()Landroidx/lifecycle/MutableLiveData;", "deliveryList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTask;", "Lkotlin/collections/ArrayList;", "getDeliveryList", "errorMessage", BuildConfig.FLAVOR, "getErrorMessage", "etSearch", "getEtSearch", "fEnd", "getFEnd", "fPayment", "getFPayment", "fService", "Lkotlin/Pair;", "getFService", "()Lkotlin/Pair;", "setFService", "(Lkotlin/Pair;)V", "fSort", "getFSort", "setFSort", "fStart", "getFStart", "firstList", "getFirstList", "icCloseVisibility", "getIcCloseVisibility", "icFilterVisibility", "getIcFilterVisibility", "icLoopVisibility", "getIcLoopVisibility", "isFirst", "()Z", "setFirst", "(Z)V", "isProgressRunning", "isUpdate", "setUpdate", "lastSize", "getLastSize", "onSearch", "getOnSearch", "orderApi", "Lid/anteraja/maa/agent/network/MaaHistoryApi;", "getOrderApi", "()Lid/anteraja/maa/agent/network/MaaHistoryApi;", "setOrderApi", "(Lid/anteraja/maa/agent/network/MaaHistoryApi;)V", "paymentOptions", "Lid/anteraja/maa/common/model/MaaPaymentMethod;", "getPaymentOptions", "setPaymentOptions", "(Landroidx/lifecycle/MutableLiveData;)V", "pickupList", "getPickupList", "pinFilter", "getPinFilter", "searchVisibility", "getSearchVisibility", "serviceOptions", "Lid/anteraja/maa/common/model/MaaService;", "getServiceOptions", "setServiceOptions", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "taskApi", "Lid/anteraja/maa/agent/network/MaaTaskApi;", "getTaskApi", "()Lid/anteraja/maa/agent/network/MaaTaskApi;", "setTaskApi", "(Lid/anteraja/maa/agent/network/MaaTaskApi;)V", "tempPage", "getTempPage", "setTempPage", "totalFailedTask", "getTotalFailedTask", "totalSuccessTask", "getTotalSuccessTask", "totalWeight", "getTotalWeight", "updateList", "getUpdateList", "clearList", BuildConfig.FLAVOR, "getIsLoading", "getIsUpdate", "getSudahSerah", "onGetHistoryFailed", "e", BuildConfig.FLAVOR, "onGetHistorySuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaHistoryTaskResponseBody;", "refreshGetSerah", "refreshTaskList", "resetPage", "resetSearch", "setFilter", "sort", "service", "services", "startDate", "endDate", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class SudahSerahViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f12511c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaHistoryApi f12512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaTaskApi f12513b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<Boolean> f12514d = new w<>(false);
    private final w<Integer> e = new w<>(8);
    private final w<ArrayList<MaaTask>> f = new w<>(new ArrayList());
    private final w<ArrayList<MaaTask>> g = new w<>(new ArrayList());
    private final w<ArrayList<MaaTask>> h = new w<>();
    private final w<ArrayList<MaaTask>> i = new w<>();
    private final w<String> j = new w<>(null);
    private final w<String> k = new w<>();
    private final w<Boolean> l = new w<>(false);
    private final w<Integer> m = new w<>(0);
    private boolean n = true;
    private final w<Boolean> o = new w<>(false);
    private final w<Integer> p = new w<>(0);
    private final w<Integer> q = new w<>(8);
    private final w<Integer> r = new w<>(8);
    private Pair<String, String> s = new Pair<>(null, null);
    private Pair<String, String> t = new Pair<>(null, null);
    private final w<String> u = new w<>(null);
    private final w<String> v = new w<>(null);
    private final w<String> w = new w<>(null);
    private final w<ArrayList<String>> x = new w<>(null);
    private w<ArrayList<MaaService>> y = new w<>(new ArrayList());
    private w<ArrayList<MaaPaymentMethod>> z = new w<>(new ArrayList());
    private final w<String> A = new w<>("0");
    private final w<String> B = new w<>("0");
    private final w<String> C = new w<>("0");

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.dk$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/SudahSerahViewModel$Companion;", BuildConfig.FLAVOR, "()V", "SIZE", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
