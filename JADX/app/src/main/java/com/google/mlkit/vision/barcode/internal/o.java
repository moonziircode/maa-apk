package com.google.mlkit.vision.barcode.internal;

import com.google.android.gms.common.internal.q;
import com.google.android.gms.f.l.lf;
import com.google.android.gms.f.l.lt;
import com.google.android.gms.f.l.mc;
import com.google.android.gms.f.l.mn;
import com.google.android.libraries.barhopper.Barcode;
import com.google.android.libraries.barhopper.BarhopperV2;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends mc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RecognitionOptions f10920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BarhopperV2 f10921b;

    o(lt ltVar) {
        RecognitionOptions recognitionOptions = new RecognitionOptions();
        this.f10920a = recognitionOptions;
        recognitionOptions.a(ltVar.a());
    }

    private static lf a(Barcode.CalendarDateTime calendarDateTime) {
        if (calendarDateTime == null) {
            return null;
        }
        return new lf(calendarDateTime.year, calendarDateTime.month, calendarDateTime.day, calendarDateTime.hours, calendarDateTime.minutes, calendarDateTime.seconds, calendarDateTime.isUtc, calendarDateTime.rawValue);
    }

    private final Barcode[] a(ByteBuffer byteBuffer, mn mnVar) {
        BarhopperV2 barhopperV2 = (BarhopperV2) q.a(this.f10921b);
        if (((ByteBuffer) q.a(byteBuffer)).isDirect()) {
            return barhopperV2.a(mnVar.b(), mnVar.c(), byteBuffer, this.f10920a);
        }
        if (byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            return barhopperV2.a(mnVar.b(), mnVar.c(), byteBuffer.array(), this.f10920a);
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return barhopperV2.a(mnVar.b(), mnVar.c(), bArr, this.f10920a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0017, code lost:
    
        if (r2 == 842094169) goto L16;
     */
    @Override // com.google.android.gms.f.l.md
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.google.android.gms.f.l.lr> a(com.google.android.gms.e.b r52, com.google.android.gms.f.l.mn r53) {
        /*
            Method dump skipped, instruction units count: 708
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.vision.barcode.internal.o.a(com.google.android.gms.e.b, com.google.android.gms.f.l.mn):java.util.List");
    }

    @Override // com.google.android.gms.f.l.md
    public final void b() {
        if (this.f10921b != null) {
            return;
        }
        BarhopperV2 barhopperV2 = new BarhopperV2();
        this.f10921b = barhopperV2;
        barhopperV2.a();
    }

    @Override // com.google.android.gms.f.l.md
    public final void c() {
        BarhopperV2 barhopperV2 = this.f10921b;
        if (barhopperV2 != null) {
            barhopperV2.close();
            this.f10921b = null;
        }
    }
}
