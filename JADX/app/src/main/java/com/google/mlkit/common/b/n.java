package com.google.mlkit.common.b;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.firebase.components.b<?> f10852a = com.google.firebase.components.b.a(n.class).a(com.google.firebase.components.i.c(i.class)).a(com.google.firebase.components.i.c(Context.class)).a(ab.f10826a).c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f10853b;

    private n(Context context) {
        this.f10853b = context;
    }

    static final /* synthetic */ n a(com.google.firebase.components.c cVar) {
        return new n((Context) cVar.a(Context.class));
    }

    private final SharedPreferences b() {
        return this.f10853b.getSharedPreferences("com.google.mlkit.internal", 0);
    }

    public synchronized String a() {
        String string = b().getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        b().edit().putString("ml_sdk_instance_id", string2).apply();
        return string2;
    }
}
