package androidx.camera.a.a;

import android.util.ArrayMap;
import androidx.camera.a.a.y;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class aq implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final Comparator<y.a<?>> f971a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final aq f972c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final TreeMap<y.a<?>, Map<y.c, Object>> f973b;

    static {
        $$Lambda$aq$KQ1QkUnEn5ua1mY5kU0zHNACF4 __lambda_aq_kq1qkunen5ua1my5ku0zhnacf4 = new Comparator() { // from class: androidx.camera.a.a.-$$Lambda$aq$KQ1QkUnEn5ua1mY-5kU0zHNACF4
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return aq.a((y.a) obj, (y.a) obj2);
            }
        };
        f971a = __lambda_aq_kq1qkunen5ua1my5ku0zhnacf4;
        f972c = new aq(new TreeMap(__lambda_aq_kq1qkunen5ua1my5ku0zhnacf4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(y.a aVar, y.a aVar2) {
        return aVar.a().compareTo(aVar2.a());
    }

    aq(TreeMap<y.a<?>, Map<y.c, Object>> treeMap) {
        this.f973b = treeMap;
    }

    public static aq b(y yVar) {
        if (aq.class.equals(yVar.getClass())) {
            return (aq) yVar;
        }
        TreeMap treeMap = new TreeMap(f971a);
        for (y.a<?> aVar : yVar.c()) {
            Set<y.c> setD = yVar.d(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (y.c cVar : setD) {
                arrayMap.put(cVar, yVar.a((y.a) aVar, cVar));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new aq(treeMap);
    }

    public static aq b() {
        return f972c;
    }

    @Override // androidx.camera.a.a.y
    public Set<y.a<?>> c() {
        return Collections.unmodifiableSet(this.f973b.keySet());
    }

    @Override // androidx.camera.a.a.y
    public boolean a(y.a<?> aVar) {
        return this.f973b.containsKey(aVar);
    }

    @Override // androidx.camera.a.a.y
    public <ValueT> ValueT b(y.a<ValueT> aVar) {
        Map<y.c, Object> map = this.f973b.get(aVar);
        if (map == null) {
            throw new IllegalArgumentException("Option does not exist: " + aVar);
        }
        return (ValueT) map.get((y.c) Collections.min(map.keySet()));
    }

    @Override // androidx.camera.a.a.y
    public <ValueT> ValueT a(y.a<ValueT> aVar, ValueT valuet) {
        try {
            return (ValueT) b(aVar);
        } catch (IllegalArgumentException unused) {
            return valuet;
        }
    }

    @Override // androidx.camera.a.a.y
    public <ValueT> ValueT a(y.a<ValueT> aVar, y.c cVar) {
        Map<y.c, Object> map = this.f973b.get(aVar);
        if (map == null) {
            throw new IllegalArgumentException("Option does not exist: " + aVar);
        }
        if (!map.containsKey(cVar)) {
            throw new IllegalArgumentException("Option does not exist: " + aVar + " with priority=" + cVar);
        }
        return (ValueT) map.get(cVar);
    }

    @Override // androidx.camera.a.a.y
    public y.c c(y.a<?> aVar) {
        Map<y.c, Object> map = this.f973b.get(aVar);
        if (map == null) {
            throw new IllegalArgumentException("Option does not exist: " + aVar);
        }
        return (y.c) Collections.min(map.keySet());
    }

    @Override // androidx.camera.a.a.y
    public void a(String str, y.b bVar) {
        for (Map.Entry<y.a<?>, Map<y.c, Object>> entry : this.f973b.tailMap(y.a.a(str, Void.class)).entrySet()) {
            if (!entry.getKey().a().startsWith(str) || !bVar.onOptionMatched(entry.getKey())) {
                return;
            }
        }
    }

    @Override // androidx.camera.a.a.y
    public Set<y.c> d(y.a<?> aVar) {
        Map<y.c, Object> map = this.f973b.get(aVar);
        if (map == null) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet(map.keySet());
    }
}
