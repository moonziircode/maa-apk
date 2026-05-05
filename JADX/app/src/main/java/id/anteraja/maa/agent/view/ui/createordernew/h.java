package id.anteraja.maa.agent.view.ui.createordernew;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class h implements androidx.navigation.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f15490a = new HashMap();

    private h() {
    }

    public static h fromBundle(Bundle bundle) {
        h hVar = new h();
        bundle.setClassLoader(h.class.getClassLoader());
        if (bundle.containsKey("totalBill")) {
            hVar.f15490a.put("totalBill", Integer.valueOf(bundle.getInt("totalBill")));
            return hVar;
        }
        throw new IllegalArgumentException("Required argument \"totalBill\" is missing and does not have an android:defaultValue");
    }

    public int a() {
        return ((Integer) this.f15490a.get("totalBill")).intValue();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        return this.f15490a.containsKey("totalBill") == hVar.f15490a.containsKey("totalBill") && a() == hVar.a();
    }

    public int hashCode() {
        return 31 + a();
    }

    public String toString() {
        return "GopayPaymentFragmentArgs{totalBill=" + a() + "}";
    }
}
