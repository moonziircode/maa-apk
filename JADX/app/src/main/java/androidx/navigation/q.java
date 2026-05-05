package androidx.navigation;

import android.os.Bundle;
import androidx.navigation.w;

/* JADX INFO: loaded from: classes.dex */
@w.b(a = "navigation")
public class q extends w<p> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f2855a;

    @Override // androidx.navigation.w
    public boolean b() {
        return true;
    }

    public q(x xVar) {
        this.f2855a = xVar;
    }

    @Override // androidx.navigation.w
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public p c() {
        return new p(this);
    }

    @Override // androidx.navigation.w
    public n a(p pVar, Bundle bundle, t tVar, w.a aVar) {
        int iA = pVar.a();
        if (iA == 0) {
            throw new IllegalStateException("no start destination defined via app:startDestination for " + pVar.g());
        }
        n nVarA = pVar.a(iA, false);
        if (nVarA == null) {
            throw new IllegalArgumentException("navigation destination " + pVar.b() + " is not a direct child of this NavGraph");
        }
        return this.f2855a.a(nVarA.h()).a(nVarA, nVarA.a(bundle), tVar, aVar);
    }
}
