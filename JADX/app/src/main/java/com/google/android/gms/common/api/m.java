package com.google.android.gms.common.api;

/* JADX INFO: loaded from: classes.dex */
public final class m extends UnsupportedOperationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.d f5064a;

    public m(com.google.android.gms.common.d dVar) {
        this.f5064a = dVar;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        String strValueOf = String.valueOf(this.f5064a);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 8);
        sb.append("Missing ");
        sb.append(strValueOf);
        return sb.toString();
    }
}
