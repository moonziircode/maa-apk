package com.google.android.gms.f.d;

import com.karumi.dexter.R;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class ez extends IOException {
    ez(int i, int i2) {
        StringBuilder sb = new StringBuilder(R.styleable.AppCompatTheme_textColorAlertDialogListItem);
        sb.append("CodedOutputStream was writing to a flat byte array and ran out of space (pos ");
        sb.append(i);
        sb.append(" limit ");
        sb.append(i2);
        sb.append(").");
        super(sb.toString());
    }
}
