package com.google.mlkit.vision.barcode.internal;

import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.f.l.ba;
import com.google.android.gms.f.l.is;
import com.google.android.gms.f.l.it;
import com.google.android.gms.f.l.jx;
import com.google.android.gms.f.l.jz;
import com.google.android.gms.f.l.ka;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final AtomicReference<String> f10893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SparseArray<is> f10894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final SparseArray<it> f10895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<Integer, jx> f10896d;

    static {
        SparseArray<is> sparseArray = new SparseArray<>();
        f10894b = sparseArray;
        SparseArray<it> sparseArray2 = new SparseArray<>();
        f10895c = sparseArray2;
        f10893a = new AtomicReference<>();
        sparseArray.put(-1, is.FORMAT_UNKNOWN);
        sparseArray.put(1, is.FORMAT_CODE_128);
        sparseArray.put(2, is.FORMAT_CODE_39);
        sparseArray.put(4, is.FORMAT_CODE_93);
        sparseArray.put(8, is.FORMAT_CODABAR);
        sparseArray.put(16, is.FORMAT_DATA_MATRIX);
        sparseArray.put(32, is.FORMAT_EAN_13);
        sparseArray.put(64, is.FORMAT_EAN_8);
        sparseArray.put(128, is.FORMAT_ITF);
        sparseArray.put(256, is.FORMAT_QR_CODE);
        sparseArray.put(512, is.FORMAT_UPC_A);
        sparseArray.put(1024, is.FORMAT_UPC_E);
        sparseArray.put(RecyclerView.f.FLAG_MOVED, is.FORMAT_PDF417);
        sparseArray.put(4096, is.FORMAT_AZTEC);
        sparseArray2.put(0, it.TYPE_UNKNOWN);
        sparseArray2.put(1, it.TYPE_CONTACT_INFO);
        sparseArray2.put(2, it.TYPE_EMAIL);
        sparseArray2.put(3, it.TYPE_ISBN);
        sparseArray2.put(4, it.TYPE_PHONE);
        sparseArray2.put(5, it.TYPE_PRODUCT);
        sparseArray2.put(6, it.TYPE_SMS);
        sparseArray2.put(7, it.TYPE_TEXT);
        sparseArray2.put(8, it.TYPE_URL);
        sparseArray2.put(9, it.TYPE_WIFI);
        sparseArray2.put(10, it.TYPE_GEO);
        sparseArray2.put(11, it.TYPE_CALENDAR_EVENT);
        sparseArray2.put(12, it.TYPE_DRIVER_LICENSE);
        HashMap map = new HashMap();
        f10896d = map;
        map.put(1, jx.CODE_128);
        map.put(2, jx.CODE_39);
        map.put(4, jx.CODE_93);
        map.put(8, jx.CODABAR);
        map.put(16, jx.DATA_MATRIX);
        map.put(32, jx.EAN_13);
        map.put(64, jx.EAN_8);
        map.put(128, jx.ITF);
        map.put(256, jx.QR_CODE);
        map.put(512, jx.UPC_A);
        map.put(1024, jx.UPC_E);
        map.put(Integer.valueOf(RecyclerView.f.FLAG_MOVED), jx.PDF417);
        map.put(4096, jx.AZTEC);
    }

    public static is a(int i) {
        is isVar = f10894b.get(i);
        return isVar == null ? is.FORMAT_UNKNOWN : isVar;
    }

    public static ka a(com.google.mlkit.vision.barcode.c cVar) {
        int iA = cVar.a();
        ba baVar = new ba();
        if (iA == 0) {
            baVar.b((Iterable) f10896d.values());
        } else {
            for (Map.Entry<Integer, jx> entry : f10896d.entrySet()) {
                if ((entry.getKey().intValue() & iA) != 0) {
                    baVar.c(entry.getValue());
                }
            }
        }
        jz jzVar = new jz();
        jzVar.a(baVar.a());
        return jzVar.a();
    }

    public static String a() {
        AtomicReference<String> atomicReference = f10893a;
        if (atomicReference.get() != null) {
            return atomicReference.get();
        }
        String str = true != l.a(com.google.mlkit.common.b.i.a().b()) ? "play-services-mlkit-barcode-scanning" : "barcode-scanning";
        atomicReference.set(str);
        return str;
    }

    public static it b(int i) {
        it itVar = f10895c.get(i);
        return itVar == null ? it.TYPE_UNKNOWN : itVar;
    }
}
