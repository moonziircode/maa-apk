package id.anteraja.maa.agent.view.ui.createordernew;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class e implements androidx.navigation.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f15487a = new HashMap();

    private e() {
    }

    public static e fromBundle(Bundle bundle) {
        e eVar = new e();
        bundle.setClassLoader(e.class.getClassLoader());
        if (bundle.containsKey("totalBill")) {
            eVar.f15487a.put("totalBill", Integer.valueOf(bundle.getInt("totalBill")));
            if (bundle.containsKey("iconPath")) {
                String string = bundle.getString("iconPath");
                if (string == null) {
                    throw new IllegalArgumentException("Argument \"iconPath\" is marked as non-null but was passed a null value.");
                }
                eVar.f15487a.put("iconPath", string);
                if (bundle.containsKey("platform")) {
                    String string2 = bundle.getString("platform");
                    if (string2 == null) {
                        throw new IllegalArgumentException("Argument \"platform\" is marked as non-null but was passed a null value.");
                    }
                    eVar.f15487a.put("platform", string2);
                    return eVar;
                }
                throw new IllegalArgumentException("Required argument \"platform\" is missing and does not have an android:defaultValue");
            }
            throw new IllegalArgumentException("Required argument \"iconPath\" is missing and does not have an android:defaultValue");
        }
        throw new IllegalArgumentException("Required argument \"totalBill\" is missing and does not have an android:defaultValue");
    }

    public int a() {
        return ((Integer) this.f15487a.get("totalBill")).intValue();
    }

    public String b() {
        return (String) this.f15487a.get("iconPath");
    }

    public String c() {
        return (String) this.f15487a.get("platform");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f15487a.containsKey("totalBill") != eVar.f15487a.containsKey("totalBill") || a() != eVar.a() || this.f15487a.containsKey("iconPath") != eVar.f15487a.containsKey("iconPath")) {
            return false;
        }
        if (b() == null ? eVar.b() != null : !b().equals(eVar.b())) {
            return false;
        }
        if (this.f15487a.containsKey("platform") != eVar.f15487a.containsKey("platform")) {
            return false;
        }
        return c() == null ? eVar.c() == null : c().equals(eVar.c());
    }

    public int hashCode() {
        return ((((a() + 31) * 31) + (b() != null ? b().hashCode() : 0)) * 31) + (c() != null ? c().hashCode() : 0);
    }

    public String toString() {
        return "CashPaymentFragmentArgs{totalBill=" + a() + ", iconPath=" + b() + ", platform=" + c() + "}";
    }
}
