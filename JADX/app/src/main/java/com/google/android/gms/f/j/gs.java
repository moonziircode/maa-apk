package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
final class gs<T> extends gu<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final gs<Object> f5989a = new gs<>();

    private gs() {
    }

    @Override // com.google.android.gms.f.j.gu
    public final T a() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // com.google.android.gms.f.j.gu
    public final boolean b() {
        return false;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return 2040732332;
    }

    public final String toString() {
        return "Optional.absent()";
    }
}
