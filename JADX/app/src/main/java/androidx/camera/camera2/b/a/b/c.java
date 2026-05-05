package androidx.camera.camera2.b.a.b;

import androidx.camera.a.a.at;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static at a(String str, androidx.camera.camera2.b.a.e eVar) {
        ArrayList arrayList = new ArrayList();
        if (a.a(eVar)) {
            arrayList.add(new a(eVar));
        }
        if (b.a(eVar)) {
            arrayList.add(new b());
        }
        if (i.a(eVar)) {
            arrayList.add(new i());
        }
        return new at(arrayList);
    }
}
