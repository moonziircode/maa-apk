package id.anteraja.maa.agent.view.ui.createordernew;

import android.os.Bundle;
import id.anteraja.maa.agent.b;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    public static a a(String str) {
        return new a(str);
    }

    public static b a(String str, String str2) {
        return new b(str, str2);
    }

    public static class a implements androidx.navigation.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f15488a;

        private a(String str) {
            HashMap map = new HashMap();
            this.f15488a = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"msg\" is marked as non-null but was passed a null value.");
            }
            map.put("msg", str);
        }

        @Override // androidx.navigation.o
        public Bundle b() {
            Bundle bundle = new Bundle();
            if (this.f15488a.containsKey("msg")) {
                bundle.putString("msg", (String) this.f15488a.get("msg"));
            }
            return bundle;
        }

        @Override // androidx.navigation.o
        public int a() {
            return b.f.l;
        }

        public String c() {
            return (String) this.f15488a.get("msg");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f15488a.containsKey("msg") != aVar.f15488a.containsKey("msg")) {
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
            return "ActionCashFragmentToAlertDialog(actionId=" + a() + "){msg=" + c() + "}";
        }
    }

    public static class b implements androidx.navigation.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f15489a;

        private b(String str, String str2) {
            HashMap map = new HashMap();
            this.f15489a = map;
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
            if (this.f15489a.containsKey("btnWording")) {
                bundle.putString("btnWording", (String) this.f15489a.get("btnWording"));
            }
            if (this.f15489a.containsKey("noteWording")) {
                bundle.putString("noteWording", (String) this.f15489a.get("noteWording"));
            }
            return bundle;
        }

        @Override // androidx.navigation.o
        public int a() {
            return b.f.m;
        }

        public String c() {
            return (String) this.f15489a.get("btnWording");
        }

        public String d() {
            return (String) this.f15489a.get("noteWording");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f15489a.containsKey("btnWording") != bVar.f15489a.containsKey("btnWording")) {
                return false;
            }
            if (c() == null ? bVar.c() != null : !c().equals(bVar.c())) {
                return false;
            }
            if (this.f15489a.containsKey("noteWording") != bVar.f15489a.containsKey("noteWording")) {
                return false;
            }
            if (d() == null ? bVar.d() == null : d().equals(bVar.d())) {
                return a() == bVar.a();
            }
            return false;
        }

        public int hashCode() {
            return (((((c() != null ? c().hashCode() : 0) + 31) * 31) + (d() != null ? d().hashCode() : 0)) * 31) + a();
        }

        public String toString() {
            return "ActionCashFragmentToPaymentWaitingFragment(actionId=" + a() + "){btnWording=" + c() + ", noteWording=" + d() + "}";
        }
    }
}
