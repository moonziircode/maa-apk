package androidx.camera.a.a;

import android.content.Context;
import android.util.Size;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface m {

    public interface a {
        m newInstance(Context context, Object obj, Set<String> set) throws androidx.camera.a.ah;
    }

    ay a(String str, int i, Size size);

    Map<bc<?>, Size> a(String str, List<ay> list, List<bc<?>> list2);
}
