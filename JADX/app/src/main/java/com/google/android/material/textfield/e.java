package com.google.android.material.textfield;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: loaded from: classes.dex */
abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    TextInputLayout f8867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Context f8868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    CheckableImageButton f8869c;

    abstract void a();

    void a(boolean z) {
    }

    boolean a(int i) {
        return true;
    }

    boolean b() {
        return false;
    }

    e(TextInputLayout textInputLayout) {
        this.f8867a = textInputLayout;
        this.f8868b = textInputLayout.getContext();
        this.f8869c = textInputLayout.getEndIconView();
    }
}
