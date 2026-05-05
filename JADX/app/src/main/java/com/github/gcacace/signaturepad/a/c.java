package com.github.gcacace.signaturepad.a;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f4581a = new StringBuilder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f4582b = null;

    public void a() {
        this.f4581a.setLength(0);
        this.f4582b = null;
    }

    public String a(int i, int i2) {
        if (c()) {
            b();
        }
        return "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"no\"?>\n<svg xmlns=\"http://www.w3.org/2000/svg\" version=\"1.2\" baseProfile=\"tiny\" height=\"" + i2 + "\" width=\"" + i + "\"><g stroke-linejoin=\"round\" stroke-linecap=\"round\" fill=\"none\" stroke=\"black\">" + ((CharSequence) this.f4581a) + "</g></svg>";
    }

    public c a(a aVar, float f) {
        Integer numValueOf = Integer.valueOf(Math.round(f));
        e eVar = new e(aVar.f4575a);
        e eVar2 = new e(aVar.f4576b);
        e eVar3 = new e(aVar.f4577c);
        e eVar4 = new e(aVar.f4578d);
        if (!c()) {
            a(numValueOf, eVar);
        }
        if (!eVar.equals(this.f4582b.b()) || !numValueOf.equals(this.f4582b.a())) {
            b();
            a(numValueOf, eVar);
        }
        this.f4582b.a(eVar2, eVar3, eVar4);
        return this;
    }

    private void a(Integer num, e eVar) {
        this.f4582b = new d(eVar, num);
    }

    private void b() {
        this.f4581a.append(this.f4582b);
    }

    private boolean c() {
        return this.f4582b != null;
    }
}
