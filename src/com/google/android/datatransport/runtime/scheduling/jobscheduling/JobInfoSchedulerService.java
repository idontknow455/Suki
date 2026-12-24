package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import java.util.concurrent.Executor;
import p000.HJNK3PWbq;
import support.RunnableTask_7d166c;
import p000.jQytd8o;
import support.SupportAdikda_6280bb;
import p000.nq7dCf;
import p000.qiHTQ;
import support.SupportEtxmi_ab47e1;

/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        HJNK3PWbq.whjgU(getApplicationContext());
        SupportAdikda_6280bb lv1VarF6rOkeW = nq7dCf.f6rOkeW();
        lv1VarF6rOkeW.Nz1TwXGk(string);
        lv1VarF6rOkeW.ETXmI = qiHTQ.whjgU(i);
        if (string2 != null) {
            lv1VarF6rOkeW.QVd7WzeM = Base64.decode(string2, 0);
        }
        SupportEtxmi_ab47e1 ujaf4f = HJNK3PWbq.f6rOkeW().ul9uLJUM;
        ((Executor) ujaf4f.LyrUgTu).execute(new jQytd8o(ujaf4f, lv1VarF6rOkeW.pCMOplmOO(), i2, new RunnableTask_7d166c(this, 13, jobParameters)));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
