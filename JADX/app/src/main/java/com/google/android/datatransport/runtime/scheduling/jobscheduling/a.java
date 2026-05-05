package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Base64;
import com.google.android.datatransport.runtime.m;

/* JADX INFO: loaded from: classes.dex */
public class a implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.scheduling.a.c f4820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AlarmManager f4821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f4822d;
    private final com.google.android.datatransport.runtime.e.a e;

    public a(Context context, com.google.android.datatransport.runtime.scheduling.a.c cVar, com.google.android.datatransport.runtime.e.a aVar, e eVar) {
        this(context, cVar, (AlarmManager) context.getSystemService("alarm"), aVar, eVar);
    }

    a(Context context, com.google.android.datatransport.runtime.scheduling.a.c cVar, AlarmManager alarmManager, com.google.android.datatransport.runtime.e.a aVar, e eVar) {
        this.f4819a = context;
        this.f4820b = cVar;
        this.f4821c = alarmManager;
        this.e = aVar;
        this.f4822d = eVar;
    }

    boolean a(Intent intent) {
        return PendingIntent.getBroadcast(this.f4819a, 0, intent, 536870912) != null;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.j
    public void a(m mVar, int i) {
        a(mVar, i, false);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.j
    public void a(m mVar, int i, boolean z) {
        Uri.Builder builder = new Uri.Builder();
        builder.appendQueryParameter("backendName", mVar.a());
        builder.appendQueryParameter("priority", String.valueOf(com.google.android.datatransport.runtime.f.a.a(mVar.c())));
        if (mVar.b() != null) {
            builder.appendQueryParameter("extras", Base64.encodeToString(mVar.b(), 0));
        }
        Intent intent = new Intent(this.f4819a, (Class<?>) AlarmManagerSchedulerBroadcastReceiver.class);
        intent.setData(builder.build());
        intent.putExtra("attemptNumber", i);
        if (!z && a(intent)) {
            com.google.android.datatransport.runtime.b.a.a("AlarmManagerScheduler", "Upload for context %s is already scheduled. Returning...", mVar);
            return;
        }
        long jA = this.f4820b.a(mVar);
        long jA2 = this.f4822d.a(mVar.c(), jA, i);
        com.google.android.datatransport.runtime.b.a.a("AlarmManagerScheduler", "Scheduling upload for context %s in %dms(Backend next call timestamp %d). Attempt %d", mVar, Long.valueOf(jA2), Long.valueOf(jA), Integer.valueOf(i));
        this.f4821c.set(3, this.e.a() + jA2, PendingIntent.getBroadcast(this.f4819a, 0, intent, 0));
    }
}
