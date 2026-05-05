package androidx.camera.camera2.b;

import android.content.Context;
import android.media.CamcorderProfile;
import android.util.Size;
import androidx.camera.a.a.ay;
import androidx.camera.a.a.bc;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class k implements androidx.camera.a.a.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, ad> f1552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f1553b;

    public k(Context context, Object obj, Set<String> set) throws androidx.camera.a.n {
        this(context, new b() { // from class: androidx.camera.camera2.b.-$$Lambda$q-tZgOdJ2kzt8wk5QCvOjtWDGTw
            @Override // androidx.camera.camera2.b.b
            public final CamcorderProfile get(int i, int i2) {
                return CamcorderProfile.get(i, i2);
            }
        }, obj, set);
    }

    k(Context context, b bVar, Object obj, Set<String> set) throws androidx.camera.a.n {
        androidx.camera.camera2.b.a.k kVarA;
        this.f1552a = new HashMap();
        androidx.core.f.f.a(bVar);
        this.f1553b = bVar;
        if (obj instanceof androidx.camera.camera2.b.a.k) {
            kVarA = (androidx.camera.camera2.b.a.k) obj;
        } else {
            kVarA = androidx.camera.camera2.b.a.k.a(context);
        }
        a(context, kVarA, set);
    }

    private void a(Context context, androidx.camera.camera2.b.a.k kVar, Set<String> set) throws androidx.camera.a.n {
        androidx.core.f.f.a(context);
        for (String str : set) {
            this.f1552a.put(str, new ad(context, str, kVar, this.f1553b));
        }
    }

    @Override // androidx.camera.a.a.m
    public ay a(String str, int i, Size size) {
        ad adVar = this.f1552a.get(str);
        if (adVar != null) {
            return adVar.a(i, size);
        }
        return null;
    }

    @Override // androidx.camera.a.a.m
    public Map<bc<?>, Size> a(String str, List<ay> list, List<bc<?>> list2) {
        androidx.core.f.f.a(!list2.isEmpty(), (Object) "No new use cases to be bound.");
        ArrayList arrayList = new ArrayList(list);
        Iterator<bc<?>> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(a(str, it.next().d(), new Size(640, 480)));
        }
        ad adVar = this.f1552a.get(str);
        if (adVar == null) {
            throw new IllegalArgumentException("No such camera id in supported combination list: " + str);
        }
        if (!adVar.a(arrayList)) {
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + str + ".  May be attempting to bind too many use cases. Existing surfaces: " + list + " New configs: " + list2);
        }
        return adVar.a(list, list2);
    }
}
