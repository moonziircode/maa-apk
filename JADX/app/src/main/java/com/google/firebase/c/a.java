package com.google.firebase.c;

/* JADX INFO: loaded from: classes.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<T> f9581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f9582b;

    public Class<T> a() {
        return this.f9581a;
    }

    public T b() {
        return this.f9582b;
    }

    public String toString() {
        return String.format("Event{type: %s, payload: %s}", this.f9581a, this.f9582b);
    }
}
