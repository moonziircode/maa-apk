package org.apache.b.a;

import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes2.dex */
public class q extends ZipException {
    static String a(u uVar) {
        return uVar.getName() + "'s size exceeds the limit of 4GByte.";
    }

    public q(String str) {
        super(str);
    }
}
