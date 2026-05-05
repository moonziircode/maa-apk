package com.google.firebase.crashlytics.a.g;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10027a;

    public c(Context context) {
        this.f10027a = context;
    }

    @Override // com.google.firebase.crashlytics.a.g.b
    public File a() {
        return a(new File(this.f10027a.getFilesDir(), ".com.google.firebase.crashlytics"));
    }

    @Override // com.google.firebase.crashlytics.a.g.b
    public String b() {
        return new File(this.f10027a.getFilesDir(), ".com.google.firebase.crashlytics").getPath();
    }

    File a(File file) {
        if (file != null) {
            if (file.exists() || file.mkdirs()) {
                return file;
            }
            com.google.firebase.crashlytics.a.c.a().d("Couldn't create file");
            return null;
        }
        com.google.firebase.crashlytics.a.c.a().d("Null File");
        return null;
    }
}
