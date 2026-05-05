package androidx.camera.camera2.b;

import android.hardware.camera2.CameraCharacteristics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class q {
    static List<String> a(e eVar, androidx.camera.a.m mVar) throws androidx.camera.a.ah {
        try {
            ArrayList arrayList = new ArrayList();
            List<String> listAsList = Arrays.asList(eVar.c().a());
            if (mVar == null) {
                Iterator it = listAsList.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) it.next());
                }
                return arrayList;
            }
            String strA = a(eVar.c(), mVar.b(), listAsList);
            ArrayList arrayList2 = new ArrayList();
            for (String str : listAsList) {
                if (!str.equals(strA)) {
                    arrayList2.add(eVar.b(str));
                }
            }
            try {
                Iterator<androidx.camera.a.l> it2 = mVar.a(arrayList2).iterator();
                while (it2.hasNext()) {
                    arrayList.add(((androidx.camera.a.a.o) it2.next()).a());
                }
            } catch (IllegalArgumentException unused) {
            }
            return arrayList;
        } catch (androidx.camera.a.n e) {
            throw new androidx.camera.a.ah(e);
        } catch (androidx.camera.camera2.b.a.a e2) {
            throw new androidx.camera.a.ah(r.a(e2));
        }
    }

    private static String a(androidx.camera.camera2.b.a.k kVar, Integer num, List<String> list) throws androidx.camera.camera2.b.a.a {
        if (num == null || !list.contains("0") || !list.contains("1")) {
            return null;
        }
        if (num.intValue() == 1) {
            if (((Integer) kVar.a("0").a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                return "1";
            }
            return null;
        }
        if (num.intValue() == 0 && ((Integer) kVar.a("1").a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
            return "0";
        }
        return null;
    }
}
