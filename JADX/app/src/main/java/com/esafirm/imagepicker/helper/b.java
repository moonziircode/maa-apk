package com.esafirm.imagepicker.helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4551a;

    public b(Context context) {
        this.f4551a = context;
    }

    public void a(String str) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(this.f4551a).edit();
        editorEdit.putBoolean(str, true);
        editorEdit.apply();
    }

    public boolean b(String str) {
        return PreferenceManager.getDefaultSharedPreferences(this.f4551a).getBoolean(str, false);
    }
}
