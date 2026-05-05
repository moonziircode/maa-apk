package com.google.firebase.g;

import com.google.firebase.components.i;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f10103b;

    b(Set<e> set, c cVar) {
        this.f10102a = a(set);
        this.f10103b = cVar;
    }

    @Override // com.google.firebase.g.g
    public String a() {
        if (this.f10103b.a().isEmpty()) {
            return this.f10102a;
        }
        return this.f10102a + ' ' + a(this.f10103b.a());
    }

    private static String a(Set<e> set) {
        StringBuilder sb = new StringBuilder();
        Iterator<e> it = set.iterator();
        while (it.hasNext()) {
            e next = it.next();
            sb.append(next.a());
            sb.append('/');
            sb.append(next.b());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public static com.google.firebase.components.b<g> b() {
        return com.google.firebase.components.b.a(g.class).a(i.d(e.class)).a(new com.google.firebase.components.e() { // from class: com.google.firebase.g.-$$Lambda$b$YVVLUv3uOYAnixHnYelTACWotF0
            @Override // com.google.firebase.components.e
            public final Object create(com.google.firebase.components.c cVar) {
                return b.a(cVar);
            }
        }).c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ g a(com.google.firebase.components.c cVar) {
        return new b(cVar.b(e.class), c.b());
    }
}
