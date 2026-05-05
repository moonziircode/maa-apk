package com.a.a.a;

import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: loaded from: classes.dex */
class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f3577a;

    a(i iVar) {
        this.f3577a = iVar;
    }

    @Override // com.a.a.a.b
    public h a(com.a.a.n<?> nVar, Map<String, String> map) throws com.a.a.a, IOException {
        try {
            HttpResponse httpResponseB = this.f3577a.b(nVar, map);
            int statusCode = httpResponseB.getStatusLine().getStatusCode();
            Header[] allHeaders = httpResponseB.getAllHeaders();
            ArrayList arrayList = new ArrayList(allHeaders.length);
            for (Header header : allHeaders) {
                arrayList.add(new com.a.a.g(header.getName(), header.getValue()));
            }
            if (httpResponseB.getEntity() == null) {
                return new h(statusCode, arrayList);
            }
            long contentLength = httpResponseB.getEntity().getContentLength();
            if (((int) contentLength) != contentLength) {
                throw new IOException("Response too large: " + contentLength);
            }
            return new h(statusCode, arrayList, (int) httpResponseB.getEntity().getContentLength(), httpResponseB.getEntity().getContent());
        } catch (ConnectTimeoutException e) {
            throw new SocketTimeoutException(e.getMessage());
        }
    }
}
