package com.google.android.gms.f.j;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class du extends is<dv, du> implements kg {
    private du() {
        super(dv.zza);
    }

    public final int a() {
        return ((dv) this.f6057a).b();
    }

    public final dt a(int i) {
        return ((dv) this.f6057a).a(i);
    }

    public final du a(int i, dr drVar) {
        if (this.f6058b) {
            z();
            this.f6058b = false;
        }
        dv.a((dv) this.f6057a, i, drVar.v());
        return this;
    }

    public final du b() {
        if (this.f6058b) {
            z();
            this.f6058b = false;
        }
        ((dv) this.f6057a).zzk = dv.aq();
        return this;
    }

    public final List<cz> c() {
        return Collections.unmodifiableList(((dv) this.f6057a).h());
    }

    /* synthetic */ du(dq dqVar) {
        super(dv.zza);
    }
}
