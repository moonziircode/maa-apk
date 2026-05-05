package com.google.firebase.crashlytics.a.c;

import com.google.firebase.crashlytics.a.e.aa;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes.dex */
class e implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f9664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f9666c;

    e(String str, String str2, byte[] bArr) {
        this.f9665b = str;
        this.f9666c = str2;
        this.f9664a = bArr;
    }

    @Override // com.google.firebase.crashlytics.a.c.y
    public String a() {
        return this.f9666c;
    }

    @Override // com.google.firebase.crashlytics.a.c.y
    public InputStream b() {
        if (d()) {
            return null;
        }
        return new ByteArrayInputStream(this.f9664a);
    }

    @Override // com.google.firebase.crashlytics.a.c.y
    public aa.d.b c() {
        byte[] bArrE = e();
        if (bArrE == null) {
            return null;
        }
        return aa.d.b.c().a(bArrE).a(this.f9665b).a();
    }

    private boolean d() {
        byte[] bArr = this.f9664a;
        return bArr == null || bArr.length == 0;
    }

    private byte[] e() {
        if (d()) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(this.f9664a);
                    gZIPOutputStream.finish();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    gZIPOutputStream.close();
                    byteArrayOutputStream.close();
                    return byteArray;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }
}
