package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
final class ag extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private StringBuilder f2356b = new StringBuilder(128);

    ag(String str) {
        this.f2355a = str;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c2 = cArr[i + i3];
            if (c2 == '\n') {
                a();
            } else {
                this.f2356b.append(c2);
            }
        }
    }

    private void a() {
        if (this.f2356b.length() > 0) {
            Log.d(this.f2355a, this.f2356b.toString());
            StringBuilder sb = this.f2356b;
            sb.delete(0, sb.length());
        }
    }
}
