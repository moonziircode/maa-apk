package id.anteraja.maa.agent.view.ui.createordernew;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class s implements androidx.navigation.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f15507a = new HashMap();

    private s() {
    }

    public static s fromBundle(Bundle bundle) {
        s sVar = new s();
        bundle.setClassLoader(s.class.getClassLoader());
        if (bundle.containsKey("btnWording")) {
            String string = bundle.getString("btnWording");
            if (string == null) {
                throw new IllegalArgumentException("Argument \"btnWording\" is marked as non-null but was passed a null value.");
            }
            sVar.f15507a.put("btnWording", string);
            if (bundle.containsKey("noteWording")) {
                String string2 = bundle.getString("noteWording");
                if (string2 == null) {
                    throw new IllegalArgumentException("Argument \"noteWording\" is marked as non-null but was passed a null value.");
                }
                sVar.f15507a.put("noteWording", string2);
                return sVar;
            }
            throw new IllegalArgumentException("Required argument \"noteWording\" is missing and does not have an android:defaultValue");
        }
        throw new IllegalArgumentException("Required argument \"btnWording\" is missing and does not have an android:defaultValue");
    }

    public String a() {
        return (String) this.f15507a.get("btnWording");
    }

    public String b() {
        return (String) this.f15507a.get("noteWording");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        s sVar = (s) obj;
        if (this.f15507a.containsKey("btnWording") != sVar.f15507a.containsKey("btnWording")) {
            return false;
        }
        if (a() == null ? sVar.a() != null : !a().equals(sVar.a())) {
            return false;
        }
        if (this.f15507a.containsKey("noteWording") != sVar.f15507a.containsKey("noteWording")) {
            return false;
        }
        return b() == null ? sVar.b() == null : b().equals(sVar.b());
    }

    public int hashCode() {
        return (((a() != null ? a().hashCode() : 0) + 31) * 31) + (b() != null ? b().hashCode() : 0);
    }

    public String toString() {
        return "PaymentWaitingFragmentArgs{btnWording=" + a() + ", noteWording=" + b() + "}";
    }
}
