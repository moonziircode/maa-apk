package com.google.firebase.remoteconfig;

import android.content.Context;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RemoteConfigRegistrar implements com.google.firebase.components.f {
    @Override // com.google.firebase.components.f
    public List<com.google.firebase.components.b<?>> getComponents() {
        return Arrays.asList(com.google.firebase.components.b.a(i.class).a(com.google.firebase.components.i.c(Context.class)).a(com.google.firebase.components.i.c(com.google.firebase.b.class)).a(com.google.firebase.components.i.c(com.google.firebase.installations.d.class)).a(com.google.firebase.components.i.c(com.google.firebase.abt.component.a.class)).a(com.google.firebase.components.i.e(com.google.firebase.analytics.connector.a.class)).a(new com.google.firebase.components.e() { // from class: com.google.firebase.remoteconfig.-$$Lambda$RemoteConfigRegistrar$v4Gkx17SWf65GELVKKdAnkqOrY0
            @Override // com.google.firebase.components.e
            public final Object create(com.google.firebase.components.c cVar) {
                return RemoteConfigRegistrar.lambda$getComponents$0(cVar);
            }
        }).b().c(), com.google.firebase.g.f.a("fire-rc", "21.0.1"));
    }

    static /* synthetic */ i lambda$getComponents$0(com.google.firebase.components.c cVar) {
        return new i((Context) cVar.a(Context.class), (com.google.firebase.b) cVar.a(com.google.firebase.b.class), (com.google.firebase.installations.d) cVar.a(com.google.firebase.installations.d.class), ((com.google.firebase.abt.component.a) cVar.a(com.google.firebase.abt.component.a.class)).a("frc"), cVar.c(com.google.firebase.analytics.connector.a.class));
    }
}
