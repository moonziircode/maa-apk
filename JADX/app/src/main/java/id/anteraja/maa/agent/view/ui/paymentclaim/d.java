package id.anteraja.maa.agent.view.ui.paymentclaim;

import android.os.Bundle;
import androidx.navigation.o;
import id.anteraja.maa.agent.b;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    public static o a() {
        return new androidx.navigation.a(b.f.I);
    }

    public static C0245d a(int i) {
        return new C0245d(i);
    }

    public static c a(int i, String str) {
        return new c(i, str);
    }

    public static b a(String str) {
        return new b(str);
    }

    public static a a(int i, String str, String str2) {
        return new a(i, str, str2);
    }

    public static o b() {
        return new androidx.navigation.a(b.f.ah);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.paymentclaim.d$d, reason: collision with other inner class name */
    public static class C0245d implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f16002a;

        private C0245d(int i) {
            HashMap map = new HashMap();
            this.f16002a = map;
            map.put("grandTotal", Integer.valueOf(i));
        }

        @Override // androidx.navigation.o
        public Bundle b() {
            Bundle bundle = new Bundle();
            if (this.f16002a.containsKey("grandTotal")) {
                bundle.putInt("grandTotal", ((Integer) this.f16002a.get("grandTotal")).intValue());
            }
            return bundle;
        }

        @Override // androidx.navigation.o
        public int a() {
            return b.f.ai;
        }

        public int c() {
            return ((Integer) this.f16002a.get("grandTotal")).intValue();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C0245d c0245d = (C0245d) obj;
            return this.f16002a.containsKey("grandTotal") == c0245d.f16002a.containsKey("grandTotal") && c() == c0245d.c() && a() == c0245d.a();
        }

        public int hashCode() {
            return ((c() + 31) * 31) + a();
        }

        public String toString() {
            return "ActionSetupFragmentToPaymentMethod(actionId=" + a() + "){grandTotal=" + c() + "}";
        }
    }

    public static class c implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f16001a;

        private c(int i, String str) {
            HashMap map = new HashMap();
            this.f16001a = map;
            map.put("totalBill", Integer.valueOf(i));
            if (str == null) {
                throw new IllegalArgumentException("Argument \"iconPath\" is marked as non-null but was passed a null value.");
            }
            map.put("iconPath", str);
        }

        @Override // androidx.navigation.o
        public Bundle b() {
            Bundle bundle = new Bundle();
            if (this.f16001a.containsKey("totalBill")) {
                bundle.putInt("totalBill", ((Integer) this.f16001a.get("totalBill")).intValue());
            }
            if (this.f16001a.containsKey("iconPath")) {
                bundle.putString("iconPath", (String) this.f16001a.get("iconPath"));
            }
            return bundle;
        }

        @Override // androidx.navigation.o
        public int a() {
            return b.f.ag;
        }

        public int c() {
            return ((Integer) this.f16001a.get("totalBill")).intValue();
        }

        public String d() {
            return (String) this.f16001a.get("iconPath");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f16001a.containsKey("totalBill") != cVar.f16001a.containsKey("totalBill") || c() != cVar.c() || this.f16001a.containsKey("iconPath") != cVar.f16001a.containsKey("iconPath")) {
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

    public static class b implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f16000a;

        private b(String str) {
            HashMap map = new HashMap();
            this.f16000a = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"qris\" is marked as non-null but was passed a null value.");
            }
            map.put("qris", str);
        }

        @Override // androidx.navigation.o
        public Bundle b() {
            Bundle bundle = new Bundle();
            if (this.f16000a.containsKey("qris")) {
                bundle.putString("qris", (String) this.f16000a.get("qris"));
            }
            return bundle;
        }

        @Override // androidx.navigation.o
        public int a() {
            return b.f.af;
        }

        public String c() {
            return (String) this.f16000a.get("qris");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f16000a.containsKey("qris") != bVar.f16000a.containsKey("qris")) {
                return false;
            }
            if (c() == null ? bVar.c() == null : c().equals(bVar.c())) {
                return a() == bVar.a();
            }
            return false;
        }

        public int hashCode() {
            return (((c() != null ? c().hashCode() : 0) + 31) * 31) + a();
        }

        public String toString() {
            return "ActionSetupFragmentToGopayPayment(actionId=" + a() + "){qris=" + c() + "}";
        }
    }

    public static class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f15999a;

        private a(int i, String str, String str2) {
            HashMap map = new HashMap();
            this.f15999a = map;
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
            if (this.f15999a.containsKey("totalBill")) {
                bundle.putInt("totalBill", ((Integer) this.f15999a.get("totalBill")).intValue());
            }
            if (this.f15999a.containsKey("iconPath")) {
                bundle.putString("iconPath", (String) this.f15999a.get("iconPath"));
            }
            if (this.f15999a.containsKey("platform")) {
                bundle.putString("platform", (String) this.f15999a.get("platform"));
            }
            return bundle;
        }

        @Override // androidx.navigation.o
        public int a() {
            return b.f.ae;
        }

        public int c() {
            return ((Integer) this.f15999a.get("totalBill")).intValue();
        }

        public String d() {
            return (String) this.f15999a.get("iconPath");
        }

        public String e() {
            return (String) this.f15999a.get("platform");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f15999a.containsKey("totalBill") != aVar.f15999a.containsKey("totalBill") || c() != aVar.c() || this.f15999a.containsKey("iconPath") != aVar.f15999a.containsKey("iconPath")) {
                return false;
            }
            if (d() == null ? aVar.d() != null : !d().equals(aVar.d())) {
                return false;
            }
            if (this.f15999a.containsKey("platform") != aVar.f15999a.containsKey("platform")) {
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
