package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.printer.b.a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.bm, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0011J\u000e\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0007R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0014"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaPrinterScanViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "errorPairing", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getErrorPairing", "()Landroidx/lifecycle/MutableLiveData;", "inputedText", "getInputedText", "isBluetoothEnabled", BuildConfig.FLAVOR, "isBondingBluetooth", "isProgressRunning", "message", "getMessage", "checkValue", "Lkotlin/Pair;", "initBluetooth", "bluetoothEnabled", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPrinterScanViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w<String> f12263a = new w<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w<String> f12264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w<Boolean> f12265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<Boolean> f12266d;
    private final w<Boolean> e;
    private final w<String> f;

    public MaaPrinterScanViewModel() {
        w<String> wVar = new w<>();
        this.f12264b = wVar;
        w<Boolean> wVar2 = new w<>();
        this.f12265c = wVar2;
        w<Boolean> wVar3 = new w<>();
        this.f12266d = wVar3;
        this.e = new w<>();
        this.f = new w<>();
        wVar.b(BuildConfig.FLAVOR);
        wVar2.b(false);
        wVar3.b(true);
    }

    public final w<String> b() {
        return this.f12263a;
    }

    public final w<String> c() {
        return this.f12264b;
    }

    public final w<Boolean> e() {
        return this.f12265c;
    }

    public final w<Boolean> f() {
        return this.f12266d;
    }

    public final w<Boolean> g() {
        return this.e;
    }

    public final w<String> h() {
        return this.f;
    }

    public final boolean a(boolean z) {
        this.f12266d.b(Boolean.valueOf(z));
        return z;
    }

    public final Pair<Boolean, String> i() {
        this.f.b((String) null);
        String strA = this.f12263a.a();
        if (strA == null || strA.length() == 0) {
            this.f.b("Nomor harus diisi");
            return new Pair<>(false, this.f12263a.a());
        }
        String strA2 = this.f12263a.a();
        if (strA2 == null) {
            j.a();
        }
        j.a((Object) strA2, "inputedText.value!!");
        Pair<Boolean, String> pairA = a.a(strA2);
        if (!pairA.a().booleanValue()) {
            this.f.b("Nomor yang dimasukkan salah");
        }
        return pairA;
    }
}
