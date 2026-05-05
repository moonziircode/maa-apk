package androidx.camera.a.a;

import android.util.ArrayMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class ba {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ba f1003b = new ba(new ArrayMap());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Map<String, Integer> f1004a;

    protected ba(Map<String, Integer> map) {
        this.f1004a = map;
    }

    public static ba b() {
        return f1003b;
    }

    public static ba c(ba baVar) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : baVar.c()) {
            arrayMap.put(str, baVar.a(str));
        }
        return new ba(arrayMap);
    }

    public Integer a(String str) {
        return this.f1004a.get(str);
    }

    public Set<String> c() {
        return this.f1004a.keySet();
    }
}
