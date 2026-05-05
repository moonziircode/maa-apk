package id.anteraja.maa.agent.view.ui.tasklistpayment;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class f implements androidx.navigation.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f16303a = new HashMap();

    private f() {
    }

    public static f fromBundle(Bundle bundle) {
        f fVar = new f();
        bundle.setClassLoader(f.class.getClassLoader());
        if (bundle.containsKey("btnWording")) {
            String string = bundle.getString("btnWording");
            if (string == null) {
                throw new IllegalArgumentException("Argument \"btnWording\" is marked as non-null but was passed a null value.");
            }
            fVar.f16303a.put("btnWording", string);
            return fVar;
        }
        throw new IllegalArgumentException("Required argument \"btnWording\" is missing and does not have an android:defaultValue");
    }

    public String a() {
        return (String) this.f16303a.get("btnWording");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f16303a.containsKey("btnWording") != fVar.f16303a.containsKey("btnWording")) {
            return false;
        }
        return a() == null ? fVar.a() == null : a().equals(fVar.a());
    }

    public int hashCode() {
        return 31 + (a() != null ? a().hashCode() : 0);
    }

    public String toString() {
        return "PaymentWaitingFragmentArgs{btnWording=" + a() + "}";
    }
}
