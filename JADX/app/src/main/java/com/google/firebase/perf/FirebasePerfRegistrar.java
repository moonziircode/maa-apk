package com.google.firebase.perf;

import com.google.android.datatransport.g;
import com.google.firebase.components.e;
import com.google.firebase.components.f;
import com.google.firebase.components.i;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FirebasePerfRegistrar implements f {
    @Override // com.google.firebase.components.f
    public List<com.google.firebase.components.b<?>> getComponents() {
        return Arrays.asList(com.google.firebase.components.b.a(b.class).a(i.c(com.google.firebase.b.class)).a(i.f(com.google.firebase.remoteconfig.i.class)).a(i.c(com.google.firebase.installations.d.class)).a(i.f(g.class)).a(new e() { // from class: com.google.firebase.perf.-$$Lambda$FirebasePerfRegistrar$IPs9qGhTFG6rMqx8hMGNfTs9X30
            @Override // com.google.firebase.components.e
            public final Object create(com.google.firebase.components.c cVar) {
                return FirebasePerfRegistrar.providesFirebasePerformance(cVar);
            }
        }).c(), com.google.firebase.g.f.a("fire-perf", "20.0.2"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static b providesFirebasePerformance(com.google.firebase.components.c cVar) {
        return com.google.firebase.perf.b.a.a.a().a(new com.google.firebase.perf.b.b.a((com.google.firebase.b) cVar.a(com.google.firebase.b.class), (com.google.firebase.installations.d) cVar.a(com.google.firebase.installations.d.class), cVar.c(com.google.firebase.remoteconfig.i.class), cVar.c(g.class))).a().b();
    }
}
