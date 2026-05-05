package androidx.lifecycle;

import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.savedstate.b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ac {
    private static final Class[] e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map<String, Object> f2673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map<String, b.InterfaceC0079b> f2674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Object<?>> f2675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b.InterfaceC0079b f2676d;

    public ac(Map<String, Object> map) {
        this.f2674b = new HashMap();
        this.f2675c = new HashMap();
        this.f2676d = new b.InterfaceC0079b() { // from class: androidx.lifecycle.ac.1
            @Override // androidx.savedstate.b.InterfaceC0079b
            public Bundle a() {
                for (Map.Entry entry : new HashMap(ac.this.f2674b).entrySet()) {
                    ac.this.a((String) entry.getKey(), ((b.InterfaceC0079b) entry.getValue()).a());
                }
                Set<String> setKeySet = ac.this.f2673a.keySet();
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(setKeySet.size());
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(arrayList.size());
                for (String str : setKeySet) {
                    arrayList.add(str);
                    arrayList2.add(ac.this.f2673a.get(str));
                }
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList("keys", arrayList);
                bundle.putParcelableArrayList("values", arrayList2);
                return bundle;
            }
        };
        this.f2673a = new HashMap(map);
    }

    public ac() {
        this.f2674b = new HashMap();
        this.f2675c = new HashMap();
        this.f2676d = new b.InterfaceC0079b() { // from class: androidx.lifecycle.ac.1
            @Override // androidx.savedstate.b.InterfaceC0079b
            public Bundle a() {
                for (Map.Entry entry : new HashMap(ac.this.f2674b).entrySet()) {
                    ac.this.a((String) entry.getKey(), ((b.InterfaceC0079b) entry.getValue()).a());
                }
                Set<String> setKeySet = ac.this.f2673a.keySet();
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(setKeySet.size());
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(arrayList.size());
                for (String str : setKeySet) {
                    arrayList.add(str);
                    arrayList2.add(ac.this.f2673a.get(str));
                }
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList("keys", arrayList);
                bundle.putParcelableArrayList("values", arrayList2);
                return bundle;
            }
        };
        this.f2673a = new HashMap();
    }

    static ac a(Bundle bundle, Bundle bundle2) {
        if (bundle == null && bundle2 == null) {
            return new ac();
        }
        HashMap map = new HashMap();
        if (bundle2 != null) {
            for (String str : bundle2.keySet()) {
                map.put(str, bundle2.get(str));
            }
        }
        if (bundle == null) {
            return new ac(map);
        }
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
        if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state");
        }
        for (int i = 0; i < parcelableArrayList.size(); i++) {
            map.put((String) parcelableArrayList.get(i), parcelableArrayList2.get(i));
        }
        return new ac(map);
    }

    b.InterfaceC0079b a() {
        return this.f2676d;
    }

    public <T> void a(String str, T t) {
        a(t);
        w wVar = (w) this.f2675c.get(str);
        if (wVar != null) {
            wVar.b(t);
        } else {
            this.f2673a.put(str, t);
        }
    }

    private static void a(Object obj) {
        if (obj == null) {
            return;
        }
        for (Class cls : e) {
            if (cls.isInstance(obj)) {
                return;
            }
        }
        throw new IllegalArgumentException("Can't put value with type " + obj.getClass() + " into saved state");
    }

    static {
        Class[] clsArr = new Class[29];
        clsArr[0] = Boolean.TYPE;
        clsArr[1] = boolean[].class;
        clsArr[2] = Double.TYPE;
        clsArr[3] = double[].class;
        clsArr[4] = Integer.TYPE;
        clsArr[5] = int[].class;
        clsArr[6] = Long.TYPE;
        clsArr[7] = long[].class;
        clsArr[8] = String.class;
        clsArr[9] = String[].class;
        clsArr[10] = Binder.class;
        clsArr[11] = Bundle.class;
        clsArr[12] = Byte.TYPE;
        clsArr[13] = byte[].class;
        clsArr[14] = Character.TYPE;
        clsArr[15] = char[].class;
        clsArr[16] = CharSequence.class;
        clsArr[17] = CharSequence[].class;
        clsArr[18] = ArrayList.class;
        clsArr[19] = Float.TYPE;
        clsArr[20] = float[].class;
        clsArr[21] = Parcelable.class;
        clsArr[22] = Parcelable[].class;
        clsArr[23] = Serializable.class;
        clsArr[24] = Short.TYPE;
        clsArr[25] = short[].class;
        clsArr[26] = SparseArray.class;
        clsArr[27] = Build.VERSION.SDK_INT >= 21 ? Size.class : Integer.TYPE;
        clsArr[28] = Build.VERSION.SDK_INT >= 21 ? SizeF.class : Integer.TYPE;
        e = clsArr;
    }
}
