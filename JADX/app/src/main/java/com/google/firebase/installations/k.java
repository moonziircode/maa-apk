package com.google.firebase.installations;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f10178a = TimeUnit.HOURS.toSeconds(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f10179b = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static k f10180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.installations.d.a f10181d;

    private k(com.google.firebase.installations.d.a aVar) {
        this.f10181d = aVar;
    }

    public static k a() {
        return a(com.google.firebase.installations.d.b.b());
    }

    public static k a(com.google.firebase.installations.d.a aVar) {
        if (f10180c == null) {
            f10180c = new k(aVar);
        }
        return f10180c;
    }

    public boolean a(com.google.firebase.installations.b.d dVar) {
        return TextUtils.isEmpty(dVar.c()) || dVar.f() + dVar.e() < b() + f10178a;
    }

    public long b() {
        return TimeUnit.MILLISECONDS.toSeconds(c());
    }

    public long c() {
        return this.f10181d.a();
    }

    static boolean a(String str) {
        return str.contains(":");
    }

    static boolean b(String str) {
        return f10179b.matcher(str).matches();
    }

    public long d() {
        return (long) (Math.random() * 1000.0d);
    }
}
