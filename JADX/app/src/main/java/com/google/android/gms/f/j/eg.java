package com.google.android.gms.f.j;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class eg extends is<eh, eg> implements kg {
    private eg() {
        super(eh.zza);
    }

    public final int a() {
        return ((eh) this.f6057a).b();
    }

    public final eg a(int i) {
        if (this.f6058b) {
            z();
            this.f6058b = false;
        }
        eh.a((eh) this.f6057a, i);
        return this;
    }

    public final eg a(int i, ek ekVar) {
        if (this.f6058b) {
            z();
            this.f6058b = false;
        }
        eh.a((eh) this.f6057a, i, ekVar.v());
        return this;
    }

    public final eg a(int i, el elVar) {
        if (this.f6058b) {
            z();
            this.f6058b = false;
        }
        eh.a((eh) this.f6057a, i, elVar);
        return this;
    }

    public final eg a(long j) {
        if (this.f6058b) {
            z();
            this.f6058b = false;
        }
        eh.b((eh) this.f6057a, j);
        return this;
    }

    public final eg a(ek ekVar) {
        if (this.f6058b) {
            z();
            this.f6058b = false;
        }
        eh.a((eh) this.f6057a, ekVar.v());
        return this;
    }

    public final eg a(el elVar) {
        if (this.f6058b) {
            z();
            this.f6058b = false;
        }
        eh.a((eh) this.f6057a, elVar);
        return this;
    }

    public final eg a(Iterable<? extends el> iterable) {
        if (this.f6058b) {
            z();
            this.f6058b = false;
        }
        eh.a((eh) this.f6057a, iterable);
        return this;
    }

    public final eg a(String str) {
        if (this.f6058b) {
            z();
            this.f6058b = false;
        }
        eh.a((eh) this.f6057a, str);
        return this;
    }

    public final long b() {
        return ((eh) this.f6057a).c();
    }

    public final eg b(long j) {
        if (this.f6058b) {
            z();
            this.f6058b = false;
        }
        eh.a((eh) this.f6057a, j);
        return this;
    }

    public final el b(int i) {
        return ((eh) this.f6057a).a(i);
    }

    public final long c() {
        return ((eh) this.f6057a).d();
    }

    public final eg d() {
        if (this.f6058b) {
            z();
            this.f6058b = false;
        }
        ((eh) this.f6057a).zzf = eh.aq();
        return this;
    }

    public final String e() {
        return ((eh) this.f6057a).g();
    }

    public final List<el> f() {
        return Collections.unmodifiableList(((eh) this.f6057a).h());
    }

    public final boolean g() {
        return ((eh) this.f6057a).k();
    }

    /* synthetic */ eg(dy dyVar) {
        super(eh.zza);
    }
}
