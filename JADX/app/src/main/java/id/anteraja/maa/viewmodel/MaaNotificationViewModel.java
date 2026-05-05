package id.anteraja.maa.viewmodel;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.base.MaaMainViewModel;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.db.service.model.MaaNotificationDb;
import id.anteraja.maa.db.service.repository.MaaNotificationRepository;
import id.anteraja.maa.model.MaaNotification;
import id.anteraja.maa.model.MaaNotificationMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.b.internal.DebugMetadata;
import kotlin.coroutines.b.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.j;
import kotlin.p;
import kotlin.v;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.bs;
import kotlinx.coroutines.cf;
import kotlinx.coroutines.f;

/* JADX INFO: renamed from: id.anteraja.maa.f.e, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u000e\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0014J\u0010\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u000e\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001b\u001a\u00020\u0015R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lid/anteraja/maa/viewmodel/MaaNotificationViewModel;", "Lid/anteraja/maa/base/MaaMainViewModel;", "Lkotlinx/coroutines/CoroutineScope;", "()V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "job", "Lkotlinx/coroutines/CompletableJob;", "notificationList", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "Lid/anteraja/maa/model/MaaNotification;", "getNotificationList", "()Landroidx/lifecycle/MutableLiveData;", "convertNotifDbtoNotifMsg", "Lid/anteraja/maa/model/MaaNotificationMessage;", "notifDb", "Lid/anteraja/maa/db/service/model/MaaNotificationDb;", "getData", BuildConfig.FLAVOR, "onCleared", "setNotificationRead", "id", BuildConfig.FLAVOR, "setRead", "updateData", "app_release"}, k = 1, mv = {1, 1, 15})
public final class MaaNotificationViewModel extends MaaMainViewModel implements CoroutineScope {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CompletableJob f16813a = cf.a(null, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CoroutineContext f16814b = Dispatchers.b().plus(this.f16813a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w<List<MaaNotification>> f16815c = new w<>();

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: a, reason: from getter */
    public CoroutineContext getF16814b() {
        return this.f16814b;
    }

    public final w<List<MaaNotification>> b() {
        return this.f16815c;
    }

    public final void c() {
        e();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.e$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(b = "MaaNotificationViewModel.kt", c = {}, d = "invokeSuspend", e = "id.anteraja.maa.viewmodel.MaaNotificationViewModel$getData$1")
    static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super v>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16816a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CoroutineScope f16818c;

        a(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object a(CoroutineScope coroutineScope, Continuation<? super v> continuation) {
            return ((a) a((Object) coroutineScope, (Continuation<?>) continuation)).a(v.f17480a);
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Continuation<v> a(Object obj, Continuation<?> continuation) {
            j.c(continuation, "completion");
            a aVar = MaaNotificationViewModel.this.new a(continuation);
            aVar.f16818c = (CoroutineScope) obj;
            return aVar;
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Object a(Object obj) {
            kotlin.coroutines.intrinsics.b.a();
            if (this.f16816a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p.a(obj);
            MaaNotificationViewModel.this.f();
            return v.f17480a;
        }
    }

    private final void e() {
        f.a(this, null, null, new a(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        new Handler(Looper.getMainLooper()).post(new b());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.e$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            List<MaaNotificationDb> listA = MaaNotificationRepository.f16685a.a().a().a();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            List<MaaNotificationDb> list = listA;
            int i = 0;
            if (list == null || list.isEmpty()) {
                return;
            }
            String strA = StringUtils.f16651a.a(((MaaNotificationDb) kotlin.collections.j.d((List) listA)).getTimestamp());
            for (Object obj : listA) {
                int i2 = i + 1;
                if (i < 0) {
                    kotlin.collections.j.b();
                }
                MaaNotificationDb maaNotificationDb = (MaaNotificationDb) obj;
                MaaNotificationMessage maaNotificationMessageA = MaaNotificationViewModel.this.a(maaNotificationDb);
                String strA2 = StringUtils.f16651a.a(maaNotificationDb.getTimestamp());
                if (j.a((Object) strA2, (Object) strA)) {
                    arrayList2.add(maaNotificationMessageA);
                    if (i == kotlin.collections.j.a((List) listA)) {
                        arrayList.add(new MaaNotification(strA, kotlin.collections.j.c((Iterable) arrayList2)));
                    }
                } else {
                    ArrayList arrayList3 = arrayList2;
                    arrayList.add(new MaaNotification(strA, kotlin.collections.j.c((Iterable) arrayList3)));
                    arrayList2.clear();
                    arrayList2.add(maaNotificationMessageA);
                    if (i == kotlin.collections.j.a((List) listA)) {
                        arrayList.add(new MaaNotification(strA2, kotlin.collections.j.c((Iterable) arrayList3)));
                    }
                    strA = strA2;
                }
                i = i2;
            }
            MaaNotificationViewModel.this.b().b(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MaaNotificationMessage a(MaaNotificationDb maaNotificationDb) {
        return new MaaNotificationMessage(maaNotificationDb.getId(), maaNotificationDb.getTitle(), maaNotificationDb.getBody(), maaNotificationDb.getEvent(), maaNotificationDb.getType(), maaNotificationDb.getCode(), maaNotificationDb.getGroup(), StringUtils.f16651a.b(maaNotificationDb.getTimestamp()), maaNotificationDb.getUnread());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.e$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(b = "MaaNotificationViewModel.kt", c = {}, d = "invokeSuspend", e = "id.anteraja.maa.viewmodel.MaaNotificationViewModel$setRead$1")
    static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super v>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16821a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f16823c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CoroutineScope f16824d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i, Continuation continuation) {
            super(2, continuation);
            this.f16823c = i;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object a(CoroutineScope coroutineScope, Continuation<? super v> continuation) {
            return ((d) a((Object) coroutineScope, (Continuation<?>) continuation)).a(v.f17480a);
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Continuation<v> a(Object obj, Continuation<?> continuation) {
            j.c(continuation, "completion");
            d dVar = MaaNotificationViewModel.this.new d(this.f16823c, continuation);
            dVar.f16824d = (CoroutineScope) obj;
            return dVar;
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Object a(Object obj) {
            kotlin.coroutines.intrinsics.b.a();
            if (this.f16821a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p.a(obj);
            MaaNotificationViewModel.this.b(this.f16823c);
            return v.f17480a;
        }
    }

    public final void a(int i) {
        f.a(this, null, null, new d(i, null), 3, null);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.e$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f16820a;

        c(int i) {
            this.f16820a = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MaaNotificationRepository.f16685a.a().a(this.f16820a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(int i) {
        new Handler(Looper.getMainLooper()).post(new c(i));
    }

    @Override // androidx.lifecycle.ae
    protected void T_() {
        super.T_();
        bs.b(getF16814b(), null, 1, null);
    }
}
