package com.bumptech.glide.load.a.a;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
class a {
    a() {
    }

    public boolean a(File file) {
        return file.exists();
    }

    public long b(File file) {
        return file.length();
    }

    public File a(String str) {
        return new File(str);
    }
}
