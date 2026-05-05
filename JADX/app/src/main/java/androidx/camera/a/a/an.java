package androidx.camera.a.a;

import android.util.ArrayMap;
import androidx.camera.a.a.y;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class an extends aq implements am {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final y.c f970c = y.c.OPTIONAL;

    private an(TreeMap<y.a<?>, Map<y.c, Object>> treeMap) {
        super(treeMap);
    }

    public static an a() {
        return new an(new TreeMap(f971a));
    }

    public static an a(y yVar) {
        TreeMap treeMap = new TreeMap(f971a);
        for (y.a<?> aVar : yVar.c()) {
            Set<y.c> setD = yVar.d(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (y.c cVar : setD) {
                arrayMap.put(cVar, yVar.a((y.a) aVar, cVar));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new an(treeMap);
    }

    public <ValueT> ValueT e(y.a<ValueT> aVar) {
        return (ValueT) this.f973b.remove(aVar);
    }

    @Override // androidx.camera.a.a.am
    public <ValueT> void b(y.a<ValueT> aVar, ValueT valuet) {
        a(aVar, f970c, valuet);
    }

    @Override // androidx.camera.a.a.am
    public <ValueT> void a(y.a<ValueT> aVar, y.c cVar, ValueT valuet) {
        Map<y.c, Object> map = this.f973b.get(aVar);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            this.f973b.put(aVar, arrayMap);
            arrayMap.put(cVar, valuet);
            return;
        }
        y.c cVar2 = (y.c) Collections.min(map.keySet());
        if (!map.get(cVar2).equals(valuet) && y.CC.a(cVar2, cVar)) {
            throw new IllegalArgumentException("Option values conflicts: " + aVar.a() + ", existing value (" + cVar2 + ")=" + map.get(cVar2) + ", conflicting (" + cVar + ")=" + valuet);
        }
        map.put(cVar, valuet);
    }
}
