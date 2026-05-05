package com.google.firebase.crashlytics.a.c;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.google.firebase.crashlytics.a.e.aa;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f9729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, Integer> f9730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f9731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t f9732d;
    private final a e;
    private final com.google.firebase.crashlytics.a.j.d f;

    static {
        HashMap map = new HashMap();
        f9730b = map;
        map.put("armeabi", 5);
        map.put("armeabi-v7a", 6);
        map.put("arm64-v8a", 9);
        map.put("x86", 0);
        map.put("x86_64", 1);
        f9729a = String.format(Locale.US, "Crashlytics Android SDK/%s", "18.2.1");
    }

    public l(Context context, t tVar, a aVar, com.google.firebase.crashlytics.a.j.d dVar) {
        this.f9731c = context;
        this.f9732d = tVar;
        this.e = aVar;
        this.f = dVar;
    }

    public com.google.firebase.crashlytics.a.e.aa a(String str, long j) {
        return a().a(b(str, j)).a();
    }

    public aa.e.d a(Throwable th, Thread thread, String str, long j, int i, int i2, boolean z) {
        int i3 = this.f9731c.getResources().getConfiguration().orientation;
        return aa.e.d.g().a(str).a(j).a(a(i3, new com.google.firebase.crashlytics.a.j.e(th, this.f), thread, i, i2, z)).a(a(i3)).a();
    }

    public aa.e.d a(aa.a aVar) {
        int i = this.f9731c.getResources().getConfiguration().orientation;
        return aa.e.d.g().a("anr").a(aVar.g()).a(a(i, aVar)).a(a(i)).a();
    }

    private aa.b a() {
        return com.google.firebase.crashlytics.a.e.aa.j().a("18.2.1").b(this.e.f9644a).c(this.f9732d.a()).d(this.e.e).e(this.e.f).a(4);
    }

    private aa.e b(String str, long j) {
        return aa.e.m().a(j).b(str).a(f9729a).a(b()).a(c()).a(d()).a(3).a();
    }

    private aa.e.a b() {
        aa.e.a.AbstractC0206a abstractC0206aD = aa.e.a.h().a(this.f9732d.c()).b(this.e.e).c(this.e.f).d(this.f9732d.a());
        String strA = this.e.g.a();
        if (strA != null) {
            abstractC0206aD.e("Unity").f(strA);
        }
        return abstractC0206aD.a();
    }

    private aa.e.AbstractC0219e c() {
        return aa.e.AbstractC0219e.e().a(3).a(Build.VERSION.RELEASE).b(Build.VERSION.CODENAME).a(g.e(this.f9731c)).a();
    }

    private aa.e.c d() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        int iH = h();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jB = g.b();
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        boolean zD = g.d(this.f9731c);
        int iF = g.f(this.f9731c);
        String str = Build.MANUFACTURER;
        return aa.e.c.j().a(iH).a(Build.MODEL).b(iAvailableProcessors).a(jB).b(blockCount).a(zD).c(iF).b(str).c(Build.PRODUCT).a();
    }

    private aa.e.d.a a(int i, com.google.firebase.crashlytics.a.j.e eVar, Thread thread, int i2, int i3, boolean z) {
        Boolean boolValueOf;
        ActivityManager.RunningAppProcessInfo runningAppProcessInfoA = g.a(this.e.f9647d, this.f9731c);
        if (runningAppProcessInfoA != null) {
            boolValueOf = Boolean.valueOf(runningAppProcessInfoA.importance != 100);
        } else {
            boolValueOf = null;
        }
        return aa.e.d.a.g().a(boolValueOf).a(i).a(a(eVar, thread, i2, i3, z)).a();
    }

    private aa.e.d.a a(int i, aa.a aVar) {
        return aa.e.d.a.g().a(Boolean.valueOf(aVar.d() != 100)).a(i).a(b(aVar)).a();
    }

    private aa.e.d.c a(int i) {
        d dVarA = d.a(this.f9731c);
        Float fA = dVarA.a();
        Double dValueOf = fA != null ? Double.valueOf(fA.doubleValue()) : null;
        int iB = dVarA.b();
        boolean zC = g.c(this.f9731c);
        return aa.e.d.c.g().a(dValueOf).a(iB).a(zC).b(i).a(g.b() - g.b(this.f9731c)).b(g.b(Environment.getDataDirectory().getPath())).a();
    }

    private aa.e.d.a.b a(com.google.firebase.crashlytics.a.j.e eVar, Thread thread, int i, int i2, boolean z) {
        return aa.e.d.a.b.f().a(a(eVar, thread, i, z)).a(a(eVar, i, i2)).a(g()).b(e()).a();
    }

    private aa.e.d.a.b b(aa.a aVar) {
        return aa.e.d.a.b.f().a(aVar).a(g()).b(e()).a();
    }

    private com.google.firebase.crashlytics.a.e.ab<aa.e.d.a.b.AbstractC0214e> a(com.google.firebase.crashlytics.a.j.e eVar, Thread thread, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(a(thread, eVar.f10069c, i));
        if (z) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    arrayList.add(a(key, this.f.a(entry.getValue())));
                }
            }
        }
        return com.google.firebase.crashlytics.a.e.ab.a(arrayList);
    }

    private aa.e.d.a.b.AbstractC0214e a(Thread thread, StackTraceElement[] stackTraceElementArr) {
        return a(thread, stackTraceElementArr, 0);
    }

    private aa.e.d.a.b.AbstractC0214e a(Thread thread, StackTraceElement[] stackTraceElementArr, int i) {
        return aa.e.d.a.b.AbstractC0214e.d().a(thread.getName()).a(i).a(com.google.firebase.crashlytics.a.e.ab.a(a(stackTraceElementArr, i))).a();
    }

    private com.google.firebase.crashlytics.a.e.ab<aa.e.d.a.b.AbstractC0214e.AbstractC0216b> a(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            arrayList.add(a(stackTraceElement, aa.e.d.a.b.AbstractC0214e.AbstractC0216b.f().a(i)));
        }
        return com.google.firebase.crashlytics.a.e.ab.a(arrayList);
    }

    private aa.e.d.a.b.c a(com.google.firebase.crashlytics.a.j.e eVar, int i, int i2) {
        return a(eVar, i, i2, 0);
    }

    private aa.e.d.a.b.c a(com.google.firebase.crashlytics.a.j.e eVar, int i, int i2, int i3) {
        String str = eVar.f10068b;
        String str2 = eVar.f10067a;
        int i4 = 0;
        StackTraceElement[] stackTraceElementArr = eVar.f10069c != null ? eVar.f10069c : new StackTraceElement[0];
        com.google.firebase.crashlytics.a.j.e eVar2 = eVar.f10070d;
        if (i3 >= i2) {
            com.google.firebase.crashlytics.a.j.e eVar3 = eVar2;
            while (eVar3 != null) {
                eVar3 = eVar3.f10070d;
                i4++;
            }
        }
        aa.e.d.a.b.c.AbstractC0211a abstractC0211aA = aa.e.d.a.b.c.f().a(str).b(str2).a(com.google.firebase.crashlytics.a.e.ab.a(a(stackTraceElementArr, i))).a(i4);
        if (eVar2 != null && i4 == 0) {
            abstractC0211aA.a(a(eVar2, i, i2, i3 + 1));
        }
        return abstractC0211aA.a();
    }

    private aa.e.d.a.b.AbstractC0214e.AbstractC0216b a(StackTraceElement stackTraceElement, aa.e.d.a.b.AbstractC0214e.AbstractC0216b.AbstractC0217a abstractC0217a) {
        long lineNumber = 0;
        long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
        String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
        String fileName = stackTraceElement.getFileName();
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            lineNumber = stackTraceElement.getLineNumber();
        }
        return abstractC0217a.a(jMax).a(str).b(fileName).b(lineNumber).a();
    }

    private com.google.firebase.crashlytics.a.e.ab<aa.e.d.a.b.AbstractC0208a> e() {
        return com.google.firebase.crashlytics.a.e.ab.a(f());
    }

    private aa.e.d.a.b.AbstractC0208a f() {
        return aa.e.d.a.b.AbstractC0208a.e().a(0L).b(0L).a(this.e.f9647d).b(this.e.f9645b).a();
    }

    private aa.e.d.a.b.AbstractC0212d g() {
        return aa.e.d.a.b.AbstractC0212d.d().a("0").b("0").a(0L).a();
    }

    private static int h() {
        Integer num;
        String str = Build.CPU_ABI;
        if (TextUtils.isEmpty(str) || (num = f9730b.get(str.toLowerCase(Locale.US))) == null) {
            return 7;
        }
        return num.intValue();
    }
}
