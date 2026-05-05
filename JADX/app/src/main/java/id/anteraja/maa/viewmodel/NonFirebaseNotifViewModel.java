package id.anteraja.maa.viewmodel;

import android.util.Log;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.af;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.NonFirebaseNotifDetail;
import id.anteraja.maa.agent.model.NonFirebaseNotifResponse;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.base.MaaMainViewModel;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.NonFirebaseNotifDb;
import id.anteraja.maa.db.service.repository.NonFirebaseNotifRepository;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.b.internal.DebugMetadata;
import kotlin.coroutines.b.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.s;
import kotlin.p;
import kotlin.v;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.cf;
import kotlinx.coroutines.e;
import kotlinx.coroutines.f;

/* JADX INFO: renamed from: id.anteraja.maa.f.h, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0006\u00107\u001a\u000208J&\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\u00182\f\u0010;\u001a\b\u0012\u0004\u0012\u00020<0&2\b\u0010=\u001a\u0004\u0018\u00010\u0018J\u0010\u0010>\u001a\u0002082\u0006\u0010?\u001a\u00020@H\u0002J\u001a\u0010A\u001a\u0002082\u0006\u0010B\u001a\u00020/2\b\u0010=\u001a\u0004\u0018\u00010\u0018H\u0002J\u0006\u0010C\u001a\u000208J\u000e\u0010D\u001a\u0002082\u0006\u0010E\u001a\u00020\u0012J\u0006\u0010F\u001a\u000208J\u000e\u0010G\u001a\u0002082\u0006\u0010=\u001a\u00020\u0018R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&0\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001fR\u001d\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&0\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001fR\u001a\u0010+\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0014\"\u0004\b-\u0010\u0016R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001fR\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\u0006048F¢\u0006\u0006\u001a\u0004\b5\u00106¨\u0006H"}, d2 = {"Lid/anteraja/maa/viewmodel/NonFirebaseNotifViewModel;", "Lid/anteraja/maa/base/MaaMainViewModel;", "Lkotlinx/coroutines/CoroutineScope;", "()V", "_updateStatus", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "currentPage", BuildConfig.FLAVOR, "getCurrentPage", "()I", "setCurrentPage", "(I)V", "dbLastSync", BuildConfig.FLAVOR, "getDbLastSync", "()Ljava/lang/String;", "setDbLastSync", "(Ljava/lang/String;)V", "errorMsg", "getErrorMsg", "()Landroidx/lifecycle/MutableLiveData;", "isProgressRunning", "job", "Lkotlinx/coroutines/CompletableJob;", "nonFirebaseRepo", "Lid/anteraja/maa/db/service/repository/NonFirebaseNotifRepository;", "notifDbList", BuildConfig.FLAVOR, "Lid/anteraja/maa/db/service/model/NonFirebaseNotifDb;", "getNotifDbList", "notifUiList", "getNotifUiList", "position", "getPosition", "setPosition", "priorityNotif", "Lid/anteraja/maa/agent/model/NonFirebaseNotifResponse;", "getPriorityNotif", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "updateStatus", "Landroidx/lifecycle/LiveData;", "getUpdateStatus", "()Landroidx/lifecycle/LiveData;", "getNotifsDb", BuildConfig.FLAVOR, "insertNotifs", "lastUpdate", "data", "Lid/anteraja/maa/agent/model/NonFirebaseNotifDetail;", "transactionType", "onGetNotifFailed", "error", BuildConfig.FLAVOR, "onGetNotifSuccess", "response", "readNotif", "selectItem", "p", "setReadUi", "syncNotif", "app_release"}, k = 1, mv = {1, 1, 15})
public final class NonFirebaseNotifViewModel extends MaaMainViewModel implements CoroutineScope {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaAgentApi f16844a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final io.b.b.a f16847d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CompletableJob f16845b = cf.a(null, 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CoroutineContext f16846c = Dispatchers.b().plus(this.f16845b);
    private final w<List<NonFirebaseNotifDb>> e = new w<>(new ArrayList());
    private final w<List<NonFirebaseNotifDb>> f = new w<>();
    private final w<NonFirebaseNotifResponse> g = new w<>();
    private String h = BuildConfig.FLAVOR;
    private final w<Boolean> i = new w<>(false);
    private final w<String> j = new w<>();
    private final NonFirebaseNotifRepository k = new NonFirebaseNotifRepository();
    private int l = -1;
    private final w<Boolean> m = new w<>();

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: a, reason: from getter */
    public CoroutineContext getF16846c() {
        return this.f16846c;
    }

    public final w<List<NonFirebaseNotifDb>> b() {
        return this.e;
    }

    public final w<List<NonFirebaseNotifDb>> c() {
        return this.f;
    }

    public final w<NonFirebaseNotifResponse> e() {
        return this.g;
    }

    public final w<Boolean> f() {
        return this.i;
    }

    public final w<String> g() {
        return this.j;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getL() {
        return this.l;
    }

    public final LiveData<Boolean> i() {
        return this.m;
    }

    public final void j() {
        this.e.b(this.k.b().a());
        this.h = this.k.a();
    }

    public final void a(String str) {
        j.c(str, "transactionType");
        Boolean boolA = this.i.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.i.b(true);
        MaaAgentApi maaAgentApi = this.f16844a;
        if (maaAgentApi == null) {
            j.b("agentApi");
        }
        io.b.b.b bVarA = maaAgentApi.a(40).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new c(str), new d());
        j.a((Object) bVarA, "commision\n              …{ onGetNotifFailed(it) })");
        io.b.b.a aVar = this.f16847d;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.h$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/NonFirebaseNotifResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<NonFirebaseNotifResponse> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f16861b;

        c(String str) {
            this.f16861b = str;
        }

        @Override // io.b.d.d
        public final void a(NonFirebaseNotifResponse nonFirebaseNotifResponse) {
            NonFirebaseNotifViewModel nonFirebaseNotifViewModel = NonFirebaseNotifViewModel.this;
            j.a((Object) nonFirebaseNotifResponse, "it");
            nonFirebaseNotifViewModel.a(nonFirebaseNotifResponse, this.f16861b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.h$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<Throwable> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            NonFirebaseNotifViewModel nonFirebaseNotifViewModel = NonFirebaseNotifViewModel.this;
            j.a((Object) th, "it");
            nonFirebaseNotifViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(NonFirebaseNotifResponse nonFirebaseNotifResponse, String str) {
        boolean z;
        if (j.a((Object) nonFirebaseNotifResponse.getInfo(), (Object) "OK")) {
            this.g.b(nonFirebaseNotifResponse);
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode == 2252048) {
                    if (str.equals("INIT") && nonFirebaseNotifResponse.getContent().getLastUpdate() != null && nonFirebaseNotifResponse.getContent().getDetail() != null) {
                        try {
                            String lastUpdate = nonFirebaseNotifResponse.getContent().getLastUpdate();
                            if (lastUpdate == null) {
                                j.a();
                            }
                            List<NonFirebaseNotifDetail> detail = nonFirebaseNotifResponse.getContent().getDetail();
                            if (detail == null) {
                                j.a();
                            }
                            a(lastUpdate, detail, "INIT");
                        } catch (Exception e) {
                            this.j.b(e.getMessage());
                        }
                    }
                } else if (iHashCode == 2560667 && str.equals("SYNC") && (nonFirebaseNotifResponse.getContent().getLastUpdate() == null || nonFirebaseNotifResponse.getContent().getDetail() == null)) {
                    try {
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault());
                        Date date = simpleDateFormat.parse(this.h);
                        String lastUpdate2 = nonFirebaseNotifResponse.getContent().getLastUpdate();
                        if (lastUpdate2 == null) {
                            j.a();
                        }
                        Date date2 = simpleDateFormat.parse(lastUpdate2);
                        if (date == null || (!j.a(date, date2))) {
                            List<NonFirebaseNotifDetail> detail2 = nonFirebaseNotifResponse.getContent().getDetail();
                            if (detail2 == null) {
                                j.a();
                            }
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : detail2) {
                                NonFirebaseNotifDetail nonFirebaseNotifDetail = (NonFirebaseNotifDetail) obj;
                                List<NonFirebaseNotifDb> listA = this.e.a();
                                if (listA == null) {
                                    j.a();
                                }
                                j.a((Object) listA, "notifDbList.value!!");
                                List<NonFirebaseNotifDb> list = listA;
                                if ((list instanceof Collection) && list.isEmpty()) {
                                    z = false;
                                } else {
                                    Iterator<T> it = list.iterator();
                                    while (it.hasNext()) {
                                        if (j.a((Object) nonFirebaseNotifDetail.getId(), (Object) ((NonFirebaseNotifDb) it.next()).getNotificationId())) {
                                            z = true;
                                            break;
                                        }
                                    }
                                    z = false;
                                }
                                if (!z) {
                                    arrayList.add(obj);
                                }
                            }
                            ArrayList arrayList2 = arrayList;
                            if (!arrayList2.isEmpty()) {
                                String lastUpdate3 = nonFirebaseNotifResponse.getContent().getLastUpdate();
                                if (lastUpdate3 == null) {
                                    j.a();
                                }
                                a(lastUpdate3, arrayList2, "SYNC");
                            }
                        }
                    } catch (Exception e2) {
                        this.j.b(e2.getMessage());
                    }
                }
            }
            this.i.b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.j;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.i.b(false);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.h$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(b = "NonFirebaseNotifViewModel.kt", c = {}, d = "invokeSuspend", e = "id.anteraja.maa.viewmodel.NonFirebaseNotifViewModel$insertNotifs$1")
    static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super v>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16848a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f16850c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f16851d;
        private CoroutineScope e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(List list, String str, Continuation continuation) {
            super(2, continuation);
            this.f16850c = list;
            this.f16851d = str;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object a(CoroutineScope coroutineScope, Continuation<? super v> continuation) {
            return ((a) a((Object) coroutineScope, (Continuation<?>) continuation)).a(v.f17480a);
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Continuation<v> a(Object obj, Continuation<?> continuation) {
            j.c(continuation, "completion");
            a aVar = NonFirebaseNotifViewModel.this.new a(this.f16850c, this.f16851d, continuation);
            aVar.e = (CoroutineScope) obj;
            return aVar;
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Object a(Object obj) {
            kotlin.coroutines.intrinsics.b.a();
            if (this.f16848a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p.a(obj);
            NonFirebaseNotifRepository nonFirebaseNotifRepository = NonFirebaseNotifViewModel.this.k;
            List<NonFirebaseNotifDetail> list = this.f16850c;
            ArrayList arrayList = new ArrayList(kotlin.collections.j.a((Iterable) list, 10));
            for (NonFirebaseNotifDetail nonFirebaseNotifDetail : list) {
                arrayList.add(new NonFirebaseNotifDb(0, nonFirebaseNotifDetail.getId(), this.f16851d, nonFirebaseNotifDetail.getTitle(), nonFirebaseNotifDetail.getFileUrl(), nonFirebaseNotifDetail.getDesc(), nonFirebaseNotifDetail.getValidFrom(), false));
            }
            nonFirebaseNotifRepository.a(arrayList);
            return v.f17480a;
        }
    }

    public final void a(String str, List<NonFirebaseNotifDetail> list, String str2) {
        NonFirebaseNotifDb nonFirebaseNotifDbCopy;
        j.c(str, "lastUpdate");
        j.c(list, "data");
        List<NonFirebaseNotifDb> listB = null;
        f.a(af.a(this), Dispatchers.c(), null, new a(list, str, null), 2, null);
        if (str2 == null) {
            return;
        }
        int iHashCode = str2.hashCode();
        if (iHashCode == 2252048) {
            if (str2.equals("INIT")) {
                w<List<NonFirebaseNotifDb>> wVar = this.f;
                List<NonFirebaseNotifDetail> list2 = list;
                ArrayList arrayList = new ArrayList(kotlin.collections.j.a((Iterable) list2, 10));
                for (NonFirebaseNotifDetail nonFirebaseNotifDetail : list2) {
                    arrayList.add(new NonFirebaseNotifDb(0, nonFirebaseNotifDetail.getId(), str, nonFirebaseNotifDetail.getTitle(), nonFirebaseNotifDetail.getFileUrl(), nonFirebaseNotifDetail.getDesc(), nonFirebaseNotifDetail.getValidFrom(), false));
                }
                wVar.b(arrayList);
                return;
            }
            return;
        }
        if (iHashCode == 2560667 && str2.equals("SYNC")) {
            List<NonFirebaseNotifDetail> list3 = list;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.j.a((Iterable) list3, 10));
            for (NonFirebaseNotifDetail nonFirebaseNotifDetail2 : list3) {
                arrayList2.add(new NonFirebaseNotifDb(0, nonFirebaseNotifDetail2.getId(), str, nonFirebaseNotifDetail2.getTitle(), nonFirebaseNotifDetail2.getFileUrl(), nonFirebaseNotifDetail2.getDesc(), nonFirebaseNotifDetail2.getValidFrom(), false));
            }
            ArrayList arrayList3 = arrayList2;
            List<NonFirebaseNotifDb> listA = this.f.a();
            if (listA != null) {
                List<NonFirebaseNotifDb> list4 = listA;
                ArrayList arrayList4 = new ArrayList(kotlin.collections.j.a((Iterable) list4, 10));
                for (NonFirebaseNotifDb nonFirebaseNotifDb : list4) {
                    if (nonFirebaseNotifDb != null) {
                        nonFirebaseNotifDbCopy = nonFirebaseNotifDb.copy((255 & 1) != 0 ? nonFirebaseNotifDb.id : 0, (255 & 2) != 0 ? nonFirebaseNotifDb.notificationId : null, (255 & 4) != 0 ? nonFirebaseNotifDb.lastSyncTime : null, (255 & 8) != 0 ? nonFirebaseNotifDb.title : null, (255 & 16) != 0 ? nonFirebaseNotifDb.fileUrl : null, (255 & 32) != 0 ? nonFirebaseNotifDb.description : null, (255 & 64) != 0 ? nonFirebaseNotifDb.validFrom : null, (255 & 128) != 0 ? nonFirebaseNotifDb.read : false);
                    } else {
                        nonFirebaseNotifDbCopy = null;
                    }
                    arrayList4.add(nonFirebaseNotifDbCopy);
                }
                listB = kotlin.collections.j.b((Collection) arrayList4);
            }
            if (listB != null) {
                listB.addAll(0, arrayList3);
            }
            this.f.b(listB);
        }
    }

    public final void a(int i) {
        this.l = i;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.h$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "id/anteraja/maa/viewmodel/NonFirebaseNotifViewModel$readNotif$1$1"}, k = 3, mv = {1, 1, 15})
    static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super v>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f16852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f16853b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f16854c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f16855d;
        final /* synthetic */ List e;
        final /* synthetic */ NonFirebaseNotifViewModel f;
        private CoroutineScope g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List list, Continuation continuation, NonFirebaseNotifViewModel nonFirebaseNotifViewModel) {
            super(2, continuation);
            this.e = list;
            this.f = nonFirebaseNotifViewModel;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object a(CoroutineScope coroutineScope, Continuation<? super v> continuation) {
            return ((b) a((Object) coroutineScope, (Continuation<?>) continuation)).a(v.f17480a);
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Continuation<v> a(Object obj, Continuation<?> continuation) {
            j.c(continuation, "completion");
            b bVar = new b(this.e, continuation, this.f);
            bVar.g = (CoroutineScope) obj;
            return bVar;
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Object a(Object obj) {
            Object objA = kotlin.coroutines.intrinsics.b.a();
            int i = this.f16855d;
            try {
                if (i == 0) {
                    p.a(obj);
                    CoroutineScope coroutineScope = this.g;
                    NonFirebaseNotifDb nonFirebaseNotifDb = new NonFirebaseNotifDb(((NonFirebaseNotifDb) this.e.get(this.f.getL())).getId(), ((NonFirebaseNotifDb) this.e.get(this.f.getL())).getNotificationId(), ((NonFirebaseNotifDb) this.e.get(this.f.getL())).getLastSyncTime(), ((NonFirebaseNotifDb) this.e.get(this.f.getL())).getTitle(), ((NonFirebaseNotifDb) this.e.get(this.f.getL())).getFileUrl(), ((NonFirebaseNotifDb) this.e.get(this.f.getL())).getDescription(), ((NonFirebaseNotifDb) this.e.get(this.f.getL())).getValidFrom(), true);
                    s.b bVar = new s.b();
                    bVar.f17399a = this.f.k.a(nonFirebaseNotifDb);
                    MainCoroutineDispatcher mainCoroutineDispatcherB = Dispatchers.b();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(bVar, null);
                    this.f16852a = coroutineScope;
                    this.f16853b = nonFirebaseNotifDb;
                    this.f16854c = bVar;
                    this.f16855d = 1;
                    if (e.a(mainCoroutineDispatcherB, anonymousClass1, this) == objA) {
                        return objA;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p.a(obj);
                }
            } catch (Exception e) {
                Log.e("DatabaseError", "Database update failed", e);
            }
            return v.f17480a;
        }

        /* JADX INFO: renamed from: id.anteraja.maa.f.h$b$1, reason: invalid class name */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "id/anteraja/maa/viewmodel/NonFirebaseNotifViewModel$readNotif$1$1$1"}, k = 3, mv = {1, 1, 15})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super v>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f16856a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ s.b f16858c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private CoroutineScope f16859d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(s.b bVar, Continuation continuation) {
                super(2, continuation);
                this.f16858c = bVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object a(CoroutineScope coroutineScope, Continuation<? super v> continuation) {
                return ((AnonymousClass1) a((Object) coroutineScope, (Continuation<?>) continuation)).a(v.f17480a);
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Continuation<v> a(Object obj, Continuation<?> continuation) {
                j.c(continuation, "completion");
                AnonymousClass1 anonymousClass1 = b.this.new AnonymousClass1(this.f16858c, continuation);
                anonymousClass1.f16859d = (CoroutineScope) obj;
                return anonymousClass1;
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Object a(Object obj) {
                kotlin.coroutines.intrinsics.b.a();
                if (this.f16856a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p.a(obj);
                b.this.f.m.b(kotlin.coroutines.b.internal.b.a(this.f16858c.f17399a > 0));
                return v.f17480a;
            }
        }
    }

    public final void k() {
        List<NonFirebaseNotifDb> listA = this.f.a();
        if (listA != null) {
            f.a(af.a(this), Dispatchers.c(), null, new b(listA, null, this), 2, null);
        }
    }

    public final void l() {
        List<NonFirebaseNotifDb> listA = this.f.a();
        if (listA != null) {
            j.a((Object) listA, "data");
            List<NonFirebaseNotifDb> list = listA;
            ArrayList arrayList = new ArrayList(kotlin.collections.j.a((Iterable) list, 10));
            for (NonFirebaseNotifDb nonFirebaseNotifDb : list) {
                arrayList.add(nonFirebaseNotifDb.copy((255 & 1) != 0 ? nonFirebaseNotifDb.id : 0, (255 & 2) != 0 ? nonFirebaseNotifDb.notificationId : null, (255 & 4) != 0 ? nonFirebaseNotifDb.lastSyncTime : null, (255 & 8) != 0 ? nonFirebaseNotifDb.title : null, (255 & 16) != 0 ? nonFirebaseNotifDb.fileUrl : null, (255 & 32) != 0 ? nonFirebaseNotifDb.description : null, (255 & 64) != 0 ? nonFirebaseNotifDb.validFrom : null, (255 & 128) != 0 ? nonFirebaseNotifDb.read : false));
            }
            List<NonFirebaseNotifDb> listB = kotlin.collections.j.b((Collection) arrayList);
            listB.get(this.l).setRead(true);
            this.f.b(listB);
        }
    }
}
