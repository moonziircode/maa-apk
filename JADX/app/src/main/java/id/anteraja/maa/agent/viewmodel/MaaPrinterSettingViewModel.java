package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.printer.MaaPrinterDevice;
import id.anteraja.printer.b.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.text.n;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.bn, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005J\u0006\u0010%\u001a\u00020\"R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0007R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0007R'\u0010\u0015\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000e0\u0016j\b\u0012\u0004\u0012\u00020\u000e`\u00170\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0007R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0007R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0007R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0007R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0007¨\u0006&"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaPrinterSettingViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "clearDiscovered", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getClearDiscovered", "()Landroidx/lifecycle/MutableLiveData;", "defaultPrinterPrefs", BuildConfig.FLAVOR, "defaultPrinterVisibility", BuildConfig.FLAVOR, "getDefaultPrinterVisibility", "deviceFound", "Lid/anteraja/printer/MaaPrinterDevice;", "getDeviceFound", "discoveryVisibility", "getDiscoveryVisibility", "isBluetoothEnabled", "isBtEnb", "isProgressRunning", "listPairedDevices", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getListPairedDevices", "loadingBarVisibility", "getLoadingBarVisibility", "mDefaultPrinter", "getMDefaultPrinter", "message", "getMessage", "removeDevice", "getRemoveDevice", "getDefaultPrinter", BuildConfig.FLAVOR, "initBluetooth", "bluetoothEnabled", "setDefPrinter", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPrinterSettingViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f12267a = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w<ArrayList<MaaPrinterDevice>> f12268b = new w<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w<MaaPrinterDevice> f12269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<Integer> f12270d;
    private final w<MaaPrinterDevice> e;
    private final w<Boolean> f;
    private final w<String> g;
    private final w<Integer> h;
    private final w<Integer> i;
    private final w<String> j;
    private final w<Boolean> k;
    private final w<Boolean> l;
    private final w<Boolean> m;

    public MaaPrinterSettingViewModel() {
        w<MaaPrinterDevice> wVar = new w<>();
        this.f12269c = wVar;
        w<Integer> wVar2 = new w<>();
        this.f12270d = wVar2;
        w<MaaPrinterDevice> wVar3 = new w<>();
        this.e = wVar3;
        w<Boolean> wVar4 = new w<>();
        this.f = wVar4;
        w<String> wVar5 = new w<>();
        this.g = wVar5;
        w<Integer> wVar6 = new w<>();
        this.h = wVar6;
        w<Integer> wVar7 = new w<>();
        this.i = wVar7;
        w<String> wVar8 = new w<>();
        this.j = wVar8;
        w<Boolean> wVar9 = new w<>();
        this.k = wVar9;
        this.l = new w<>();
        w<Boolean> wVar10 = new w<>();
        this.m = wVar10;
        wVar.b(new MaaPrinterDevice(null, null, 3, null));
        wVar2.b(8);
        wVar3.b(new MaaPrinterDevice(null, null, 3, null));
        wVar5.b(BuildConfig.FLAVOR);
        wVar6.b(0);
        wVar7.b(8);
        wVar8.b(BuildConfig.FLAVOR);
        wVar9.b(true);
        wVar10.b(false);
        wVar4.b(false);
    }

    public final w<ArrayList<MaaPrinterDevice>> b() {
        return this.f12268b;
    }

    public final w<MaaPrinterDevice> c() {
        return this.f12269c;
    }

    public final w<Integer> e() {
        return this.f12270d;
    }

    public final w<MaaPrinterDevice> f() {
        return this.e;
    }

    public final w<Boolean> g() {
        return this.f;
    }

    public final w<String> h() {
        return this.g;
    }

    public final w<Integer> i() {
        return this.h;
    }

    public final w<Integer> j() {
        return this.i;
    }

    public final w<String> k() {
        return this.j;
    }

    public final w<Boolean> l() {
        return this.k;
    }

    public final w<Boolean> m() {
        return this.m;
    }

    public final void n() {
        String strA = a.a();
        this.f12267a = strA;
        if (strA.length() > 0) {
            List listA = n.a((CharSequence) this.f12267a, new char[]{','}, false, 0, 6, (Object) null);
            this.f12269c.b(new MaaPrinterDevice((String) listA.get(0), (String) listA.get(1)));
            this.f12270d.b(0);
        } else {
            this.f12269c.b(new MaaPrinterDevice(null, null, 3, null));
            this.f12270d.b(8);
        }
    }

    public final void o() {
        List listB;
        Integer numValueOf;
        ArrayList<MaaPrinterDevice> arrayListA;
        MaaPrinterDevice maaPrinterDevice;
        ArrayList<MaaPrinterDevice> arrayListA2 = this.f12268b.a();
        if (arrayListA2 != null) {
            ArrayList<MaaPrinterDevice> arrayList = arrayListA2;
            ArrayList arrayList2 = new ArrayList(j.a((Iterable) arrayList, 10));
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(MaaPrinterDevice.a((MaaPrinterDevice) it.next(), null, null, 3, null));
            }
            listB = j.b((Collection) arrayList2);
        } else {
            listB = null;
        }
        if (listB != null) {
            Iterator it2 = listB.iterator();
            int i = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i = -1;
                    break;
                }
                String address = ((MaaPrinterDevice) it2.next()).getAddress();
                MaaPrinterDevice maaPrinterDeviceA = this.f12269c.a();
                if (kotlin.jvm.internal.j.a((Object) address, (Object) (maaPrinterDeviceA != null ? maaPrinterDeviceA.getAddress() : null))) {
                    break;
                } else {
                    i++;
                }
            }
            numValueOf = Integer.valueOf(i);
        } else {
            numValueOf = null;
        }
        if (listB != null && ((numValueOf == null || numValueOf.intValue() != -1) && numValueOf != null)) {
            listB.remove(numValueOf.intValue());
            ArrayList<MaaPrinterDevice> arrayListA3 = this.f12268b.a();
            if (arrayListA3 == null || (maaPrinterDevice = arrayListA3.get(numValueOf.intValue())) == null) {
                maaPrinterDevice = new MaaPrinterDevice(null, null, 3, null);
            }
            listB.add(0, maaPrinterDevice);
        }
        ArrayList<MaaPrinterDevice> arrayListA4 = this.f12268b.a();
        if (arrayListA4 != null) {
            arrayListA4.clear();
        }
        if (listB != null && (arrayListA = this.f12268b.a()) != null) {
            arrayListA.addAll(j.b((Collection) listB));
        }
        w<ArrayList<MaaPrinterDevice>> wVar = this.f12268b;
        wVar.b(wVar.a());
    }

    public final boolean a(boolean z) {
        this.k.b(Boolean.valueOf(z));
        return z;
    }
}
