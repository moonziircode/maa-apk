package id.anteraja.maa.agent.view.ui.createordernew;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class o implements androidx.navigation.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f15497a = new HashMap();

    private o() {
    }

    public static o fromBundle(Bundle bundle) {
        o oVar = new o();
        bundle.setClassLoader(o.class.getClassLoader());
        if (bundle.containsKey("grandTotal")) {
            oVar.f15497a.put("grandTotal", Integer.valueOf(bundle.getInt("grandTotal")));
            return oVar;
        }
        throw new IllegalArgumentException("Required argument \"grandTotal\" is missing and does not have an android:defaultValue");
    }

    public int a() {
        return ((Integer) this.f15497a.get("grandTotal")).intValue();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        return this.f15497a.containsKey("grandTotal") == oVar.f15497a.containsKey("grandTotal") && a() == oVar.a();
    }

    public int hashCode() {
        return 31 + a();
    }

    public String toString() {
        return "PaymentMethodFragmentArgs{grandTotal=" + a() + "}";
    }
}
