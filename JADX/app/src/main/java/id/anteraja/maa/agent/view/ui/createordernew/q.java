package id.anteraja.maa.agent.view.ui.createordernew;

import android.os.Bundle;
import id.anteraja.maa.agent.b;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class q {
    public static d a(int i) {
        return new d(i);
    }

    public static c a(int i, String str) {
        return new c(i, str);
    }

    public static b b(int i) {
        return new b(i);
    }

    public static a a(int i, String str, String str2) {
        return new a(i, str, str2);
    }

    public static androidx.navigation.o a() {
        return new androidx.navigation.a(b.f.ah);
    }

    public static class d implements androidx.navigation.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f15501a;

        private d(int i) {
            HashMap map = new HashMap();
            this.f15501a = map;
            map.put("grandTotal", Integer.valueOf(i));
        }

        @Override // androidx.navigation.o
        public Bundle b() {
            Bundle bundle = new Bundle();
            if (this.f15501a.containsKey("grandTotal")) {
                bundle.putInt("grandTotal", ((Integer) this.f15501a.get("grandTotal")).intValue());
            }
            return bundle;
        }

        @Override // androidx.navigation.o
        public int a() {
            return b.f.ai;
        }

        public int c() {
            return ((Integer) this.f15501a.get("grandTotal")).intValue();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f15501a.containsKey("grandTotal") == dVar.f15501a.containsKey("grandTotal") && c() == dVar.c() && a() == dVar.a();
        }

        public int hashCode() {
            return ((c() + 31) * 31) + a();
        }

        public String toString() {
            return "ActionSetupFragmentToPaymentMethod(actionId=" + a() + "){grandTotal=" + c() + "}";
        }
    }

    public static class c implements androidx.navigation.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f15500a;

        private c(int i, String str) {
            HashMap map = new HashMap();
            this.f15500a = map;
            map.put("totalBill", Integer.valueOf(i));
            if (str == null) {
                throw new IllegalArgumentException("Argument \"iconPath\" is marked as non-null but was passed a null value.");
            }
            map.put("iconPath", str);
        }

        @Override // androidx.navigation.o
        public Bundle b() {
            Bundle bundle = new Bundle();
            if (this.f15500a.containsKey("totalBill")) {
                bundle.putInt("totalBill", ((Integer) this.f15500a.get("totalBill")).intValue());
            }
            if (this.f15500a.containsKey("iconPath")) {
                bundle.putString("iconPath", (String) this.f15500a.get("iconPath"));
            }
            return bundle;
        }

        @Override // androidx.navigation.o
        public int a() {
            return b.f.ag;
        }

        public int c() {
            return ((Integer) this.f15500a.get("totalBill")).intValue();
        }

        public String d() {
            return (String) this.f15500a.get("iconPath");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f15500a.containsKey("totalBill") != cVar.f15500a.containsKey("totalBill") || c() != cVar.c() || this.f15500a.containsKey("iconPath") != cVar.f15500a.containsKey("iconPath")) {
                return false;
            }
            if (d() == null ? cVar.d() == null : d().equals(cVar.d())) {
                return a() == cVar.a();
            }
            return false;
        }

        public int hashCode() {
            return ((((c() + 31) * 31) + (d() != null ? d().hashCode() : 0)) * 31) + a();
        }

        public String toString() {
            return "ActionSetupFragmentToOvoPayment(actionId=" + a() + "){totalBill=" + c() + ", iconPath=" + d() + "}";
        }
    }

    public static class b implements androidx.navigation.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f15499a;

        private b(int i) {
            HashMap map = new HashMap();
            this.f15499a = map;
            map.put("totalBill", Integer.valueOf(i));
        }

        @Override // androidx.navigation.o
        public Bundle b() {
            Bundle bundle = new Bundle();
            if (this.f15499a.containsKey("totalBill")) {
                bundle.putInt("totalBill", ((Integer) this.f15499a.get("totalBill")).intValue());
            }
            return bundle;
        }

        @Override // androidx.navigation.o
        public int a() {
            return b.f.af;
        }

        public int c() {
            return ((Integer) this.f15499a.get("totalBill")).intValue();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.f15499a.containsKey("totalBill") == bVar.f15499a.containsKey("totalBill") && c() == bVar.c() && a() == bVar.a();
        }

        public int hashCode() {
            return ((c() + 31) * 31) + a();
        }

        public String toString() {
            return "ActionSetupFragmentToGopayPayment(actionId=" + a() + "){totalBill=" + c() + "}";
        }
    }

    public static class a implements androidx.navigation.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f15498a;

        private a(int i, String str, String str2) {
            HashMap map = new HashMap();
            this.f15498a = map;
            map.put("totalBill", Integer.valueOf(i));
            if (str == null) {
                throw new IllegalArgumentException("Argument \"iconPath\" is marked as non-null but was passed a null value.");
            }
            map.put("iconPath", str);
            if (str2 == null) {
                throw new IllegalArgumentException("Argument \"platform\" is marked as non-null but was passed a null value.");
            }
            map.put("platform", str2);
        }

        @Override // androidx.navigation.o
        public Bundle b() {
            Bundle bundle = new Bundle();
            if (this.f15498a.containsKey("totalBill")) {
                bundle.putInt("totalBill", ((Integer) this.f15498a.get("totalBill")).intValue());
            }
            if (this.f15498a.containsKey("iconPath")) {
                bundle.putString("iconPath", (String) this.f15498a.get("iconPath"));
            }
            if (this.f15498a.containsKey("platform")) {
                bundle.putString("platform", (String) this.f15498a.get("platform"));
            }
            return bundle;
        }

        @Override // androidx.navigation.o
        public int a() {
            return b.f.ae;
        }

        public int c() {
            return ((Integer) this.f15498a.get("totalBill")).intValue();
        }

        public String d() {
            return (String) this.f15498a.get("iconPath");
        }

        public String e() {
            return (String) this.f15498a.get("platform");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f15498a.containsKey("totalBill") != aVar.f15498a.containsKey("totalBill") || c() != aVar.c() || this.f15498a.containsKey("iconPath") != aVar.f15498a.containsKey("iconPath")) {
                return false;
            }
            if (d() == null ? aVar.d() != null : !d().equals(aVar.d())) {
                return false;
            }
            if (this.f15498a.containsKey("platform") != aVar.f15498a.containsKey("platform")) {
                return false;
            }
            if (e() == null ? aVar.e() == null : e().equals(aVar.e())) {
                return a() == aVar.a();
            }
            return false;
        }

        public int hashCode() {
            return ((((((c() + 31) * 31) + (d() != null ? d().hashCode() : 0)) * 31) + (e() != null ? e().hashCode() : 0)) * 31) + a();
        }

        public String toString() {
            return "ActionSetupFragmentToCashPayment(actionId=" + a() + "){totalBill=" + c() + ", iconPath=" + d() + ", platform=" + e() + "}";
        }
    }
}
