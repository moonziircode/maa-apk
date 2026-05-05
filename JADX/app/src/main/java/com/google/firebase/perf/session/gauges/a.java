package com.google.firebase.perf.session.gauges;

import android.os.Build;
import android.os.Process;
import android.system.Os;
import android.system.OsConstants;
import com.google.firebase.perf.e.g;
import com.google.firebase.perf.f.h;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.perf.c.a f10539b = com.google.firebase.perf.c.a.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f10540c = TimeUnit.SECONDS.toMicros(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static a f10541d = null;
    private ScheduledFuture h = null;
    private long i = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentLinkedQueue<h> f10542a = new ConcurrentLinkedQueue<>();
    private final ScheduledExecutorService e = Executors.newSingleThreadScheduledExecutor();
    private final String f = "/proc/" + Integer.toString(Process.myPid()) + "/stat";
    private final long g = c();

    public static boolean a(long j) {
        return j <= 0;
    }

    private a() {
    }

    public static a a() {
        if (f10541d == null) {
            f10541d = new a();
        }
        return f10541d;
    }

    public void a(long j, g gVar) {
        long j2 = this.g;
        if (j2 == -1 || j2 == 0 || a(j)) {
            return;
        }
        if (this.h == null) {
            b(j, gVar);
        } else if (this.i != j) {
            b();
            b(j, gVar);
        }
    }

    public void b() {
        ScheduledFuture scheduledFuture = this.h;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(false);
        this.h = null;
        this.i = -1L;
    }

    public void a(g gVar) {
        b(gVar);
    }

    private synchronized void b(long j, final g gVar) {
        this.i = j;
        try {
            this.h = this.e.scheduleAtFixedRate(new Runnable() { // from class: com.google.firebase.perf.session.gauges.-$$Lambda$a$Ypf3g1dIg_HFYslhsxTPbMpPcg8
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.e(gVar);
                }
            }, 0L, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            f10539b.c("Unable to start collecting Cpu Metrics: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(g gVar) {
        h hVarC = c(gVar);
        if (hVarC != null) {
            this.f10542a.add(hVarC);
        }
    }

    private synchronized void b(final g gVar) {
        try {
            this.e.schedule(new Runnable() { // from class: com.google.firebase.perf.session.gauges.-$$Lambda$a$NFTxkoxg3aZzC5j2VUelr5G35ls
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.d(gVar);
                }
            }, 0L, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            f10539b.c("Unable to collect Cpu Metric: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(g gVar) {
        h hVarC = c(gVar);
        if (hVarC != null) {
            this.f10542a.add(hVarC);
        }
    }

    private h c(g gVar) {
        if (gVar == null) {
            return null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(this.f));
            try {
                long jD = gVar.d();
                String[] strArrSplit = bufferedReader.readLine().split(" ");
                h hVarN = h.a().a(jD).c(b(Long.parseLong(strArrSplit[14]) + Long.parseLong(strArrSplit[16]))).b(b(Long.parseLong(strArrSplit[13]) + Long.parseLong(strArrSplit[15]))).q();
                bufferedReader.close();
                return hVarN;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            f10539b.c("Unable to read 'proc/[pid]/stat' file: " + e.getMessage());
            return null;
        } catch (ArrayIndexOutOfBoundsException e2) {
            e = e2;
            f10539b.c("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        } catch (NullPointerException e3) {
            e = e3;
            f10539b.c("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        } catch (NumberFormatException e4) {
            e = e4;
            f10539b.c("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        }
    }

    private long c() {
        if (Build.VERSION.SDK_INT >= 21) {
            return Os.sysconf(OsConstants._SC_CLK_TCK);
        }
        return -1L;
    }

    private long b(long j) {
        return Math.round((j / this.g) * f10540c);
    }
}
