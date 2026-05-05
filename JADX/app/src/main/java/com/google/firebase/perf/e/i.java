package com.google.firebase.perf.e;

import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes2.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final URL f10446a;

    public i(URL url) {
        this.f10446a = url;
    }

    public URLConnection a() throws IOException {
        return this.f10446a.openConnection();
    }

    public String toString() {
        return this.f10446a.toString();
    }
}
