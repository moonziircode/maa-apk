package androidx.camera.a;

import androidx.camera.a.a.ba;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class d extends ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ba f1214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f1215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1216c;

    d(ba baVar, long j, int i) {
        Objects.requireNonNull(baVar, "Null tagBundle");
        this.f1214a = baVar;
        this.f1215b = j;
        this.f1216c = i;
    }

    @Override // androidx.camera.a.ag, androidx.camera.a.ab
    public ba a() {
        return this.f1214a;
    }

    @Override // androidx.camera.a.ag, androidx.camera.a.ab
    public long b() {
        return this.f1215b;
    }

    @Override // androidx.camera.a.ag, androidx.camera.a.ab
    public int c() {
        return this.f1216c;
    }

    public String toString() {
        return "ImmutableImageInfo{tagBundle=" + this.f1214a + ", timestamp=" + this.f1215b + ", rotationDegrees=" + this.f1216c + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ag)) {
            return false;
        }
        ag agVar = (ag) obj;
        return this.f1214a.equals(agVar.a()) && this.f1215b == agVar.b() && this.f1216c == agVar.c();
    }

    public int hashCode() {
        int iHashCode = (this.f1214a.hashCode() ^ 1000003) * 1000003;
        long j = this.f1215b;
        return ((iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ this.f1216c;
    }
}
