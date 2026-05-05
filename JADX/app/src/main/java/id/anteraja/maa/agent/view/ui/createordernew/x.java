package id.anteraja.maa.agent.view.ui.createordernew;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class x implements androidx.navigation.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f15509a = new HashMap();

    private x() {
    }

    public static x fromBundle(Bundle bundle) {
        x xVar = new x();
        bundle.setClassLoader(x.class.getClassLoader());
        if (bundle.containsKey("position")) {
            xVar.f15509a.put("position", Integer.valueOf(bundle.getInt("position")));
            return xVar;
        }
        throw new IllegalArgumentException("Required argument \"position\" is missing and does not have an android:defaultValue");
    }

    public int a() {
        return ((Integer) this.f15509a.get("position")).intValue();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        x xVar = (x) obj;
        return this.f15509a.containsKey("position") == xVar.f15509a.containsKey("position") && a() == xVar.a();
    }

    public int hashCode() {
        return 31 + a();
    }

    public String toString() {
        return "ServiceTypeFragmentArgs{position=" + a() + "}";
    }
}
