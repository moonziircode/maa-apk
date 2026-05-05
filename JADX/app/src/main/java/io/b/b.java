package io.b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements d {
    protected abstract void b(c cVar);

    private static NullPointerException a(Throwable th) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(th);
        return nullPointerException;
    }

    public final <T> g<T> a(h<T> hVar) {
        io.b.e.b.b.a(hVar, "next is null");
        return io.b.g.a.a(new io.b.e.e.b.a(this, hVar));
    }

    @Override // io.b.d
    public final void a(c cVar) {
        io.b.e.b.b.a(cVar, "s is null");
        try {
            b(io.b.g.a.a(this, cVar));
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            io.b.c.b.b(th);
            io.b.g.a.a(th);
            throw a(th);
        }
    }
}
