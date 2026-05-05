package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.d.a.a.a;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.RecipientOrderDetail;
import id.anteraja.maa.agent.model.response.MaaItemCategory;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.v, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\r2\u0006\u00102\u001a\u00020\rJ\u000e\u00103\u001a\u0002042\u0006\u00105\u001a\u000206J\u0010\u00107\u001a\u0002042\b\u00108\u001a\u0004\u0018\u00010\u0012J\u0006\u00109\u001a\u000204R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0007R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0007R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0010\u0010!\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\u0015¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\r0\u0015¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0017R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0007R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0017R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/ItemDetailViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "_addressBookVis", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "get_addressBookVis", "()Landroidx/lifecycle/MutableLiveData;", "_flightNumVis", "get_flightNumVis", "_insuranceVis", "get_insuranceVis", "_itemCategory", BuildConfig.FLAVOR, "get_itemCategory", "_itemCategoryCode", "get_itemCategoryCode", "_preInputDetail", "Lid/anteraja/maa/agent/model/RecipientOrderDetail;", "get_preInputDetail", "addressBookVis", "Landroidx/lifecycle/LiveData;", "getAddressBookVis", "()Landroidx/lifecycle/LiveData;", "errItemHeight", "getErrItemHeight", "errItemLength", "getErrItemLength", "errItemWidth", "getErrItemWidth", "flightNumEnable", "flightNumVis", "getFlightNumVis", "insuranceMode", "insuranceVis", "getInsuranceVis", "itemCategory", "getItemCategory", "itemCategoryCode", "getItemCategoryCode", "itemValue", "getItemValue", "preInputDetail", "getPreInputDetail", "userRepo", "Lid/anteraja/maa/db/service/model/MaaUser;", "isNumberValid", BuildConfig.FLAVOR, "l", "w", "h", "setCategory", BuildConfig.FLAVOR, "category", "Lid/anteraja/maa/agent/model/response/MaaItemCategory;", "setPreInputDetail", "data", "setupVisibility", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ItemDetailViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w<String> f12666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LiveData<String> f12667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w<String> f12668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LiveData<String> f12669d;
    private final w<RecipientOrderDetail> e;
    private final LiveData<RecipientOrderDetail> f;
    private final w<String> g;
    private final w<Integer> h;
    private final LiveData<Integer> i;
    private final w<Integer> j;
    private final LiveData<Integer> k;
    private final w<Integer> l;
    private final LiveData<Integer> m;
    private final w<String> n;
    private final w<String> o;
    private final w<String> p;
    private final LiveData<MaaUser> q;
    private final String r;
    private final String s;

    public ItemDetailViewModel() {
        w<String> wVar = new w<>();
        this.f12666a = wVar;
        this.f12667b = wVar;
        w<String> wVar2 = new w<>();
        this.f12668c = wVar2;
        this.f12669d = wVar2;
        w<RecipientOrderDetail> wVar3 = new w<>();
        this.e = wVar3;
        this.f = wVar3;
        this.g = new w<>();
        w<Integer> wVar4 = new w<>();
        this.h = wVar4;
        this.i = wVar4;
        w<Integer> wVar5 = new w<>();
        this.j = wVar5;
        this.k = wVar5;
        w<Integer> wVar6 = new w<>();
        this.l = wVar6;
        this.m = wVar6;
        this.n = new w<>();
        this.o = new w<>();
        this.p = new w<>();
        LiveData<MaaUser> liveDataA = MaaUserRepository.f16690a.a().a();
        this.q = liveDataA;
        MaaUser maaUserA = liveDataA.a();
        this.r = maaUserA != null ? maaUserA.getInsurance() : null;
        MaaUser maaUserA2 = liveDataA.a();
        this.s = maaUserA2 != null ? maaUserA2.getFlightCodeEnabled() : null;
    }

    public final LiveData<RecipientOrderDetail> b() {
        return this.f;
    }

    public final w<String> c() {
        return this.g;
    }

    public final void a(MaaItemCategory maaItemCategory) {
        j.c(maaItemCategory, "category");
        this.f12666a.b(maaItemCategory.getDescriptionId());
        this.f12668c.b(maaItemCategory.getCode());
    }

    public final boolean a(String str, String str2, String str3) {
        j.c(str, "l");
        j.c(str2, "w");
        j.c(str3, "h");
        this.n.b((String) null);
        this.o.b((String) null);
        this.p.b((String) null);
        if (!new Regex("-?\\d+(\\.\\d+)?").a(str)) {
            this.n.b(CommonLib.f16471b.a().getString(b.l.ao));
            return false;
        }
        if (!new Regex("-?\\d+(\\.\\d+)?").a(str2)) {
            this.p.b(CommonLib.f16471b.a().getString(b.l.ao));
            return false;
        }
        if (new Regex("-?\\d+(\\.\\d+)?").a(str3)) {
            return true;
        }
        this.o.b(CommonLib.f16471b.a().getString(b.l.ao));
        return false;
    }

    public final void e() {
        if (j.a((Object) this.r, (Object) "DISABLED")) {
            this.h.b(8);
        } else {
            this.h.b(0);
        }
        if (!j.a((Object) this.s, (Object) "true")) {
            this.l.b(8);
        } else {
            this.l.b(0);
        }
        if (!a.a("addressBookEnabled", false)) {
            this.j.b(8);
        } else {
            this.j.b(0);
        }
    }

    public final void a(RecipientOrderDetail recipientOrderDetail) {
        this.e.b(recipientOrderDetail);
    }
}
