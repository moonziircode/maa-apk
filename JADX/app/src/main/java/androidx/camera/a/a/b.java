package androidx.camera.a.a;

import androidx.camera.a.a.y;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class b<T> extends y.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<T> f1001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f1002c;

    b(String str, Class<T> cls, Object obj) {
        Objects.requireNonNull(str, "Null id");
        this.f1000a = str;
        Objects.requireNonNull(cls, "Null valueClass");
        this.f1001b = cls;
        this.f1002c = obj;
    }

    @Override // androidx.camera.a.a.y.a
    public String a() {
        return this.f1000a;
    }

    @Override // androidx.camera.a.a.y.a
    public Class<T> b() {
        return this.f1001b;
    }

    @Override // androidx.camera.a.a.y.a
    public Object c() {
        return this.f1002c;
    }

    public String toString() {
        return "Option{id=" + this.f1000a + ", valueClass=" + this.f1001b + ", token=" + this.f1002c + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y.a)) {
            return false;
        }
        y.a aVar = (y.a) obj;
        if (this.f1000a.equals(aVar.a()) && this.f1001b.equals(aVar.b())) {
            Object obj2 = this.f1002c;
            if (obj2 == null) {
                if (aVar.c() == null) {
                    return true;
                }
            } else if (obj2.equals(aVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f1000a.hashCode() ^ 1000003) * 1000003) ^ this.f1001b.hashCode()) * 1000003;
        Object obj = this.f1002c;
        return iHashCode ^ (obj == null ? 0 : obj.hashCode());
    }
}
