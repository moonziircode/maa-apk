package androidx.o;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f2975b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, Object> f2974a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList<m> f2976c = new ArrayList<>();

    @Deprecated
    public s() {
    }

    public s(View view) {
        this.f2975b = view;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f2975b == sVar.f2975b && this.f2974a.equals(sVar.f2974a);
    }

    public int hashCode() {
        return (this.f2975b.hashCode() * 31) + this.f2974a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f2975b + "\n") + "    values:";
        for (String str2 : this.f2974a.keySet()) {
            str = str + "    " + str2 + ": " + this.f2974a.get(str2) + "\n";
        }
        return str;
    }
}
