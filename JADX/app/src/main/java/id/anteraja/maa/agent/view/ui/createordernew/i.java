package id.anteraja.maa.agent.view.ui.createordernew;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class i implements androidx.navigation.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f15491a = new HashMap();

    private i() {
    }

    public static i fromBundle(Bundle bundle) {
        i iVar = new i();
        bundle.setClassLoader(i.class.getClassLoader());
        if (bundle.containsKey("position")) {
            iVar.f15491a.put("position", Integer.valueOf(bundle.getInt("position")));
            return iVar;
        }
        throw new IllegalArgumentException("Required argument \"position\" is missing and does not have an android:defaultValue");
    }

    public int a() {
        return ((Integer) this.f15491a.get("position")).intValue();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return this.f15491a.containsKey("position") == iVar.f15491a.containsKey("position") && a() == iVar.a();
    }

    public int hashCode() {
        return 31 + a();
    }

    public String toString() {
        return "ItemDetailFragmentArgs{position=" + a() + "}";
    }
}
