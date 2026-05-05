package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.n;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CopyOnWriteArrayList<a> f2449a = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f2450b;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final n.a f2451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f2452b;

        a(n.a aVar, boolean z) {
            this.f2451a = aVar;
            this.f2452b = z;
        }
    }

    m(n nVar) {
        this.f2450b = nVar;
    }

    public void a(n.a aVar, boolean z) {
        this.f2449a.add(new a(aVar, z));
    }

    public void a(n.a aVar) {
        synchronized (this.f2449a) {
            int i = 0;
            int size = this.f2449a.size();
            while (true) {
                if (i >= size) {
                    break;
                }
                if (this.f2449a.get(i).f2451a == aVar) {
                    this.f2449a.remove(i);
                    break;
                }
                i++;
            }
        }
    }

    void a(e eVar, boolean z) {
        Context contextG = this.f2450b.l().g();
        e eVarM = this.f2450b.m();
        if (eVarM != null) {
            eVarM.getParentFragmentManager().E().a(eVar, true);
        }
        for (a aVar : this.f2449a) {
            if (!z || aVar.f2452b) {
                aVar.f2451a.a(this.f2450b, eVar, contextG);
            }
        }
    }

    void b(e eVar, boolean z) {
        Context contextG = this.f2450b.l().g();
        e eVarM = this.f2450b.m();
        if (eVarM != null) {
            eVarM.getParentFragmentManager().E().b(eVar, true);
        }
        for (a aVar : this.f2449a) {
            if (!z || aVar.f2452b) {
                aVar.f2451a.b(this.f2450b, eVar, contextG);
            }
        }
    }

    void a(e eVar, Bundle bundle, boolean z) {
        e eVarM = this.f2450b.m();
        if (eVarM != null) {
            eVarM.getParentFragmentManager().E().a(eVar, bundle, true);
        }
        for (a aVar : this.f2449a) {
            if (!z || aVar.f2452b) {
                aVar.f2451a.a(this.f2450b, eVar, bundle);
            }
        }
    }

    void b(e eVar, Bundle bundle, boolean z) {
        e eVarM = this.f2450b.m();
        if (eVarM != null) {
            eVarM.getParentFragmentManager().E().b(eVar, bundle, true);
        }
        for (a aVar : this.f2449a) {
            if (!z || aVar.f2452b) {
                aVar.f2451a.b(this.f2450b, eVar, bundle);
            }
        }
    }

    void c(e eVar, Bundle bundle, boolean z) {
        e eVarM = this.f2450b.m();
        if (eVarM != null) {
            eVarM.getParentFragmentManager().E().c(eVar, bundle, true);
        }
        for (a aVar : this.f2449a) {
            if (!z || aVar.f2452b) {
                aVar.f2451a.c(this.f2450b, eVar, bundle);
            }
        }
    }

    void a(e eVar, View view, Bundle bundle, boolean z) {
        e eVarM = this.f2450b.m();
        if (eVarM != null) {
            eVarM.getParentFragmentManager().E().a(eVar, view, bundle, true);
        }
        for (a aVar : this.f2449a) {
            if (!z || aVar.f2452b) {
                aVar.f2451a.a(this.f2450b, eVar, view, bundle);
            }
        }
    }

    void c(e eVar, boolean z) {
        e eVarM = this.f2450b.m();
        if (eVarM != null) {
            eVarM.getParentFragmentManager().E().c(eVar, true);
        }
        for (a aVar : this.f2449a) {
            if (!z || aVar.f2452b) {
                aVar.f2451a.a(this.f2450b, eVar);
            }
        }
    }

    void d(e eVar, boolean z) {
        e eVarM = this.f2450b.m();
        if (eVarM != null) {
            eVarM.getParentFragmentManager().E().d(eVar, true);
        }
        for (a aVar : this.f2449a) {
            if (!z || aVar.f2452b) {
                aVar.f2451a.b(this.f2450b, eVar);
            }
        }
    }

    void e(e eVar, boolean z) {
        e eVarM = this.f2450b.m();
        if (eVarM != null) {
            eVarM.getParentFragmentManager().E().e(eVar, true);
        }
        for (a aVar : this.f2449a) {
            if (!z || aVar.f2452b) {
                aVar.f2451a.c(this.f2450b, eVar);
            }
        }
    }

    void f(e eVar, boolean z) {
        e eVarM = this.f2450b.m();
        if (eVarM != null) {
            eVarM.getParentFragmentManager().E().f(eVar, true);
        }
        for (a aVar : this.f2449a) {
            if (!z || aVar.f2452b) {
                aVar.f2451a.d(this.f2450b, eVar);
            }
        }
    }

    void d(e eVar, Bundle bundle, boolean z) {
        e eVarM = this.f2450b.m();
        if (eVarM != null) {
            eVarM.getParentFragmentManager().E().d(eVar, bundle, true);
        }
        for (a aVar : this.f2449a) {
            if (!z || aVar.f2452b) {
                aVar.f2451a.d(this.f2450b, eVar, bundle);
            }
        }
    }

    void g(e eVar, boolean z) {
        e eVarM = this.f2450b.m();
        if (eVarM != null) {
            eVarM.getParentFragmentManager().E().g(eVar, true);
        }
        for (a aVar : this.f2449a) {
            if (!z || aVar.f2452b) {
                aVar.f2451a.e(this.f2450b, eVar);
            }
        }
    }

    void h(e eVar, boolean z) {
        e eVarM = this.f2450b.m();
        if (eVarM != null) {
            eVarM.getParentFragmentManager().E().h(eVar, true);
        }
        for (a aVar : this.f2449a) {
            if (!z || aVar.f2452b) {
                aVar.f2451a.f(this.f2450b, eVar);
            }
        }
    }

    void i(e eVar, boolean z) {
        e eVarM = this.f2450b.m();
        if (eVarM != null) {
            eVarM.getParentFragmentManager().E().i(eVar, true);
        }
        for (a aVar : this.f2449a) {
            if (!z || aVar.f2452b) {
                aVar.f2451a.g(this.f2450b, eVar);
            }
        }
    }
}
