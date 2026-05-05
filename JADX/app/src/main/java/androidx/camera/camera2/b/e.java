package androidx.camera.camera2.b;

import android.content.Context;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class e implements androidx.camera.a.a.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.camera.a.a.s f1517a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.camera.camera2.b.a.k f1519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<String> f1520d;
    private final Map<String, g> e = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.camera.a.a.r f1518b = new androidx.camera.a.a.r(1);

    public e(Context context, androidx.camera.a.a.s sVar, androidx.camera.a.m mVar) throws androidx.camera.a.ah {
        this.f1517a = sVar;
        this.f1519c = androidx.camera.camera2.b.a.k.a(context, sVar.b());
        this.f1520d = q.a(this, mVar);
    }

    @Override // androidx.camera.a.a.n
    public androidx.camera.a.a.p a(String str) throws androidx.camera.a.n {
        if (!this.f1520d.contains(str)) {
            throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
        }
        return new f(this.f1519c, str, b(str), this.f1518b, this.f1517a.a(), this.f1517a.b());
    }

    g b(String str) throws androidx.camera.a.n {
        try {
            g gVar = this.e.get(str);
            if (gVar != null) {
                return gVar;
            }
            g gVar2 = new g(str, this.f1519c.a(str));
            this.e.put(str, gVar2);
            return gVar2;
        } catch (androidx.camera.camera2.b.a.a e) {
            throw r.a(e);
        }
    }

    @Override // androidx.camera.a.a.n
    public Set<String> a() {
        return new LinkedHashSet(this.f1520d);
    }

    @Override // androidx.camera.a.a.n
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.camera.camera2.b.a.k c() {
        return this.f1519c;
    }
}
