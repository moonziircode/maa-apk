package androidx.databinding.a;

import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SparseArray<WeakHashMap<View, WeakReference<?>>> f2222a = new SparseArray<>();

    public static <T> T a(View view, T t, int i) {
        WeakReference<?> weakReferencePut;
        if (Build.VERSION.SDK_INT >= 14) {
            T t2 = (T) view.getTag(i);
            view.setTag(i, t);
            return t2;
        }
        SparseArray<WeakHashMap<View, WeakReference<?>>> sparseArray = f2222a;
        synchronized (sparseArray) {
            WeakHashMap<View, WeakReference<?>> weakHashMap = sparseArray.get(i);
            if (weakHashMap == null) {
                weakHashMap = new WeakHashMap<>();
                sparseArray.put(i, weakHashMap);
            }
            if (t == null) {
                weakReferencePut = weakHashMap.remove(view);
            } else {
                weakReferencePut = weakHashMap.put(view, new WeakReference<>(t));
            }
            if (weakReferencePut == null) {
                return null;
            }
            return (T) weakReferencePut.get();
        }
    }
}
