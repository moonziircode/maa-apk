package com.bumptech.glide.load.b;

import android.util.Log;
import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class q extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final StackTraceElement[] f4141a = new StackTraceElement[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Throwable> f4142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.load.g f4143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.bumptech.glide.load.a f4144d;
    private Class<?> e;
    private String f;
    private Exception g;

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }

    public q(String str) {
        this(str, (List<Throwable>) Collections.emptyList());
    }

    public q(String str, Throwable th) {
        this(str, (List<Throwable>) Collections.singletonList(th));
    }

    public q(String str, List<Throwable> list) {
        this.f = str;
        setStackTrace(f4141a);
        this.f4142b = list;
    }

    void a(com.bumptech.glide.load.g gVar, com.bumptech.glide.load.a aVar) {
        a(gVar, aVar, null);
    }

    void a(com.bumptech.glide.load.g gVar, com.bumptech.glide.load.a aVar, Class<?> cls) {
        this.f4143c = gVar;
        this.f4144d = aVar;
        this.e = cls;
    }

    public void a(Exception exc) {
        this.g = exc;
    }

    public List<Throwable> a() {
        return this.f4142b;
    }

    public List<Throwable> b() {
        ArrayList arrayList = new ArrayList();
        a(this, arrayList);
        return arrayList;
    }

    public void a(String str) {
        List<Throwable> listB = b();
        int size = listB.size();
        int i = 0;
        while (i < size) {
            StringBuilder sb = new StringBuilder();
            sb.append("Root cause (");
            int i2 = i + 1;
            sb.append(i2);
            sb.append(" of ");
            sb.append(size);
            sb.append(")");
            Log.i(str, sb.toString(), listB.get(i));
            i = i2;
        }
    }

    private void a(Throwable th, List<Throwable> list) {
        if (th instanceof q) {
            Iterator<Throwable> it = ((q) th).a().iterator();
            while (it.hasNext()) {
                a(it.next(), list);
            }
            return;
        }
        list.add(th);
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        a(printStream);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        a(printWriter);
    }

    private void a(Appendable appendable) {
        a(this, appendable);
        a(a(), new a(appendable));
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.f);
        Class<?> cls = this.e;
        String str = BuildConfig.FLAVOR;
        sb.append(cls != null ? ", " + this.e : BuildConfig.FLAVOR);
        sb.append(this.f4144d != null ? ", " + this.f4144d : BuildConfig.FLAVOR);
        if (this.f4143c != null) {
            str = ", " + this.f4143c;
        }
        sb.append(str);
        List<Throwable> listB = b();
        if (listB.isEmpty()) {
            return sb.toString();
        }
        if (listB.size() == 1) {
            sb.append("\nThere was 1 cause:");
        } else {
            sb.append("\nThere were ");
            sb.append(listB.size());
            sb.append(" causes:");
        }
        for (Throwable th : listB) {
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    private static void a(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    private static void a(List<Throwable> list, Appendable appendable) {
        try {
            b(list, appendable);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void b(List<Throwable> list, Appendable appendable) throws IOException {
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            appendable.append("Cause (").append(String.valueOf(i2)).append(" of ").append(String.valueOf(size)).append("): ");
            Throwable th = list.get(i);
            if (th instanceof q) {
                ((q) th).a(appendable);
            } else {
                a(th, appendable);
            }
            i = i2;
        }
    }

    private static final class a implements Appendable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Appendable f4145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f4146b = true;

        private CharSequence a(CharSequence charSequence) {
            return charSequence == null ? BuildConfig.FLAVOR : charSequence;
        }

        a(Appendable appendable) {
            this.f4145a = appendable;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c2) throws IOException {
            if (this.f4146b) {
                this.f4146b = false;
                this.f4145a.append("  ");
            }
            this.f4146b = c2 == '\n';
            this.f4145a.append(c2);
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence) throws IOException {
            CharSequence charSequenceA = a(charSequence);
            return append(charSequenceA, 0, charSequenceA.length());
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence, int i, int i2) throws IOException {
            CharSequence charSequenceA = a(charSequence);
            boolean z = false;
            if (this.f4146b) {
                this.f4146b = false;
                this.f4145a.append("  ");
            }
            if (charSequenceA.length() > 0 && charSequenceA.charAt(i2 - 1) == '\n') {
                z = true;
            }
            this.f4146b = z;
            this.f4145a.append(charSequenceA, i, i2);
            return this;
        }
    }
}
