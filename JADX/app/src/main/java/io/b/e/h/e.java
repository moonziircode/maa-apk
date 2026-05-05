package io.b.e.h;

import io.b.i;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public enum e {
    COMPLETE;

    public static <T> Object a(T t) {
        return t;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }

    static final class b implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f17279a;

        b(Throwable th) {
            this.f17279a = th;
        }

        public String toString() {
            return "NotificationLite.Error[" + this.f17279a + "]";
        }

        public int hashCode() {
            return this.f17279a.hashCode();
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return io.b.e.b.b.a(this.f17279a, ((b) obj).f17279a);
            }
            return false;
        }
    }

    static final class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.b.b.b f17278a;

        public String toString() {
            return "NotificationLite.Disposable[" + this.f17278a + "]";
        }
    }

    public static Object a() {
        return COMPLETE;
    }

    public static Object a(Throwable th) {
        return new b(th);
    }

    public static <T> boolean a(Object obj, i<? super T> iVar) {
        if (obj == COMPLETE) {
            iVar.U_();
            return true;
        }
        if (obj instanceof b) {
            iVar.a(((b) obj).f17279a);
            return true;
        }
        if (obj instanceof a) {
            iVar.a(((a) obj).f17278a);
            return false;
        }
        iVar.a_(obj);
        return false;
    }
}
