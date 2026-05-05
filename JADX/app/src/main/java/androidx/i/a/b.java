package androidx.i.a;

import android.os.Bundle;
import android.util.Log;
import androidx.b.h;
import androidx.i.a.a;
import androidx.i.b.a;
import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.p;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
class b extends androidx.i.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean f2514a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f2515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f2516c;

    public static class a<D> extends w<D> implements a.InterfaceC0060a<D> {
        private final int e;
        private final Bundle f;
        private final androidx.i.b.a<D> g;
        private p h;
        private C0059b<D> i;
        private androidx.i.b.a<D> j;

        androidx.i.b.a<D> f() {
            return this.g;
        }

        @Override // androidx.lifecycle.LiveData
        protected void c() {
            if (b.f2514a) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.g.a();
        }

        @Override // androidx.lifecycle.LiveData
        protected void d() {
            if (b.f2514a) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.g.e();
        }

        void g() {
            p pVar = this.h;
            C0059b<D> c0059b = this.i;
            if (pVar == null || c0059b == null) {
                return;
            }
            super.b((x) c0059b);
            a(pVar, c0059b);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        public void b(x<? super D> xVar) {
            super.b((x) xVar);
            this.h = null;
            this.i = null;
        }

        androidx.i.b.a<D> a(boolean z) {
            if (b.f2514a) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.g.c();
            this.g.g();
            C0059b<D> c0059b = this.i;
            if (c0059b != null) {
                b((x) c0059b);
                if (z) {
                    c0059b.b();
                }
            }
            this.g.a((a.InterfaceC0060a) this);
            if ((c0059b != null && !c0059b.a()) || z) {
                this.g.i();
                return this.j;
            }
            return this.g;
        }

        @Override // androidx.lifecycle.w, androidx.lifecycle.LiveData
        public void b(D d2) {
            super.b(d2);
            androidx.i.b.a<D> aVar = this.j;
            if (aVar != null) {
                aVar.i();
                this.j = null;
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.e);
            sb.append(" : ");
            androidx.core.f.b.a(this.g, sb);
            sb.append("}}");
            return sb.toString();
        }

        public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.e);
            printWriter.print(" mArgs=");
            printWriter.println(this.f);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.g);
            this.g.a(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.i != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.i);
                this.i.a(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(f().a(a()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(e());
        }
    }

    /* JADX INFO: renamed from: androidx.i.a.b$b, reason: collision with other inner class name */
    static class C0059b<D> implements x<D> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.i.b.a<D> f2517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a.InterfaceC0058a<D> f2518b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f2519c;

        @Override // androidx.lifecycle.x
        public void onChanged(D d2) {
            if (b.f2514a) {
                Log.v("LoaderManager", "  onLoadFinished in " + this.f2517a + ": " + this.f2517a.a(d2));
            }
            this.f2518b.a(this.f2517a, d2);
            this.f2519c = true;
        }

        boolean a() {
            return this.f2519c;
        }

        void b() {
            if (this.f2519c) {
                if (b.f2514a) {
                    Log.v("LoaderManager", "  Resetting: " + this.f2517a);
                }
                this.f2518b.a(this.f2517a);
            }
        }

        public String toString() {
            return this.f2518b.toString();
        }

        public void a(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f2519c);
        }
    }

    static class c extends ae {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final ah.b f2520a = new ah.b() { // from class: androidx.i.a.b.c.1
            @Override // androidx.lifecycle.ah.b
            public <T extends ae> T a(Class<T> cls) {
                return new c();
            }
        };

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private h<a> f2521b = new h<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f2522c = false;

        c() {
        }

        static c a(ai aiVar) {
            return (c) new ah(aiVar, f2520a).a(c.class);
        }

        void b() {
            int iB = this.f2521b.b();
            for (int i = 0; i < iB; i++) {
                this.f2521b.e(i).g();
            }
        }

        @Override // androidx.lifecycle.ae
        protected void T_() {
            super.T_();
            int iB = this.f2521b.b();
            for (int i = 0; i < iB; i++) {
                this.f2521b.e(i).a(true);
            }
            this.f2521b.c();
        }

        public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f2521b.b() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i = 0; i < this.f2521b.b(); i++) {
                    a aVarE = this.f2521b.e(i);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f2521b.d(i));
                    printWriter.print(": ");
                    printWriter.println(aVarE.toString());
                    aVarE.a(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }
    }

    b(p pVar, ai aiVar) {
        this.f2515b = pVar;
        this.f2516c = c.a(aiVar);
    }

    @Override // androidx.i.a.a
    public void a() {
        this.f2516c.b();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        androidx.core.f.b.a(this.f2515b, sb);
        sb.append("}}");
        return sb.toString();
    }

    @Override // androidx.i.a.a
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f2516c.a(str, fileDescriptor, printWriter, strArr);
    }
}
