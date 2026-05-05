package id.anteraja.maa.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.R;
import id.anteraja.maa.agent.viewmodel.MaaProfileRsaViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class y extends x {
    private static final ViewDataBinding.b S = null;
    private static final SparseIntArray T;
    private final id.anteraja.maa.common.b.e U;
    private final ConstraintLayout V;
    private long W;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        T = sparseIntArray;
        sparseIntArray.put(R.id.tvHalo, 8);
        sparseIntArray.put(R.id.icNotif, 9);
        sparseIntArray.put(R.id.icSignOut, 10);
        sparseIntArray.put(R.id.viewMenu, 11);
        sparseIntArray.put(R.id.clProfile, 12);
        sparseIntArray.put(R.id.profilePic, 13);
        sparseIntArray.put(R.id.clSakuajaBalance, 14);
        sparseIntArray.put(R.id.iconWallet, 15);
        sparseIntArray.put(R.id.labelSakuaja, 16);
        sparseIntArray.put(R.id.clContent, 17);
        sparseIntArray.put(R.id.clMenu, 18);
        sparseIntArray.put(R.id.cvDetailProfile, 19);
        sparseIntArray.put(R.id.ftvName7, 20);
        sparseIntArray.put(R.id.ivIcon7, 21);
        sparseIntArray.put(R.id.cvDetailKomisi, 22);
        sparseIntArray.put(R.id.ftvName1, 23);
        sparseIntArray.put(R.id.btnDownload1, 24);
        sparseIntArray.put(R.id.cvDokumentasi, 25);
        sparseIntArray.put(R.id.ftvName2, 26);
        sparseIntArray.put(R.id.btnDownload2, 27);
        sparseIntArray.put(R.id.cvJadwal, 28);
        sparseIntArray.put(R.id.ftvName3, 29);
        sparseIntArray.put(R.id.btnDownload3, 30);
        sparseIntArray.put(R.id.cvPengajuan, 31);
        sparseIntArray.put(R.id.ftvName4, 32);
        sparseIntArray.put(R.id.btnDownload4, 33);
        sparseIntArray.put(R.id.cvPengaturan, 34);
        sparseIntArray.put(R.id.ftvName5, 35);
        sparseIntArray.put(R.id.btnDownload5, 36);
        sparseIntArray.put(R.id.cvAddressBook, 37);
        sparseIntArray.put(R.id.ftvName6, 38);
        sparseIntArray.put(R.id.btnDownload6, 39);
        sparseIntArray.put(R.id.tvCallCs, 40);
        sparseIntArray.put(R.id.tvVersion, 41);
        sparseIntArray.put(R.id.tvAppName, 42);
    }

    public y(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 43, S, T));
    }

    private y(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 6, (ImageView) objArr[24], (ImageView) objArr[27], (ImageView) objArr[30], (ImageView) objArr[33], (ImageView) objArr[36], (ImageView) objArr[39], (ConstraintLayout) objArr[17], (ConstraintLayout) objArr[18], (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[12], (ConstraintLayout) objArr[14], (CardView) objArr[37], (CardView) objArr[22], (CardView) objArr[19], (CardView) objArr[25], (CardView) objArr[28], (CardView) objArr[31], (CardView) objArr[34], (FontTextView) objArr[23], (FontTextView) objArr[26], (FontTextView) objArr[29], (FontTextView) objArr[32], (FontTextView) objArr[35], (FontTextView) objArr[38], (FontTextView) objArr[20], (AppCompatImageView) objArr[9], (AppCompatImageView) objArr[10], (AppCompatImageView) objArr[15], (ImageView) objArr[21], (FontTextView) objArr[2], (FontTextView) objArr[3], (FontTextView) objArr[16], (FontTextView) objArr[5], (AppCompatImageView) objArr[13], (FontTextView) objArr[4], (FontTextView) objArr[42], (FontTextView) objArr[40], (FontTextView) objArr[8], (FontTextView) objArr[1], (FontTextView) objArr[41], (CardView) objArr[11]);
        this.W = -1L;
        this.k.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.I.setTag(null);
        this.U = objArr[7] != null ? id.anteraja.maa.common.b.e.a((View) objArr[7]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[6];
        this.V = constraintLayout;
        constraintLayout.setTag(null);
        this.K.setTag(null);
        this.O.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.W = 128L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.W != 0;
        }
    }

    @Override // id.anteraja.maa.b.x
    public void a(MaaProfileRsaViewModel maaProfileRsaViewModel) {
        this.R = maaProfileRsaViewModel;
        synchronized (this) {
            this.W |= 64;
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
            return b((androidx.lifecycle.w<Integer>) obj, i2);
        }
        if (i == 2) {
            return c((androidx.lifecycle.w) obj, i2);
        }
        if (i == 3) {
            return d((androidx.lifecycle.w) obj, i2);
        }
        if (i == 4) {
            return e((androidx.lifecycle.w) obj, i2);
        }
        if (i != 5) {
            return false;
        }
        return f((androidx.lifecycle.w) obj, i2);
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.W |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.W |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.W |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<String> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.W |= 8;
        }
        return true;
    }

    private boolean e(androidx.lifecycle.w<String> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.W |= 16;
        }
        return true;
    }

    private boolean f(androidx.lifecycle.w<String> wVar, int i) {
        if (i != 0) {
            return false;
        }
        synchronized (this) {
            this.W |= 32;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d0  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.b.y.b():void");
    }
}
