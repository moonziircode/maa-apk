package com.google.firebase.components;

import com.google.firebase.e.a;

/* JADX INFO: loaded from: classes.dex */
class q<T> implements com.google.firebase.e.a<T>, com.google.firebase.e.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a.InterfaceC0220a<Object> f9618a = new a.InterfaceC0220a() { // from class: com.google.firebase.components.-$$Lambda$q$xb8xPaOKSDc7PDieiE02QsTvbh8
        @Override // com.google.firebase.e.a.InterfaceC0220a
        public final void handle(com.google.firebase.e.b bVar) {
            q.c(bVar);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.e.b<Object> f9619b = new com.google.firebase.e.b() { // from class: com.google.firebase.components.-$$Lambda$q$Nu0Ib7nJBgsuATSegK6vj5T3Cwo
        @Override // com.google.firebase.e.b
        public final Object get() {
            return q.b();
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a.InterfaceC0220a<T> f9620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile com.google.firebase.e.b<T> f9621d;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object b() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(com.google.firebase.e.b bVar) {
    }

    private q(a.InterfaceC0220a<T> interfaceC0220a, com.google.firebase.e.b<T> bVar) {
        this.f9620c = interfaceC0220a;
        this.f9621d = bVar;
    }

    static <T> q<T> a() {
        return new q<>(f9618a, f9619b);
    }

    static <T> q<T> a(com.google.firebase.e.b<T> bVar) {
        return new q<>(null, bVar);
    }

    @Override // com.google.firebase.e.b
    public T get() {
        return this.f9621d.get();
    }

    void b(com.google.firebase.e.b<T> bVar) {
        a.InterfaceC0220a<T> interfaceC0220a;
        if (this.f9621d != f9619b) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            interfaceC0220a = this.f9620c;
            this.f9620c = null;
            this.f9621d = bVar;
        }
        interfaceC0220a.handle(bVar);
    }

    @Override // com.google.firebase.e.a
    public void a(final a.InterfaceC0220a<T> interfaceC0220a) {
        com.google.firebase.e.b<T> bVar;
        com.google.firebase.e.b<T> bVar2 = this.f9621d;
        com.google.firebase.e.b<Object> bVar3 = f9619b;
        if (bVar2 != bVar3) {
            interfaceC0220a.handle(bVar2);
            return;
        }
        com.google.firebase.e.b<T> bVar4 = null;
        synchronized (this) {
            bVar = this.f9621d;
            if (bVar != bVar3) {
                bVar4 = bVar;
            } else {
                final a.InterfaceC0220a<T> interfaceC0220a2 = this.f9620c;
                this.f9620c = new a.InterfaceC0220a() { // from class: com.google.firebase.components.-$$Lambda$q$X14x9Eb5BOZrxhccOOkgDiKq6rs
                    @Override // com.google.firebase.e.a.InterfaceC0220a
                    public final void handle(com.google.firebase.e.b bVar5) {
                        q.a(interfaceC0220a2, interfaceC0220a, bVar5);
                    }
                };
            }
        }
        if (bVar4 != null) {
            interfaceC0220a.handle(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(a.InterfaceC0220a interfaceC0220a, a.InterfaceC0220a interfaceC0220a2, com.google.firebase.e.b bVar) {
        interfaceC0220a.handle(bVar);
        interfaceC0220a2.handle(bVar);
    }
}
