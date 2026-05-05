package com.google.firebase.crashlytics.a.c;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.crashlytics.a.g.b f9728b;

    public k(String str, com.google.firebase.crashlytics.a.g.b bVar) {
        this.f9727a = str;
        this.f9728b = bVar;
    }

    public boolean a() {
        try {
            return d().createNewFile();
        } catch (IOException e) {
            com.google.firebase.crashlytics.a.c.a().e("Error creating marker: " + this.f9727a, e);
            return false;
        }
    }

    public boolean b() {
        return d().exists();
    }

    public boolean c() {
        return d().delete();
    }

    private File d() {
        return new File(this.f9728b.a(), this.f9727a);
    }
}
