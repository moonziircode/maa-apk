package com.journeyapps.barcodescanner;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import com.google.c.b.a.f;

/* JADX INFO: loaded from: classes2.dex */
public class CaptureActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f10956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DecoratedBarcodeView f10957b;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f10957b = a();
        d dVar = new d(this, this.f10957b);
        this.f10956a = dVar;
        dVar.a(getIntent(), bundle);
        this.f10956a.b();
    }

    protected DecoratedBarcodeView a() {
        setContentView(f.c.f9190b);
        return (DecoratedBarcodeView) findViewById(f.b.f9185a);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f10956a.c();
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f10956a.d();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f10956a.e();
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f10956a.a(bundle);
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.f10956a.a(i, strArr, iArr);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return this.f10957b.onKeyDown(i, keyEvent) || super.onKeyDown(i, keyEvent);
    }
}
