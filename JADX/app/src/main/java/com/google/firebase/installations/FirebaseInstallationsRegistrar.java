package com.google.firebase.installations;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements com.google.firebase.components.f {
    @Override // com.google.firebase.components.f
    public List<com.google.firebase.components.b<?>> getComponents() {
        return Arrays.asList(com.google.firebase.components.b.a(d.class).a(com.google.firebase.components.i.c(com.google.firebase.b.class)).a(com.google.firebase.components.i.e(com.google.firebase.d.c.class)).a(com.google.firebase.components.i.e(com.google.firebase.g.g.class)).a(new com.google.firebase.components.e() { // from class: com.google.firebase.installations.-$$Lambda$FirebaseInstallationsRegistrar$TwiBJ4iNr74Kl09drW76rogjsgM
            @Override // com.google.firebase.components.e
            public final Object create(com.google.firebase.components.c cVar) {
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(cVar);
            }
        }).c(), com.google.firebase.g.f.a("fire-installations", "17.0.0"));
    }

    static /* synthetic */ d lambda$getComponents$0(com.google.firebase.components.c cVar) {
        return new c((com.google.firebase.b) cVar.a(com.google.firebase.b.class), cVar.c(com.google.firebase.g.g.class), cVar.c(com.google.firebase.d.c.class));
    }
}
