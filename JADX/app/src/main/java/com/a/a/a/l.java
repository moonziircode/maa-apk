package com.a.a.a;

import com.a.a.p;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class l extends m<JSONObject> {
    public l(int i, String str, JSONObject jSONObject, p.b<JSONObject> bVar, p.a aVar) {
        super(i, str, jSONObject == null ? null : jSONObject.toString(), bVar, aVar);
    }

    public l(String str, JSONObject jSONObject, p.b<JSONObject> bVar, p.a aVar) {
        this(jSONObject == null ? 0 : 1, str, jSONObject, bVar, aVar);
    }

    @Override // com.a.a.a.m, com.a.a.n
    protected com.a.a.p<JSONObject> parseNetworkResponse(com.a.a.k kVar) {
        try {
            return com.a.a.p.a(new JSONObject(new String(kVar.f3635b, g.a(kVar.f3636c, "utf-8"))), g.a(kVar));
        } catch (UnsupportedEncodingException e) {
            return com.a.a.p.a(new com.a.a.m(e));
        } catch (JSONException e2) {
            return com.a.a.p.a(new com.a.a.m(e2));
        }
    }
}
