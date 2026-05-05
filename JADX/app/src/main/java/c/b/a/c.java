package c.b.a;

import c.e;
import com.google.gson.f;
import com.google.gson.m;
import com.google.gson.v;
import java.io.IOException;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes.dex */
final class c<T> implements e<ResponseBody, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f3483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v<T> f3484b;

    c(f fVar, v<T> vVar) {
        this.f3483a = fVar;
        this.f3484b = vVar;
    }

    @Override // c.e
    public T a(ResponseBody responseBody) throws IOException {
        com.google.gson.c.a aVarA = this.f3483a.a(responseBody.f());
        try {
            T tB = this.f3484b.b(aVarA);
            if (aVarA.f() == com.google.gson.c.b.END_DOCUMENT) {
                return tB;
            }
            throw new m("JSON document was not fully consumed.");
        } finally {
            responseBody.close();
        }
    }
}
