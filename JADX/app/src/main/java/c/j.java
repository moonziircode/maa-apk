package c;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Iterator;
import java.util.Map;
import okhttp3.Headers;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes.dex */
abstract class j<T> {
    abstract void a(c.l lVar, T t) throws IOException;

    j() {
    }

    final j<Iterable<T>> a() {
        return new j<Iterable<T>>() { // from class: c.j.1
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // c.j
            public void a(c.l lVar, Iterable<T> iterable) throws IOException {
                if (iterable == null) {
                    return;
                }
                Iterator<T> it = iterable.iterator();
                while (it.hasNext()) {
                    j.this.a(lVar, it.next());
                }
            }
        };
    }

    final j<Object> b() {
        return new j<Object>() { // from class: c.j.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // c.j
            void a(c.l lVar, Object obj) throws IOException {
                if (obj == null) {
                    return;
                }
                int length = Array.getLength(obj);
                for (int i2 = 0; i2 < length; i2++) {
                    j.this.a(lVar, Array.get(obj, i2));
                }
            }
        };
    }

    static final class m extends j<Object> {
        m() {
        }

        @Override // c.j
        void a(c.l lVar, Object obj) {
            p.a(obj, "@Url parameter is null.");
            lVar.a(obj);
        }
    }

    static final class d<T> extends j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f3521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c.e<T, String> f3522b;

        d(String str, c.e<T, String> eVar) {
            this.f3521a = (String) p.a(str, "name == null");
            this.f3522b = eVar;
        }

