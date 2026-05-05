package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.MaaLeave;
import id.anteraja.maa.agent.model.MaaSubmission;
import id.anteraja.maa.agent.model.request.MaaPartnerSubmissionRequestBody;
import id.anteraja.maa.agent.model.response.MaaPartnerSubmissionResponseBody;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.n;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.cr, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010.\u001a\u00020\u0018J\u000e\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202J\u000e\u00103\u001a\u0002002\u0006\u00104\u001a\u000205J\u000e\u00106\u001a\u0002002\u0006\u00101\u001a\u000202J\u000e\u00107\u001a\u0002002\u0006\u00104\u001a\u000205J\u0006\u00108\u001a\u000200J\u0006\u00109\u001a\u000200J\u0006\u0010:\u001a\u000200R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u000fR\u001d\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u000fR \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0011R \u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010\u0011R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u000fR\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u000fR\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u000f¨\u0006;"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaTutupTokoFormViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "disposable", "Lio/reactivex/disposables/Disposable;", "endDate", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getEndDate", "()Landroidx/lifecycle/MutableLiveData;", "setEndDate", "(Landroidx/lifecycle/MutableLiveData;)V", "errNotes", "getErrNotes", "setErrNotes", "errorMessage", "getErrorMessage", "isAgree", BuildConfig.FLAVOR, "isProgressRunning", "isSubmitted", "leaveList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaLeave;", "getLeaveList", "notes", "getNotes", "setNotes", "startDate", "getStartDate", "setStartDate", "submission", "Lid/anteraja/maa/agent/model/MaaSubmission;", "getSubmission", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "tncTerminateContractDoc", "getTncTerminateContractDoc", "tutupTokoDoc", "getTutupTokoDoc", "isSubmissionValid", "onSubmitFailed", BuildConfig.FLAVOR, "e", BuildConfig.FLAVOR, "onSubmitSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaPartnerSubmissionResponseBody;", "onTerminateContractFailed", "onTerminateContractSuccess", "sendSubmission", "sendTerminateContractSubmission", "setDocUrl", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaTutupTokoFormViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaAgentApi f12416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private io.b.b.a f12417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.b.b.b f12418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<ArrayList<MaaLeave>> f12419d = new w<>();
    private final w<Boolean> e = new w<>(false);
    private final w<Boolean> f = new w<>();
    private final w<MaaSubmission> g;
    private w<String> h;
    private w<String> i;
    private w<String> j;
    private w<String> k;
    private final w<String> l;
    private final w<String> m;
    private final w<String> n;
    private final w<Boolean> o;

    public MaaTutupTokoFormViewModel() {
        w<MaaSubmission> wVar = new w<>();
        this.g = wVar;
        this.h = new w<>();
        this.i = new w<>();
        this.j = new w<>();
        this.k = new w<>();
        this.l = new w<>();
        this.m = new w<>();
        this.n = new w<>();
        this.o = new w<>(false);
        wVar.b(new MaaSubmission("10/10/2020", "10/10/2020", "init submission", null));
    }

    public final w<Boolean> b() {
        return this.f;
    }

    public final w<String> c() {
        return this.h;
    }

    public final w<String> e() {
        return this.i;
    }

    public final w<String> f() {
        return this.j;
    }

    public final w<String> g() {
        return this.k;
    }

    public final w<String> h() {
        return this.l;
    }

    public final w<String> i() {
        return this.m;
    }

    public final w<String> j() {
        return this.n;
    }

    public final w<Boolean> k() {
        return this.o;
    }

    public final void l() {
        Date date;
        Boolean boolA = this.e.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue() || this.g.a() == null) {
            return;
        }
        this.e.b(true);
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        if (maaUserA == null) {
            j.a();
        }
        String agentStaffId = maaUserA.getAgentStaffId();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        Date date2 = (Date) null;
        try {
            date = simpleDateFormat.parse(this.i.a());
        } catch (ParseException e) {
            e = e;
            date = date2;
        }
        try {
            date2 = simpleDateFormat.parse(this.j.a());
        } catch (ParseException e2) {
            e = e2;
            e.printStackTrace();
        }
        String str = simpleDateFormat2.format(date);
        String str2 = simpleDateFormat2.format(date2);
        d.a.a.a("Date format").a("start :" + str, new Object[0]);
        d.a.a.a("Date format").a("end :" + str2, new Object[0]);
        w<MaaSubmission> wVar = this.g;
        String strA = this.h.a();
        if (strA == null) {
            j.a();
        }
        wVar.b(new MaaSubmission(str, str2, strA, null));
        HashMap map = new HashMap();
        MaaSubmission maaSubmissionA = this.g.a();
        if (maaSubmissionA == null) {
            j.a();
        }
        j.a((Object) maaSubmissionA, "submission.value!!");
        MaaPartnerSubmissionRequestBody maaPartnerSubmissionRequestBody = new MaaPartnerSubmissionRequestBody(agentStaffId, "STORE_CLOSING", maaSubmissionA);
        MaaAgentApi maaAgentApi = this.f12416a;
        if (maaAgentApi == null) {
            j.b("agentApi");
        }
        io.b.b.b bVarA = maaAgentApi.a(maaPartnerSubmissionRequestBody, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
        this.f12418c = bVarA;
        io.b.b.a aVar = this.f12417b;
        if (aVar != null) {
            if (bVarA == null) {
                j.a();
            }
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cr$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaPartnerSubmissionResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements io.b.d.d<MaaPartnerSubmissionResponseBody> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(MaaPartnerSubmissionResponseBody maaPartnerSubmissionResponseBody) {
            MaaTutupTokoFormViewModel maaTutupTokoFormViewModel = MaaTutupTokoFormViewModel.this;
            j.a((Object) maaPartnerSubmissionResponseBody, "it");
            maaTutupTokoFormViewModel.a(maaPartnerSubmissionResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cr$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaTutupTokoFormViewModel maaTutupTokoFormViewModel = MaaTutupTokoFormViewModel.this;
            j.a((Object) th, "it");
            maaTutupTokoFormViewModel.a(th);
        }
    }

    public final void a(MaaPartnerSubmissionResponseBody maaPartnerSubmissionResponseBody) {
        j.c(maaPartnerSubmissionResponseBody, "response");
        if (j.a((Object) maaPartnerSubmissionResponseBody.getInfo(), (Object) "OK")) {
            d.a.a.a("onSubmitSuccess").c(maaPartnerSubmissionResponseBody.getInfo(), new Object[0]);
        } else {
            d.a.a.a("onSubmitSuccess").c(maaPartnerSubmissionResponseBody.getInfo(), new Object[0]);
        }
        this.f.b(true);
        this.e.b(false);
    }

    public final void a(Throwable th) {
        j.c(th, "e");
        this.e.b(false);
        String message = th.getMessage();
        if (message == null) {
            j.a();
        }
        if (n.c((CharSequence) message, (CharSequence) "400", false, 2, (Object) null)) {
            this.f.b(false);
            return;
        }
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.l;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
    }

    public final void m() {
        Boolean boolA = this.e.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue() || this.g.a() == null) {
            return;
        }
        this.e.b(true);
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        if (maaUserA == null) {
            j.a();
        }
        String agentStaffId = maaUserA.getAgentStaffId();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        Date date = (Date) null;
        try {
            date = simpleDateFormat.parse(this.i.a());
        } catch (ParseException e) {
            e.printStackTrace();
        }
        String str = simpleDateFormat2.format(date);
        d.a.a.a("Date format").a("start :" + str, new Object[0]);
        w<MaaSubmission> wVar = this.g;
        String strA = this.h.a();
        if (strA == null) {
            j.a();
        }
        wVar.b(new MaaSubmission(null, null, strA, null));
        HashMap map = new HashMap();
        MaaSubmission maaSubmissionA = this.g.a();
        if (maaSubmissionA == null) {
            j.a();
        }
        j.a((Object) maaSubmissionA, "submission.value!!");
        MaaPartnerSubmissionRequestBody maaPartnerSubmissionRequestBody = new MaaPartnerSubmissionRequestBody(agentStaffId, "CONTRACT_TERMINATION", maaSubmissionA);
        MaaAgentApi maaAgentApi = this.f12416a;
        if (maaAgentApi == null) {
            j.b("agentApi");
        }
        io.b.b.b bVarA = maaAgentApi.a(maaPartnerSubmissionRequestBody, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new c(), new d());
        this.f12418c = bVarA;
        io.b.b.a aVar = this.f12417b;
        if (aVar != null) {
            if (bVarA == null) {
                j.a();
            }
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cr$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaPartnerSubmissionResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<MaaPartnerSubmissionResponseBody> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(MaaPartnerSubmissionResponseBody maaPartnerSubmissionResponseBody) {
            MaaTutupTokoFormViewModel maaTutupTokoFormViewModel = MaaTutupTokoFormViewModel.this;
            j.a((Object) maaPartnerSubmissionResponseBody, "it");
            maaTutupTokoFormViewModel.b(maaPartnerSubmissionResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.cr$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<Throwable> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaTutupTokoFormViewModel maaTutupTokoFormViewModel = MaaTutupTokoFormViewModel.this;
            j.a((Object) th, "it");
            maaTutupTokoFormViewModel.b(th);
        }
    }

    public final void b(MaaPartnerSubmissionResponseBody maaPartnerSubmissionResponseBody) {
        j.c(maaPartnerSubmissionResponseBody, "response");
        if (j.a((Object) maaPartnerSubmissionResponseBody.getInfo(), (Object) "OK")) {
            d.a.a.a("onSubmitSuccess").c(maaPartnerSubmissionResponseBody.getInfo(), new Object[0]);
        } else {
            d.a.a.a("onSubmitSuccess").c(maaPartnerSubmissionResponseBody.getInfo(), new Object[0]);
        }
        this.f.b(true);
        this.e.b(false);
    }

    public final void b(Throwable th) {
        j.c(th, "e");
        this.e.b(false);
        String message = th.getMessage();
        if (message == null) {
            j.a();
        }
        if (n.c((CharSequence) message, (CharSequence) "400", false, 2, (Object) null)) {
            this.f.b(false);
            return;
        }
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.l;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
    }

    public final boolean n() {
        String string = null;
        this.k.b((String) null);
        String strA = this.h.a();
        if (strA != null) {
            Objects.requireNonNull(strA, "null cannot be cast to non-null type kotlin.CharSequence");
            string = n.b((CharSequence) strA).toString();
        }
        String str = string;
        if (!(str == null || str.length() == 0)) {
            return true;
        }
        this.k.b(CommonLib.f16471b.a().getString(b.l.al));
        return false;
    }

    public final void o() {
        this.m.b(com.d.a.a.a.a("TNC_TUTUP_TOKO", "https://anteraja.id"));
        this.n.b(com.d.a.a.a.a("TNC_CONTRACT_TERMINATION", "https://anteraja.id/tnc/mitraaja-termination"));
    }
}
