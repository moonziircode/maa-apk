package com.google.android.gms.f.j;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ii {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final ii f6037a = new ii(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f6038b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile ii f6039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile ii f6040d;
    private final Map<ih, iu<?, ?>> e;

    ii() {
        this.e = new HashMap();
    }

    public static ii a() {
        ii iiVar = f6039c;
        if (iiVar == null) {
            synchronized (ii.class) {
                iiVar = f6039c;
                if (iiVar == null) {
                    iiVar = f6037a;
                    f6039c = iiVar;
                }
            }
        }
        return iiVar;
    }

    public final <ContainingType extends kf> iu<ContainingType, ?> a(ContainingType containingtype, int i) {
        return (iu) this.e.get(new ih(containingtype, i));
    }

    ii(boolean z) {
        this.e = Collections.emptyMap();
    }

    public static ii b() {
        ii iiVar = f6040d;
        if (iiVar != null) {
            return iiVar;
        }
        synchronized (ii.class) {
            ii iiVar2 = f6040d;
            if (iiVar2 != null) {
                return iiVar2;
            }
            ii iiVarA = iq.a(ii.class);
            f6040d = iiVarA;
            return iiVarA;
        }
    }
}
