package androidx.lifecycle;

import androidx.lifecycle.i;

/* JADX INFO: loaded from: classes.dex */
class FullLifecycleObserverAdapter implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f2634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f2635b;

    FullLifecycleObserverAdapter(e eVar, m mVar) {
        this.f2634a = eVar;
        this.f2635b = mVar;
    }

    /* JADX INFO: renamed from: androidx.lifecycle.FullLifecycleObserverAdapter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2636a;

        static {
            int[] iArr = new int[i.a.values().length];
            f2636a = iArr;
            try {
                iArr[i.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2636a[i.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2636a[i.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2636a[i.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2636a[i.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2636a[i.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2636a[i.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @Override // androidx.lifecycle.m
    public void a(p pVar, i.a aVar) {
        switch (AnonymousClass1.f2636a[aVar.ordinal()]) {
            case 1:
                this.f2634a.a(pVar);
                break;
            case 2:
                this.f2634a.b(pVar);
                break;
            case 3:
                this.f2634a.c(pVar);
                break;
            case 4:
                this.f2634a.d(pVar);
                break;
            case 5:
                this.f2634a.e(pVar);
                break;
            case 6:
                this.f2634a.f(pVar);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        m mVar = this.f2635b;
        if (mVar != null) {
            mVar.a(pVar, aVar);
        }
    }
}
