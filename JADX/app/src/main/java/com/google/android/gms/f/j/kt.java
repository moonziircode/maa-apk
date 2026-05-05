package com.google.android.gms.f.j;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class kt extends le {
    kt(int i) {
        super(i, null);
    }

    @Override // com.google.android.gms.f.j.le
    public final void a() {
        if (!d()) {
            for (int i = 0; i < b(); i++) {
                Map.Entry entryA = a(i);
                if (((im) entryA.getKey()).c()) {
                    entryA.setValue(Collections.unmodifiableList((List) entryA.getValue()));
                }
            }
            for (Map.Entry entry : c()) {
                if (((im) entry.getKey()).c()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.a();
    }
}
