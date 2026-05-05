package androidx.core.app;

import android.app.Notification;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import androidx.core.app.k;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Field f1904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f1905c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f1903a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f1906d = new Object();

    public static SparseArray<Bundle> a(List<Bundle> list) {
        int size = list.size();
        SparseArray<Bundle> sparseArray = null;
        for (int i = 0; i < size; i++) {
            Bundle bundle = list.get(i);
            if (bundle != null) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                sparseArray.put(i, bundle);
            }
        }
        return sparseArray;
    }

    public static Bundle a(Notification notification) {
        synchronized (f1903a) {
            if (f1905c) {
                return null;
            }
            try {
                if (f1904b == null) {
                    Field declaredField = Notification.class.getDeclaredField("extras");
                    if (!Bundle.class.isAssignableFrom(declaredField.getType())) {
                        Log.e("NotificationCompat", "Notification.extras field is not of type Bundle");
                        f1905c = true;
                        return null;
                    }
                    declaredField.setAccessible(true);
                    f1904b = declaredField;
                }
                Bundle bundle = (Bundle) f1904b.get(notification);
                if (bundle == null) {
                    bundle = new Bundle();
                    f1904b.set(notification, bundle);
                }
                return bundle;
            } catch (IllegalAccessException e) {
                Log.e("NotificationCompat", "Unable to access notification extras", e);
                f1905c = true;
                return null;
            } catch (NoSuchFieldException e2) {
                Log.e("NotificationCompat", "Unable to access notification extras", e2);
                f1905c = true;
                return null;
            }
        }
    }

    public static Bundle a(Notification.Builder builder, k.a aVar) {
        IconCompat iconCompatA = aVar.a();
        builder.addAction(iconCompatA != null ? iconCompatA.c() : 0, aVar.b(), aVar.c());
        Bundle bundle = new Bundle(aVar.d());
        if (aVar.f() != null) {
            bundle.putParcelableArray("android.support.remoteInputs", a(aVar.f()));
        }
        if (aVar.i() != null) {
            bundle.putParcelableArray("android.support.dataRemoteInputs", a(aVar.i()));
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.e());
        return bundle;
    }

    static Bundle a(k.a aVar) {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        IconCompat iconCompatA = aVar.a();
        bundle2.putInt("icon", iconCompatA != null ? iconCompatA.c() : 0);
        bundle2.putCharSequence("title", aVar.b());
        bundle2.putParcelable("actionIntent", aVar.c());
        if (aVar.d() != null) {
            bundle = new Bundle(aVar.d());
        } else {
            bundle = new Bundle();
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.e());
        bundle2.putBundle("extras", bundle);
        bundle2.putParcelableArray("remoteInputs", a(aVar.f()));
        bundle2.putBoolean("showsUserInterface", aVar.j());
        bundle2.putInt("semanticAction", aVar.g());
        return bundle2;
    }

    private static Bundle a(n nVar) {
        Bundle bundle = new Bundle();
        bundle.putString("resultKey", nVar.a());
        bundle.putCharSequence("label", nVar.b());
        bundle.putCharSequenceArray("choices", nVar.c());
        bundle.putBoolean("allowFreeFormInput", nVar.e());
        bundle.putBundle("extras", nVar.g());
        Set<String> setD = nVar.d();
        if (setD != null && !setD.isEmpty()) {
            ArrayList<String> arrayList = new ArrayList<>(setD.size());
            Iterator<String> it = setD.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            bundle.putStringArrayList("allowedDataTypes", arrayList);
        }
        return bundle;
    }

    private static Bundle[] a(n[] nVarArr) {
        if (nVarArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[nVarArr.length];
        for (int i = 0; i < nVarArr.length; i++) {
            bundleArr[i] = a(nVarArr[i]);
        }
        return bundleArr;
    }
}
