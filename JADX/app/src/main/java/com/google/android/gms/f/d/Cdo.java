package com.google.android.gms.f.d;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
/* JADX INFO: renamed from: com.google.android.gms.f.d.do, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
final class Cdo<FieldDescriptorType> extends dn<FieldDescriptorType, Object> {
    Cdo(int i) {
        super(i, null);
    }

    @Override // com.google.android.gms.f.d.dn
    public final void a() {
        if (!b()) {
            for (int i = 0; i < c(); i++) {
                Map.Entry<FieldDescriptorType, Object> entryB = b(i);
                if (((bd) entryB.getKey()).d()) {
                    entryB.setValue(Collections.unmodifiableList((List) entryB.getValue()));
                }
            }
            for (Map.Entry<FieldDescriptorType, Object> entry : d()) {
                if (((bd) entry.getKey()).d()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.a();
    }
}
