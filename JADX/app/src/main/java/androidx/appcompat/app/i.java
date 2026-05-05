package androidx.appcompat.app;

import android.app.Dialog;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class i extends androidx.fragment.app.d {
    @Override // androidx.fragment.app.d
    public Dialog a(Bundle bundle) {
        return new h(getContext(), e());
    }

    @Override // androidx.fragment.app.d
    public void a(Dialog dialog, int i) {
        if (dialog instanceof h) {
            h hVar = (h) dialog;
            if (i != 1 && i != 2) {
                if (i != 3) {
                    return;
                } else {
                    dialog.getWindow().addFlags(24);
                }
            }
            hVar.a(1);
            return;
        }
        super.a(dialog, i);
    }
}
