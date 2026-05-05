package id.anteraja.printer;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.a.e, reason: from Kotlin metadata and from toString */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lid/anteraja/printer/MaaPrinterDevice;", BuildConfig.FLAVOR, "name", BuildConfig.FLAVOR, "address", "(Ljava/lang/String;Ljava/lang/String;)V", "getAddress", "()Ljava/lang/String;", "getName", "component1", "component2", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", BuildConfig.FLAVOR, "toString", "printer_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class MaaPrinterDevice {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from toString */
    private final String name;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from toString */
    private final String address;

    public MaaPrinterDevice() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ MaaPrinterDevice a(MaaPrinterDevice maaPrinterDevice, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = maaPrinterDevice.name;
        }
        if ((i & 2) != 0) {
            str2 = maaPrinterDevice.address;
        }
        return maaPrinterDevice.a(str, str2);
    }

    public final MaaPrinterDevice a(String str, String str2) {
        j.c(str, "name");
        j.c(str2, "address");
        return new MaaPrinterDevice(str, str2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MaaPrinterDevice)) {
            return false;
        }
        MaaPrinterDevice maaPrinterDevice = (MaaPrinterDevice) other;
        return j.a((Object) this.name, (Object) maaPrinterDevice.name) && j.a((Object) this.address, (Object) maaPrinterDevice.address);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.address;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "MaaPrinterDevice(name=" + this.name + ", address=" + this.address + ")";
    }

    public MaaPrinterDevice(String str, String str2) {
        j.c(str, "name");
        j.c(str2, "address");
        this.name = str;
        this.address = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public /* synthetic */ MaaPrinterDevice(String str, String str2, int i, g gVar) {
        this((i & 1) != 0 ? BuildConfig.FLAVOR : str, (i & 2) != 0 ? BuildConfig.FLAVOR : str2);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAddress() {
        return this.address;
    }
}
