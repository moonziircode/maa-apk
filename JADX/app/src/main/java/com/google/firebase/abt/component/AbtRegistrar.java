package com.google.firebase.abt.component;

import android.content.Context;
import com.google.firebase.components.b;
import com.google.firebase.components.c;
import com.google.firebase.components.e;
import com.google.firebase.components.f;
import com.google.firebase.components.i;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AbtRegistrar implements f {
    @Override // com.google.firebase.components.f
    public List<b<?>> getComponents() {
        return Arrays.asList(b.a(a.class).a(i.c(Context.class)).a(i.e(com.google.firebase.analytics.connector.a.class)).a(new e() { // from class: com.google.firebase.abt.component.-$$Lambda$AbtRegistrar$C1mX-YQW4-Gzx9vjrGcD7nCJ1yo
            @Override // com.google.firebase.components.e
            public final Object create(c cVar) {
                return AbtRegistrar.lambda$getComponents$0(cVar);
            }
        }).c(), com.google.firebase.g.f.a("fire-abt", "21.0.0"));
    }

    static /* synthetic */ a lambda$getComponents$0(c cVar) {
        return new a((Context) cVar.a(Context.class), cVar.c(com.google.firebase.analytics.connector.a.class));
    }
}
