package androidx.fragment.app;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final ac f2298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final ac f2299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f2300c = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};

    interface a {
        void a(e eVar, androidx.core.c.b bVar);

        void b(e eVar, androidx.core.c.b bVar);
    }

    static {
        f2298a = Build.VERSION.SDK_INT >= 21 ? new ab() : null;
        f2299b = b();
    }

    private static ac b() {
        try {
            return (ac) Class.forName("androidx.o.e").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    static void a(Context context, h hVar, ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i, int i2, boolean z, a aVar) {
        ViewGroup viewGroup;
        SparseArray sparseArray = new SparseArray();
        for (int i3 = i; i3 < i2; i3++) {
            androidx.fragment.app.a aVar2 = arrayList.get(i3);
            if (arrayList2.get(i3).booleanValue()) {
                b(aVar2, (SparseArray<b>) sparseArray, z);
            } else {
                a(aVar2, (SparseArray<b>) sparseArray, z);
            }
        }
        if (sparseArray.size() != 0) {
            View view = new View(context);
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                int iKeyAt = sparseArray.keyAt(i4);
                androidx.b.a<String, String> aVarA = a(iKeyAt, arrayList, arrayList2, i, i2);
                b bVar = (b) sparseArray.valueAt(i4);
                if (hVar.a() && (viewGroup = (ViewGroup) hVar.a(iKeyAt)) != null) {
                    if (z) {
                        a(viewGroup, bVar, view, aVarA, aVar);
                    } else {
                        b(viewGroup, bVar, view, aVarA, aVar);
                    }
                }
            }
        }
    }

    private static androidx.b.a<String, String> a(int i, ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        ArrayList<String> arrayList3;
        ArrayList<String> arrayList4;
        androidx.b.a<String, String> aVar = new androidx.b.a<>();
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            androidx.fragment.app.a aVar2 = arrayList.get(i4);
            if (aVar2.b(i)) {
                boolean zBooleanValue = arrayList2.get(i4).booleanValue();
                if (aVar2.q != null) {
                    int size = aVar2.q.size();
                    if (zBooleanValue) {
                        arrayList3 = aVar2.q;
                        arrayList4 = aVar2.r;
                    } else {
                        ArrayList<String> arrayList5 = aVar2.q;
                        arrayList3 = aVar2.r;
                        arrayList4 = arrayList5;
                    }
                    for (int i5 = 0; i5 < size; i5++) {
                        String str = arrayList4.get(i5);
                        String str2 = arrayList3.get(i5);
                        String strRemove = aVar.remove(str2);
                        if (strRemove != null) {
                            aVar.put(str, strRemove);
                        } else {
                            aVar.put(str, str2);
                        }
                    }
                }
            }
        }
        return aVar;
    }

    private static void a(ViewGroup viewGroup, b bVar, View view, androidx.b.a<String, String> aVar, final a aVar2) {
        Object obj;
        e eVar = bVar.f2320a;
        final e eVar2 = bVar.f2323d;
        ac acVarA = a(eVar2, eVar);
        if (acVarA == null) {
            return;
        }
        boolean z = bVar.f2321b;
        boolean z2 = bVar.e;
        ArrayList<View> arrayList = new ArrayList<>();
        ArrayList<View> arrayList2 = new ArrayList<>();
        Object objA = a(acVarA, eVar, z);
        Object objB = b(acVarA, eVar2, z2);
        Object objA2 = a(acVarA, viewGroup, view, aVar, bVar, arrayList2, arrayList, objA, objB);
        if (objA == null && objA2 == null) {
            obj = objB;
            if (obj == null) {
                return;
            }
        } else {
            obj = objB;
        }
        ArrayList<View> arrayListA = a(acVarA, obj, eVar2, arrayList2, view);
        ArrayList<View> arrayListA2 = a(acVarA, objA, eVar, arrayList, view);
        a(arrayListA2, 4);
        Object objA3 = a(acVarA, objA, obj, objA2, eVar, z);
        if (eVar2 != null && arrayListA != null && (arrayListA.size() > 0 || arrayList2.size() > 0)) {
            final androidx.core.c.b bVar2 = new androidx.core.c.b();
            aVar2.a(eVar2, bVar2);
            acVarA.a(eVar2, objA3, bVar2, new Runnable() { // from class: androidx.fragment.app.aa.1
                @Override // java.lang.Runnable
                public void run() {
                    aVar2.b(eVar2, bVar2);
                }
            });
        }
        if (objA3 != null) {
            a(acVarA, obj, eVar2, arrayListA);
            ArrayList<String> arrayListA3 = acVarA.a(arrayList);
            acVarA.a(objA3, objA, arrayListA2, obj, arrayListA, objA2, arrayList);
            acVarA.a(viewGroup, objA3);
            acVarA.a(viewGroup, arrayList2, arrayList, arrayListA3, aVar);
            a(arrayListA2, 0);
            acVarA.a(objA2, arrayList2, arrayList);
        }
    }

    private static void a(ac acVar, Object obj, e eVar, final ArrayList<View> arrayList) {
        if (eVar != null && obj != null && eVar.mAdded && eVar.mHidden && eVar.mHiddenChanged) {
            eVar.setHideReplaced(true);
            acVar.b(obj, eVar.getF14172a(), arrayList);
            androidx.core.g.s.a(eVar.mContainer, new Runnable() { // from class: androidx.fragment.app.aa.2
                @Override // java.lang.Runnable
                public void run() {
                    aa.a((ArrayList<View>) arrayList, 4);
                }
            });
        }
    }

    private static void b(ViewGroup viewGroup, b bVar, View view, androidx.b.a<String, String> aVar, final a aVar2) {
        Object obj;
        e eVar = bVar.f2320a;
        final e eVar2 = bVar.f2323d;
        ac acVarA = a(eVar2, eVar);
        if (acVarA == null) {
            return;
        }
        boolean z = bVar.f2321b;
        boolean z2 = bVar.e;
        Object objA = a(acVarA, eVar, z);
        Object objB = b(acVarA, eVar2, z2);
        ArrayList arrayList = new ArrayList();
        ArrayList<View> arrayList2 = new ArrayList<>();
        Object objB2 = b(acVarA, viewGroup, view, aVar, bVar, arrayList, arrayList2, objA, objB);
        if (objA == null && objB2 == null) {
            obj = objB;
            if (obj == null) {
                return;
            }
        } else {
            obj = objB;
        }
        ArrayList<View> arrayListA = a(acVarA, obj, eVar2, (ArrayList<View>) arrayList, view);
        if (arrayListA == null || arrayListA.isEmpty()) {
            obj = null;
        }
        Object obj2 = obj;
        acVarA.b(objA, view);
        Object objA2 = a(acVarA, objA, obj2, objB2, eVar, bVar.f2321b);
        if (eVar2 != null && arrayListA != null && (arrayListA.size() > 0 || arrayList.size() > 0)) {
            final androidx.core.c.b bVar2 = new androidx.core.c.b();
            aVar2.a(eVar2, bVar2);
            acVarA.a(eVar2, objA2, bVar2, new Runnable() { // from class: androidx.fragment.app.aa.3
                @Override // java.lang.Runnable
                public void run() {
                    aVar2.b(eVar2, bVar2);
                }
            });
        }
        if (objA2 != null) {
            ArrayList<View> arrayList3 = new ArrayList<>();
            acVarA.a(objA2, objA, arrayList3, obj2, arrayListA, objB2, arrayList2);
            a(acVarA, viewGroup, eVar, view, arrayList2, objA, arrayList3, obj2, arrayListA);
            acVarA.a((View) viewGroup, arrayList2, (Map<String, String>) aVar);
            acVarA.a(viewGroup, objA2);
            acVarA.a(viewGroup, arrayList2, (Map<String, String>) aVar);
        }
    }

    private static void a(final ac acVar, ViewGroup viewGroup, final e eVar, final View view, final ArrayList<View> arrayList, final Object obj, final ArrayList<View> arrayList2, final Object obj2, final ArrayList<View> arrayList3) {
        androidx.core.g.s.a(viewGroup, new Runnable() { // from class: androidx.fragment.app.aa.4
            @Override // java.lang.Runnable
            public void run() {
                Object obj3 = obj;
                if (obj3 != null) {
                    acVar.c(obj3, view);
                    arrayList2.addAll(aa.a(acVar, obj, eVar, (ArrayList<View>) arrayList, view));
                }
                if (arrayList3 != null) {
                    if (obj2 != null) {
                        ArrayList<View> arrayList4 = new ArrayList<>();
                        arrayList4.add(view);
                        acVar.b(obj2, arrayList3, arrayList4);
                    }
                    arrayList3.clear();
                    arrayList3.add(view);
                }
            }
        });
    }

    private static ac a(e eVar, e eVar2) {
        ArrayList arrayList = new ArrayList();
        if (eVar != null) {
            Object exitTransition = eVar.getExitTransition();
            if (exitTransition != null) {
                arrayList.add(exitTransition);
            }
            Object returnTransition = eVar.getReturnTransition();
            if (returnTransition != null) {
                arrayList.add(returnTransition);
            }
            Object sharedElementReturnTransition = eVar.getSharedElementReturnTransition();
            if (sharedElementReturnTransition != null) {
                arrayList.add(sharedElementReturnTransition);
            }
        }
        if (eVar2 != null) {
            Object enterTransition = eVar2.getEnterTransition();
            if (enterTransition != null) {
                arrayList.add(enterTransition);
            }
            Object reenterTransition = eVar2.getReenterTransition();
            if (reenterTransition != null) {
                arrayList.add(reenterTransition);
            }
            Object sharedElementEnterTransition = eVar2.getSharedElementEnterTransition();
            if (sharedElementEnterTransition != null) {
                arrayList.add(sharedElementEnterTransition);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        ac acVar = f2298a;
        if (acVar != null && a(acVar, arrayList)) {
            return acVar;
        }
        ac acVar2 = f2299b;
        if (acVar2 != null && a(acVar2, arrayList)) {
            return acVar2;
        }
        if (acVar == null && acVar2 == null) {
            return null;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    private static boolean a(ac acVar, List<Object> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!acVar.a(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    private static Object a(ac acVar, e eVar, e eVar2, boolean z) {
        Object sharedElementEnterTransition;
        if (eVar == null || eVar2 == null) {
            return null;
        }
        if (z) {
            sharedElementEnterTransition = eVar2.getSharedElementReturnTransition();
        } else {
            sharedElementEnterTransition = eVar.getSharedElementEnterTransition();
        }
        return acVar.c(acVar.b(sharedElementEnterTransition));
    }

    private static Object a(ac acVar, e eVar, boolean z) {
        Object enterTransition;
        if (eVar == null) {
            return null;
        }
        if (z) {
            enterTransition = eVar.getReenterTransition();
        } else {
            enterTransition = eVar.getEnterTransition();
        }
        return acVar.b(enterTransition);
    }

    private static Object b(ac acVar, e eVar, boolean z) {
        Object exitTransition;
        if (eVar == null) {
            return null;
        }
        if (z) {
            exitTransition = eVar.getReturnTransition();
        } else {
            exitTransition = eVar.getExitTransition();
        }
        return acVar.b(exitTransition);
    }

    private static Object a(final ac acVar, ViewGroup viewGroup, View view, androidx.b.a<String, String> aVar, b bVar, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        Object obj3;
        final View view2;
        final Rect rect;
        final e eVar = bVar.f2320a;
        final e eVar2 = bVar.f2323d;
        if (eVar != null) {
            eVar.requireView().setVisibility(0);
        }
        if (eVar == null || eVar2 == null) {
            return null;
        }
        final boolean z = bVar.f2321b;
        Object objA = aVar.isEmpty() ? null : a(acVar, eVar, eVar2, z);
        androidx.b.a<String, View> aVarB = b(acVar, aVar, objA, bVar);
        final androidx.b.a<String, View> aVarA = a(acVar, aVar, objA, bVar);
        if (aVar.isEmpty()) {
            if (aVarB != null) {
                aVarB.clear();
            }
            if (aVarA != null) {
                aVarA.clear();
            }
            obj3 = null;
        } else {
            a(arrayList, aVarB, aVar.keySet());
            a(arrayList2, aVarA, aVar.values());
            obj3 = objA;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        a(eVar, eVar2, z, aVarB, true);
        if (obj3 != null) {
            arrayList2.add(view);
            acVar.a(obj3, view, arrayList);
            a(acVar, obj3, obj2, aVarB, bVar.e, bVar.f);
            Rect rect2 = new Rect();
            View viewA = a(aVarA, bVar, obj, z);
            if (viewA != null) {
                acVar.a(obj, rect2);
            }
            rect = rect2;
            view2 = viewA;
        } else {
            view2 = null;
            rect = null;
        }
        androidx.core.g.s.a(viewGroup, new Runnable() { // from class: androidx.fragment.app.aa.5
            @Override // java.lang.Runnable
            public void run() {
                aa.a(eVar, eVar2, z, (androidx.b.a<String, View>) aVarA, false);
                View view3 = view2;
                if (view3 != null) {
                    acVar.a(view3, rect);
                }
            }
        });
        return obj3;
    }

    private static void a(ArrayList<View> arrayList, androidx.b.a<String, View> aVar, Collection<String> collection) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View viewC = aVar.c(size);
            if (collection.contains(androidx.core.g.v.o(viewC))) {
                arrayList.add(viewC);
            }
        }
    }

    private static Object b(final ac acVar, ViewGroup viewGroup, final View view, final androidx.b.a<String, String> aVar, final b bVar, final ArrayList<View> arrayList, final ArrayList<View> arrayList2, final Object obj, Object obj2) {
        Object objA;
        androidx.b.a<String, String> aVar2;
        Object obj3;
        Rect rect;
        final e eVar = bVar.f2320a;
        final e eVar2 = bVar.f2323d;
        if (eVar == null || eVar2 == null) {
            return null;
        }
        final boolean z = bVar.f2321b;
        if (aVar.isEmpty()) {
            aVar2 = aVar;
            objA = null;
        } else {
            objA = a(acVar, eVar, eVar2, z);
            aVar2 = aVar;
        }
        androidx.b.a<String, View> aVarB = b(acVar, aVar2, objA, bVar);
        if (aVar.isEmpty()) {
            obj3 = null;
        } else {
            arrayList.addAll(aVarB.values());
            obj3 = objA;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        a(eVar, eVar2, z, aVarB, true);
        if (obj3 != null) {
            rect = new Rect();
            acVar.a(obj3, view, arrayList);
            a(acVar, obj3, obj2, aVarB, bVar.e, bVar.f);
            if (obj != null) {
                acVar.a(obj, rect);
            }
        } else {
            rect = null;
        }
        final Object obj4 = obj3;
        final Rect rect2 = rect;
        androidx.core.g.s.a(viewGroup, new Runnable() { // from class: androidx.fragment.app.aa.6
            @Override // java.lang.Runnable
            public void run() {
                androidx.b.a<String, View> aVarA = aa.a(acVar, (androidx.b.a<String, String>) aVar, obj4, bVar);
                if (aVarA != null) {
                    arrayList2.addAll(aVarA.values());
                    arrayList2.add(view);
                }
                aa.a(eVar, eVar2, z, aVarA, false);
                Object obj5 = obj4;
                if (obj5 != null) {
                    acVar.a(obj5, arrayList, arrayList2);
                    View viewA = aa.a(aVarA, bVar, obj, z);
                    if (viewA != null) {
                        acVar.a(viewA, rect2);
                    }
                }
            }
        });
        return obj3;
    }

    private static androidx.b.a<String, View> b(ac acVar, androidx.b.a<String, String> aVar, Object obj, b bVar) {
        androidx.core.app.o exitTransitionCallback;
        ArrayList<String> arrayList;
        if (aVar.isEmpty() || obj == null) {
            aVar.clear();
            return null;
        }
        e eVar = bVar.f2323d;
        androidx.b.a<String, View> aVar2 = new androidx.b.a<>();
        acVar.a((Map<String, View>) aVar2, eVar.requireView());
        androidx.fragment.app.a aVar3 = bVar.f;
        if (bVar.e) {
            exitTransitionCallback = eVar.getEnterTransitionCallback();
            arrayList = aVar3.r;
        } else {
            exitTransitionCallback = eVar.getExitTransitionCallback();
            arrayList = aVar3.q;
        }
        if (arrayList != null) {
            aVar2.a((Collection<?>) arrayList);
        }
        if (exitTransitionCallback != null) {
            exitTransitionCallback.a(arrayList, aVar2);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                String str = arrayList.get(size);
                View view = aVar2.get(str);
                if (view == null) {
                    aVar.remove(str);
                } else if (!str.equals(androidx.core.g.v.o(view))) {
                    aVar.put(androidx.core.g.v.o(view), aVar.remove(str));
                }
            }
        } else {
            aVar.a((Collection<?>) aVar2.keySet());
        }
        return aVar2;
    }

    static androidx.b.a<String, View> a(ac acVar, androidx.b.a<String, String> aVar, Object obj, b bVar) {
        androidx.core.app.o enterTransitionCallback;
        ArrayList<String> arrayList;
        String strA;
        e eVar = bVar.f2320a;
        View view = eVar.getF14172a();
        if (aVar.isEmpty() || obj == null || view == null) {
            aVar.clear();
            return null;
        }
        androidx.b.a<String, View> aVar2 = new androidx.b.a<>();
        acVar.a((Map<String, View>) aVar2, view);
        androidx.fragment.app.a aVar3 = bVar.f2322c;
        if (bVar.f2321b) {
            enterTransitionCallback = eVar.getExitTransitionCallback();
            arrayList = aVar3.q;
        } else {
            enterTransitionCallback = eVar.getEnterTransitionCallback();
            arrayList = aVar3.r;
        }
        if (arrayList != null) {
            aVar2.a((Collection<?>) arrayList);
            aVar2.a((Collection<?>) aVar.values());
        }
        if (enterTransitionCallback != null) {
            enterTransitionCallback.a(arrayList, aVar2);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                String str = arrayList.get(size);
                View view2 = aVar2.get(str);
                if (view2 == null) {
                    String strA2 = a(aVar, str);
                    if (strA2 != null) {
                        aVar.remove(strA2);
                    }
                } else if (!str.equals(androidx.core.g.v.o(view2)) && (strA = a(aVar, str)) != null) {
                    aVar.put(strA, androidx.core.g.v.o(view2));
                }
            }
        } else {
            a(aVar, aVar2);
        }
        return aVar2;
    }

    private static String a(androidx.b.a<String, String> aVar, String str) {
        int size = aVar.size();
        for (int i = 0; i < size; i++) {
            if (str.equals(aVar.c(i))) {
                return aVar.b(i);
            }
        }
        return null;
    }

    static View a(androidx.b.a<String, View> aVar, b bVar, Object obj, boolean z) {
        String str;
        androidx.fragment.app.a aVar2 = bVar.f2322c;
        if (obj == null || aVar == null || aVar2.q == null || aVar2.q.isEmpty()) {
            return null;
        }
        if (z) {
            str = aVar2.q.get(0);
        } else {
            str = aVar2.r.get(0);
        }
        return aVar.get(str);
    }

    private static void a(ac acVar, Object obj, Object obj2, androidx.b.a<String, View> aVar, boolean z, androidx.fragment.app.a aVar2) {
        String str;
        if (aVar2.q == null || aVar2.q.isEmpty()) {
            return;
        }
        if (z) {
            str = aVar2.r.get(0);
        } else {
            str = aVar2.q.get(0);
        }
        View view = aVar.get(str);
        acVar.a(obj, view);
        if (obj2 != null) {
            acVar.a(obj2, view);
        }
    }

    private static void a(androidx.b.a<String, String> aVar, androidx.b.a<String, View> aVar2) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            if (!aVar2.containsKey(aVar.c(size))) {
                aVar.d(size);
            }
        }
    }

    static void a(e eVar, e eVar2, boolean z, androidx.b.a<String, View> aVar, boolean z2) {
        androidx.core.app.o enterTransitionCallback;
        if (z) {
            enterTransitionCallback = eVar2.getEnterTransitionCallback();
        } else {
            enterTransitionCallback = eVar.getEnterTransitionCallback();
        }
        if (enterTransitionCallback != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = aVar == null ? 0 : aVar.size();
            for (int i = 0; i < size; i++) {
                arrayList2.add(aVar.b(i));
                arrayList.add(aVar.c(i));
            }
            if (z2) {
                enterTransitionCallback.a(arrayList2, arrayList, (List<View>) null);
            } else {
                enterTransitionCallback.b(arrayList2, arrayList, null);
            }
        }
    }

    static ArrayList<View> a(ac acVar, Object obj, e eVar, ArrayList<View> arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        View view2 = eVar.getF14172a();
        if (view2 != null) {
            acVar.a(arrayList2, view2);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        acVar.a(obj, arrayList2);
        return arrayList2;
    }

    static void a(ArrayList<View> arrayList, int i) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).setVisibility(i);
        }
    }

    private static Object a(ac acVar, Object obj, Object obj2, Object obj3, e eVar, boolean z) {
        boolean allowEnterTransitionOverlap;
        if (obj == null || obj2 == null || eVar == null) {
            allowEnterTransitionOverlap = true;
        } else if (z) {
            allowEnterTransitionOverlap = eVar.getAllowReturnTransitionOverlap();
        } else {
            allowEnterTransitionOverlap = eVar.getAllowEnterTransitionOverlap();
        }
        if (allowEnterTransitionOverlap) {
            return acVar.a(obj2, obj, obj3);
        }
        return acVar.b(obj2, obj, obj3);
    }

    public static void a(androidx.fragment.app.a aVar, SparseArray<b> sparseArray, boolean z) {
        int size = aVar.f2502d.size();
        for (int i = 0; i < size; i++) {
            a(aVar, aVar.f2502d.get(i), sparseArray, false, z);
        }
    }

    public static void b(androidx.fragment.app.a aVar, SparseArray<b> sparseArray, boolean z) {
        if (aVar.f2295a.n().a()) {
            for (int size = aVar.f2502d.size() - 1; size >= 0; size--) {
                a(aVar, aVar.f2502d.get(size), sparseArray, true, z);
            }
        }
    }

    static boolean a() {
        return (f2298a == null && f2299b == null) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(androidx.fragment.app.a r8, androidx.fragment.app.z.a r9, android.util.SparseArray<androidx.fragment.app.aa.b> r10, boolean r11, boolean r12) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.aa.a(androidx.fragment.app.a, androidx.fragment.app.z$a, android.util.SparseArray, boolean, boolean):void");
    }

    private static b a(b bVar, SparseArray<b> sparseArray, int i) {
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        sparseArray.put(i, bVar2);
        return bVar2;
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public e f2320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f2321b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.fragment.app.a f2322c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public e f2323d;
        public boolean e;
        public androidx.fragment.app.a f;

        b() {
        }
    }
}