        @Override // c.j
        void a(c.l lVar, T t) throws IOException {
            String strA;
            if (t == null || (strA = this.f3522b.a(t)) == null) {
                return;
            }
            lVar.a(this.f3521a, strA);
        }
    }

    static final class h<T> extends j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f3528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c.e<T, String> f3529b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f3530c;

        h(String str, c.e<T, String> eVar, boolean z) {
            this.f3528a = (String) p.a(str, "name == null");
            this.f3529b = eVar;
            this.f3530c = z;
        }

        @Override // c.j
        void a(c.l lVar, T t) throws IOException {
            if (t == null) {
                throw new IllegalArgumentException("Path parameter \"" + this.f3528a + "\" value must not be null.");
            }
            lVar.a(this.f3528a, this.f3529b.a(t), this.f3530c);
        }
    }

    static final class i<T> extends j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f3531a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c.e<T, String> f3532b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f3533c;

        i(String str, c.e<T, String> eVar, boolean z) {
            this.f3531a = (String) p.a(str, "name == null");
            this.f3532b = eVar;
            this.f3533c = z;
        }

        @Override // c.j
        void a(c.l lVar, T t) throws IOException {
            String strA;
            if (t == null || (strA = this.f3532b.a(t)) == null) {
                return;
            }
            lVar.b(this.f3531a, strA, this.f3533c);
        }
    }

    static final class k<T> extends j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c.e<T, String> f3536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f3537b;

        k(c.e<T, String> eVar, boolean z) {
            this.f3536a = eVar;
            this.f3537b = z;
        }

        @Override // c.j
        void a(c.l lVar, T t) throws IOException {
            if (t == null) {
                return;
            }
            lVar.b(this.f3536a.a(t), null, this.f3537b);
        }
    }

    /* JADX INFO: renamed from: c.j$j, reason: collision with other inner class name */
    static final class C0086j<T> extends j<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c.e<T, String> f3534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f3535b;

        C0086j(c.e<T, String> eVar, boolean z) {
            this.f3534a = eVar;
            this.f3535b = z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // c.j
        public void a(c.l lVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw new IllegalArgumentException("Query map was null.");
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw new IllegalArgumentException("Query map contained null key.");
                }
                T value = entry.getValue();
                if (value == null) {
                    throw new IllegalArgumentException("Query map contained null value for key '" + key + "'.");
                }
                String strA = this.f3534a.a(value);
                if (strA == null) {
                    throw new IllegalArgumentException("Query map value '" + value + "' converted to null by " + this.f3534a.getClass().getName() + " for key '" + key + "'.");
                }
                lVar.b(key, strA, this.f3535b);
            }
        }
    }

    static final class e<T> extends j<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c.e<T, String> f3523a;

        e(c.e<T, String> eVar) {
            this.f3523a = eVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // c.j
        public void a(c.l lVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw new IllegalArgumentException("Header map was null.");
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw new IllegalArgumentException("Header map contained null key.");
                }
                T value = entry.getValue();
                if (value == null) {
                    throw new IllegalArgumentException("Header map contained null value for key '" + key + "'.");
                }
                lVar.a(key, this.f3523a.a(value));
            }
        }
    }

    static final class b<T> extends j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f3516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c.e<T, String> f3517b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f3518c;

        b(String str, c.e<T, String> eVar, boolean z) {
            this.f3516a = (String) p.a(str, "name == null");
            this.f3517b = eVar;
            this.f3518c = z;
        }

        @Override // c.j
        void a(c.l lVar, T t) throws IOException {
            String strA;
            if (t == null || (strA = this.f3517b.a(t)) == null) {
                return;
            }
            lVar.c(this.f3516a, strA, this.f3518c);
        }
    }

    static final class c<T> extends j<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c.e<T, String> f3519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f3520b;

        c(c.e<T, String> eVar, boolean z) {
            this.f3519a = eVar;
            this.f3520b = z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // c.j
        public void a(c.l lVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw new IllegalArgumentException("Field map was null.");
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw new IllegalArgumentException("Field map contained null key.");
                }
                T value = entry.getValue();
                if (value == null) {
                    throw new IllegalArgumentException("Field map contained null value for key '" + key + "'.");
                }
                String strA = this.f3519a.a(value);
                if (strA == null) {
                    throw new IllegalArgumentException("Field map value '" + value + "' converted to null by " + this.f3519a.getClass().getName() + " for key '" + key + "'.");
                }
                lVar.c(key, strA, this.f3520b);
            }
        }
    }

    static final class f<T> extends j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Headers f3524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c.e<T, RequestBody> f3525b;

        f(Headers headers, c.e<T, RequestBody> eVar) {
            this.f3524a = headers;
            this.f3525b = eVar;
        }

        @Override // c.j
        void a(c.l lVar, T t) {
            if (t == null) {
                return;
            }
            try {
                lVar.a(this.f3524a, this.f3525b.a(t));
            } catch (IOException e) {
                throw new RuntimeException("Unable to convert " + t + " to RequestBody", e);
            }
        }
    }

    static final class l extends j<MultipartBody.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final l f3538a = new l();

        private l() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // c.j
        public void a(c.l lVar, MultipartBody.c cVar) {
            if (cVar != null) {
                lVar.a(cVar);
            }
        }
    }

    static final class g<T> extends j<Map<String, T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c.e<T, RequestBody> f3526a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f3527b;

        g(c.e<T, RequestBody> eVar, String str) {
            this.f3526a = eVar;
            this.f3527b = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // c.j
        public void a(c.l lVar, Map<String, T> map) throws IOException {
            if (map == null) {
                throw new IllegalArgumentException("Part map was null.");
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw new IllegalArgumentException("Part map contained null key.");
                }
                T value = entry.getValue();
                if (value == null) {
                    throw new IllegalArgumentException("Part map contained null value for key '" + key + "'.");
                }
                lVar.a(Headers.a("Content-Disposition", "form-data; name=\"" + key + "\"", "Content-Transfer-Encoding", this.f3527b), this.f3526a.a(value));
            }
        }
    }

    static final class a<T> extends j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c.e<T, RequestBody> f3515a;

        a(c.e<T, RequestBody> eVar) {
            this.f3515a = eVar;
        }

        @Override // c.j
        void a(c.l lVar, T t) {
            if (t == null) {
                throw new IllegalArgumentException("Body parameter value must not be null.");
            }
            try {
                lVar.a(this.f3515a.a(t));
            } catch (IOException e) {
                throw new RuntimeException("Unable to convert " + t + " to RequestBody", e);
            }
        }
    }
}
