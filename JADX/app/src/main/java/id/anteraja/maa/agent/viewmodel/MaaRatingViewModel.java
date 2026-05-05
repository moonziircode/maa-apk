package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.request.MaaRatingRequestBody;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.common.utils.n;
import io.b.d.d;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.bs, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010%\u001a\u00020&J\u0010\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u0010*\u001a\u00020&2\u0006\u0010+\u001a\u00020,H\u0002J\u0006\u0010-\u001a\u00020&J\u0016\u0010.\u001a\u00020&2\u0006\u0010/\u001a\u00020\u00132\u0006\u00100\u001a\u00020\fJ\u000e\u00101\u001a\u00020&2\u0006\u0010\u0014\u001a\u00020\u0015R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR'\u0010\t\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00130\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u000fR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00130\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u000fR\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u000f¨\u00063"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaRatingViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "aspects", "Landroidx/lifecycle/MutableLiveData;", "Ljava/util/ArrayList;", BuildConfig.FLAVOR, "Lkotlin/collections/ArrayList;", "getAspects", "()Landroidx/lifecycle/MutableLiveData;", "errorMessage", "getErrorMessage", "isProgressRunning", BuildConfig.FLAVOR, "rating", BuildConfig.FLAVOR, "getRating", "ratingSubmitted", "getRatingSubmitted", "selected1", "getSelected1", "selected2", "getSelected2", "selected3", "getSelected3", "selected4", "getSelected4", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "transactionNo", "getTransactionNo", "clearErrorMsg", BuildConfig.FLAVOR, "onSendRatingFailed", "e", BuildConfig.FLAVOR, "onSendRatingSuccess", "response", "Lid/anteraja/maa/agent/model/CommonResponse;", "sendRating", "setAspects", "selectable", "aspect", "setRating", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaRatingViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f12287b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaAgentApi f12288a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.b.b.a f12289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<Boolean> f12290d;
    private final w<Boolean> e;
    private final w<Boolean> f;
    private final w<Boolean> g;
    private final w<Integer> h;
    private final w<ArrayList<String>> i;
    private final w<String> j;
    private final w<Boolean> k;
    private final w<Boolean> l;
    private final w<String> m;

    public MaaRatingViewModel() {
        w<Boolean> wVar = new w<>();
        this.f12290d = wVar;
        w<Boolean> wVar2 = new w<>();
        this.e = wVar2;
        w<Boolean> wVar3 = new w<>();
        this.f = wVar3;
        w<Boolean> wVar4 = new w<>();
        this.g = wVar4;
        this.h = new w<>();
        w<ArrayList<String>> wVar5 = new w<>();
        this.i = wVar5;
        this.j = new w<>();
        this.k = new w<>(false);
        this.l = new w<>(false);
        this.m = new w<>();
        wVar.b(false);
        wVar2.b(false);
        wVar3.b(false);
        wVar4.b(false);
        wVar5.b(new ArrayList<>());
    }

    public final w<Integer> b() {
        return this.h;
    }

    public final w<String> c() {
        return this.j;
    }

    public final w<Boolean> e() {
        return this.l;
    }

    public final w<String> f() {
        return this.m;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bs$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaRatingViewModel$Companion;", BuildConfig.FLAVOR, "()V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final void a(int i) {
        this.h.b(Integer.valueOf(i));
    }

    public final void a(boolean z, String str) {
        j.c(str, "aspect");
        if (z) {
            ArrayList<String> arrayListA = this.i.a();
            if (arrayListA != null) {
                arrayListA.add(str);
                return;
            }
            return;
        }
        ArrayList<String> arrayListA2 = this.i.a();
        if (arrayListA2 != null) {
            arrayListA2.remove(str);
        }
    }

    public final void g() {
        Boolean boolA = this.k.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.k.b(true);
        Integer numA = this.h.a();
        if (numA == null) {
            numA = 0;
        }
        int iIntValue = numA.intValue();
        ArrayList<String> arrayListA = this.i.a();
        String strA = this.j.a();
        if (strA == null) {
            j.a();
        }
        j.a((Object) strA, "transactionNo.value!!");
        MaaRatingRequestBody maaRatingRequestBody = new MaaRatingRequestBody(iIntValue, arrayListA, strA);
        MaaAgentApi maaAgentApi = this.f12288a;
        if (maaAgentApi == null) {
            j.b("agentApi");
        }
        io.b.b.b bVarA = maaAgentApi.a(maaRatingRequestBody).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new b(), new c());
        j.a((Object) bVarA, "ratingReq\n              …d(it) }\n                )");
        io.b.b.a aVar = this.f12289c;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bs$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/CommonResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements d<CommonResponse> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(CommonResponse commonResponse) {
            MaaRatingViewModel maaRatingViewModel = MaaRatingViewModel.this;
            j.a((Object) commonResponse, "it");
            maaRatingViewModel.a(commonResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.bs$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements d<Throwable> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaRatingViewModel maaRatingViewModel = MaaRatingViewModel.this;
            j.a((Object) th, "it");
            maaRatingViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(CommonResponse commonResponse) {
        if (j.a((Object) commonResponse.getInfo(), (Object) "OK")) {
            this.l.b(true);
        }
        this.k.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.m;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.k.b(false);
    }

    public final void h() {
        this.m.b((String) null);
    }
}
