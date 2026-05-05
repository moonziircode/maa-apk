package com.google.firebase.perf.session.gauges;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.google.firebase.perf.e.f;
import com.google.firebase.perf.e.j;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.firebase.perf.c.a f10543a = com.google.firebase.perf.c.a.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runtime f10544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ActivityManager f10545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ActivityManager.MemoryInfo f10546d;
    private final String e;
    private final Context f;

    b(Context context) {
        this(Runtime.getRuntime(), context);
    }

    b(Runtime runtime, Context context) {
        this.f10544b = runtime;
        this.f = context;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        this.f10545c = activityManager;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        this.f10546d = memoryInfo;
        activityManager.getMemoryInfo(memoryInfo);
        this.e = e();
    }

    public String a() {
        return this.e;
    }

    public int b() {
        return j.a(f.BYTES.a(this.f10544b.maxMemory()));
    }

    public int c() {
        return j.a(f.MEGABYTES.a(this.f10545c.getMemoryClass()));
    }

    public int d() {
        if (Build.VERSION.SDK_INT >= 16) {
            return j.a(f.BYTES.a(this.f10546d.totalMem));
        }
        return a("/proc/meminfo");
    }

    int a(String str) {
        BufferedReader bufferedReader;
        String line;
        try {
            bufferedReader = new BufferedReader(new FileReader(str));
        } catch (IOException e) {
            f10543a.c("Unable to read '" + str + "' file: " + e.getMessage());
        } catch (NumberFormatException e2) {
            f10543a.c("Unable to parse '" + str + "' file: " + e2.getMessage());
        }
        do {
            try {
                line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return 0;
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } while (!line.startsWith("MemTotal"));
        Matcher matcher = Pattern.compile("\\d+").matcher(line);
        int i = matcher.find() ? Integer.parseInt(matcher.group()) : 0;
        bufferedReader.close();
        return i;
    }

    private String e() {
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = this.f10545c.getRunningAppProcesses();
        if (runningAppProcesses != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
        }
        return this.f.getPackageName();
    }
}
