package com.google.mlkit.common.b;

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicReference<i> f10841b = new AtomicReference<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.firebase.components.g f10842a;

    private i() {
    }

    public static i a() {
        i iVar = f10841b.get();
        com.google.android.gms.common.internal.q.a(iVar != null, "MlKitContext has not been initialized");
        return iVar;
    }

    public static i a(Context context) {
        i iVar = new i();
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        com.google.firebase.components.g gVar = new com.google.firebase.components.g(com.google.android.gms.j.n.f7445a, com.google.firebase.components.d.a(context, MlKitComponentDiscoveryService.class).a(), (com.google.firebase.components.b<?>[]) new com.google.firebase.components.b[]{com.google.firebase.components.b.a(context, Context.class, new Class[0]), com.google.firebase.components.b.a(iVar, i.class, new Class[0])});
        iVar.f10842a = gVar;
        gVar.a(true);
        com.google.android.gms.common.internal.q.a(f10841b.getAndSet(iVar) == null, "MlKitContext is already initialized");
        return iVar;
    }

    public <T> T a(Class<T> cls) {
        com.google.android.gms.common.internal.q.a(f10841b.get() == this, "MlKitContext has been deleted");
        com.google.android.gms.common.internal.q.a(this.f10842a);
        return (T) this.f10842a.a(cls);
    }

    public Context b() {
        return (Context) a(Context.class);
    }
}
