package com.a.a.a;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.ProtocolVersion;
import org.apache.http.entity.BasicHttpEntity;
import org.apache.http.message.BasicHeader;
import org.apache.http.message.BasicHttpResponse;
import org.apache.http.message.BasicStatusLine;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements i {
    public abstract h a(com.a.a.n<?> nVar, Map<String, String> map) throws com.a.a.a, IOException;

    @Override // com.a.a.a.i
    @Deprecated
    public final HttpResponse b(com.a.a.n<?> nVar, Map<String, String> map) throws com.a.a.a, IOException {
        h hVarA = a(nVar, map);
        BasicHttpResponse basicHttpResponse = new BasicHttpResponse(new BasicStatusLine(new ProtocolVersion("HTTP", 1, 1), hVarA.a(), BuildConfig.FLAVOR));
        ArrayList arrayList = new ArrayList();
        for (com.a.a.g gVar : hVarA.b()) {
            arrayList.add(new BasicHeader(gVar.a(), gVar.b()));
        }
        basicHttpResponse.setHeaders((Header[]) arrayList.toArray(new Header[0]));
        InputStream inputStreamD = hVarA.d();
        if (inputStreamD != null) {
            BasicHttpEntity basicHttpEntity = new BasicHttpEntity();
            basicHttpEntity.setContent(inputStreamD);
            basicHttpEntity.setContentLength(hVarA.c());
            basicHttpResponse.setEntity(basicHttpEntity);
        }
        return basicHttpResponse;
    }
}
