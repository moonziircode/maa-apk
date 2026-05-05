package com.google.gson.internal;

import com.google.gson.m;
import com.google.gson.n;
import com.google.gson.p;
import com.google.gson.t;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes2.dex */
public final class k {
    public static com.google.gson.l a(com.google.gson.c.a aVar) throws p {
        boolean z;
        try {
            try {
                aVar.f();
                z = false;
                try {
                    return com.google.gson.internal.bind.i.X.b(aVar);
                } catch (EOFException e) {
                    e = e;
                    if (z) {
                        return n.f10796a;
                    }
                    throw new t(e);
                }
            } catch (com.google.gson.c.d e2) {
                throw new t(e2);
            } catch (IOException e3) {
                throw new m(e3);
            } catch (NumberFormatException e4) {
                throw new t(e4);
            }
        } catch (EOFException e5) {
            e = e5;
            z = true;
        }
    }

    public static void a(com.google.gson.l lVar, com.google.gson.c.c cVar) throws IOException {
        com.google.gson.internal.bind.i.X.a(cVar, lVar);
    }

    public static Writer a(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new a(appendable);
    }

    private static final class a extends Writer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Appendable f10788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0234a f10789b = new C0234a();

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        a(Appendable appendable) {
            this.f10788a = appendable;
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) throws IOException {
            this.f10789b.f10790a = cArr;
            this.f10788a.append(this.f10789b, i, i2 + i);
        }

        @Override // java.io.Writer
        public void write(int i) throws IOException {
            this.f10788a.append((char) i);
        }

        /* JADX INFO: renamed from: com.google.gson.internal.k$a$a, reason: collision with other inner class name */
        static class C0234a implements CharSequence {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            char[] f10790a;

            C0234a() {
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f10790a.length;
            }

            @Override // java.lang.CharSequence
            public char charAt(int i) {
                return this.f10790a[i];
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i, int i2) {
                return new String(this.f10790a, i, i2 - i);
            }
        }
    }
}
