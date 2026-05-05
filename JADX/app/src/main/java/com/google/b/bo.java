package com.google.b;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class bo extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f9009a;

    public bo(ar arVar) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f9009a = null;
    }

    public ab a() {
        return new ab(getMessage());
    }
}
