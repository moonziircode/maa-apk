package id.anteraja.maa.agent.view.ui.createordernew;

import android.os.Bundle;
import id.anteraja.maa.agent.b;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    public static a a(String str, String str2) {
        return new a(str, str2);
    }

    public static class a implements androidx.navigation.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f15486a;

        private a(String str, String str2) {
            HashMap map = new HashMap();
            this.f15486a = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"btnWording\" is marked as non-null but was passed a null value.");
            }
            map.put("btnWording", str);
            if (str2 == null) {
                throw new IllegalArgumentException("Argument \"noteWording\" is marked as non-null but was passed a null value.");
            }
            map.put("noteWording", str2);
        }

        @Override // androidx.navigation.o
        public Bundle b() {
            Bundle bundle = new Bundle();
            if (this.f15486a.containsKey("btnWording")) {
                bundle.putString("btnWording", (String) this.f15486a.get("btnWording"));
            }
            if (this.f15486a.containsKey("noteWording")) {
                bundle.putString("noteWording", (String) this.f15486a.get("noteWording"));
            }
            return bundle;
        }

        @Override // androidx.navigation.o
        public int a() {
            return b.f.j;
        }

        public String c() {
            return (String) this.f15486a.get("btnWording");
        }

        public String d() {
            return (String) this.f15486a.get("noteWording");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f15486a.containsKey("btnWording") != aVar.f15486a.containsKey("btnWording")) {
                return false;
            }
            if (c() == null ? aVar.c() != null : !c().equals(aVar.c())) {
                return false;
            }
            if (this.f15486a.containsKey("noteWording") != aVar.f15486a.containsKey("noteWording")) {
                return false;
            }
            if (d() == null ? aVar.d() == null : d().equals(aVar.d())) {
                return a() == aVar.a();
            }
            return false;
        }

        public int hashCode() {
            return (((((c() != null ? c().hashCode() : 0) + 31) * 31) + (d() != null ? d().hashCode() : 0)) * 31) + a();
        }

        public String toString() {
            return "ActionBsdAlertToPaymentWaitingFragment(actionId=" + a() + "){btnWording=" + c() + ", noteWording=" + d() + "}";
        }
    }
}
