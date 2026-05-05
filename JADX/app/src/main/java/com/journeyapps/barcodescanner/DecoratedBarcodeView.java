package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.c.b.a.f;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class DecoratedBarcodeView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BarcodeView f10958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewfinderView f10959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f10960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f10961d;

    public interface a {
        void a();

        void b();
    }

    private class b implements com.journeyapps.barcodescanner.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.journeyapps.barcodescanner.a f10963b;

        public b(com.journeyapps.barcodescanner.a aVar) {
            this.f10963b = aVar;
        }

        @Override // com.journeyapps.barcodescanner.a
        public void a(com.journeyapps.barcodescanner.b bVar) {
            this.f10963b.a(bVar);
        }

        @Override // com.journeyapps.barcodescanner.a
        public void a(List<com.google.c.q> list) {
            Iterator<com.google.c.q> it = list.iterator();
            while (it.hasNext()) {
                DecoratedBarcodeView.this.f10959b.a(it.next());
            }
            this.f10963b.a(list);
        }
    }

    public DecoratedBarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(attributeSet);
    }

    private void a(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, f.C0195f.s);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(f.C0195f.t, f.c.f9189a);
        typedArrayObtainStyledAttributes.recycle();
        inflate(getContext(), resourceId, this);
        BarcodeView barcodeView = (BarcodeView) findViewById(f.b.f9186b);
        this.f10958a = barcodeView;
        if (barcodeView == null) {
            throw new IllegalArgumentException("There is no a com.journeyapps.barcodescanner.BarcodeView on provided layout with the id \"zxing_barcode_surface\".");
        }
        barcodeView.a(attributeSet);
        ViewfinderView viewfinderView = (ViewfinderView) findViewById(f.b.l);
        this.f10959b = viewfinderView;
        if (viewfinderView == null) {
            throw new IllegalArgumentException("There is no a com.journeyapps.barcodescanner.ViewfinderView on provided layout with the id \"zxing_viewfinder_view\".");
        }
        viewfinderView.setCameraPreview(this.f10958a);
        this.f10960c = (TextView) findViewById(f.b.k);
    }

    public void a(Intent intent) {
        int intExtra;
        Set<com.google.c.a> setA = com.google.c.b.a.c.a(intent);
        Map<com.google.c.e, ?> mapA = com.google.c.b.a.d.a(intent);
        com.journeyapps.barcodescanner.a.e eVar = new com.journeyapps.barcodescanner.a.e();
        if (intent.hasExtra("SCAN_CAMERA_ID") && (intExtra = intent.getIntExtra("SCAN_CAMERA_ID", -1)) >= 0) {
            eVar.a(intExtra);
        }
        if (intent.hasExtra("TORCH_ENABLED") && intent.getBooleanExtra("TORCH_ENABLED", false)) {
            d();
        }
        String stringExtra = intent.getStringExtra("PROMPT_MESSAGE");
        if (stringExtra != null) {
            setStatusText(stringExtra);
        }
        int intExtra2 = intent.getIntExtra("SCAN_TYPE", 0);
        String stringExtra2 = intent.getStringExtra("CHARACTER_SET");
        new com.google.c.j().a(mapA);
        this.f10958a.setCameraSettings(eVar);
        this.f10958a.setDecoderFactory(new i(setA, mapA, stringExtra2, intExtra2));
    }

    public void setCameraSettings(com.journeyapps.barcodescanner.a.e eVar) {
        this.f10958a.setCameraSettings(eVar);
    }

    public void setDecoderFactory(f fVar) {
        this.f10958a.setDecoderFactory(fVar);
    }

    public f getDecoderFactory() {
        return this.f10958a.getDecoderFactory();
    }

    public com.journeyapps.barcodescanner.a.e getCameraSettings() {
        return this.f10958a.getCameraSettings();
    }

    public void setStatusText(String str) {
        TextView textView = this.f10960c;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void a() {
        this.f10958a.d();
    }

    public void b() {
        this.f10958a.f();
    }

    public void c() {
        this.f10958a.e();
    }

    public BarcodeView getBarcodeView() {
        return (BarcodeView) findViewById(f.b.f9186b);
    }

    public ViewfinderView getViewFinder() {
        return this.f10959b;
    }

    public TextView getStatusView() {
        return this.f10960c;
    }

    public void a(com.journeyapps.barcodescanner.a aVar) {
        this.f10958a.a(new b(aVar));
    }

    public void d() {
        this.f10958a.setTorch(true);
        a aVar = this.f10961d;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void e() {
        this.f10958a.setTorch(false);
        a aVar = this.f10961d;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 24) {
            d();
            return true;
        }
        if (i == 25) {
            e();
            return true;
        }
        if (i == 27 || i == 80) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setTorchListener(a aVar) {
        this.f10961d = aVar;
    }
}
