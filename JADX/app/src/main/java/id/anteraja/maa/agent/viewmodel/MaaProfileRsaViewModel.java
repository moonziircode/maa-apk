package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.db.service.model.Partner;
import id.anteraja.maa.db.service.model.Profile;
import id.anteraja.maa.db.service.repository.PartnerRepository;
import id.anteraja.maa.db.service.repository.ProfileRepository;
import id.anteraja.maa.db.service.repository.UserPreferenceRepository;
import io.b.d.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.j;
import kotlin.text.n;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.bo, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u001dJ\u0006\u00108\u001a\u000206J\b\u00109\u001a\u000206H\u0014J\u000e\u0010:\u001a\u0002062\u0006\u0010;\u001a\u00020<J\u000e\u0010=\u001a\u0002062\u0006\u0010>\u001a\u00020?J\u0010\u0010@\u001a\u0002062\u0006\u0010;\u001a\u00020<H\u0002J\u0010\u0010A\u001a\u0002062\u0006\u0010>\u001a\u00020BH\u0002J\u0006\u0010C\u001a\u000206J\u0006\u0010D\u001a\u000206J\u0006\u0010E\u001a\u000206J\u000e\u0010F\u001a\u0002062\u0006\u0010G\u001a\u00020 J\u0006\u0010H\u001a\u000206R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0007R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0007R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0007R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0007R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0007R#\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0\u001c0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0007R\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0007R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0007R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0007R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0007R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0007R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0007R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u0007R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0007R\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaProfileRsaViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "addressBookVisibility", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getAddressBookVisibility", "()Landroidx/lifecycle/MutableLiveData;", "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "balance", BuildConfig.FLAVOR, "getBalance", "commisionDate", "getCommisionDate", "commisionTotal", "getCommisionTotal", "csNumber", "getCsNumber", "errorMessage", "getErrorMessage", "initial", "getInitial", "isLogoutTriggered", "Lkotlin/Pair;", BuildConfig.FLAVOR, "isProgressRunning", "mUserPreferenceRepository", "Lid/anteraja/maa/db/service/repository/UserPreferenceRepository;", "mouUrl", "getMouUrl", "name", "getName", "nickname", "getNickname", "nik", "getNik", "partner", "Lid/anteraja/maa/db/service/model/Partner;", "getPartner", "profile", "Lid/anteraja/maa/db/service/model/Profile;", "getProfile", "sopUrl", "getSopUrl", "startWork", "getStartWork", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "activateAddressBook", BuildConfig.FLAVOR, "state", "logout", "onCleared", "onGetCommisionFailed", "e", BuildConfig.FLAVOR, "onGetCommisionSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaPartnerResponseBody;", "onLogoutFailed", "onLogoutSuccess", "Lid/anteraja/maa/agent/model/CommonResponse;", "setInitial", "setNickName", "setPreferences", "setUserPreferenceRepository", "userPreferenceRepository", "setUserProfile", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaProfileRsaViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaAgentApi f12271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private io.b.b.a f12272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private UserPreferenceRepository f12273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<String> f12274d = new w<>();
    private final w<String> e = new w<>();
    private final w<String> f = new w<>();
    private final w<String> g = new w<>();
    private final w<Boolean> h = new w<>(false);
    private final w<Pair<Boolean, Boolean>> i = new w<>(new Pair(false, false));
    private final w<Profile> j;
    private final w<Partner> k;
    private final w<String> l;
    private final w<String> m;
    private final w<String> n;
    private final w<String> o;
    private final w<String> p;
    private final w<String> q;
    private final w<String> r;
    private final w<String> s;
    private final w<Integer> t;

    public MaaProfileRsaViewModel() {
        w<Profile> wVar = new w<>();
        this.j = wVar;
        w<Partner> wVar2 = new w<>();
        this.k = wVar2;
        this.l = new w<>();
        this.m = new w<>();
        this.n = new w<>();
        this.o = new w<>();
        this.p = new w<>();
        this.q = new w<>();
        this.r = new w<>();
        this.s = new w<>();
        this.t = new w<>(8);
        wVar.b(ProfileRepository.f16696a.a().a().a());
        wVar2.b(PartnerRepository.f16694a.a().a().a());
    }

    public final w<String> b() {
        return this.f12274d;
    }

    public final w<String> c() {
        return this.e;
    }

    public final w<String> e() {
        return this.f;
    }

    public final w<Pair<Boolean, Boolean>> f() {
        return this.i;
    }

    public final w<Profile> g() {
        return this.j;
    }

    public final w<Partner> h() {
        return this.k;
    }

    public final w<String> i() {
        return this.l;
    }

    public final w<String> j() {
        return this.m;
    }

    public final w<String> k() {
        return this.n;
    }

    public final w<String> l() {
        return this.o;
    }

    public final w<String> m() {
        return this.p;
    }

    public final w<String> n() {
        return this.q;
    }

    public final w<Integer> o() {
        return this.t;
    }

    public final void p() {
        String agentStaffId;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Partner partnerA = PartnerRepository.f16694a.a().a().a();
        if (partnerA == null || (agentStaffId = partnerA.getAgentStaffId()) == null) {
            agentStaffId = BuildConfig.FLAVOR;
        }
        map2.put("agent_staff_id", agentStaffId);
        MaaAgentApi maaAgentApi = this.f12271a;
        if (maaAgentApi == null) {
            j.b("agentApi");
        }
        io.b.b.b bVarA = maaAgentApi.b(map2, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
        j.a((Object) bVarA, "logout\n            .obse…  { onLogoutFailed(it) })");
        io.b.b.a aVar = this.f12272b;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bo$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/CommonResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements d<CommonResponse> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(CommonResponse commonResponse) {
            MaaProfileRsaViewModel maaProfileRsaViewModel = MaaProfileRsaViewModel.this;
            j.a((Object) commonResponse, "it");
            maaProfileRsaViewModel.a(commonResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bo$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaProfileRsaViewModel maaProfileRsaViewModel = MaaProfileRsaViewModel.this;
            j.a((Object) th, "it");
            maaProfileRsaViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(CommonResponse commonResponse) {
        if (j.a((Object) commonResponse.getInfo(), (Object) "OK")) {
            this.i.b(new Pair<>(true, true));
        } else {
            this.i.b(new Pair<>(true, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        this.i.b(new Pair<>(true, false));
    }

    public final void q() {
        String startWork;
        w<String> wVar = this.q;
        StringUtils stringUtils = StringUtils.f16651a;
        Profile profileA = this.j.a();
        if (profileA == null || (startWork = profileA.getStartWork()) == null) {
            startWork = BuildConfig.FLAVOR;
        }
        wVar.b(stringUtils.a(startWork, "dd MMM yyyy H:mm"));
        w<String> wVar2 = this.l;
        Profile profileA2 = this.j.a();
        wVar2.b(String.valueOf(profileA2 != null ? profileA2.getBankAcct() : null));
        w<String> wVar3 = this.n;
        Profile profileA3 = this.j.a();
        wVar3.b(String.valueOf(profileA3 != null ? profileA3.getRefId() : null));
        s();
        r();
    }

    public final void r() {
        String str;
        String strA = this.l.a();
        List listB = strA != null ? n.b((CharSequence) strA, new String[]{" "}, false, 0, 6, (Object) null) : null;
        Integer numValueOf = (listB == null || (str = (String) listB.get(0)) == null) ? null : Integer.valueOf(str.length());
        if (numValueOf == null) {
            j.a();
        }
        if (numValueOf.intValue() > 5) {
            w<String> wVar = this.m;
            StringBuilder sb = new StringBuilder();
            sb.append(listB != null ? (String) listB.get(0) : null);
            sb.append("!");
            wVar.b(sb.toString());
            return;
        }
        if (listB.size() >= 2) {
            w<String> wVar2 = this.m;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(listB != null ? (String) listB.get(0) : null);
            sb2.append(" ");
            sb2.append(listB != null ? (String) listB.get(1) : null);
            sb2.append("!");
            wVar2.b(sb2.toString());
            return;
        }
        w<String> wVar3 = this.m;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(listB != null ? (String) listB.get(0) : null);
        sb3.append("!");
        wVar3.b(sb3.toString());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void s() {
        String strA = this.l.a();
        if (strA != null) {
            LiveData liveData = this.p;
            j.a((Object) strA, "it");
            List listA = n.a((CharSequence) strA, new char[]{' '}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                Character chG = n.g((String) it.next());
                String strValueOf = chG != null ? String.valueOf(chG.charValue()) : null;
                if (strValueOf != null) {
                    arrayList.add(strValueOf);
                }
            }
            Iterator it2 = kotlin.collections.j.b((Iterable) arrayList, 2).iterator();
            if (!it2.hasNext()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object next = it2.next();
            while (it2.hasNext()) {
                next = ((String) next) + ((String) it2.next());
            }
            liveData.b(next);
        }
    }

    public final void a(boolean z) {
        if (z) {
            this.t.b(0);
        }
    }

    @Override // androidx.lifecycle.ae
    protected void T_() {
        super.T_();
        io.b.b.a aVar = this.f12272b;
        if (aVar != null) {
            aVar.c();
        }
    }

    public final void a(UserPreferenceRepository userPreferenceRepository) {
        j.c(userPreferenceRepository, "userPreferenceRepository");
        this.f12273c = userPreferenceRepository;
        t();
    }

    public final void t() {
        UserPreferenceRepository userPreferenceRepository = this.f12273c;
        if (userPreferenceRepository == null) {
            j.b("mUserPreferenceRepository");
        }
        userPreferenceRepository.a("acaDbVersion");
        this.f12274d.b(com.d.a.a.a.a("CS_NUMBER", "02150603333"));
        this.e.b(com.d.a.a.a.a("SOP_URL", "https://anteraja.id"));
        this.f.b(com.d.a.a.a.a("MOU_URL", "https://anteraja.id"));
    }
}
