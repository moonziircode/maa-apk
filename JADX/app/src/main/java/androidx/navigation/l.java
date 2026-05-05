package androidx.navigation;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f2834a = Pattern.compile("^[a-zA-Z]+[+\\w\\-.]*:");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<String> f2835b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Pattern f2836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f2837d;

    l(String str) {
        StringBuilder sb = new StringBuilder("^");
        if (!f2834a.matcher(str).find()) {
            sb.append("http[s]?://");
        }
        Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(str);
        boolean z = !str.contains(".*");
        int iEnd = 0;
        while (matcher.find()) {
            this.f2835b.add(matcher.group(1));
            sb.append(Pattern.quote(str.substring(iEnd, matcher.start())));
            sb.append("(.+?)");
            iEnd = matcher.end();
            z = false;
        }
        if (iEnd < str.length()) {
            sb.append(Pattern.quote(str.substring(iEnd)));
        }
        this.f2836c = Pattern.compile(sb.toString().replace(".*", "\\E.*\\Q"));
        this.f2837d = z;
    }

    boolean a() {
        return this.f2837d;
    }

    Bundle a(Uri uri, Map<String, h> map) {
        Matcher matcher = this.f2836c.matcher(uri.toString());
        if (!matcher.matches()) {
            return null;
        }
        Bundle bundle = new Bundle();
        int size = this.f2835b.size();
        int i = 0;
        while (i < size) {
            String str = this.f2835b.get(i);
            i++;
            String strDecode = Uri.decode(matcher.group(i));
            h hVar = map.get(str);
            if (hVar != null) {
                try {
                    hVar.b().a(bundle, str, strDecode);
                } catch (IllegalArgumentException unused) {
                    return null;
                }
            } else {
                bundle.putString(str, strDecode);
            }
        }
        return bundle;
    }
}
