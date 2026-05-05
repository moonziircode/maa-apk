package com.google.firebase.g;

import android.content.Context;
import com.google.firebase.components.i;

/* JADX INFO: loaded from: classes.dex */
public class f {

    public interface a<T> {
        String extract(T t);
    }

    public static com.google.firebase.components.b<?> a(String str, String str2) {
        return com.google.firebase.components.b.a(e.a(str, str2), (Class<e>) e.class);
    }

    public static com.google.firebase.components.b<?> a(final String str, final a<Context> aVar) {
        return com.google.firebase.components.b.b(e.class).a(i.c(Context.class)).a(new com.google.firebase.components.e() { // from class: com.google.firebase.g.-$$Lambda$f$KdlvBxazjf_1KDrbBNU5wtYjrNE
            @Override // com.google.firebase.components.e
            public final Object create(com.google.firebase.components.c cVar) {
                return f.a(str, aVar, cVar);
            }
        }).c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e a(String str, a aVar, com.google.firebase.components.c cVar) {
        return e.a(str, aVar.extract((Context) cVar.a(Context.class)));
    }
}
