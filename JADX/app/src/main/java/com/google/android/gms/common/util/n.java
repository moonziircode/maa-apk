package com.google.android.gms.common.util;

import android.os.Process;
import android.os.StrictMode;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f5245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f5246b;

    public static String a() {
        if (f5245a == null) {
            if (f5246b == 0) {
                f5246b = Process.myPid();
            }
            f5245a = a(f5246b);
        }
        return f5245a;
    }

    private static String a(int i) throws Throwable {
        Throwable th;
        BufferedReader bufferedReaderA;
        String strTrim = null;
        if (i <= 0) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder(25);
            sb.append("/proc/");
            sb.append(i);
            sb.append("/cmdline");
            bufferedReaderA = a(sb.toString());
        } catch (IOException unused) {
            bufferedReaderA = null;
        } catch (Throwable th2) {
            th = th2;
            bufferedReaderA = null;
        }
        try {
            strTrim = ((String) com.google.android.gms.common.internal.q.a(bufferedReaderA.readLine())).trim();
            l.a(bufferedReaderA);
        } catch (IOException unused2) {
            l.a(bufferedReaderA);
        } catch (Throwable th3) {
            th = th3;
            l.a(bufferedReaderA);
            throw th;
        }
        return strTrim;
    }

    private static BufferedReader a(String str) throws IOException {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return new BufferedReader(new FileReader(str));
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }
}
