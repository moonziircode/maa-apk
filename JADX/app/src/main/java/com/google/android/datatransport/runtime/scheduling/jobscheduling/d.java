package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.m;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.zip.Adler32;

/* JADX INFO: loaded from: classes.dex */
public class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.scheduling.a.c f4832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f4833c;

    public d(Context context, com.google.android.datatransport.runtime.scheduling.a.c cVar, e eVar) {
        this.f4831a = context;
        this.f4832b = cVar;
        this.f4833c = eVar;
    }

    int a(m mVar) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f4831a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(mVar.a().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(com.google.android.datatransport.runtime.f.a.a(mVar.c())).array());
        if (mVar.b() != null) {
            adler32.update(mVar.b());
        }
        return (int) adler32.getValue();
    }

    private boolean a(JobScheduler jobScheduler, int i, int i2) {
        for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
            int i3 = jobInfo.getExtras().getInt("attemptNumber");
            if (jobInfo.getId() == i) {
                return i3 >= i2;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.j
    public void a(m mVar, int i) {
        a(mVar, i, false);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.j
    public void a(m mVar, int i, boolean z) {
        ComponentName componentName = new ComponentName(this.f4831a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f4831a.getSystemService("jobscheduler");
        int iA = a(mVar);
        if (!z && a(jobScheduler, iA, i)) {
            com.google.android.datatransport.runtime.b.a.a("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", mVar);
            return;
        }
        long jA = this.f4832b.a(mVar);
        JobInfo.Builder builderA = this.f4833c.a(new JobInfo.Builder(iA, componentName), mVar.c(), jA, i);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i);
        persistableBundle.putString("backendName", mVar.a());
        persistableBundle.putInt("priority", com.google.android.datatransport.runtime.f.a.a(mVar.c()));
        if (mVar.b() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(mVar.b(), 0));
        }
        builderA.setExtras(persistableBundle);
        com.google.android.datatransport.runtime.b.a.a("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", mVar, Integer.valueOf(iA), Long.valueOf(this.f4833c.a(mVar.c(), jA, i)), Long.valueOf(jA), Integer.valueOf(i));
        jobScheduler.schedule(builderA.build());
    }
}
