package com.google.android.gms.common;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class m extends androidx.fragment.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Dialog f5215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DialogInterface.OnCancelListener f5216b;

    @Override // androidx.fragment.app.d
    public Dialog a(Bundle bundle) {
        if (this.f5215a == null) {
            b(false);
        }
        return this.f5215a;
    }

    @Override // androidx.fragment.app.d, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f5216b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    public static m a(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        m mVar = new m();
        Dialog dialog2 = (Dialog) com.google.android.gms.common.internal.q.a(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        mVar.f5215a = dialog2;
        if (onCancelListener != null) {
            mVar.f5216b = onCancelListener;
        }
        return mVar;
    }

    @Override // androidx.fragment.app.d
    public void a(androidx.fragment.app.n nVar, String str) {
        super.a(nVar, str);
    }
}
