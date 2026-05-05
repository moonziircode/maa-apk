package androidx.navigation;

import androidx.navigation.w;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashMap<Class<?>, String> f2871a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, w<? extends n>> f2872b = new HashMap<>();

    private static boolean b(String str) {
        return (str == null || str.isEmpty()) ? false : true;
    }

    static String a(Class<? extends w> cls) {
        HashMap<Class<?>, String> map = f2871a;
        String strA = map.get(cls);
        if (strA == null) {
            w.b bVar = (w.b) cls.getAnnotation(w.b.class);
            strA = bVar != null ? bVar.a() : null;
            if (!b(strA)) {
                throw new IllegalArgumentException("No @Navigator.Name annotation found for " + cls.getSimpleName());
            }
            map.put(cls, strA);
        }
        return strA;
    }

    public <T extends w<?>> T a(String str) {
        if (!b(str)) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        w<? extends n> wVar = this.f2872b.get(str);
        if (wVar != null) {
            return wVar;
        }
        throw new IllegalStateException("Could not find Navigator with name \"" + str + "\". You must call NavController.addNavigator() for each navigation type.");
    }

    public final w<? extends n> a(w<? extends n> wVar) {
        return a(a((Class<? extends w>) wVar.getClass()), wVar);
    }

    public w<? extends n> a(String str, w<? extends n> wVar) {
        if (!b(str)) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        return this.f2872b.put(str, wVar);
    }

    Map<String, w<? extends n>> a() {
        return this.f2872b;
    }
}
