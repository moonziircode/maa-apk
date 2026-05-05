package id.anteraja.maa.agent.view.ui.createordernew;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class w implements androidx.navigation.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f15508a = new HashMap();

    private w() {
    }

    public static w fromBundle(Bundle bundle) {
        w wVar = new w();
        bundle.setClassLoader(w.class.getClassLoader());
        if (bundle.containsKey("addressType")) {
            String string = bundle.getString("addressType");
            if (string == null) {
                throw new IllegalArgumentException("Argument \"addressType\" is marked as non-null but was passed a null value.");
            }
            wVar.f15508a.put("addressType", string);
            if (bundle.containsKey("position")) {
                wVar.f15508a.put("position", Integer.valueOf(bundle.getInt("position")));
                return wVar;
            }
            throw new IllegalArgumentException("Required argument \"position\" is missing and does not have an android:defaultValue");
        }
        throw new IllegalArgumentException("Required argument \"addressType\" is missing and does not have an android:defaultValue");
    }

    public String a() {
        return (String) this.f15508a.get("addressType");
    }

    public int b() {
        return ((Integer) this.f15508a.get("position")).intValue();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        w wVar = (w) obj;
        if (this.f15508a.containsKey("addressType") != wVar.f15508a.containsKey("addressType")) {
            return false;
        }
        if (a() == null ? wVar.a() == null : a().equals(wVar.a())) {
            return this.f15508a.containsKey("position") == wVar.f15508a.containsKey("position") && b() == wVar.b();
        }
        return false;
    }

    public int hashCode() {
        return (((a() != null ? a().hashCode() : 0) + 31) * 31) + b();
    }

    public String toString() {
        return "SenderRecipientFragmentArgs{addressType=" + a() + ", position=" + b() + "}";
    }
}
