package id.anteraja.maa.agent.view.ui.tasklistpayment;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class b implements androidx.navigation.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f16300a = new HashMap();

    private b() {
    }

    public static b fromBundle(Bundle bundle) {
        b bVar = new b();
        bundle.setClassLoader(b.class.getClassLoader());
        if (bundle.containsKey("qris")) {
            String string = bundle.getString("qris");
            if (string == null) {
                throw new IllegalArgumentException("Argument \"qris\" is marked as non-null but was passed a null value.");
            }
            bVar.f16300a.put("qris", string);
            return bVar;
        }
        throw new IllegalArgumentException("Required argument \"qris\" is missing and does not have an android:defaultValue");
    }

    public String a() {
        return (String) this.f16300a.get("qris");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f16300a.containsKey("qris") != bVar.f16300a.containsKey("qris")) {
            return false;
        }
        return a() == null ? bVar.a() == null : a().equals(bVar.a());
    }

    public int hashCode() {
        return 31 + (a() != null ? a().hashCode() : 0);
    }

    public String toString() {
        return "GopayPaymentFragmentArgs{qris=" + a() + "}";
    }
}
