package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.app.MaaAgentLib;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.di.MaaAgentModule;
import id.anteraja.maa.agent.model.response.MaaDocument;
import id.anteraja.maa.agent.model.response.MaaDocumentListResponse;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.common.utils.MockApiUtils;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.model.Partner;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import id.anteraja.maa.db.service.repository.PartnerRepository;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.n;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.aj, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u001eJ\u0012\u0010 \u001a\u00020\r2\b\u0010!\u001a\u0004\u0018\u00010\rH\u0002J\b\u0010\"\u001a\u00020\rH\u0002J\u0010\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%H\u0002J\u001a\u0010&\u001a\u00020\u001e2\b\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020\rH\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0010\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00110\u00110\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001f\u0010\u0013\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00110\u00110\f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u001f\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00150\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u000f¨\u0006*"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaDocumentListViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "disposable", "Lio/reactivex/disposables/Disposable;", "errorMessage", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getErrorMessage", "()Landroidx/lifecycle/MutableLiveData;", "isBlockProgressRunning", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "isProgressRunning", "maaDocumentListResponse", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/response/MaaDocument;", "getMaaDocumentListResponse", "maaDownloadedDocument", "getMaaDownloadedDocument", "partner", "Lid/anteraja/maa/db/service/model/Partner;", "getPartner", "getDocumentationForTabDokumen", BuildConfig.FLAVOR, "getDocumentationForTabVideo", "getErrorMessageFromErrorBody", "errorBody", "getFinalUrl", "onFailureGetDocumentationFromApi", "e", BuildConfig.FLAVOR, "onSuccessGetDocumentationFromApi", "maaDocumentList", "Lid/anteraja/maa/agent/model/response/MaaDocumentListResponse;", "fileType", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDocumentListViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaAgentApi f12143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private io.b.b.b f12144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w<Boolean> f12145c = new w<>(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<Boolean> f12146d = new w<>(false);
    private final w<String> e = new w<>();
    private final w<List<MaaDocument>> f = new w<>();
    private final w<MaaDocument> g = new w<>();
    private final w<Partner> h;

    public MaaDocumentListViewModel() {
        w<Partner> wVar = new w<>();
        this.h = wVar;
        Partner partnerA = PartnerRepository.f16694a.a().a().a();
        if (partnerA == null) {
            j.a();
        }
        wVar.b(partnerA);
    }

    public final w<Boolean> b() {
        return this.f12145c;
    }

    public final w<Boolean> c() {
        return this.f12146d;
    }

    public final w<String> e() {
        return this.e;
    }

    public final w<List<MaaDocument>> f() {
        return this.f;
    }

    public final w<MaaDocument> g() {
        return this.g;
    }

    public final w<Partner> h() {
        return this.h;
    }

    public final void i() {
        Boolean boolA = this.f12145c.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.f12145c.b(true);
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        if (maaUserA == null) {
            j.a();
        }
        j.a((Object) maaUserA, "MaaUserRepository.getInstance().getUser().value!!");
        String mainBusiness = maaUserA.getMainBusiness();
        MaaAgentApi maaAgentApi = this.f12143a;
        if (maaAgentApi == null) {
            j.b("agentApi");
        }
        this.f12144b = maaAgentApi.a(mainBusiness, "WORK_INSTRUCTION").a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.aj$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaDocumentListResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements io.b.d.d<MaaDocumentListResponse> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(MaaDocumentListResponse maaDocumentListResponse) {
            MaaDocumentListViewModel.this.a(maaDocumentListResponse, "DOCUMENT");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.aj$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaDocumentListViewModel maaDocumentListViewModel = MaaDocumentListViewModel.this;
            j.a((Object) th, "it");
            maaDocumentListViewModel.a(th);
        }
    }

    public final void j() {
        Boolean boolA = this.f12145c.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.f12145c.b(true);
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        if (maaUserA == null) {
            j.a();
        }
        j.a((Object) maaUserA, "MaaUserRepository.getInstance().getUser().value!!");
        String mainBusiness = maaUserA.getMainBusiness();
        MaaAgentApi maaAgentApi = this.f12143a;
        if (maaAgentApi == null) {
            j.b("agentApi");
        }
        this.f12144b = maaAgentApi.a(mainBusiness, "WORK_INSTRUCTION").a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new c(), new d());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.aj$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaDocumentListResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<MaaDocumentListResponse> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(MaaDocumentListResponse maaDocumentListResponse) {
            MaaDocumentListViewModel.this.a(maaDocumentListResponse, "VIDEO");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.aj$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<Throwable> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaDocumentListViewModel maaDocumentListViewModel = MaaDocumentListViewModel.this;
            j.a((Object) th, "it");
            maaDocumentListViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaDocumentListResponse maaDocumentListResponse, String str) {
        Integer status;
        String string;
        String info;
        this.f12145c.b(false);
        if (maaDocumentListResponse != null) {
            try {
                status = maaDocumentListResponse.getStatus();
            } catch (Exception e) {
                this.e.b(e.getMessage());
                return;
            }
        } else {
            status = null;
        }
        if (status != null && status.intValue() == 0 && n.a(maaDocumentListResponse.getInfo(), "OK", true)) {
            if (maaDocumentListResponse.getContent() != null) {
                List<MaaDocument> content = maaDocumentListResponse.getContent();
                if (content == null) {
                    j.a();
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : content) {
                    MaaDocument maaDocument = (MaaDocument) obj;
                    if (j.a((Object) (maaDocument != null ? maaDocument.getFileType() : null), (Object) str)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList<MaaDocument> arrayList2 = arrayList;
                for (MaaDocument maaDocument2 : arrayList2) {
                    if (maaDocument2 != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(k());
                        sb.append("document/downloadFile?file_name=");
                        String filepath = maaDocument2.getFilepath();
                        if (filepath == null) {
                            string = null;
                        } else {
                            if (filepath == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                            }
                            string = n.b((CharSequence) filepath).toString();
                        }
                        sb.append(string);
                        maaDocument2.setDownloadPath(sb.toString());
                    }
                }
                this.f.b(arrayList2);
                return;
            }
            this.e.b("Gagal mendapatkan Dokumen");
            return;
        }
        w<String> wVar = this.e;
        if (maaDocumentListResponse == null || (info = maaDocumentListResponse.getInfo()) == null) {
            info = "Gagal mendapatkan Dokumen Info";
        }
        wVar.b(info);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        this.f12145c.b(false);
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.e;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
    }

    private final String k() {
        return MockApiUtils.f16625a.b(new MaaAgentLib().a(), MaaAgentModule.f12052a.m(), "/maa-agent/");
    }
}
