package androidx.i.b;

import androidx.core.f.b;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public class a<D> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f2523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    InterfaceC0060a<D> f2524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f2525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f2526d;
    boolean e;
    boolean f;
    boolean g;

    /* JADX INFO: renamed from: androidx.i.b.a$a, reason: collision with other inner class name */
    public interface InterfaceC0060a<D> {
    }

    protected void b() {
    }

    protected boolean d() {
        return false;
    }

    protected void f() {
    }

    protected void h() {
    }

    protected void j() {
    }

    public void a(InterfaceC0060a<D> interfaceC0060a) {
        InterfaceC0060a<D> interfaceC0060a2 = this.f2524b;
        if (interfaceC0060a2 == null) {
            throw new IllegalStateException("No listener register");
        }
        if (interfaceC0060a2 != interfaceC0060a) {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
        this.f2524b = null;
    }

    public final void a() {
        this.f2525c = true;
        this.e = false;
        this.f2526d = false;
        b();
    }

    public boolean c() {
        return d();
    }

    public void e() {
        this.f2525c = false;
        f();
    }

    public void g() {
        this.f2526d = true;
        h();
    }

    public void i() {
        j();
        this.e = true;
        this.f2525c = false;
        this.f2526d = false;
        this.f = false;
        this.g = false;
    }

    public String a(D d2) {
        StringBuilder sb = new StringBuilder(64);
        b.a(d2, sb);
        sb.append("}");
        return sb.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        b.a(this, sb);
        sb.append(" id=");
        sb.append(this.f2523a);
        sb.append("}");
        return sb.toString();
    }

    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.f2523a);
        printWriter.print(" mListener=");
        printWriter.println(this.f2524b);
        if (this.f2525c || this.f || this.g) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.f2525c);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.f);
            printWriter.print(" mProcessingChange=");
            printWriter.println(this.g);
        }
        if (this.f2526d || this.e) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.f2526d);
            printWriter.print(" mReset=");
            printWriter.println(this.e);
        }
    }
}
