package id.anteraja.maa.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.R;
import id.anteraja.maa.agent.viewmodel.MaaPartnerViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ac extends ab {
    private static final ViewDataBinding.b K = null;
    private static final SparseIntArray L;
    private final ConstraintLayout M;
    private long N;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.tvTitle, 2);
        sparseIntArray.put(R.id.clProfile, 3);
        sparseIntArray.put(R.id.ivProfile, 4);
        sparseIntArray.put(R.id.ivChevron, 5);
        sparseIntArray.put(R.id.tvName, 6);
        sparseIntArray.put(R.id.totalKomisi, 7);
        sparseIntArray.put(R.id.clMenu, 8);
        sparseIntArray.put(R.id.cvDetailKomisi, 9);
        sparseIntArray.put(R.id.ftvName1, 10);
        sparseIntArray.put(R.id.btnDownload1, 11);
        sparseIntArray.put(R.id.clJadwal, 12);
        sparseIntArray.put(R.id.ftvName3, 13);
        sparseIntArray.put(R.id.btnDownload3, 14);
        sparseIntArray.put(R.id.clDoc, 15);
        sparseIntArray.put(R.id.ftvName2, 16);
        sparseIntArray.put(R.id.btnDownload2, 17);
        sparseIntArray.put(R.id.clSettings, 18);
        sparseIntArray.put(R.id.ftvName5, 19);
        sparseIntArray.put(R.id.btnDownload5, 20);
        sparseIntArray.put(R.id.clSettingPrinter, 21);
        sparseIntArray.put(R.id.ftvName7, 22);
        sparseIntArray.put(R.id.btnDownload7, 23);
        sparseIntArray.put(R.id.clTransactionReport, 24);
        sparseIntArray.put(R.id.tvReport, 25);
        sparseIntArray.put(R.id.ivReport, 26);
        sparseIntArray.put(R.id.ftvName6, 27);
        sparseIntArray.put(R.id.btnDownload6, 28);
        sparseIntArray.put(R.id.clUbahPassword, 29);
        sparseIntArray.put(R.id.btnUbahPassword, 30);
        sparseIntArray.put(R.id.btnLogOut, 31);
        sparseIntArray.put(R.id.tvVersion, 32);
        sparseIntArray.put(R.id.tvAppName, 33);
    }

    public ac(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 34, K, L));
    }

    private ac(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 1, (ImageView) objArr[11], (ImageView) objArr[17], (ImageView) objArr[14], (ImageView) objArr[20], (ImageView) objArr[28], (ImageView) objArr[23], (FontButton) objArr[31], (FontButton) objArr[30], (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[15], (ConstraintLayout) objArr[12], (ConstraintLayout) objArr[8], (ConstraintLayout) objArr[3], (ConstraintLayout) objArr[21], (ConstraintLayout) objArr[18], (ConstraintLayout) objArr[24], (ConstraintLayout) objArr[29], (ConstraintLayout) objArr[9], (FontTextView) objArr[10], (FontTextView) objArr[16], (FontTextView) objArr[13], (FontTextView) objArr[19], (FontTextView) objArr[27], (FontTextView) objArr[22], (ImageView) objArr[5], (ImageView) objArr[4], (ImageView) objArr[26], (FontTextView) objArr[7], (FontTextView) objArr[33], (FontTextView) objArr[6], (FontTextView) objArr[25], (FontTextView) objArr[2], (FontTextView) objArr[32]);
        this.N = -1L;
        this.k.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.M = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.N = 4L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.N != 0;
        }
    }

    @Override // id.anteraja.maa.b.ab
    public void a(MaaPartnerViewModel maaPartnerViewModel) {
        this.J = maaPartnerViewModel;
        synchronized (this) {
            this.N |= 2;
        }
        a(3);
        super.e();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return a((androidx.lifecycle.w<Integer>) obj, i2);
    }

    private boolean a(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.N |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        long j;
        synchronized (this) {
            j = this.N;
            this.N = 0L;
        }
        MaaPartnerViewModel maaPartnerViewModel = this.J;
        long j2 = j & 7;
        int iA = 0;
        if (j2 != 0) {
            androidx.lifecycle.w<Integer> wVarL = maaPartnerViewModel != null ? maaPartnerViewModel.l() : null;
            a(0, wVarL);
            iA = ViewDataBinding.a(wVarL != null ? wVarL.a() : null);
        }
        if (j2 != 0) {
            this.k.setVisibility(iA);
        }
    }
}
