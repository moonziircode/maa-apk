package com.google.firebase.datatransport;

import android.content.Context;
import com.google.android.datatransport.cct.a;
import com.google.android.datatransport.g;
import com.google.android.datatransport.runtime.q;
import com.google.firebase.components.b;
import com.google.firebase.components.c;
import com.google.firebase.components.e;
import com.google.firebase.components.f;
import com.google.firebase.components.i;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class TransportRegistrar implements f {
    @Override // com.google.firebase.components.f
    public List<b<?>> getComponents() {
        return Collections.singletonList(b.a(g.class).a(i.c(Context.class)).a(new e() { // from class: com.google.firebase.datatransport.-$$Lambda$TransportRegistrar$N-UHYYoDzsuLJ1-PRd1i4IhXo5E
            @Override // com.google.firebase.components.e
            public final Object create(c cVar) {
                return TransportRegistrar.lambda$getComponents$0(cVar);
            }
        }).c());
    }

    static /* synthetic */ g lambda$getComponents$0(c cVar) {
        q.a((Context) cVar.a(Context.class));
        return q.a().a(a.f4605d);
    }
}
