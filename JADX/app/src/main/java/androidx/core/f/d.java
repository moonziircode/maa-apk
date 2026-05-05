package androidx.core.f;

/* JADX INFO: loaded from: classes.dex */
public class d<F, S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f2032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f2033b;

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return c.a(dVar.f2032a, this.f2032a) && c.a(dVar.f2033b, this.f2033b);
    }

    public int hashCode() {
        F f = this.f2032a;
        int iHashCode = f == null ? 0 : f.hashCode();
        S s = this.f2033b;
        return iHashCode ^ (s != null ? s.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + String.valueOf(this.f2032a) + " " + String.valueOf(this.f2033b) + "}";
    }
}
