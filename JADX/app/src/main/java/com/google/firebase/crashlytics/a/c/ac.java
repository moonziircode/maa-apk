package com.google.firebase.crashlytics.a.c;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f9652a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w f9653b = new w(64, 1024);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w f9654c = new w(64, 8192);

    public Map<String, String> a() {
        return this.f9653b.a();
    }

    public void a(String str, String str2) {
        this.f9653b.a(str, str2);
    }

    public void a(Map<String, String> map) {
        this.f9653b.a(map);
    }

    public Map<String, String> b() {
        return this.f9654c.a();
    }
}
