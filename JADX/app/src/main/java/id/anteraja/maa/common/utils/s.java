package id.anteraja.maa.common.utils;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001¨\u0006\u0003"}, d2 = {"hidePhoneNumber", BuildConfig.FLAVOR, "phone", "common_release"}, k = 2, mv = {1, 1, 15})
public final class s {
    public static final String a(String str) {
        String str2;
        kotlin.jvm.internal.j.c(str, "phone");
        String str3 = str;
        int i = 0;
        String str4 = BuildConfig.FLAVOR;
        int i2 = 0;
        while (i < str3.length()) {
            char cCharAt = str3.charAt(i);
            int i3 = i2 + 1;
            if (i2 > 3 && i2 < str.length() - 4) {
                str2 = str4 + "*";
            } else {
                str2 = str4 + cCharAt;
            }
            str4 = str2;
            i++;
            i2 = i3;
        }
        return str4;
    }
}
