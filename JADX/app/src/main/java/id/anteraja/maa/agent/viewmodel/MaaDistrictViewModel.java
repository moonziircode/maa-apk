package id.anteraja.maa.agent.viewmodel;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.db.service.model.District;
import id.anteraja.maa.db.service.repository.MaaDistrictRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.ai, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\f\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J$\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0018H\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R'\u0010\b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0007R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0007R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0007R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaDistrictViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "dataVisibility", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getDataVisibility", "()Landroidx/lifecycle/MutableLiveData;", "districtList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/db/service/model/MaaDistrict;", "Lkotlin/collections/ArrayList;", "getDistrictList", "isSelectItemClicked", BuildConfig.FLAVOR, "noDataVisibility", "getNoDataVisibility", "positionClicked", "getPositionClicked", "timer", "Ljava/util/Timer;", "delayOnSearchTextChange", BuildConfig.FLAVOR, "filter", BuildConfig.FLAVOR, "getDistrictsByNameRepo", "Landroidx/lifecycle/LiveData;", BuildConfig.FLAVOR, "context", "Landroid/content/Context;", "name", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDistrictViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f12136a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w<Integer> f12137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w<Boolean> f12138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<ArrayList<District>> f12139d;
    private final w<Integer> e;
    private final w<Integer> f;
    private Timer g;

    public MaaDistrictViewModel() {
        w<Integer> wVar = new w<>();
        this.f12137b = wVar;
        w<Boolean> wVar2 = new w<>();
        this.f12138c = wVar2;
        this.f12139d = new w<>();
        w<Integer> wVar3 = new w<>();
        this.e = wVar3;
        w<Integer> wVar4 = new w<>();
        this.f = wVar4;
        this.g = new Timer();
        wVar.b(-1);
        wVar2.b(false);
        wVar3.b(8);
        wVar4.b(8);
    }

    public final w<Integer> b() {
        return this.f12137b;
    }

    public final w<Boolean> c() {
        return this.f12138c;
    }

    public final w<ArrayList<District>> e() {
        return this.f12139d;
    }

    public final w<Integer> f() {
        return this.e;
    }

    public final w<Integer> g() {
        return this.f;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ai$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaDistrictViewModel$Companion;", BuildConfig.FLAVOR, "()V", "DELAY", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final void a(String str) {
        j.c(str, "filter");
        this.f12139d.b(new ArrayList<>());
        List<District> listA = a(new CommonLib().a(), str).a();
        if (listA == null) {
            j.a();
        }
        for (District district : listA) {
            ArrayList<District> arrayListA = this.f12139d.a();
            if (arrayListA != null) {
                arrayListA.add(district);
            }
        }
        if (!listA.isEmpty()) {
            this.e.b(0);
            this.f.b(8);
        } else {
            this.e.b(8);
            this.f.b(0);
        }
    }

    public final void c(String str) {
        j.c(str, "filter");
        this.g.cancel();
        Timer timer = new Timer();
        this.g = timer;
        timer.schedule(new b(str), 500L);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ai$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"id/anteraja/maa/agent/viewmodel/MaaDistrictViewModel$delayOnSearchTextChange$1", "Ljava/util/TimerTask;", "run", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class b extends TimerTask {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f12141b;

        b(String str) {
            this.f12141b = str;
        }

        /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ai$b$a */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                MaaDistrictViewModel.this.a('%' + b.this.f12141b + '%');
            }
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            new Handler(Looper.getMainLooper()).post(new a());
        }
    }

    private final LiveData<List<District>> a(Context context, String str) {
        return MaaDistrictRepository.f16679a.a(context).a(str);
    }
}
