package com.karumi.dexter.listener;

import android.view.View;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;

/* JADX INFO: loaded from: classes2.dex */
public class SnackbarUtils {
    public static void show(View view, String str, int i, String str2, View.OnClickListener onClickListener, BaseTransientBottomBar.a<Snackbar> aVar) {
        Snackbar snackbarA = Snackbar.a(view, str, i);
        if (str2 != null && onClickListener != null) {
            snackbarA.a(str2, onClickListener);
        }
        if (aVar != null) {
            snackbarA.a(aVar);
        }
        snackbarA.e();
    }
}
