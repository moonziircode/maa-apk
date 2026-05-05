package com.google.android.gms.d;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f5269a = com.google.android.gms.f.e.a.a().a(new com.google.android.gms.common.util.a.a("firebase-iid-executor"), com.google.android.gms.f.e.f.f5715a);

    protected abstract int a(Context context, a aVar);

    protected void a(Context context, Bundle bundle) {
    }

    protected void b(Context context, Bundle bundle) {
    }

    protected Executor a() {
        return this.f5269a;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(final Context context, final Intent intent) {
        if (intent == null) {
            return;
        }
        final boolean zIsOrderedBroadcast = isOrderedBroadcast();
        final BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
        a().execute(new Runnable(this, intent, context, zIsOrderedBroadcast, pendingResultGoAsync) { // from class: com.google.android.gms.d.h

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final b f5277a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Intent f5278b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final Context f5279c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final boolean f5280d;
            private final BroadcastReceiver.PendingResult e;

            {
                this.f5277a = this;
                this.f5278b = intent;
                this.f5279c = context;
                this.f5280d = zIsOrderedBroadcast;
                this.e = pendingResultGoAsync;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f5277a.a(this.f5278b, this.f5279c, this.f5280d, this.e);
            }
        });
    }

    private final int a(Context context, Intent intent) {
        PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra("pending_intent");
        if (pendingIntent != null) {
            try {
                pendingIntent.send();
            } catch (PendingIntent.CanceledException unused) {
                Log.e("CloudMessagingReceiver", "Notification pending intent canceled");
            }
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            extras.remove("pending_intent");
        } else {
            extras = new Bundle();
        }
        if ("com.google.firebase.messaging.NOTIFICATION_OPEN".equals(intent.getAction())) {
            a(context, extras);
            return -1;
        }
        if ("com.google.firebase.messaging.NOTIFICATION_DISMISS".equals(intent.getAction())) {
            b(context, extras);
            return -1;
        }
        Log.e("CloudMessagingReceiver", "Unknown notification action");
        return 500;
    }

    private final int b(Context context, Intent intent) {
        com.google.android.gms.j.l<Void> lVarA;
        if (intent.getExtras() == null) {
            return 500;
        }
        String stringExtra = intent.getStringExtra("google.message_id");
        if (TextUtils.isEmpty(stringExtra)) {
            lVarA = com.google.android.gms.j.o.a((Object) null);
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("google.message_id", stringExtra);
            lVarA = i.a(context).a(2, bundle);
        }
        int iA = a(context, new a(intent));
        try {
            com.google.android.gms.j.o.a(lVarA, TimeUnit.SECONDS.toMillis(1L), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            String strValueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 20);
            sb.append("Message ack failed: ");
            sb.append(strValueOf);
            Log.w("CloudMessagingReceiver", sb.toString());
        }
        return iA;
    }

    final /* synthetic */ void a(Intent intent, Context context, boolean z, BroadcastReceiver.PendingResult pendingResult) {
        int iB;
        try {
            Parcelable parcelableExtra = intent.getParcelableExtra("wrapped_intent");
            Intent intent2 = parcelableExtra instanceof Intent ? (Intent) parcelableExtra : null;
            if (intent2 != null) {
                iB = a(context, intent2);
            } else {
                iB = b(context, intent);
            }
            if (z) {
                pendingResult.setResultCode(iB);
            }
        } finally {
            pendingResult.finish();
        }
    }
}
