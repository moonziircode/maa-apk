package com.google.c.h.a;

/* JADX INFO: loaded from: classes.dex */
enum c {
    DATA_MASK_000 { // from class: com.google.c.h.a.c.1
        @Override // com.google.c.h.a.c
        boolean a(int i, int i2) {
            return ((i + i2) & 1) == 0;
        }
    },
    DATA_MASK_001 { // from class: com.google.c.h.a.c.2
        @Override // com.google.c.h.a.c
        boolean a(int i, int i2) {
            return (i & 1) == 0;
        }
    },
    DATA_MASK_010 { // from class: com.google.c.h.a.c.3
        @Override // com.google.c.h.a.c
        boolean a(int i, int i2) {
            return i2 % 3 == 0;
        }
    },
    DATA_MASK_011 { // from class: com.google.c.h.a.c.4
        @Override // com.google.c.h.a.c
        boolean a(int i, int i2) {
            return (i + i2) % 3 == 0;
        }
    },
    DATA_MASK_100 { // from class: com.google.c.h.a.c.5
        @Override // com.google.c.h.a.c
        boolean a(int i, int i2) {
            return (((i / 2) + (i2 / 3)) & 1) == 0;
        }
    },
    DATA_MASK_101 { // from class: com.google.c.h.a.c.6
        @Override // com.google.c.h.a.c
        boolean a(int i, int i2) {
            return (i * i2) % 6 == 0;
        }
    },
    DATA_MASK_110 { // from class: com.google.c.h.a.c.7
        @Override // com.google.c.h.a.c
        boolean a(int i, int i2) {
            return (i * i2) % 6 < 3;
        }
    },
    DATA_MASK_111 { // from class: com.google.c.h.a.c.8
        @Override // com.google.c.h.a.c
        boolean a(int i, int i2) {
            return (((i + i2) + ((i * i2) % 3)) & 1) == 0;
        }
    };

    abstract boolean a(int i2, int i3);

    final void a(com.google.c.c.b bVar, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            for (int i4 = 0; i4 < i2; i4++) {
                if (a(i3, i4)) {
                    bVar.c(i4, i3);
                }
            }
        }
    }
}
