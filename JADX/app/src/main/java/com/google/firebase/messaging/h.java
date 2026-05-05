package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import net.sqlcipher.database.SQLiteDatabase;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f10317a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static bc f10318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f10319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f10320d = i.f10321a;

    public h(Context context) {
        this.f10319c = context;
    }

    static final /* synthetic */ com.google.android.gms.j.l a(Context context, Intent intent, com.google.android.gms.j.l lVar) throws Exception {
        return (com.google.android.gms.common.util.m.h() && ((Integer) lVar.d()).intValue() == 402) ? c(context, intent).a(n.f10328a, o.f10329a) : lVar;
    }

    private static bc a(Context context, String str) {
        bc bcVar;
        synchronized (f10317a) {
            if (f10318b == null) {
                f10318b = new bc(context, "com.google.firebase.MESSAGING_EVENT");
            }
            bcVar = f10318b;
        }
        return bcVar;
    }

    static final /* synthetic */ Integer a(com.google.android.gms.j.l lVar) throws Exception {
        return -1;
    }

    static final /* synthetic */ Integer b(com.google.android.gms.j.l lVar) throws Exception {
        return 403;
    }

    private static com.google.android.gms.j.l<Integer> c(Context context, Intent intent) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        return a(context, "com.google.firebase.MESSAGING_EVENT").a(intent).a(l.f10326a, m.f10327a);
    }

    public com.google.android.gms.j.l<Integer> a(final Context context, final Intent intent) {
        boolean z = false;
        if (com.google.android.gms.common.util.m.h() && context.getApplicationInfo().targetSdkVersion >= 26) {
            z = true;
        }
        return (z && (intent.getFlags() & SQLiteDatabase.CREATE_IF_NECESSARY) == 0) ? c(context, intent) : com.google.android.gms.j.o.a(this.f10320d, new Callable(context, intent) { // from class: com.google.firebase.messaging.j

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Context f10322a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Intent f10323b;

            {
                this.f10322a = context;
                this.f10323b = intent;
            }

            @Override // java.util.concurrent.Callable
            public Object call() {
                return Integer.valueOf(ao.a().a(this.f10322a, this.f10323b));
            }
        }).b(this.f10320d, new com.google.android.gms.j.c(context, intent) { // from class: com.google.firebase.messaging.k

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Context f10324a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Intent f10325b;

            {
                this.f10324a = context;
                this.f10325b = intent;
            }

            @Override // com.google.android.gms.j.c
            public Object then(com.google.android.gms.j.l lVar) {
                return h.a(this.f10324a, this.f10325b, lVar);
            }
        });
    }

    public com.google.android.gms.j.l<Integer> a(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return a(this.f10319c, intent);
    }
}
