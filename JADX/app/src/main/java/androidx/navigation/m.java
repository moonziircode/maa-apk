package androidx.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Intent f2839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p f2840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2841d;

    public m(Context context) {
        this.f2838a = context;
        if (context instanceof Activity) {
            this.f2839b = new Intent(context, context.getClass());
        } else {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            this.f2839b = launchIntentForPackage == null ? new Intent() : launchIntentForPackage;
        }
        this.f2839b.addFlags(268468224);
    }

    m(j jVar) {
        this(jVar.a());
        this.f2840c = jVar.f();
    }

    public m a(int i) {
        this.f2841d = i;
        if (this.f2840c != null) {
            b();
        }
        return this;
    }

    private void b() {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(this.f2840c);
        n nVar = null;
        while (!arrayDeque.isEmpty() && nVar == null) {
            n nVar2 = (n) arrayDeque.poll();
            if (nVar2.f() == this.f2841d) {
                nVar = nVar2;
            } else if (nVar2 instanceof p) {
                Iterator<n> it = ((p) nVar2).iterator();
                while (it.hasNext()) {
                    arrayDeque.add(it.next());
                }
            }
        }
        if (nVar == null) {
            throw new IllegalArgumentException("navigation destination " + n.a(this.f2838a, this.f2841d) + " is unknown to this NavController");
        }
        this.f2839b.putExtra("android-support-nav:controller:deepLinkIds", nVar.i());
    }

    public androidx.core.app.p a() {
        if (this.f2839b.getIntArrayExtra("android-support-nav:controller:deepLinkIds") == null) {
            if (this.f2840c == null) {
                throw new IllegalStateException("You must call setGraph() before constructing the deep link");
            }
            throw new IllegalStateException("You must call setDestination() before constructing the deep link");
        }
        androidx.core.app.p pVarB = androidx.core.app.p.a(this.f2838a).b(new Intent(this.f2839b));
        for (int i = 0; i < pVarB.a(); i++) {
            pVarB.a(i).putExtra("android-support-nav:controller:deepLinkIntent", this.f2839b);
        }
        return pVarB;
    }
}
