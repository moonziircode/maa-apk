package com.google.firebase.d;

/* JADX INFO: loaded from: classes.dex */
public interface c {
    a a(String str);

    public enum a {
        NONE(0),
        SDK(1),
        GLOBAL(2),
        COMBINED(3);

        private final int e;

        a(int i) {
            this.e = i;
        }

        public int a() {
            return this.e;
        }
    }
}
