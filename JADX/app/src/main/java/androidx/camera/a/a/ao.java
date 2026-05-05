package androidx.camera.a.a;

import android.util.ArrayMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ao extends ba {
    private ao(Map<String, Integer> map) {
        super(map);
    }

    public static ao a() {
        return new ao(new ArrayMap());
    }

    public static ao a(ba baVar) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : baVar.c()) {
            arrayMap.put(str, baVar.a(str));
        }
        return new ao(arrayMap);
    }

    public void a(String str, Integer num) {
        this.f1004a.put(str, num);
    }

    public void b(ba baVar) {
        if (this.f1004a == null || baVar.f1004a == null) {
            return;
        }
        this.f1004a.putAll(baVar.f1004a);
    }
}
