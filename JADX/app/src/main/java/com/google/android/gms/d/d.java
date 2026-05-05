package com.google.android.gms.d;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.d.e;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f5271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static PendingIntent f5272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Executor f5273c = ad.f5268a;
    private final Context e;
    private final v f;
    private final ScheduledExecutorService g;
    private Messenger i;
    private e j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.b.g<String, com.google.android.gms.j.m<Bundle>> f5274d = new androidx.b.g<>();
    private Messenger h = new Messenger(new ac(this, Looper.getMainLooper()));

    public d(Context context) {
        this.e = context;
        this.f = new v(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.g = scheduledThreadPoolExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Message message) {
        if (message != null && (message.obj instanceof Intent)) {
            Intent intent = (Intent) message.obj;
            intent.setExtrasClassLoader(new e.a());
            if (intent.hasExtra("google.messenger")) {
                Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                if (parcelableExtra instanceof e) {
                    this.j = (e) parcelableExtra;
                }
                if (parcelableExtra instanceof Messenger) {
                    this.i = (Messenger) parcelableExtra;
                }
            }
            Intent intent2 = (Intent) message.obj;
            String action = intent2.getAction();
            if (!"com.google.android.c2dm.intent.REGISTRATION".equals(action)) {
                if (Log.isLoggable("Rpc", 3)) {
                    String strValueOf = String.valueOf(action);
                    Log.d("Rpc", strValueOf.length() != 0 ? "Unexpected response action: ".concat(strValueOf) : new String("Unexpected response action: "));
                    return;
                }
                return;
            }
            String stringExtra = intent2.getStringExtra("registration_id");
            if (stringExtra == null) {
                stringExtra = intent2.getStringExtra("unregistered");
            }
            if (stringExtra == null) {
                String stringExtra2 = intent2.getStringExtra("error");
                if (stringExtra2 == null) {
                    String strValueOf2 = String.valueOf(intent2.getExtras());
                    StringBuilder sb = new StringBuilder(String.valueOf(strValueOf2).length() + 49);
                    sb.append("Unexpected response, no error or registration id ");
                    sb.append(strValueOf2);
                    Log.w("Rpc", sb.toString());
                    return;
                }
                if (Log.isLoggable("Rpc", 3)) {
                    String strValueOf3 = String.valueOf(stringExtra2);
                    Log.d("Rpc", strValueOf3.length() != 0 ? "Received InstanceID error ".concat(strValueOf3) : new String("Received InstanceID error "));
                }
                if (stringExtra2.startsWith("|")) {
                    String[] strArrSplit = stringExtra2.split("\\|");
                    if (strArrSplit.length <= 2 || !"ID".equals(strArrSplit[1])) {
                        String strValueOf4 = String.valueOf(stringExtra2);
                        Log.w("Rpc", strValueOf4.length() != 0 ? "Unexpected structured response ".concat(strValueOf4) : new String("Unexpected structured response "));
                        return;
                    }
                    String str = strArrSplit[2];
                    String strSubstring = strArrSplit[3];
                    if (strSubstring.startsWith(":")) {
                        strSubstring = strSubstring.substring(1);
                    }
                    a(str, intent2.putExtra("error", strSubstring).getExtras());
                    return;
                }
                synchronized (this.f5274d) {
                    for (int i = 0; i < this.f5274d.size(); i++) {
                        a(this.f5274d.b(i), intent2.getExtras());
                    }
                }
                return;
            }
            Matcher matcher = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)").matcher(stringExtra);
            if (!matcher.matches()) {
                if (Log.isLoggable("Rpc", 3)) {
                    String strValueOf5 = String.valueOf(stringExtra);
                    Log.d("Rpc", strValueOf5.length() != 0 ? "Unexpected response string: ".concat(strValueOf5) : new String("Unexpected response string: "));
                    return;
                }
                return;
            }
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                Bundle extras = intent2.getExtras();
                extras.putString("registration_id", strGroup2);
                a(strGroup, extras);
                return;
            }
            return;
        }
        Log.w("Rpc", "Dropping invalid message");
    }

    private static synchronized void a(Context context, Intent intent) {
        if (f5272b == null) {
            Intent intent2 = new Intent();
            intent2.setPackage("com.google.example.invalidpackage");
            f5272b = PendingIntent.getBroadcast(context, 0, intent2, 0);
        }
        intent.putExtra("app", f5272b);
    }

    private final void a(String str, Bundle bundle) {
        synchronized (this.f5274d) {
            com.google.android.gms.j.m<Bundle> mVarRemove = this.f5274d.remove(str);
            if (mVarRemove == null) {
                String strValueOf = String.valueOf(str);
                Log.w("Rpc", strValueOf.length() != 0 ? "Missing callback for ".concat(strValueOf) : new String("Missing callback for "));
            } else {
                mVarRemove.a(bundle);
            }
        }
    }

    public com.google.android.gms.j.l<Bundle> a(final Bundle bundle) {
        if (this.f.b() >= 12000000) {
            return i.a(this.e).b(1, bundle).a(f5273c, x.f5307a);
        }
        if (!(this.f.a() != 0)) {
            return com.google.android.gms.j.o.a((Exception) new IOException("MISSING_INSTANCEID_SERVICE"));
        }
        return d(bundle).b(f5273c, new com.google.android.gms.j.c(this, bundle) { // from class: com.google.android.gms.d.z

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final d f5309a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Bundle f5310b;

            {
                this.f5309a = this;
                this.f5310b = bundle;
            }

            @Override // com.google.android.gms.j.c
            public final Object then(com.google.android.gms.j.l lVar) {
                return this.f5309a.a(this.f5310b, lVar);
            }
        });
    }

    private static boolean c(Bundle bundle) {
        return bundle != null && bundle.containsKey("google.messenger");
    }

    private static synchronized String a() {
        int i;
        i = f5271a;
        f5271a = i + 1;
        return Integer.toString(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final com.google.android.gms.j.l<android.os.Bundle> d(android.os.Bundle r9) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.d.d.d(android.os.Bundle):com.google.android.gms.j.l");
    }

    final /* synthetic */ void a(String str, ScheduledFuture scheduledFuture, com.google.android.gms.j.l lVar) {
        synchronized (this.f5274d) {
            this.f5274d.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    static final /* synthetic */ void a(com.google.android.gms.j.m mVar) {
        if (mVar.b((Exception) new IOException("TIMEOUT"))) {
            Log.w("Rpc", "No response");
        }
    }

    final /* synthetic */ com.google.android.gms.j.l a(Bundle bundle, com.google.android.gms.j.l lVar) throws Exception {
        return (lVar.b() && c((Bundle) lVar.d())) ? d(bundle).a(f5273c, aa.f5263a) : lVar;
    }

    static final /* synthetic */ com.google.android.gms.j.l b(Bundle bundle) throws Exception {
        if (c(bundle)) {
            return com.google.android.gms.j.o.a((Object) null);
        }
        return com.google.android.gms.j.o.a(bundle);
    }

    static final /* synthetic */ Bundle a(com.google.android.gms.j.l lVar) throws Exception {
        if (lVar.b()) {
            return (Bundle) lVar.d();
        }
        if (Log.isLoggable("Rpc", 3)) {
            String strValueOf = String.valueOf(lVar.e());
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 22);
            sb.append("Error making request: ");
            sb.append(strValueOf);
            Log.d("Rpc", sb.toString());
        }
        throw new IOException("SERVICE_NOT_AVAILABLE", lVar.e());
    }
}
