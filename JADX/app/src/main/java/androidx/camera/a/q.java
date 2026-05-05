package androidx.camera.a;

import androidx.camera.a.a.x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class q {
    static androidx.camera.a.a.u a() {
        return a(new x.a());
    }

    static androidx.camera.a.a.u a(androidx.camera.a.a.x... xVarArr) {
        return new a(Arrays.asList(xVarArr));
    }

    static androidx.camera.a.a.u a(List<androidx.camera.a.a.x> list) {
        return new a(list);
    }

    static final class a implements androidx.camera.a.a.u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<androidx.camera.a.a.x> f1247a;

        a(List<androidx.camera.a.a.x> list) {
            if (list != null && !list.isEmpty()) {
                this.f1247a = Collections.unmodifiableList(new ArrayList(list));
                return;
            }
            throw new IllegalArgumentException("Cannot set an empty CaptureStage list.");
        }

        @Override // androidx.camera.a.a.u
        public List<androidx.camera.a.a.x> a() {
            return this.f1247a;
        }
    }
}
