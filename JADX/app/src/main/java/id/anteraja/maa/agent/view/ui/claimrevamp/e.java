package id.anteraja.maa.agent.view.ui.claimrevamp;

import android.os.Bundle;
import androidx.navigation.o;
import id.anteraja.maa.agent.b;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    public static a a(String str) {
        return new a(str);
    }

    public static o a() {
        return new androidx.navigation.a(b.f.aa);
    }

    public static class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f15019a;

        private a(String str) {
            HashMap map = new HashMap();
            this.f15019a = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"phoneNumber\" is marked as non-null but was passed a null value.");
            }
            map.put("phoneNumber", str);
        }

        @Override // androidx.navigation.o
        public Bundle b() {
            Bundle bundle = new Bundle();
            if (this.f15019a.containsKey("phoneNumber")) {
                bundle.putString("phoneNumber", (String) this.f15019a.get("phoneNumber"));
            }
            return bundle;
        }

        @Override // androidx.navigation.o
        public int a() {
            return b.f.Z;
        }

        public String c() {
            return (String) this.f15019a.get("phoneNumber");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f15019a.containsKey("phoneNumber") != aVar.f15019a.containsKey("phoneNumber")) {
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
            return "ActionScannerFragmentToAmaTasksDialog(actionId=" + a() + "){phoneNumber=" + c() + "}";
        }
    }
}
