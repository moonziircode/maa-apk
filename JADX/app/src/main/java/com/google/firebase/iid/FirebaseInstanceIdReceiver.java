package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.d.a;
import com.google.android.gms.d.b;
import com.google.android.gms.j.l;
import com.google.android.gms.j.o;
import com.google.firebase.messaging.af;
import com.google.firebase.messaging.h;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class FirebaseInstanceIdReceiver extends b {
    @Override // com.google.android.gms.d.b
    protected final int a(Context context, a aVar) {
        try {
            return ((Integer) o.a((l) new h(context).a(aVar.a()))).intValue();
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to send message to service.", e);
            return 500;
        }
    }

    @Override // com.google.android.gms.d.b
    protected final void b(Context context, Bundle bundle) {
        Intent intentPutExtras = new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(bundle);
        if (af.d(intentPutExtras)) {
            af.b(intentPutExtras);
        }
    }
}
