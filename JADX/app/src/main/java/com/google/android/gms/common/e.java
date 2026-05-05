package com.google.android.gms.common;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import androidx.core.app.k;
import com.google.android.gms.b.a;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public class e extends f {
    private String e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f5095c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final e f5096d = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f5094a = f.f5100b;

    public static e a() {
        return f5096d;
    }

    private class a extends com.google.android.gms.f.c.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f5097a;

        public a(Context context) {
            super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
            this.f5097a = context.getApplicationContext();
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what == 1) {
                int iA = e.this.a(this.f5097a);
                if (e.this.a(iA)) {
                    e.this.a(this.f5097a, iA);
                    return;
                }
                return;
            }
            int i = message.what;
            StringBuilder sb = new StringBuilder(50);
            sb.append("Don't know how to handle this message: ");
            sb.append(i);
            Log.w("GoogleApiAvailability", sb.toString());
        }
    }

    public Dialog a(Activity activity, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        return a(activity, i, com.google.android.gms.common.internal.u.a(activity, a(activity, i, "d"), i2), onCancelListener);
    }

    public final boolean a(Activity activity, com.google.android.gms.common.api.internal.h hVar, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogA = a(activity, i, com.google.android.gms.common.internal.u.a(hVar, a(activity, i, "d"), 2), onCancelListener);
        if (dialogA == null) {
            return false;
        }
        a(activity, dialogA, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public boolean b(Activity activity, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogA = a(activity, i, i2, onCancelListener);
        if (dialogA == null) {
            return false;
        }
        a(activity, dialogA, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public void a(Context context, int i) {
        a(context, i, (String) null, a(context, i, 0, "n"));
    }

    private final void a(Context context, int i, String str, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i), null), new IllegalArgumentException());
        if (i == 18) {
            b(context);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strB = com.google.android.gms.common.internal.v.b(context, i);
        String strD = com.google.android.gms.common.internal.v.d(context, i);
        Resources resources = context.getResources();
        NotificationManager notificationManager = (NotificationManager) com.google.android.gms.common.internal.q.a(context.getSystemService("notification"));
        k.e eVarA = new k.e(context).d(true).c(true).a((CharSequence) strB).a(new k.c().a(strD));
        if (com.google.android.gms.common.util.j.a(context)) {
            com.google.android.gms.common.internal.q.a(com.google.android.gms.common.util.m.e());
            eVarA.a(context.getApplicationInfo().icon).d(2);
            if (com.google.android.gms.common.util.j.b(context)) {
                eVarA.a(a.C0123a.f4905a, resources.getString(a.b.o), pendingIntent);
            } else {
                eVarA.a(pendingIntent);
            }
        } else {
            eVarA.a(R.drawable.stat_sys_warning).c(resources.getString(a.b.h)).a(System.currentTimeMillis()).a(pendingIntent).b(strD);
        }
        if (com.google.android.gms.common.util.m.h()) {
            com.google.android.gms.common.internal.q.a(com.google.android.gms.common.util.m.h());
            String strC = c();
            if (strC == null) {
                strC = "com.google.android.gms.availability";
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String strA = com.google.android.gms.common.internal.v.a(context);
                if (notificationChannel == null) {
                    notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", strA, 4));
                } else if (!strA.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(strA);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
            eVarA.a(strC);
        }
        Notification notificationB = eVarA.b();
        if (i == 1 || i == 2 || i == 3) {
            i2 = 10436;
            j.f5209c.set(false);
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, notificationB);
    }

    public final boolean a(Context context, b bVar, int i) {
        PendingIntent pendingIntentA = a(context, bVar);
        if (pendingIntentA == null) {
            return false;
        }
        a(context, bVar.c(), (String) null, GoogleApiActivity.a(context, pendingIntentA, i));
        return true;
    }

    public static Dialog a(Activity activity, DialogInterface.OnCancelListener onCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleLarge);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(progressBar);
        builder.setMessage(com.google.android.gms.common.internal.v.c(activity, 18));
        builder.setPositiveButton(BuildConfig.FLAVOR, (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = builder.create();
        a(activity, alertDialogCreate, "GooglePlayServicesUpdatingDialog", onCancelListener);
        return alertDialogCreate;
    }

    public final com.google.android.gms.common.api.internal.z a(Context context, com.google.android.gms.common.api.internal.ab abVar) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        com.google.android.gms.common.api.internal.z zVar = new com.google.android.gms.common.api.internal.z(abVar);
        context.registerReceiver(zVar, intentFilter);
        zVar.a(context);
        if (a(context, "com.google.android.gms")) {
            return zVar;
        }
        abVar.a();
        zVar.a();
        return null;
    }

    private final String c() {
        String str;
        synchronized (f5095c) {
            str = this.e;
        }
        return str;
    }

    @Override // com.google.android.gms.common.f
    public int a(Context context) {
        return super.a(context);
    }

    @Override // com.google.android.gms.common.f
    public int b(Context context, int i) {
        return super.b(context, i);
    }

    @Override // com.google.android.gms.common.f
    public final boolean a(int i) {
        return super.a(i);
    }

    @Override // com.google.android.gms.common.f
    public Intent a(Context context, int i, String str) {
        return super.a(context, i, str);
    }

    @Override // com.google.android.gms.common.f
    public PendingIntent a(Context context, int i, int i2) {
        return super.a(context, i, i2);
    }

    public PendingIntent a(Context context, b bVar) {
        if (bVar.a()) {
            return bVar.d();
        }
        return a(context, bVar.c(), 0);
    }

    @Override // com.google.android.gms.common.f
    public final String b(int i) {
        return super.b(i);
    }

    static Dialog a(Context context, int i, com.google.android.gms.common.internal.u uVar, DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(com.google.android.gms.common.internal.v.c(context, i));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String strE = com.google.android.gms.common.internal.v.e(context, i);
        if (strE != null) {
            builder.setPositiveButton(strE, uVar);
        }
        String strA = com.google.android.gms.common.internal.v.a(context, i);
        if (strA != null) {
            builder.setTitle(strA);
        }
        Log.w("GoogleApiAvailability", String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", Integer.valueOf(i)), new IllegalArgumentException());
        return builder.create();
    }

    static void a(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        if (activity instanceof androidx.fragment.app.f) {
            m.a(dialog, onCancelListener).a(((androidx.fragment.app.f) activity).getSupportFragmentManager(), str);
        } else {
            c.a(dialog, onCancelListener).show(activity.getFragmentManager(), str);
        }
    }

    final void b(Context context) {
        new a(context).sendEmptyMessageDelayed(1, 120000L);
    }
}
