package androidx.core.c;

/* JADX INFO: loaded from: classes.dex */
public class i extends RuntimeException {
    public i() {
        this(null);
    }

    public i(String str) {
        super(str == null ? "The operation has been canceled." : str);
    }
}
