package androidx.camera.camera2.b.a.c;

import android.util.Size;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1422a;

    public c(String str) {
        this.f1422a = str;
    }

    public List<Size> a(int i) {
        androidx.camera.camera2.b.a.b.g gVar = (androidx.camera.camera2.b.a.b.g) androidx.camera.camera2.b.a.b.e.a(androidx.camera.camera2.b.a.b.g.class);
        if (gVar == null) {
            return new ArrayList();
        }
        return gVar.a(this.f1422a, i);
    }
}
