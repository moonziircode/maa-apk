package com.google.c.f.a.a;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class a {
    static com.google.c.c.a a(List<b> list) {
        int size = (list.size() << 1) - 1;
        if (list.get(list.size() - 1).b() == null) {
            size--;
        }
        com.google.c.c.a aVar = new com.google.c.c.a(size * 12);
        int i = 0;
        int iA = list.get(0).b().a();
        for (int i2 = 11; i2 >= 0; i2--) {
            if (((1 << i2) & iA) != 0) {
                aVar.b(i);
            }
            i++;
        }
        for (int i3 = 1; i3 < list.size(); i3++) {
            b bVar = list.get(i3);
            int iA2 = bVar.a().a();
            for (int i4 = 11; i4 >= 0; i4--) {
                if (((1 << i4) & iA2) != 0) {
                    aVar.b(i);
                }
                i++;
            }
            if (bVar.b() != null) {
                int iA3 = bVar.b().a();
                for (int i5 = 11; i5 >= 0; i5--) {
                    if (((1 << i5) & iA3) != 0) {
                        aVar.b(i);
                    }
                    i++;
                }
            }
        }
        return aVar;
    }
}
