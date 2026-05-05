package id.anteraja.maa.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.R;
import id.anteraja.maa.agent.viewmodel.MaaPartnerViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class w extends v {
    private static final ViewDataBinding.b J = null;
    private static final SparseIntArray K;
    private final id.anteraja.maa.common.b.e L;
    private final ConstraintLayout M;
    private long N;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.tvHalo, 6);
        sparseIntArray.put(R.id.icNotif, 7);
        sparseIntArray.put(R.id.icSignOut, 8);
        sparseIntArray.put(R.id.viewMenu, 9);
        sparseIntArray.put(R.id.labelKomisi, 10);
        sparseIntArray.put(R.id.clContent, 11);
        sparseIntArray.put(R.id.clMenu, 12);
        sparseIntArray.put(R.id.cvDetailKomisi, 13);
        sparseIntArray.put(R.id.ftvName1, 14);
        sparseIntArray.put(R.id.btnDownload1, 15);
        sparseIntArray.put(R.id.cvDokumentasi, 16);
        sparseIntArray.put(R.id.ftvName2, 17);
        sparseIntArray.put(R.id.btnDownload2, 18);
        sparseIntArray.put(R.id.cvJadwal, 19);
        sparseIntArray.put(R.id.ftvName3, 20);
        sparseIntArray.put(R.id.btnDownload3, 21);
        sparseIntArray.put(R.id.cvPengajuan, 22);
        sparseIntArray.put(R.id.ftvName4, 23);
        sparseIntArray.put(R.id.btnDownload4, 24);
        sparseIntArray.put(R.id.cvPengaturan, 25);
        sparseIntArray.put(R.id.ftvName5, 26);
        sparseIntArray.put(R.id.btnDownload5, 27);
        sparseIntArray.put(R.id.cvAddressBook, 28);
        sparseIntArray.put(R.id.ftvName6, 29);
        sparseIntArray.put(R.id.btnDownload6, 30);
        sparseIntArray.put(R.id.tvCallCs, 31);
        sparseIntArray.put(R.id.tvVersion, 32);
        sparseIntArray.put(R.id.tvAppName, 33);
    }

    public w(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 34, J, K));
    }

    private w(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 4, (ImageView) objArr[15], (ImageView) objArr[18], (ImageView) objArr[21], (ImageView) objArr[24], (ImageView) objArr[27], (ImageView) objArr[30], (ConstraintLayout) objArr[11], (ConstraintLayout) objArr[12], (ConstraintLayout) objArr[0], (FontTextView) objArr[2], (CardView) objArr[28], (CardView) objArr[13], (CardView) objArr[16], (CardView) objArr[19], (CardView) objArr[22], (CardView) objArr[25], (FontTextView) objArr[14], (FontTextView) objArr[17], (FontTextView) objArr[20], (FontTextView) objArr[23], (FontTextView) objArr[26], (FontTextView) objArr[29], (AppCompatImageView) objArr[7], (AppCompatImageView) objArr[8], (FontTextView) objArr[10], (FontTextView) objArr[3], (FontTextView) objArr[33], (FontTextView) objArr[31], (FontTextView) objArr[6], (FontTextView) objArr[1], (FontTextView) objArr[32], (CardView) objArr[9]);
        this.N = -1L;
        this.k.setTag(null);
        this.l.setTag(null);
        this.L = objArr[5] != null ? id.anteraja.maa.common.b.e.a((View) objArr[5]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[4];
        this.M = constraintLayout;
        constraintLayout.setTag(null);
        this.B.setTag(null);
        this.F.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.N = 32L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.N != 0;
        }
    }

    @Override // id.anteraja.maa.b.v
    public void a(MaaPartnerViewModel maaPartnerViewModel) {
        this.I = maaPartnerViewModel;
        synchronized (this) {
            this.N |= 16;
        }
        a(3);
        super.e();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        if (i == 0) {
            return a((androidx.lifecycle.w<String>) obj, i2);
        }
        if (i == 1) {
            return b((androidx.lifecycle.w<String>) obj, i2);
        }
        if (i == 2) {
            return c((androidx.lifecycle.w) obj, i2);
        }
        if (i != 3) {
            return false;
        }
        return d((androidx.lifecycle.w) obj, i2);
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.N |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.N |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.N |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.N |= 8;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0097  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.b.w.b():void");
    }
}
