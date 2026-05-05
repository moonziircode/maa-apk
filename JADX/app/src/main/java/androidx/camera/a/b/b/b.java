package androidx.camera.a.b.b;

import android.util.Size;
import androidx.camera.a.a.af;
import androidx.camera.a.a.bc;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static void a(bc.a<?, ?, ?> aVar, int i) {
        Size sizeA;
        af afVar = (af) aVar.d();
        int iA_ = afVar.a_(-1);
        if (iA_ == -1 || iA_ != i) {
            ((af.a) aVar).d(i);
        }
        if (iA_ == -1 || i == -1 || iA_ == i) {
            return;
        }
        if (Math.abs(androidx.camera.a.a.a.b.a(i) - androidx.camera.a.a.a.b.a(iA_)) % 180 != 90 || (sizeA = afVar.a((Size) null)) == null) {
            return;
        }
        ((af.a) aVar).d(new Size(sizeA.getHeight(), sizeA.getWidth()));
    }
}
