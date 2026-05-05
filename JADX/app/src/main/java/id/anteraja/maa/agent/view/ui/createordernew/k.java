package id.anteraja.maa.agent.view.ui.createordernew;

import android.os.Bundle;
import id.anteraja.maa.agent.b;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class k {
    public static androidx.navigation.o a() {
        return new androidx.navigation.a(b.f.o);
    }

    public static b a(String str, int i) {
        return new b(str, i);
    }

    public static a a(int i) {
        return new a(i);
    }

    public static c b(int i) {
        return new c(i);
    }

    public static androidx.navigation.o b() {
        return new androidx.navigation.a(b.f.L);
    }

    public static class b implements androidx.navigation.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f15493a;

        private b(String str, int i) {
            HashMap map = new HashMap();
            this.f15493a = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"addressType\" is marked as non-null but was passed a null value.");
            }
            map.put("addressType", str);
            map.put("position", Integer.valueOf(i));
        }

        @Override // androidx.navigation.o
        public Bundle b() {
            Bundle bundle = new Bundle();
            if (this.f15493a.containsKey("addressType")) {
                bundle.putString("addressType", (String) this.f15493a.get("addressType"));
            }
            if (this.f15493a.containsKey("position")) {
                bundle.putInt("position", ((Integer) this.f15493a.get("position")).intValue());
            }
            return bundle;
        }

        @Override // androidx.navigation.o
        public int a() {
            return b.f.J;
        }

        public String c() {
            return (String) this.f15493a.get("addressType");
        }

        public int d() {
            return ((Integer) this.f15493a.get("position")).intValue();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f15493a.containsKey("addressType") != bVar.f15493a.containsKey("addressType")) {
                return false;
            }
            if (c() == null ? bVar.c() == null : c().equals(bVar.c())) {
                return this.f15493a.containsKey("position") == bVar.f15493a.containsKey("position") && d() == bVar.d() && a() == bVar.a();
            }
            return false;
        }

        public int hashCode() {
            return (((((c() != null ? c().hashCode() : 0) + 31) * 31) + d()) * 31) + a();
        }

        public String toString() {
            return "ActionOrderDetailsToSenderDetails(actionId=" + a() + "){addressType=" + c() + ", position=" + d() + "}";
        }
    }

    public static class a implements androidx.navigation.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f15492a;

        private a(int i) {
            HashMap map = new HashMap();
            this.f15492a = map;
            map.put("position", Integer.valueOf(i));
        }

        @Override // androidx.navigation.o
        public Bundle b() {
            Bundle bundle = new Bundle();
            if (this.f15492a.containsKey("position")) {
                bundle.putInt("position", ((Integer) this.f15492a.get("position")).intValue());
            }
            return bundle;
        }

        @Override // androidx.navigation.o
        public int a() {
            return b.f.I;
        }

        public int c() {
            return ((Integer) this.f15492a.get("position")).intValue();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f15492a.containsKey("position") == aVar.f15492a.containsKey("position") && c() == aVar.c() && a() == aVar.a();
        }

        public int hashCode() {
            return ((c() + 31) * 31) + a();
        }

        public String toString() {
            return "ActionOrderDetailsToItemDetails(actionId=" + a() + "){position=" + c() + "}";
        }
    }

    public static class c implements androidx.navigation.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f15494a;

        private c(int i) {
            HashMap map = new HashMap();
            this.f15494a = map;
            map.put("position", Integer.valueOf(i));
        }

        @Override // androidx.navigation.o
        public Bundle b() {
            Bundle bundle = new Bundle();
            if (this.f15494a.containsKey("position")) {
                bundle.putInt("position", ((Integer) this.f15494a.get("position")).intValue());
            }
            return bundle;
        }

        @Override // androidx.navigation.o
        public int a() {
            return b.f.K;
        }

        public int c() {
            return ((Integer) this.f15494a.get("position")).intValue();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            return this.f15494a.containsKey("position") == cVar.f15494a.containsKey("position") && c() == cVar.c() && a() == cVar.a();
        }

        public int hashCode() {
            return ((c() + 31) * 31) + a();
        }

        public String toString() {
            return "ActionOrderDetailsToServiceType(actionId=" + a() + "){position=" + c() + "}";
        }
    }
}
