package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.g.aa;
import androidx.core.g.ab;
import androidx.core.g.z;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    aa f363b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Interpolator f365d;
    private boolean e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f364c = -1;
    private final ab f = new ab() { // from class: androidx.appcompat.view.h.1

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f367b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f368c = 0;

        @Override // androidx.core.g.ab, androidx.core.g.aa
        public void a(View view) {
            if (this.f367b) {
                return;
            }
            this.f367b = true;
            if (h.this.f363b != null) {
                h.this.f363b.a(null);
            }
        }

        void a() {
            this.f368c = 0;
            this.f367b = false;
            h.this.b();
        }

        @Override // androidx.core.g.ab, androidx.core.g.aa
        public void b(View view) {
            int i = this.f368c + 1;
            this.f368c = i;
            if (i == h.this.f362a.size()) {
                if (h.this.f363b != null) {
                    h.this.f363b.b(null);
                }
                a();
            }
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayList<z> f362a = new ArrayList<>();

    public h a(z zVar) {
        if (!this.e) {
            this.f362a.add(zVar);
        }
        return this;
    }

    public h a(z zVar, z zVar2) {
        this.f362a.add(zVar);
        zVar2.b(zVar.a());
        this.f362a.add(zVar2);
        return this;
    }

    public void a() {
        if (this.e) {
            return;
        }
        for (z zVar : this.f362a) {
            long j = this.f364c;
            if (j >= 0) {
                zVar.a(j);
            }
            Interpolator interpolator = this.f365d;
            if (interpolator != null) {
                zVar.a(interpolator);
            }
            if (this.f363b != null) {
                zVar.a(this.f);
            }
            zVar.c();
        }
        this.e = true;
    }

    void b() {
        this.e = false;
    }

    public void c() {
        if (this.e) {
            Iterator<z> it = this.f362a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.e = false;
        }
    }

    public h a(long j) {
        if (!this.e) {
            this.f364c = j;
        }
        return this;
    }

    public h a(Interpolator interpolator) {
        if (!this.e) {
            this.f365d = interpolator;
        }
        return this;
    }

    public h a(aa aaVar) {
        if (!this.e) {
            this.f363b = aaVar;
        }
        return this;
    }
}
