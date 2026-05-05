package com.google.firebase.messaging;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements com.google.firebase.components.f {
    static final /* synthetic */ FirebaseMessaging lambda$getComponents$0$FirebaseMessagingRegistrar(com.google.firebase.components.c cVar) {
        return new FirebaseMessaging((com.google.firebase.b) cVar.a(com.google.firebase.b.class), (com.google.firebase.iid.a.a) cVar.a(com.google.firebase.iid.a.a.class), cVar.c(com.google.firebase.g.g.class), cVar.c(com.google.firebase.d.c.class), (com.google.firebase.installations.d) cVar.a(com.google.firebase.installations.d.class), (com.google.android.datatransport.g) cVar.a(com.google.android.datatransport.g.class), (com.google.firebase.c.d) cVar.a(com.google.firebase.c.d.class));
    }

    @Override // com.google.firebase.components.f
    public List<com.google.firebase.components.b<?>> getComponents() {
        return Arrays.asList(com.google.firebase.components.b.a(FirebaseMessaging.class).a(com.google.firebase.components.i.c(com.google.firebase.b.class)).a(com.google.firebase.components.i.a((Class<?>) com.google.firebase.iid.a.a.class)).a(com.google.firebase.components.i.e(com.google.firebase.g.g.class)).a(com.google.firebase.components.i.e(com.google.firebase.d.c.class)).a(com.google.firebase.components.i.a((Class<?>) com.google.android.datatransport.g.class)).a(com.google.firebase.components.i.c(com.google.firebase.installations.d.class)).a(com.google.firebase.components.i.c(com.google.firebase.c.d.class)).a(z.f10342a).a().c(), com.google.firebase.g.f.a("fire-fcm", "22.0.0"));
    }
}
