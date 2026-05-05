package id.anteraja.maa.agent.view.ui.delivery;

import android.os.Bundle;
import androidx.navigation.o;
import id.anteraja.maa.agent.b;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    public static o a() {
        return new androidx.navigation.a(b.f.G);
    }

    public static a a(int i) {
        return new a(i);
    }

    public static class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f15660a;

        private a(int i) {
            HashMap map = new HashMap();
            this.f15660a = map;
            map.put("imgType", Integer.valueOf(i));
        }

        @Override // androidx.navigation.o
        public Bundle b() {
            Bundle bundle = new Bundle();
            if (this.f15660a.containsKey("imgType")) {
                bundle.putInt("imgType", ((Integer) this.f15660a.get("imgType")).intValue());
            }
            return bundle;
        }

        @Override // androidx.navigation.o
        public int a() {
            return b.f.H;
        }

        public int c() {
            return ((Integer) this.f15660a.get("imgType")).intValue();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f15660a.containsKey("imgType") == aVar.f15660a.containsKey("imgType") && c() == aVar.c() && a() == aVar.a();
        }

        public int hashCode() {
            return ((c() + 31) * 31) + a();
        }

        public String toString() {
            return "ActionExcptionDeliveryFragmentToPicDeliveryFragment(actionId=" + a() + "){imgType=" + c() + "}";
        }
    }
}
