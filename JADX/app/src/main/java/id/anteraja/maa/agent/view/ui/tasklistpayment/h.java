package id.anteraja.maa.agent.view.ui.tasklistpayment;

import android.os.Bundle;
import androidx.navigation.o;
import id.anteraja.maa.agent.b;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class h {
    public static a a(int i) {
        return new a(i);
    }

    public static o a() {
        return new androidx.navigation.a(b.f.ah);
    }

    public static class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f16304a;

        private a(int i) {
            HashMap map = new HashMap();
            this.f16304a = map;
            map.put("grandTotal", Integer.valueOf(i));
        }

        @Override // androidx.navigation.o
        public Bundle b() {
            Bundle bundle = new Bundle();
            if (this.f16304a.containsKey("grandTotal")) {
                bundle.putInt("grandTotal", ((Integer) this.f16304a.get("grandTotal")).intValue());
            }
            return bundle;
        }

        @Override // androidx.navigation.o
        public int a() {
            return b.f.ai;
        }

        public int c() {
            return ((Integer) this.f16304a.get("grandTotal")).intValue();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f16304a.containsKey("grandTotal") == aVar.f16304a.containsKey("grandTotal") && c() == aVar.c() && a() == aVar.a();
        }

        public int hashCode() {
            return ((c() + 31) * 31) + a();
        }

        public String toString() {
            return "ActionSetupFragmentToPaymentMethod(actionId=" + a() + "){grandTotal=" + c() + "}";
        }
    }
}
