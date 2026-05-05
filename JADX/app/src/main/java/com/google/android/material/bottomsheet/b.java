package com.google.android.material.bottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.i;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: loaded from: classes.dex */
public class b extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f8399a;

    @Override // androidx.appcompat.app.i, androidx.fragment.app.d
    public Dialog a(Bundle bundle) {
        return new com.google.android.material.bottomsheet.a(getContext(), e());
    }

    @Override // androidx.fragment.app.d
    public void a() {
        if (c(false)) {
            return;
        }
        super.a();
    }

    @Override // androidx.fragment.app.d
    public void b() {
        if (c(true)) {
            return;
        }
        super.b();
    }

    private boolean c(boolean z) {
        Dialog dialogC = c();
        if (!(dialogC instanceof com.google.android.material.bottomsheet.a)) {
            return false;
        }
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogC;
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorA = aVar.a();
        if (!bottomSheetBehaviorA.c() || !aVar.c()) {
            return false;
        }
        a(bottomSheetBehaviorA, z);
        return true;
    }

    private void a(BottomSheetBehavior<?> bottomSheetBehavior, boolean z) {
        this.f8399a = z;
        if (bottomSheetBehavior.e() == 5) {
            g();
            return;
        }
        if (c() instanceof com.google.android.material.bottomsheet.a) {
            ((com.google.android.material.bottomsheet.a) c()).e();
        }
        bottomSheetBehavior.a(new a());
        bottomSheetBehavior.d(5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f8399a) {
            super.b();
        } else {
            super.a();
        }
    }

    private class a extends BottomSheetBehavior.a {
        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.a
        public void a(View view, float f) {
        }

        private a() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.a
        public void a(View view, int i) {
            if (i == 5) {
                b.this.g();
            }
        }
    }
}
