package rx.g;

import rx.j;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final rx.c.d.a f18475a = new rx.c.d.a();

    @Override // rx.j
    public boolean b() {
        return this.f18475a.b();
    }

    @Override // rx.j
    public void ag_() {
        this.f18475a.ag_();
    }

    public void a(j jVar) {
        if (jVar == null) {
            throw new IllegalArgumentException("Subscription can not be null");
        }
        this.f18475a.a(jVar);
    }
}
