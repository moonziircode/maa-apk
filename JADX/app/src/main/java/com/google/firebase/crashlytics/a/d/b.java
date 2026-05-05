package com.google.firebase.crashlytics.a.d;

import android.content.Context;
import com.google.firebase.crashlytics.a.c.g;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C0201b f9766a = new C0201b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f9767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f9768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.firebase.crashlytics.a.d.a f9769d;

    public interface a {
        File a();
    }

    public b(Context context, a aVar) {
        this(context, aVar, null);
    }

    public b(Context context, a aVar, String str) {
        this.f9767b = context;
        this.f9768c = aVar;
        this.f9769d = f9766a;
        a(str);
    }

    public final void a(String str) {
        this.f9769d.c();
        this.f9769d = f9766a;
        if (str == null) {
            return;
        }
        if (!g.a(this.f9767b, "com.crashlytics.CollectCustomLogs", true)) {
            com.google.firebase.crashlytics.a.c.a().a("Preferences requested no custom logs. Aborting log file creation.");
        } else {
            a(b(str), 65536);
        }
    }

    public void a(long j, String str) {
        this.f9769d.a(j, str);
    }

    public byte[] a() {
        return this.f9769d.a();
    }

    public String b() {
        return this.f9769d.b();
    }

    public void c() {
        this.f9769d.d();
    }

    void a(File file, int i) {
        this.f9769d = new d(file, i);
    }

    private File b(String str) {
        return new File(this.f9768c.a(), "crashlytics-userlog-" + str + ".temp");
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.a.d.b$b, reason: collision with other inner class name */
    private static final class C0201b implements com.google.firebase.crashlytics.a.d.a {
        @Override // com.google.firebase.crashlytics.a.d.a
        public void a(long j, String str) {
        }

        @Override // com.google.firebase.crashlytics.a.d.a
        public byte[] a() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.a.d.a
        public String b() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.a.d.a
        public void c() {
        }

        @Override // com.google.firebase.crashlytics.a.d.a
        public void d() {
        }

        private C0201b() {
        }
    }
}
