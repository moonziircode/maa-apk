package com.google.firebase.crashlytics.a.d;

import com.google.firebase.crashlytics.a.c.g;
import com.google.firebase.crashlytics.a.d.c;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
class d implements com.google.firebase.crashlytics.a.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Charset f9783a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f9784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f9786d;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f9790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f9791b;

        a(byte[] bArr, int i) {
            this.f9790a = bArr;
            this.f9791b = i;
        }
    }

    d(File file, int i) {
        this.f9784b = file;
        this.f9785c = i;
    }

    @Override // com.google.firebase.crashlytics.a.d.a
    public void a(long j, String str) {
        f();
        b(j, str);
    }

    @Override // com.google.firebase.crashlytics.a.d.a
    public byte[] a() {
        a aVarE = e();
        if (aVarE == null) {
            return null;
        }
        byte[] bArr = new byte[aVarE.f9791b];
        System.arraycopy(aVarE.f9790a, 0, bArr, 0, aVarE.f9791b);
        return bArr;
    }

    @Override // com.google.firebase.crashlytics.a.d.a
    public String b() {
        byte[] bArrA = a();
        if (bArrA != null) {
            return new String(bArrA, f9783a);
        }
        return null;
    }

    private a e() {
        if (!this.f9784b.exists()) {
            return null;
        }
        f();
        c cVar = this.f9786d;
        if (cVar == null) {
            return null;
        }
        final int[] iArr = {0};
        final byte[] bArr = new byte[cVar.a()];
        try {
            this.f9786d.a(new c.InterfaceC0202c() { // from class: com.google.firebase.crashlytics.a.d.d.1
                @Override // com.google.firebase.crashlytics.a.d.c.InterfaceC0202c
                public void a(InputStream inputStream, int i) throws IOException {
                    try {
                        inputStream.read(bArr, iArr[0], i);
                        int[] iArr2 = iArr;
                        iArr2[0] = iArr2[0] + i;
                    } finally {
                        inputStream.close();
                    }
                }
            });
        } catch (IOException e) {
            com.google.firebase.crashlytics.a.c.a().e("A problem occurred while reading the Crashlytics log file.", e);
        }
        return new a(bArr, iArr[0]);
    }

    @Override // com.google.firebase.crashlytics.a.d.a
    public void c() {
        g.a(this.f9786d, "There was a problem closing the Crashlytics log file.");
        this.f9786d = null;
    }

    @Override // com.google.firebase.crashlytics.a.d.a
    public void d() {
        c();
        this.f9784b.delete();
    }

    private void f() {
        if (this.f9786d == null) {
            try {
                this.f9786d = new c(this.f9784b);
            } catch (IOException e) {
                com.google.firebase.crashlytics.a.c.a().e("Could not open log file: " + this.f9784b, e);
            }
        }
    }

    private void b(long j, String str) {
        if (this.f9786d == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            int i = this.f9785c / 4;
            if (str.length() > i) {
                str = "..." + str.substring(str.length() - i);
            }
            this.f9786d.a(String.format(Locale.US, "%d %s%n", Long.valueOf(j), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(f9783a));
            while (!this.f9786d.b() && this.f9786d.a() > this.f9785c) {
                this.f9786d.c();
            }
        } catch (IOException e) {
            com.google.firebase.crashlytics.a.c.a().e("There was a problem writing to the Crashlytics log.", e);
        }
    }
}
