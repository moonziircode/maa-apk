package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaRequestOtpViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class dc extends db {
    private static final ViewDataBinding.b n = null;
    private static final SparseIntArray o;
    private final CoordinatorLayout p;
    private androidx.databinding.f q;
    private long r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        o = sparseIntArray;
        sparseIntArray.put(b.f.ln, 3);
        sparseIntArray.put(b.f.jB, 4);
        sparseIntArray.put(b.f.gd, 5);
        sparseIntArray.put(b.f.kh, 6);
        sparseIntArray.put(b.f.hZ, 7);
        sparseIntArray.put(b.f.lm, 8);
        sparseIntArray.put(b.f.bC, 9);
        sparseIntArray.put(b.f.aB, 10);
    }

    public dc(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 11, n, o));
    }

    private dc(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 2, (FontTextView) objArr[10], (Button) objArr[9], (TextInputEditText) objArr[2], (FontTextView) objArr[5], (Guideline) objArr[7], (AppCompatImageView) objArr[4], (FontTextView) objArr[6], (ConstraintLayout) objArr[8], (ConstraintLayout) objArr[3], (TextInputLayout) objArr[1]);
        this.q = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.dc.1
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(dc.this.e);
                MaaRequestOtpViewModel maaRequestOtpViewModel = dc.this.m;
                if (maaRequestOtpViewModel != null) {
                    androidx.lifecycle.w<String> wVarC = maaRequestOtpViewModel.c();
                    if (wVarC != null) {
                        wVarC.b(strA);
                    }
                }
            }
        };
        this.r = -1L;
        this.e.setTag(null);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArr[0];
        this.p = coordinatorLayout;
        coordinatorLayout.setTag(null);
        this.l.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.r = 8L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.r != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.db
    public void a(MaaRequestOtpViewModel maaRequestOtpViewModel) {
        this.m = maaRequestOtpViewModel;
        synchronized (this) {
            this.r |= 4;
        }
        a(id.anteraja.maa.agent.a.f11178b);
        super.e();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        if (i == 0) {
            return a((androidx.lifecycle.w<String>) obj, i2);
        }
        if (i != 1) {
            return false;
        }
        return b((androidx.lifecycle.w<String>) obj, i2);
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.r |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.r |= 2;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            r14 = this;
            monitor-enter(r14)
            long r0 = r14.r     // Catch: java.lang.Throwable -> L7c
            r2 = 0
            r14.r = r2     // Catch: java.lang.Throwable -> L7c
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L7c
            id.anteraja.maa.agent.f.bw r4 = r14.m
            r5 = 15
            long r5 = r5 & r0
            r7 = 13
            r9 = 14
            r11 = 0
            int r12 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r12 == 0) goto L4f
            long r5 = r0 & r7
            int r12 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r12 == 0) goto L31
            if (r4 == 0) goto L23
            androidx.lifecycle.w r5 = r4.b()
            goto L24
        L23:
            r5 = r11
        L24:
            r6 = 0
            r14.a(r6, r5)
            if (r5 == 0) goto L31
            java.lang.Object r5 = r5.a()
            java.lang.String r5 = (java.lang.String) r5
            goto L32
        L31:
            r5 = r11
        L32:
            long r12 = r0 & r9
            int r6 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r6 == 0) goto L4d
            if (r4 == 0) goto L3f
            androidx.lifecycle.w r4 = r4.c()
            goto L40
        L3f:
            r4 = r11
        L40:
            r6 = 1
            r14.a(r6, r4)
            if (r4 == 0) goto L4d
            java.lang.Object r4 = r4.a()
            java.lang.String r4 = (java.lang.String) r4
            goto L51
        L4d:
            r4 = r11
            goto L51
        L4f:
            r4 = r11
            r5 = r4
        L51:
            long r9 = r9 & r0
            int r6 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r6 == 0) goto L5b
            com.google.android.material.textfield.TextInputEditText r6 = r14.e
            androidx.databinding.a.c.a(r6, r4)
        L5b:
            r9 = 8
            long r9 = r9 & r0
            int r4 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r4 == 0) goto L71
            com.google.android.material.textfield.TextInputEditText r4 = r14.e
            r6 = r11
            androidx.databinding.a.c$b r6 = (androidx.databinding.a.c.b) r6
            r9 = r11
            androidx.databinding.a.c$c r9 = (androidx.databinding.a.c.InterfaceC0051c) r9
            androidx.databinding.a.c$a r11 = (androidx.databinding.a.c.a) r11
            androidx.databinding.f r10 = r14.q
            androidx.databinding.a.c.a(r4, r6, r9, r11, r10)
        L71:
            long r0 = r0 & r7
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L7b
            com.google.android.material.textfield.TextInputLayout r0 = r14.l
            r0.setError(r5)
        L7b:
            return
        L7c:
            r0 = move-exception
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L7c
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.dc.b():void");
    }
}
