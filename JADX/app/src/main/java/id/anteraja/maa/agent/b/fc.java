package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaProfileRsaViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.db.service.model.Partner;
import id.anteraja.maa.db.service.model.Profile;

/* JADX INFO: loaded from: classes2.dex */
public class fc extends fb {
    private static final ViewDataBinding.b O = null;
    private static final SparseIntArray P;
    private final id.anteraja.maa.common.b.e Q;
    private long R;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(b.f.dc, 7);
        sparseIntArray.put(b.f.ar, 8);
        sparseIntArray.put(b.f.pR, 9);
        sparseIntArray.put(b.f.us, 10);
        sparseIntArray.put(b.f.ej, 11);
        sparseIntArray.put(b.f.hB, 12);
        sparseIntArray.put(b.f.tV, 13);
        sparseIntArray.put(b.f.ju, 14);
        sparseIntArray.put(b.f.jv, 15);
        sparseIntArray.put(b.f.oc, 16);
        sparseIntArray.put(b.f.jw, 17);
        sparseIntArray.put(b.f.dk, 18);
        sparseIntArray.put(b.f.dP, 19);
        sparseIntArray.put(b.f.te, 20);
        sparseIntArray.put(b.f.ev, 21);
        sparseIntArray.put(b.f.ly, 22);
        sparseIntArray.put(b.f.lH, 23);
        sparseIntArray.put(b.f.lI, 24);
        sparseIntArray.put(b.f.qz, 25);
        sparseIntArray.put(b.f.lJ, 26);
        sparseIntArray.put(b.f.rE, 27);
        sparseIntArray.put(b.f.lK, 28);
        sparseIntArray.put(b.f.oe, 29);
        sparseIntArray.put(b.f.lL, 30);
        sparseIntArray.put(b.f.rc, 31);
        sparseIntArray.put(b.f.tf, 32);
        sparseIntArray.put(b.f.ew, 33);
        sparseIntArray.put(b.f.mu, 34);
        sparseIntArray.put(b.f.pu, 35);
        sparseIntArray.put(b.f.mv, 36);
        sparseIntArray.put(b.f.nW, 37);
    }

    public fc(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 38, O, P));
    }

    private fc(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 3, (AppCompatImageView) objArr[8], (ConstraintLayout) objArr[7], (ConstraintLayout) objArr[18], (ConstraintLayout) objArr[19], (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[11], (ConstraintLayout) objArr[21], (ConstraintLayout) objArr[33], (Guideline) objArr[12], (ImageView) objArr[14], (ImageView) objArr[15], (ImageView) objArr[17], (FontTextView) objArr[22], (FontTextView) objArr[23], (FontTextView) objArr[24], (FontTextView) objArr[26], (FontTextView) objArr[28], (FontTextView) objArr[30], (FontTextView) objArr[34], (FontTextView) objArr[36], (FontTextView) objArr[37], (FontTextView) objArr[16], (FontTextView) objArr[29], (FontTextView) objArr[35], (FontTextView) objArr[9], (FontTextView) objArr[25], (FontTextView) objArr[2], (FontTextView) objArr[1], (FontTextView) objArr[31], (FontTextView) objArr[3], (FontTextView) objArr[27], (FontTextView) objArr[5], (FontTextView) objArr[4], (FontTextView) objArr[20], (FontTextView) objArr[32], (FontTextView) objArr[13], (CardView) objArr[10]);
        this.R = -1L;
        this.g.setTag(null);
        this.Q = objArr[6] != null ? id.anteraja.maa.common.b.e.a((View) objArr[6]) : null;
        this.C.setTag(null);
        this.D.setTag(null);
        this.F.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.R = 16L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.R != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.fb
    public void a(MaaProfileRsaViewModel maaProfileRsaViewModel) {
        this.N = maaProfileRsaViewModel;
        synchronized (this) {
            this.R |= 8;
        }
        a(id.anteraja.maa.agent.a.f11178b);
        super.e();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        if (i == 0) {
            return a((androidx.lifecycle.w<String>) obj, i2);
        }
        if (i == 1) {
            return b((androidx.lifecycle.w<Partner>) obj, i2);
        }
        if (i != 2) {
            return false;
        }
        return c((androidx.lifecycle.w) obj, i2);
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.R |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<Partner> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.R |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<Profile> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.R |= 4;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008b  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            r19 = this;
            r1 = r19
            monitor-enter(r19)
            long r2 = r1.R     // Catch: java.lang.Throwable -> Lbc
            r4 = 0
            r1.R = r4     // Catch: java.lang.Throwable -> Lbc
            monitor-exit(r19)     // Catch: java.lang.Throwable -> Lbc
            id.anteraja.maa.agent.f.bo r0 = r1.N
            r6 = 31
            long r6 = r6 & r2
            r8 = 26
            r10 = 25
            r12 = 28
            r14 = 0
            int r15 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r15 == 0) goto L8f
            long r6 = r2 & r10
            int r15 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r15 == 0) goto L35
            if (r0 == 0) goto L27
            androidx.lifecycle.w r6 = r0.n()
            goto L28
        L27:
            r6 = r14
        L28:
            r7 = 0
            r1.a(r7, r6)
            if (r6 == 0) goto L35
            java.lang.Object r6 = r6.a()
            java.lang.String r6 = (java.lang.String) r6
            goto L36
        L35:
            r6 = r14
        L36:
            long r15 = r2 & r8
            int r7 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r7 == 0) goto L59
            if (r0 == 0) goto L43
            androidx.lifecycle.w r7 = r0.h()
            goto L44
        L43:
            r7 = r14
        L44:
            r15 = 1
            r1.a(r15, r7)
            if (r7 == 0) goto L51
            java.lang.Object r7 = r7.a()
            id.anteraja.maa.db.service.model.Partner r7 = (id.anteraja.maa.db.service.model.Partner) r7
            goto L52
        L51:
            r7 = r14
        L52:
            if (r7 == 0) goto L59
            java.lang.String r7 = r7.getName()
            goto L5a
        L59:
            r7 = r14
        L5a:
            long r15 = r2 & r12
            int r17 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r17 == 0) goto L8b
            if (r0 == 0) goto L67
            androidx.lifecycle.w r0 = r0.g()
            goto L68
        L67:
            r0 = r14
        L68:
            r15 = 2
            r1.a(r15, r0)
            if (r0 == 0) goto L75
            java.lang.Object r0 = r0.a()
            id.anteraja.maa.db.service.model.Profile r0 = (id.anteraja.maa.db.service.model.Profile) r0
            goto L76
        L75:
            r0 = r14
        L76:
            if (r0 == 0) goto L8b
            java.lang.String r14 = r0.getPhoneNo()
            java.lang.String r15 = r0.getBankAcct()
            java.lang.String r0 = r0.getRefId()
            r18 = r15
            r15 = r6
            r6 = r14
            r14 = r18
            goto L93
        L8b:
            r15 = r6
            r0 = r14
            r6 = r0
            goto L93
        L8f:
            r0 = r14
            r6 = r0
            r7 = r6
            r15 = r7
        L93:
            long r12 = r12 & r2
            int r16 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r16 == 0) goto La7
            id.anteraja.maa.common.utils.ui.FontTextView r12 = r1.C
            androidx.databinding.a.c.a(r12, r14)
            id.anteraja.maa.common.utils.ui.FontTextView r12 = r1.D
            androidx.databinding.a.c.a(r12, r0)
            id.anteraja.maa.common.utils.ui.FontTextView r0 = r1.F
            androidx.databinding.a.c.a(r0, r6)
        La7:
            long r8 = r8 & r2
            int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r0 == 0) goto Lb1
            id.anteraja.maa.common.utils.ui.FontTextView r0 = r1.H
            androidx.databinding.a.c.a(r0, r7)
        Lb1:
            long r2 = r2 & r10
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto Lbb
            id.anteraja.maa.common.utils.ui.FontTextView r0 = r1.I
            androidx.databinding.a.c.a(r0, r15)
        Lbb:
            return
        Lbc:
            r0 = move-exception
            monitor-exit(r19)     // Catch: java.lang.Throwable -> Lbc
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.fc.b():void");
    }
}
