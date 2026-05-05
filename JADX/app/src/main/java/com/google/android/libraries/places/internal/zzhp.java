package com.google.android.libraries.places.internal;

import java.io.IOException;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
final class zzhp extends zzhs {
    zzhp(String str, String str2, @NullableDecl Character ch) {
        this(new zzhn(str, str2.toCharArray()), ch);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InlineMethods
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to process method for inline: com.google.android.libraries.places.internal.zzhn.zza(com.google.android.libraries.places.internal.zzhn):char[]
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:80)
        	at jadx.core.dex.visitors.InlineMethods.visit(InlineMethods.java:50)
        Caused by: java.lang.ArrayIndexOutOfBoundsException: Index 14 out of bounds for length 13
        	at java.base/java.util.ArrayList.add(ArrayList.java:485)
        	at java.base/java.util.ArrayList.add(ArrayList.java:497)
        	at jadx.core.utils.ListUtils.safeReplace(ListUtils.java:123)
        	at jadx.core.dex.visitors.InlineMethods.replaceClsUsage(InlineMethods.java:191)
        	at jadx.core.dex.visitors.InlineMethods.lambda$updateUsageInfo$0(InlineMethods.java:183)
        	at jadx.core.dex.nodes.InsnNode.visitInsns(InsnNode.java:301)
        	at jadx.core.dex.visitors.InlineMethods.updateUsageInfo(InlineMethods.java:162)
        	at jadx.core.dex.visitors.InlineMethods.inlineMethod(InlineMethods.java:93)
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:78)
        	... 1 more
        */
    private zzhp(com.google.android.libraries.places.internal.zzhn r1, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Character r2) {
        /*
            r0 = this;
            r0.<init>(r1, r2)
            char[] r1 = com.google.android.libraries.places.internal.zzhn.zza(r1)
            int r1 = r1.length
            r2 = 64
            if (r1 != r2) goto Le
            r1 = 1
            goto Lf
        Le:
            r1 = 0
        Lf:
            com.google.android.libraries.places.internal.zzgg.zza(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzhp.<init>(com.google.android.libraries.places.internal.zzhn, java.lang.Character):void");
    }

    @Override // com.google.android.libraries.places.internal.zzhs, com.google.android.libraries.places.internal.zzho
    final void zza(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
        zzgg.zza(appendable);
        int i3 = i2 + 0;
        int i4 = 0;
        zzgg.zza(0, i3, bArr.length);
        while (i2 >= 3) {
            int i5 = i4 + 1;
            int i6 = i5 + 1;
            int i7 = ((bArr[i5] & 255) << 8) | ((bArr[i4] & 255) << 16);
            i4 = i6 + 1;
            int i8 = i7 | (bArr[i6] & 255);
            appendable.append(this.zza.zza(i8 >>> 18));
            appendable.append(this.zza.zza((i8 >>> 12) & 63));
            appendable.append(this.zza.zza((i8 >>> 6) & 63));
            appendable.append(this.zza.zza(i8 & 63));
            i2 -= 3;
        }
        if (i4 < i3) {
            zzb(appendable, bArr, i4, i3 - i4);
        }
    }
}
