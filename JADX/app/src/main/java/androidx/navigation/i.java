package androidx.navigation;

import android.os.Bundle;
import androidx.lifecycle.ai;
import androidx.lifecycle.aj;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
final class i implements aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final UUID f2823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f2824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bundle f2825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private k f2826d;

    i(n nVar, Bundle bundle, k kVar) {
        this(UUID.randomUUID(), nVar, bundle, kVar);
    }

    i(UUID uuid, n nVar, Bundle bundle, k kVar) {
        this.f2823a = uuid;
        this.f2824b = nVar;
        this.f2825c = bundle;
        this.f2826d = kVar;
    }

    public n a() {
        return this.f2824b;
    }

    public Bundle b() {
        return this.f2825c;
    }

    void a(k kVar) {
        this.f2826d = kVar;
    }

    @Override // androidx.lifecycle.aj
    public ai getViewModelStore() {
        return this.f2826d.b(this.f2823a);
    }
}
