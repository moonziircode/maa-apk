package com.google.firebase.messaging;

import android.util.Log;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f10241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, com.google.android.gms.j.l<String>> f10242b = new androidx.b.a();

    interface a {
        com.google.android.gms.j.l<String> a();
    }

    al(Executor executor) {
        this.f10241a = executor;
    }

    final /* synthetic */ com.google.android.gms.j.l a(String str, com.google.android.gms.j.l lVar) throws Exception {
        synchronized (this) {
            this.f10242b.remove(str);
        }
        return lVar;
    }

    synchronized com.google.android.gms.j.l<String> a(final String str, a aVar) {
        com.google.android.gms.j.l<String> lVar = this.f10242b.get(str);
        if (lVar != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                String strValueOf = String.valueOf(str);
                Log.d("FirebaseMessaging", strValueOf.length() != 0 ? "Joining ongoing request for: ".concat(strValueOf) : new String("Joining ongoing request for: "));
            }
            return lVar;
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            String strValueOf2 = String.valueOf(str);
            Log.d("FirebaseMessaging", strValueOf2.length() != 0 ? "Making new request for: ".concat(strValueOf2) : new String("Making new request for: "));
        }
        com.google.android.gms.j.l lVarB = aVar.a().b(this.f10241a, new com.google.android.gms.j.c(this, str) { // from class: com.google.firebase.messaging.am

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final al f10243a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f10244b;

            {
                this.f10243a = this;
                this.f10244b = str;
            }

            @Override // com.google.android.gms.j.c
            public Object then(com.google.android.gms.j.l lVar2) throws Exception {
                this.f10243a.a(this.f10244b, lVar2);
                return lVar2;
            }
        });
        this.f10242b.put(str, (com.google.android.gms.j.l<String>) lVarB);
        return lVarB;
    }
}
