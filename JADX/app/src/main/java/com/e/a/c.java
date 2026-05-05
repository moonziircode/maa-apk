package com.e.a;

import android.util.Log;
import com.e.a.a;
import java.util.Comparator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
class c implements Comparator<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4439a = a.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Pattern f4440b = Pattern.compile(".*_upgrade_([0-9]+)-([0-9]+).*");

    c() {
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(String str, String str2) {
        Matcher matcher = this.f4440b.matcher(str);
        Matcher matcher2 = this.f4440b.matcher(str2);
        if (!matcher.matches()) {
            Log.w(f4439a, "could not parse upgrade script file: " + str);
            throw new a.C0111a("Invalid upgrade script file");
        }
        if (!matcher2.matches()) {
            Log.w(f4439a, "could not parse upgrade script file: " + str2);
            throw new a.C0111a("Invalid upgrade script file");
        }
        int iIntValue = Integer.valueOf(matcher.group(1)).intValue();
        int iIntValue2 = Integer.valueOf(matcher2.group(1)).intValue();
        int iIntValue3 = Integer.valueOf(matcher.group(2)).intValue();
        int iIntValue4 = Integer.valueOf(matcher2.group(2)).intValue();
        if (iIntValue != iIntValue2) {
            return iIntValue < iIntValue2 ? -1 : 1;
        }
        if (iIntValue3 == iIntValue4) {
            return 0;
        }
        return iIntValue3 < iIntValue4 ? -1 : 1;
    }
}
