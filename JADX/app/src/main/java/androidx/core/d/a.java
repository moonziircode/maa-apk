package androidx.core.d;

import android.util.Base64;
import androidx.core.f.f;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f1960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<List<byte[]>> f1961d;
    private final int e;
    private final String f;

    public a(String str, String str2, String str3, List<List<byte[]>> list) {
        String str4 = (String) f.a(str);
        this.f1958a = str4;
        String str5 = (String) f.a(str2);
        this.f1959b = str5;
        String str6 = (String) f.a(str3);
        this.f1960c = str6;
        this.f1961d = (List) f.a(list);
        this.e = 0;
        this.f = str4 + "-" + str5 + "-" + str6;
    }

    public String a() {
        return this.f1958a;
    }

    public String b() {
        return this.f1959b;
    }

    public String c() {
        return this.f1960c;
    }

    public List<List<byte[]>> d() {
        return this.f1961d;
    }

    public int e() {
        return this.e;
    }

    public String f() {
        return this.f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f1958a + ", mProviderPackage: " + this.f1959b + ", mQuery: " + this.f1960c + ", mCertificates:");
        for (int i = 0; i < this.f1961d.size(); i++) {
            sb.append(" [");
            List<byte[]> list = this.f1961d.get(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.e);
        return sb.toString();
    }
}
