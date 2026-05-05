package id.anteraja.maa.agent.view.ui.tasklistpayment;

import android.os.Bundle;
import androidx.navigation.o;
import id.anteraja.maa.agent.b;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    public static a a(String str) {
        return new a(str);
    }

    public static class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f16301a;

        private a(String str) {
            HashMap map = new HashMap();
            this.f16301a = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"btnWording\" is marked as non-null but was passed a null value.");
            }
            map.put("btnWording", str);
        }

        @Override // androidx.navigation.o
        public Bundle b() {
            Bundle bundle = new Bundle();
            if (this.f16301a.containsKey("btnWording")) {
                bundle.putString("btnWording", (String) this.f16301a.get("btnWording"));
            }
            return bundle;
        }

        @Override // androidx.navigation.o
        public int a() {
            return b.f.N;
        }

        public String c() {
            return (String) this.f16301a.get("btnWording");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f16301a.containsKey("btnWording") != aVar.f16301a.containsKey("btnWording")) {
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
            return "ActionOvoFragmentToWaitingPayment(actionId=" + a() + "){btnWording=" + c() + "}";
        }
    }
}
