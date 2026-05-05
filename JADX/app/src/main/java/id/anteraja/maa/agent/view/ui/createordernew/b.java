package id.anteraja.maa.agent.view.ui.createordernew;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class b implements androidx.navigation.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f15485a = new HashMap();

    private b() {
    }

    public static b fromBundle(Bundle bundle) {
        b bVar = new b();
        bundle.setClassLoader(b.class.getClassLoader());
        if (bundle.containsKey("msg")) {
            String string = bundle.getString("msg");
            if (string == null) {
                throw new IllegalArgumentException("Argument \"msg\" is marked as non-null but was passed a null value.");
            }
            bVar.f15485a.put("msg", string);
            return bVar;
        }
        throw new IllegalArgumentException("Required argument \"msg\" is missing and does not have an android:defaultValue");
    }

    public String a() {
        return (String) this.f15485a.get("msg");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f15485a.containsKey("msg") != bVar.f15485a.containsKey("msg")) {
            return false;
        }
        return a() == null ? bVar.a() == null : a().equals(bVar.a());
    }

    public int hashCode() {
        return 31 + (a() != null ? a().hashCode() : 0);
    }

    public String toString() {
        return "BsdPaymentAlertArgs{msg=" + a() + "}";
    }
}
