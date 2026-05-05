package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
final class gw<T> extends gu<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f5990a;

    gw(T t) {
        this.f5990a = t;
    }

    @Override // com.google.android.gms.f.j.gu
    public final T a() {
        return this.f5990a;
    }

    @Override // com.google.android.gms.f.j.gu
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gw) {
            return this.f5990a.equals(((gw) obj).f5990a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5990a.hashCode() + 1502476572;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f5990a);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 13);
        sb.append("Optional.of(");
        sb.append(strValueOf);
        sb.append(")");
        return sb.toString();
    }
}
