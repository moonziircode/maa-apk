package androidx.activity.a;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<b> f115a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Context f116b;

    public Context a() {
        return this.f116b;
    }

    public void a(b bVar) {
        if (this.f116b != null) {
            bVar.a(this.f116b);
        }
        this.f115a.add(bVar);
    }

    public void b(b bVar) {
        this.f115a.remove(bVar);
    }

    public void a(Context context) {
        this.f116b = context;
        Iterator<b> it = this.f115a.iterator();
        while (it.hasNext()) {
            it.next().a(context);
        }
    }

    public void b() {
        this.f116b = null;
    }
}
