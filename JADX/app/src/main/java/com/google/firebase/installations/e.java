package com.google.firebase.installations;

/* JADX INFO: loaded from: classes.dex */
public class e extends com.google.firebase.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f10168a;

    public enum a {
        BAD_CONFIG,
        UNAVAILABLE,
        TOO_MANY_REQUESTS
    }

    public e(a aVar) {
        this.f10168a = aVar;
    }

    public e(String str, a aVar) {
        super(str);
        this.f10168a = aVar;
    }
}
