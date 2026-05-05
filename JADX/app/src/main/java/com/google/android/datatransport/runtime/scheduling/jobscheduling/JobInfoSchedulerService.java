package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import com.google.android.datatransport.runtime.m;
import com.google.android.datatransport.runtime.q;

/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(final JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        q.a(getApplicationContext());
        m.a aVarA = m.d().a(string).a(com.google.android.datatransport.runtime.f.a.a(i));
        if (string2 != null) {
            aVarA.a(Base64.decode(string2, 0));
        }
        q.a().b().a(aVarA.a(), i2, new Runnable() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.-$$Lambda$JobInfoSchedulerService$R5GhxY8VaedNWyN-FgtzjoI0GiA
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(jobParameters);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(JobParameters jobParameters) {
        jobFinished(jobParameters, false);
    }
}
