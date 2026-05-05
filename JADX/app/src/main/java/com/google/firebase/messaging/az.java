package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.firebase.messaging.bc;

/* JADX INFO: loaded from: classes.dex */
class az extends Binder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f10291a;

    interface a {
        com.google.android.gms.j.l<Void> a(Intent intent);
    }

    az(a aVar) {
        this.f10291a = aVar;
    }

    void a(final bc.a aVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        this.f10291a.a(aVar.f10299a).a(ba.f10293a, new com.google.android.gms.j.f(aVar) { // from class: com.google.firebase.messaging.bb

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final bc.a f10294a;

            {
                this.f10294a = aVar;
            }

            @Override // com.google.android.gms.j.f
            public void onComplete(com.google.android.gms.j.l lVar) {
                this.f10294a.b();
            }
        });
    }
}
