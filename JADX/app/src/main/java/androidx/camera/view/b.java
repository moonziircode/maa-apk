package androidx.camera.view;

import android.util.Rational;
import androidx.camera.a.am;
import androidx.camera.a.av;
import androidx.camera.a.ax;
import androidx.camera.a.z;
import androidx.lifecycle.p;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
final class b {
    private static final Rational e = new Rational(16, 9);
    private static final Rational f = new Rational(4, 3);
    private static final Rational g = new Rational(9, 16);
    private static final Rational h = new Rational(3, 4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    androidx.camera.a.g f1639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    am f1640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    p f1641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    androidx.camera.lifecycle.b f1642d;
    private z i;
    private ax j;

    void a() {
        if (this.f1641c != null && this.f1642d != null) {
            ArrayList arrayList = new ArrayList();
            z zVar = this.i;
            if (zVar != null && this.f1642d.a(zVar)) {
                arrayList.add(this.i);
            }
            ax axVar = this.j;
            if (axVar != null && this.f1642d.a(axVar)) {
                arrayList.add(this.j);
            }
            am amVar = this.f1640b;
            if (amVar != null && this.f1642d.a(amVar)) {
                arrayList.add(this.f1640b);
            }
            if (!arrayList.isEmpty()) {
                this.f1642d.a((av[]) arrayList.toArray(new av[0]));
            }
            am amVar2 = this.f1640b;
            if (amVar2 != null) {
                amVar2.a((am.c) null);
            }
        }
        this.f1639a = null;
        this.f1641c = null;
    }
}
