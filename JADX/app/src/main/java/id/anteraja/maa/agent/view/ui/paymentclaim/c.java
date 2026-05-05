package id.anteraja.maa.agent.view.ui.paymentclaim;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class c implements androidx.navigation.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f15998a = new HashMap();

    private c() {
    }

    public static c fromBundle(Bundle bundle) {
        c cVar = new c();
        bundle.setClassLoader(c.class.getClassLoader());
        if (bundle.containsKey("qris")) {
            String string = bundle.getString("qris");
            if (string == null) {
                throw new IllegalArgumentException("Argument \"qris\" is marked as non-null but was passed a null value.");
            }
            cVar.f15998a.put("qris", string);
            return cVar;
        }
        throw new IllegalArgumentException("Required argument \"qris\" is missing and does not have an android:defaultValue");
    }

    public String a() {
        return (String) this.f15998a.get("qris");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f15998a.containsKey("qris") != cVar.f15998a.containsKey("qris")) {
            return false;
        }
        return a() == null ? cVar.a() == null : a().equals(cVar.a());
    }

    public int hashCode() {
        return 31 + (a() != null ? a().hashCode() : 0);
    }

    public String toString() {
        return "GopayPaymentFragmentArgs{qris=" + a() + "}";
    }
}
