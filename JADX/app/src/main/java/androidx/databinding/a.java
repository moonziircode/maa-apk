package androidx.databinding;

import androidx.databinding.g;

/* JADX INFO: loaded from: classes.dex */
public class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient k f2219a;

    @Override // androidx.databinding.g
    public void a(g.a aVar) {
        synchronized (this) {
            if (this.f2219a == null) {
                this.f2219a = new k();
            }
        }
        this.f2219a.a(aVar);
    }

    @Override // androidx.databinding.g
    public void b(g.a aVar) {
        synchronized (this) {
            k kVar = this.f2219a;
            if (kVar == null) {
                return;
            }
            kVar.b(aVar);
        }
    }

    public void a(int i) {
        synchronized (this) {
            k kVar = this.f2219a;
            if (kVar == null) {
                return;
            }
            kVar.a(this, i, null);
        }
    }
}
