package id.anteraja.maa.agent.view.ui.tasklistpayment;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class e implements androidx.navigation.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f16302a = new HashMap();

    private e() {
    }

    public static e fromBundle(Bundle bundle) {
        e eVar = new e();
        bundle.setClassLoader(e.class.getClassLoader());
        if (bundle.containsKey("grandTotal")) {
            eVar.f16302a.put("grandTotal", Integer.valueOf(bundle.getInt("grandTotal")));
            return eVar;
        }
        throw new IllegalArgumentException("Required argument \"grandTotal\" is missing and does not have an android:defaultValue");
    }

    public int a() {
        return ((Integer) this.f16302a.get("grandTotal")).intValue();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.f16302a.containsKey("grandTotal") == eVar.f16302a.containsKey("grandTotal") && a() == eVar.a();
    }

    public int hashCode() {
        return 31 + a();
    }

    public String toString() {
        return "PaymentMethodFragmentArgs{grandTotal=" + a() + "}";
    }
}
