package androidx.camera.a;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.a.a.bc;
import androidx.camera.a.a.bd;
import androidx.camera.a.a.y;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class av {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private bc<?> f1161d;
    private bc<?> e;
    private bc<?> f;
    private Size g;
    private bc<?> h;
    private Rect i;
    private androidx.camera.a.a.p j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<c> f1158a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f1159b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f1160c = b.INACTIVE;
    private androidx.camera.a.a.av k = androidx.camera.a.a.av.a();

    public interface a {
        void a();

        void a(l lVar);
    }

    enum b {
        ACTIVE,
        INACTIVE
    }

    public interface c {
        void a(av avVar);

        void b(av avVar);

        void c(av avVar);

        void d(av avVar);
    }

    protected abstract Size a(Size size);

    public abstract bc.a<?, ?, ?> a(androidx.camera.a.a.y yVar);

    public abstract bc<?> a(boolean z, bd bdVar);

    protected void c_() {
    }

    public void d() {
    }

    public void e() {
    }

    public void f() {
    }

    protected av(bc<?> bcVar) {
        this.e = bcVar;
        this.f = bcVar;
    }

    public bc<?> a(androidx.camera.a.a.o oVar, bc<?> bcVar, bc<?> bcVar2) {
        androidx.camera.a.a.an anVarA;
        if (bcVar2 != null) {
            anVarA = androidx.camera.a.a.an.a(bcVar2);
            anVarA.e(androidx.camera.a.b.f.a_);
        } else {
            anVarA = androidx.camera.a.a.an.a();
        }
        for (y.a<?> aVar : this.e.c()) {
            anVarA.a(aVar, this.e.c(aVar), this.e.b(aVar));
        }
        if (bcVar != null) {
            for (y.a<?> aVar2 : bcVar.c()) {
                if (!aVar2.a().equals(androidx.camera.a.b.f.a_.a())) {
                    anVarA.a(aVar2, bcVar.c(aVar2), bcVar.b(aVar2));
                }
            }
        }
        if (anVarA.a(androidx.camera.a.a.af.j_) && anVarA.a(androidx.camera.a.a.af.h_)) {
            anVarA.e(androidx.camera.a.a.af.h_);
        }
        return a(oVar, a(anVarA));
    }

    bc<?> a(androidx.camera.a.a.o oVar, bc.a<?, ?, ?> aVar) {
        return aVar.d();
    }

    protected boolean b(int i) {
        int iA_ = ((androidx.camera.a.a.af) p()).a_(-1);
        if (iA_ != -1 && iA_ == i) {
            return false;
        }
        bc.a<?, ?, ?> aVarA = a(this.e);
        androidx.camera.a.b.b.b.a(aVarA, i);
        this.e = aVarA.d();
        androidx.camera.a.a.p pVarQ = q();
        if (pVarQ == null) {
            this.f = this.e;
            return true;
        }
        this.f = a(pVarQ.e(), this.f1161d, this.h);
        return true;
    }

    protected int g() {
        return ((androidx.camera.a.a.af) this.f).a_(0);
    }

    protected int a(androidx.camera.a.a.p pVar) {
        return pVar.e().a(g());
    }

    protected void a(androidx.camera.a.a.av avVar) {
        this.k = avVar;
    }

    private void a(c cVar) {
        this.f1158a.add(cVar);
    }

    private void b(c cVar) {
        this.f1158a.remove(cVar);
    }

    public androidx.camera.a.a.av h() {
        return this.k;
    }

    protected final void i() {
        this.f1160c = b.ACTIVE;
        m();
    }

    protected final void j() {
        this.f1160c = b.INACTIVE;
        m();
    }

    protected final void k() {
        Iterator<c> it = this.f1158a.iterator();
        while (it.hasNext()) {
            it.next().c(this);
        }
    }

    protected final void l() {
        Iterator<c> it = this.f1158a.iterator();
        while (it.hasNext()) {
            it.next().d(this);
        }
    }

    /* JADX INFO: renamed from: androidx.camera.a.av$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1162a;

        static {
            int[] iArr = new int[b.values().length];
            f1162a = iArr;
            try {
                iArr[b.INACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1162a[b.ACTIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public final void m() {
        int i = AnonymousClass1.f1162a[this.f1160c.ordinal()];
        if (i == 1) {
            Iterator<c> it = this.f1158a.iterator();
            while (it.hasNext()) {
                it.next().b(this);
            }
        } else {
            if (i != 2) {
                return;
            }
            Iterator<c> it2 = this.f1158a.iterator();
            while (it2.hasNext()) {
                it2.next().a(this);
            }
        }
    }

    protected String n() {
        return ((androidx.camera.a.a.p) androidx.core.f.f.a(q(), "No camera attached to use case: " + this)).e().a();
    }

    protected boolean a(String str) {
        if (q() == null) {
            return false;
        }
        return Objects.equals(str, n());
    }

    public String o() {
        return this.f.a("<UnknownUseCase-" + hashCode() + ">");
    }

    public bc<?> p() {
        return this.f;
    }

    public androidx.camera.a.a.p q() {
        androidx.camera.a.a.p pVar;
        synchronized (this.f1159b) {
            pVar = this.j;
        }
        return pVar;
    }

    public Size r() {
        return this.g;
    }

    public void b(Size size) {
        this.g = a(size);
    }

    public void a(androidx.camera.a.a.p pVar, bc<?> bcVar, bc<?> bcVar2) {
        synchronized (this.f1159b) {
            this.j = pVar;
            a((c) pVar);
        }
        this.f1161d = bcVar;
        this.h = bcVar2;
        bc<?> bcVarA = a(pVar.e(), this.f1161d, this.h);
        this.f = bcVarA;
        a aVarA = bcVarA.a((a) null);
        if (aVarA != null) {
            aVarA.a(pVar.e());
        }
        e();
    }

    public void b(androidx.camera.a.a.p pVar) {
        d();
        a aVarA = this.f.a((a) null);
        if (aVarA != null) {
            aVarA.a();
        }
        synchronized (this.f1159b) {
            androidx.core.f.f.a(pVar == this.j);
            b((c) this.j);
            this.j = null;
        }
        this.g = null;
        this.i = null;
        this.f = this.e;
        this.f1161d = null;
        this.h = null;
    }

    public void s() {
        c_();
    }

    protected androidx.camera.a.a.l t() {
        synchronized (this.f1159b) {
            androidx.camera.a.a.p pVar = this.j;
            if (pVar == null) {
                return androidx.camera.a.a.l.f1052d;
            }
            return pVar.i();
        }
    }

    public void a(Rect rect) {
        this.i = rect;
    }

    public Rect u() {
        return this.i;
    }

    public int v() {
        return this.f.d();
    }
}
