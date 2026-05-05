package id.anteraja.maa.agent.view.ui.createordernew;

import android.os.Bundle;
import id.anteraja.maa.agent.b;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class n {
    public static a a(String str) {
        return new a(str);
    }

    public static class a implements androidx.navigation.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f15496a;

        private a(String str) {
            HashMap map = new HashMap();
            this.f15496a = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"msg\" is marked as non-null but was passed a null value.");
            }
            map.put("msg", str);
        }

        @Override // androidx.navigation.o
        public Bundle b() {
            Bundle bundle = new Bundle();
            if (this.f15496a.containsKey("msg")) {
                bundle.putString("msg", (String) this.f15496a.get("msg"));
            }
            return bundle;
        }

        @Override // androidx.navigation.o
        public int a() {
            return b.f.M;
        }

        public String c() {
            return (String) this.f15496a.get("msg");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f15496a.containsKey("msg") != aVar.f15496a.containsKey("msg")) {
                return false;
            }
            if (c() == null ? aVar.c() == null : c().equals(aVar.c())) {
                return a() == aVar.a();
            }
            return false;
        }

        public int hashCode() {
            return (((c() != null ? c().hashCode() : 0) + 31) * 31) + a();
        }

        public String toString() {
            return "ActionOvoFragmentToAlertDialog(actionId=" + a() + "){msg=" + c() + "}";
        }
    }
}
