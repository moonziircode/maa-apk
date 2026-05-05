package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.MaaTaskList;
import id.anteraja.maa.agent.model.SenderRecipient;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.ap, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 d2\u00020\u0001:\u0001dB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010G\u001a\u00020HJ\u0006\u0010I\u001a\u00020HJ\u0006\u0010J\u001a\u00020\u0004J\u0006\u0010K\u001a\u00020\u0004J\u0006\u0010*\u001a\u00020\u0010J\u000e\u0010L\u001a\u00020H2\u0006\u0010M\u001a\u00020NJ\u000e\u0010O\u001a\u00020H2\u0006\u0010P\u001a\u00020QJ\b\u0010R\u001a\u00020HH\u0014J\u0010\u0010S\u001a\u00020H2\u0006\u0010M\u001a\u00020NH\u0002J\u0010\u0010T\u001a\u00020H2\u0006\u0010P\u001a\u00020UH\u0002J\u0006\u0010V\u001a\u00020HJ\u0006\u0010W\u001a\u00020HJ\u000e\u0010X\u001a\u00020H2\u0006\u0010Y\u001a\u00020\u001aJ\u0010\u0010Z\u001a\u00020H2\b\u0010[\u001a\u0004\u0018\u00010\u001aJ\u000e\u0010\\\u001a\u00020H2\u0006\u0010]\u001a\u00020\u001dJ\u000e\u0010^\u001a\u00020H2\u0006\u0010_\u001a\u00020.J\u0014\u0010`\u001a\b\u0012\u0004\u0012\u00020b0a2\u0006\u0010c\u001a\u00020\u001dR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0016¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0016¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u001a\u0010#\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\bR\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u001a\u0010'\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0006\"\u0004\b(\u0010\bR\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0018R\u0019\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0018R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u0016¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0018R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0016¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0018R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0016¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0018R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u00106\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010<\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u0012\"\u0004\b>\u0010\u0014R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020@0\u0016¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u0018R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0016¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u0018R\u0014\u0010D\u001a\b\u0012\u0004\u0012\u00020F0EX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006e"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaDropoffInformasiOrderViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "addressBookEnabled", BuildConfig.FLAVOR, "getAddressBookEnabled", "()Z", "setAddressBookEnabled", "(Z)V", "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "currentPage", BuildConfig.FLAVOR, "getCurrentPage", "()I", "setCurrentPage", "(I)V", "donePermissionCheck", "Landroidx/lifecycle/MutableLiveData;", "getDonePermissionCheck", "()Landroidx/lifecycle/MutableLiveData;", "errorMessage", BuildConfig.FLAVOR, "getErrorMessage", "firstTask", "Lid/anteraja/maa/agent/model/MaaTaskList;", "getFirstTask", "group", "getGroup", "initiateTask", "getInitiateTask", "isFirst", "setFirst", "isListEmpty", "isProgressRunning", "isUpdate", "setUpdate", "lastSize", "getLastSize", "searchQuery", "getSearchQuery", "shipperInfo", "Lid/anteraja/maa/agent/model/SenderRecipient;", "getShipperInfo", "shipperName", "getShipperName", "shipperPhone", "getShipperPhone", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "taskApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "getTaskApi", "()Lid/anteraja/maa/agent/network/MaaDropoffApi;", "setTaskApi", "(Lid/anteraja/maa/agent/network/MaaDropoffApi;)V", "tempPage", "getTempPage", "setTempPage", "totalBayar", BuildConfig.FLAVOR, "getTotalBayar", "updateTask", "getUpdateTask", "userRepo", "Landroidx/lifecycle/LiveData;", "Lid/anteraja/maa/db/service/model/MaaUser;", "checkAgentStatus", BuildConfig.FLAVOR, "getInformasiOrder", "getIsLoading", "getIsUpdate", "onCheckAgentStatusFailed", "e", BuildConfig.FLAVOR, "onCheckAgentStatusSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaEnableTransactionResponseBody;", "onCleared", "onGetInformasiOrderFailed", "onGetInformasiOrderSuccess", "Lid/anteraja/maa/agent/model/response/MaaTaskListResponseBody;", "refreshInformasiOrder", "resetTotalBayar", "setGroup", "groupName", "setQuery", "query", "setShipperDetail", "task", "setShipperInfo", "shipper", "sortList", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/MaaTask;", "originalList", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDropoffInformasiOrderViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f12166c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaDropoffApi f12167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaAgentApi f12168b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final io.b.b.a f12169d;
    private final w<Double> e = new w<>();
    private final w<MaaTaskList> f = new w<>();
    private final w<MaaTaskList> g = new w<>();
    private final w<MaaTaskList> h = new w<>();
    private final w<SenderRecipient> i = new w<>();
    private final w<String> j = new w<>();
    private final w<String> k = new w<>();
    private final w<Boolean> l = new w<>(false);
    private final w<String> m = new w<>();
    private final w<Boolean> n = new w<>(false);
    private final w<Integer> o = new w<>(0);
    private boolean p = true;
    private final w<String> q = new w<>();
    private final w<String> r = new w<>(null);
    private final LiveData<MaaUser> s = MaaUserRepository.f16690a.a().a();
    private final w<Boolean> t = new w<>(null);

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ap$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaDropoffInformasiOrderViewModel$Companion;", BuildConfig.FLAVOR, "()V", "SIZE", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // androidx.lifecycle.ae
    protected void T_() {
        super.T_();
        io.b.b.a aVar = this.f12169d;
        if (aVar != null) {
            aVar.c();
        }
    }
}
