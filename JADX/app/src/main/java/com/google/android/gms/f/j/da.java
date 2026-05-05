package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
public final class da extends is<db, da> implements kg {
    private da() {
        super(db.zza);
    }

    public final int a() {
        return ((db) this.f6057a).a();
    }

    public final da a(int i, dd ddVar) {
        if (this.f6058b) {
            z();
            this.f6058b = false;
        }
        db.a((db) this.f6057a, i, ddVar);
        return this;
    }

    public final da a(String str) {
        if (this.f6058b) {
            z();
            this.f6058b = false;
        }
        db.a((db) this.f6057a, str);
        return this;
    }

    public final dd a(int i) {
        return ((db) this.f6057a).a(i);
    }

    public final String b() {
        return ((db) this.f6057a).f();
    }

    /* synthetic */ da(cx cxVar) {
        super(db.zza);
    }
}
