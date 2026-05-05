package com.google.firebase.crashlytics.a.c;

/* JADX INFO: loaded from: classes.dex */
public enum q {
    DEVELOPER(1),
    USER_SIDELOAD(2),
    TEST_DISTRIBUTION(3),
    APP_STORE(4);

    private final int e;

    q(int i) {
        this.e = i;
    }

    public int a() {
        return this.e;
    }

    @Override // java.lang.Enum
    public String toString() {
        return Integer.toString(this.e);
    }

    public static q a(String str) {
        return str != null ? APP_STORE : DEVELOPER;
    }
}
