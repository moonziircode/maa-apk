package id.anteraja.maa.agent.view.ui.createordernew;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class m implements androidx.navigation.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f15495a = new HashMap();

    private m() {
    }

    public static m fromBundle(Bundle bundle) {
        m mVar = new m();
        bundle.setClassLoader(m.class.getClassLoader());
        if (bundle.containsKey("totalBill")) {
            mVar.f15495a.put("totalBill", Integer.valueOf(bundle.getInt("totalBill")));
            if (bundle.containsKey("iconPath")) {
                String string = bundle.getString("iconPath");
                if (string == null) {
                    throw new IllegalArgumentException("Argument \"iconPath\" is marked as non-null but was passed a null value.");
                }
                mVar.f15495a.put("iconPath", string);
                return mVar;
            }
            throw new IllegalArgumentException("Required argument \"iconPath\" is missing and does not have an android:defaultValue");
        }
        throw new IllegalArgumentException("Required argument \"totalBill\" is missing and does not have an android:defaultValue");
    }

    public int a() {
        return ((Integer) this.f15495a.get("totalBill")).intValue();
    }

    public String b() {
        return (String) this.f15495a.get("iconPath");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f15495a.containsKey("totalBill") == mVar.f15495a.containsKey("totalBill") && a() == mVar.a() && this.f15495a.containsKey("iconPath") == mVar.f15495a.containsKey("iconPath")) {
            return b() == null ? mVar.b() == null : b().equals(mVar.b());
        }
        return false;
    }

    public int hashCode() {
        return ((a() + 31) * 31) + (b() != null ? b().hashCode() : 0);
    }

    public String toString() {
        return "OvoPaymentFragmentArgs{totalBill=" + a() + ", iconPath=" + b() + "}";
    }
}
