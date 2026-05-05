package androidx.camera.a.a;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ax {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ay> f991a = new ArrayList();

    private static void a(List<int[]> list, int i, int[] iArr, int i2) {
        boolean z;
        if (i2 >= iArr.length) {
            list.add((int[]) iArr.clone());
            return;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = 0;
            while (true) {
                if (i4 >= i2) {
                    z = false;
                    break;
                } else {
                    if (i3 == iArr[i4]) {
                        z = true;
                        break;
                    }
                    i4++;
                }
            }
            if (!z) {
                iArr[i2] = i3;
                a(list, i, iArr, i2 + 1);
            }
        }
    }

    public boolean a(ay ayVar) {
        return this.f991a.add(ayVar);
    }

    public boolean a(List<ay> list) {
        if (list.isEmpty()) {
            return true;
        }
        if (list.size() > this.f991a.size()) {
            return false;
        }
        for (int[] iArr : a(this.f991a.size())) {
            boolean zA = true;
            for (int i = 0; i < this.f991a.size() && (iArr[i] >= list.size() || ((zA = zA & this.f991a.get(i).a(list.get(iArr[i]))))); i++) {
            }
            if (zA) {
                return true;
            }
        }
        return false;
    }

    private List<int[]> a(int i) {
        ArrayList arrayList = new ArrayList();
        a(arrayList, i, new int[i], 0);
        return arrayList;
    }
}
