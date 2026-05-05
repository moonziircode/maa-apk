package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.MaaTariff;
import id.anteraja.maa.agent.model.RecipientOrderDetail;
import id.anteraja.maa.agent.model.SenderRecipient;
import id.anteraja.maa.agent.model.response.MaaTariffResponseBody;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import io.b.d.d;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.di, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020&H\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R'\u0010\b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0007R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R'\u0010\u0019\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/ServiceTypeViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "_isProgressRunning", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "get_isProgressRunning", "()Landroidx/lifecycle/MutableLiveData;", "_services", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTariff;", "Lkotlin/collections/ArrayList;", "get_services", "errMsg", BuildConfig.FLAVOR, "getErrMsg", "isProgressRunning", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "orderApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "getOrderApi", "()Lid/anteraja/maa/agent/network/MaaDropoffApi;", "setOrderApi", "(Lid/anteraja/maa/agent/network/MaaDropoffApi;)V", "services", "getServices", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "getRates", BuildConfig.FLAVOR, "recipient", "Lid/anteraja/maa/agent/model/RecipientOrderDetail;", "onGetRatesFailed", "e", BuildConfig.FLAVOR, "onGetRatesSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaTariffResponseBody;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ServiceTypeViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaDropoffApi f12505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.b.b.a f12506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w<ArrayList<MaaTariff>> f12507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LiveData<ArrayList<MaaTariff>> f12508d;
    private final w<Boolean> e;
    private final LiveData<Boolean> f;
    private final w<String> g;

    public ServiceTypeViewModel() {
        w<ArrayList<MaaTariff>> wVar = new w<>();
        this.f12507c = wVar;
        this.f12508d = wVar;
        w<Boolean> wVar2 = new w<>(false);
        this.e = wVar2;
        this.f = wVar2;
        this.g = new w<>();
    }

    public final LiveData<ArrayList<MaaTariff>> b() {
        return this.f12508d;
    }

    public final LiveData<Boolean> c() {
        return this.f;
    }

    public final w<String> e() {
        return this.g;
    }

    public final void a(RecipientOrderDetail recipientOrderDetail) {
        String agentShopDistrict;
        String districtCode;
        MaaDropoffItem item;
        MaaDropoffItem item2;
        MaaDropoffItem item3;
        MaaDropoffItem item4;
        MaaDropoffItem item5;
        MaaDropoffItem item6;
        MaaDropoffItem item7;
        SenderRecipient recipient;
        Boolean boolA = this.e.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.e.b(true);
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12505a;
        if (maaDropoffApi == null) {
            j.b("orderApi");
        }
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        if (maaUserA == null || (agentShopDistrict = maaUserA.getAgentShopDistrict()) == null) {
            agentShopDistrict = BuildConfig.FLAVOR;
        }
        if (recipientOrderDetail == null || (recipient = recipientOrderDetail.getRecipient()) == null || (districtCode = recipient.getDistrictCode()) == null) {
            districtCode = BuildConfig.FLAVOR;
        }
        io.b.b.b bVarA = maaDropoffApi.a(agentShopDistrict, districtCode, String.valueOf((recipientOrderDetail == null || (item7 = recipientOrderDetail.getItem()) == null) ? null : Double.valueOf(item7.getWeight())), (j.a((Object) String.valueOf((recipientOrderDetail == null || (item6 = recipientOrderDetail.getItem()) == null) ? null : item6.getWidth()), (Object) BuildConfig.FLAVOR) || recipientOrderDetail == null || (item = recipientOrderDetail.getItem()) == null) ? null : item.getWidth(), (j.a((Object) String.valueOf((recipientOrderDetail == null || (item5 = recipientOrderDetail.getItem()) == null) ? null : item5.getHeight()), (Object) BuildConfig.FLAVOR) || recipientOrderDetail == null || (item2 = recipientOrderDetail.getItem()) == null) ? null : item2.getHeight(), (j.a((Object) String.valueOf((recipientOrderDetail == null || (item4 = recipientOrderDetail.getItem()) == null) ? null : item4.getLength()), (Object) BuildConfig.FLAVOR) || recipientOrderDetail == null || (item3 = recipientOrderDetail.getItem()) == null) ? null : item3.getLength(), map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
        j.a((Object) bVarA, "getRates\n               …d(it) }\n                )");
        io.b.b.a aVar = this.f12506b;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.di$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaTariffResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements d<MaaTariffResponseBody> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(MaaTariffResponseBody maaTariffResponseBody) {
            ServiceTypeViewModel serviceTypeViewModel = ServiceTypeViewModel.this;
            j.a((Object) maaTariffResponseBody, "it");
            serviceTypeViewModel.a(maaTariffResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.di$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            ServiceTypeViewModel serviceTypeViewModel = ServiceTypeViewModel.this;
            j.a((Object) th, "it");
            serviceTypeViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaTariffResponseBody maaTariffResponseBody) {
        if (j.a((Object) maaTariffResponseBody.getInfo(), (Object) "OK")) {
            if (!maaTariffResponseBody.getContent().isEmpty()) {
                this.f12507c.b(new ArrayList<>());
                ArrayList<MaaTariff> arrayListA = this.f12507c.a();
                if (arrayListA != null) {
                    arrayListA.addAll(maaTariffResponseBody.getContent());
                }
                w<ArrayList<MaaTariff>> wVar = this.f12507c;
                wVar.a(wVar.a());
            } else {
                this.g.b("Zona diluar jangkauan Anteraja");
                this.f12507c.b(new ArrayList<>());
            }
        }
        this.e.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.g;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.e.b(false);
    }
}
