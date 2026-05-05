package com.google.firebase.analytics.connector.internal;

import android.content.Context;
import com.google.firebase.components.i;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AnalyticsConnectorRegistrar implements com.google.firebase.components.f {
    @Override // com.google.firebase.components.f
    public List<com.google.firebase.components.b<?>> getComponents() {
        return Arrays.asList(com.google.firebase.components.b.a(com.google.firebase.analytics.connector.a.class).a(i.c(com.google.firebase.b.class)).a(i.c(Context.class)).a(i.c(com.google.firebase.c.d.class)).a(new com.google.firebase.components.e() { // from class: com.google.firebase.analytics.connector.internal.a
            @Override // com.google.firebase.components.e
            public final Object create(com.google.firebase.components.c cVar) {
                return com.google.firebase.analytics.connector.b.a((com.google.firebase.b) cVar.a(com.google.firebase.b.class), (Context) cVar.a(Context.class), (com.google.firebase.c.d) cVar.a(com.google.firebase.c.d.class));
            }
        }).b().c(), com.google.firebase.g.f.a("fire-analytics", "19.0.1"));
    }
}
