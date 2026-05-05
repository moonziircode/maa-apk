package com.google.firebase.crashlytics.a.j;

/* JADX INFO: loaded from: classes.dex */
public class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d[] f10063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f10064c;

    public a(int i, d... dVarArr) {
        this.f10062a = i;
        this.f10063b = dVarArr;
        this.f10064c = new b(i);
    }

    @Override // com.google.firebase.crashlytics.a.j.d
    public StackTraceElement[] a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= this.f10062a) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArrA = stackTraceElementArr;
        for (d dVar : this.f10063b) {
            if (stackTraceElementArrA.length <= this.f10062a) {
                break;
            }
            stackTraceElementArrA = dVar.a(stackTraceElementArr);
        }
        return stackTraceElementArrA.length > this.f10062a ? this.f10064c.a(stackTraceElementArrA) : stackTraceElementArrA;
    }
}
