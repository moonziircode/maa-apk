package androidx.activity;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CopyOnWriteArrayList<a> f122b = new CopyOnWriteArrayList<>();

    public abstract void c();

    public c(boolean z) {
        this.f121a = z;
    }

    public final void a(boolean z) {
        this.f121a = z;
    }

    public final boolean a() {
        return this.f121a;
    }

    public final void b() {
        Iterator<a> it = this.f122b.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    void a(a aVar) {
        this.f122b.add(aVar);
    }

    void b(a aVar) {
        this.f122b.remove(aVar);
    }
}
