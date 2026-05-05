package com.google.firebase.crashlytics.a;

import com.google.firebase.crashlytics.a.e.ac;
import com.google.firebase.e.a;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class b implements com.google.firebase.crashlytics.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d f9638a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.e.a<com.google.firebase.crashlytics.a.a> f9639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicReference<com.google.firebase.crashlytics.a.a> f9640c = new AtomicReference<>(null);

    public b(com.google.firebase.e.a<com.google.firebase.crashlytics.a.a> aVar) {
        this.f9639b = aVar;
        aVar.a(new a.InterfaceC0220a() { // from class: com.google.firebase.crashlytics.a.-$$Lambda$b$b0UuGp955PJMb1cxhfBfm-HloqA
            @Override // com.google.firebase.e.a.InterfaceC0220a
            public final void handle(com.google.firebase.e.b bVar) {
                this.f$0.a(bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.google.firebase.e.b bVar) {
        c.a().a("Crashlytics native component now available.");
        this.f9640c.set((com.google.firebase.crashlytics.a.a) bVar.get());
    }

    @Override // com.google.firebase.crashlytics.a.a
    public boolean a(String str) {
        com.google.firebase.crashlytics.a.a aVar = this.f9640c.get();
        return aVar != null && aVar.a(str);
    }

    @Override // com.google.firebase.crashlytics.a.a
    public void a(final String str, final String str2, final long j, final ac acVar) {
        c.a().b("Deferring native open session: " + str);
        this.f9639b.a(new a.InterfaceC0220a() { // from class: com.google.firebase.crashlytics.a.-$$Lambda$b$MoClEXKVDFV0S98lfM5PZnzGO0k
            @Override // com.google.firebase.e.a.InterfaceC0220a
            public final void handle(com.google.firebase.e.b bVar) {
                b.a(str, str2, j, acVar, bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(String str, String str2, long j, ac acVar, com.google.firebase.e.b bVar) {
        ((com.google.firebase.crashlytics.a.a) bVar.get()).a(str, str2, j, acVar);
    }

    @Override // com.google.firebase.crashlytics.a.a
    public void b(final String str) {
        this.f9639b.a(new a.InterfaceC0220a() { // from class: com.google.firebase.crashlytics.a.-$$Lambda$b$7lmBhJXoCG3tMbKdjXkIJSjAr9g
            @Override // com.google.firebase.e.a.InterfaceC0220a
            public final void handle(com.google.firebase.e.b bVar) {
                b.a(str, bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(String str, com.google.firebase.e.b bVar) {
        ((com.google.firebase.crashlytics.a.a) bVar.get()).b(str);
    }

    @Override // com.google.firebase.crashlytics.a.a
    public d c(String str) {
        com.google.firebase.crashlytics.a.a aVar = this.f9640c.get();
        if (aVar == null) {
            return f9638a;
        }
        return aVar.c(str);
    }

    private static final class a implements d {
        @Override // com.google.firebase.crashlytics.a.d
        public File a() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.a.d
        public File b() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.a.d
        public File c() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.a.d
        public File d() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.a.d
        public File e() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.a.d
        public File f() {
            return null;
        }

        private a() {
        }
    }
}
