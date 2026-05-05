package com.journeyapps.barcodescanner;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import com.google.c.b.a.f;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BarcodeView extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f10947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.journeyapps.barcodescanner.a f10948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h f10949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f10950d;
    private Handler e;
    private final Handler.Callback f;

    private enum a {
        NONE,
        SINGLE,
        CONTINUOUS
    }

    public BarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10947a = a.NONE;
        this.f10948b = null;
        this.f = new Handler.Callback() { // from class: com.journeyapps.barcodescanner.BarcodeView.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what == f.b.g) {
                    b bVar = (b) message.obj;
                    if (bVar != null && BarcodeView.this.f10948b != null && BarcodeView.this.f10947a != a.NONE) {
                        BarcodeView.this.f10948b.a(bVar);
                        if (BarcodeView.this.f10947a == a.SINGLE) {
                            BarcodeView.this.a();
                        }
                    }
                    return true;
                }
                if (message.what == f.b.f) {
                    return true;
                }
                if (message.what != f.b.h) {
                    return false;
                }
                List<com.google.c.q> list = (List) message.obj;
                if (BarcodeView.this.f10948b != null && BarcodeView.this.f10947a != a.NONE) {
                    BarcodeView.this.f10948b.a(list);
                }
                return true;
            }
        };
        l();
    }

    private void l() {
        this.f10950d = new i();
        this.e = new Handler(this.f);
    }

    public void setDecoderFactory(f fVar) {
        q.a();
        this.f10950d = fVar;
        h hVar = this.f10949c;
        if (hVar != null) {
            hVar.a(m());
        }
    }

    private e m() {
        if (this.f10950d == null) {
            this.f10950d = b();
        }
        g gVar = new g();
        HashMap map = new HashMap();
        map.put(com.google.c.e.NEED_RESULT_POINT_CALLBACK, gVar);
        e eVarA = this.f10950d.a(map);
        gVar.a(eVarA);
        return eVarA;
    }

    public f getDecoderFactory() {
        return this.f10950d;
    }

    public void a(com.journeyapps.barcodescanner.a aVar) {
        this.f10947a = a.SINGLE;
        this.f10948b = aVar;
        n();
    }

    public void a() {
        this.f10947a = a.NONE;
        this.f10948b = null;
        o();
    }

    protected f b() {
        return new i();
    }

    private void n() {
        o();
        if (this.f10947a == a.NONE || !i()) {
            return;
        }
        h hVar = new h(getCameraInstance(), m(), this.e);
        this.f10949c = hVar;
        hVar.a(getPreviewFramingRect());
        this.f10949c.a();
    }

    @Override // com.journeyapps.barcodescanner.c
    protected void c() {
        super.c();
        n();
    }

    private void o() {
        h hVar = this.f10949c;
        if (hVar != null) {
            hVar.b();
            this.f10949c = null;
        }
    }

    @Override // com.journeyapps.barcodescanner.c
    public void d() {
        o();
        super.d();
    }
}
