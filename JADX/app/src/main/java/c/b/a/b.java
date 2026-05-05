package c.b.a;

import c.e;
import com.google.gson.f;
import com.google.gson.v;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;

/* JADX INFO: loaded from: classes.dex */
final class b<T> implements e<T, RequestBody> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final MediaType f3479a = MediaType.b("application/json; charset=UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Charset f3480b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f3481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v<T> f3482d;

    b(f fVar, v<T> vVar) {
        this.f3481c = fVar;
        this.f3482d = vVar;
    }

    @Override // c.e
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RequestBody a(T t) throws IOException {
        Buffer buffer = new Buffer();
        com.google.gson.c.c cVarA = this.f3481c.a((Writer) new OutputStreamWriter(buffer.d(), f3480b));
        this.f3482d.a(cVarA, t);
        cVarA.close();
        return RequestBody.a(f3479a, buffer.r());
    }
}
