package com.journeyapps.barcodescanner;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.google.c.b.a.f;
import com.journeyapps.barcodescanner.c;
import com.karumi.dexter.BuildConfig;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f11027a = "d";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f11028b = 250;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Activity f11029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DecoratedBarcodeView f11030d;
    private com.google.c.b.a.e j;
    private com.google.c.b.a.b k;
    private Handler l;
    private final c.a o;
    private boolean p;
    private int e = -1;
    private boolean f = false;
    private boolean g = true;
    private String h = BuildConfig.FLAVOR;
    private boolean i = false;
    private boolean m = false;
    private a n = new AnonymousClass1();

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.d$1, reason: invalid class name */
    class AnonymousClass1 implements a {
        @Override // com.journeyapps.barcodescanner.a
        public void a(List<com.google.c.q> list) {
        }

        AnonymousClass1() {
        }

        @Override // com.journeyapps.barcodescanner.a
        public void a(final b bVar) {
            d.this.f11030d.a();
            d.this.k.a();
            d.this.l.post(new Runnable() { // from class: com.journeyapps.barcodescanner.-$$Lambda$d$1$Ol4nJGsQVjQzuraUWXf9vsJu4HU
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.b(bVar);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(b bVar) {
            d.this.a(bVar);
        }
    }

    public d(Activity activity, DecoratedBarcodeView decoratedBarcodeView) {
        c.a aVar = new c.a() { // from class: com.journeyapps.barcodescanner.d.2
            @Override // com.journeyapps.barcodescanner.c.a
            public void a() {
            }

            @Override // com.journeyapps.barcodescanner.c.a
            public void b() {
            }

            @Override // com.journeyapps.barcodescanner.c.a
            public void c() {
            }

            @Override // com.journeyapps.barcodescanner.c.a
            public void a(Exception exc) {
                d dVar = d.this;
                dVar.a(dVar.f11029c.getString(f.e.f9194c));
            }

            @Override // com.journeyapps.barcodescanner.c.a
            public void d() {
                if (d.this.m) {
                    Log.d(d.f11027a, "Camera closed; finishing activity");
                    d.this.j();
                }
            }
        };
        this.o = aVar;
        this.p = false;
        this.f11029c = activity;
        this.f11030d = decoratedBarcodeView;
        decoratedBarcodeView.getBarcodeView().a(aVar);
        this.l = new Handler();
        this.j = new com.google.c.b.a.e(activity, new Runnable() { // from class: com.journeyapps.barcodescanner.-$$Lambda$d$JW3koietrlpMQd0_m5E0E00nTY0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.l();
            }
        });
        this.k = new com.google.c.b.a.b(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        Log.d(f11027a, "Finishing due to inactivity");
        j();
    }

    public void a(Intent intent, Bundle bundle) {
        this.f11029c.getWindow().addFlags(128);
        if (bundle != null) {
            this.e = bundle.getInt("SAVED_ORIENTATION_LOCK", -1);
        }
        if (intent != null) {
            if (intent.getBooleanExtra("SCAN_ORIENTATION_LOCKED", true)) {
                a();
            }
            if ("com.google.zxing.client.android.SCAN".equals(intent.getAction())) {
                this.f11030d.a(intent);
            }
            if (!intent.getBooleanExtra("BEEP_ENABLED", true)) {
                this.k.a(false);
            }
            if (intent.hasExtra("SHOW_MISSING_CAMERA_PERMISSION_DIALOG")) {
                a(intent.getBooleanExtra("SHOW_MISSING_CAMERA_PERMISSION_DIALOG", true), intent.getStringExtra("MISSING_CAMERA_PERMISSION_DIALOG_MESSAGE"));
            }
            if (intent.hasExtra("TIMEOUT")) {
                this.l.postDelayed(new Runnable() { // from class: com.journeyapps.barcodescanner.-$$Lambda$zSWE1WnTGINrWXr6iAzQcOIr1uQ
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.g();
                    }
                }, intent.getLongExtra("TIMEOUT", 0L));
            }
            if (intent.getBooleanExtra("BARCODE_IMAGE_ENABLED", false)) {
                this.f = true;
            }
        }
    }

    protected void a() {
        if (this.e == -1) {
            int rotation = this.f11029c.getWindowManager().getDefaultDisplay().getRotation();
            int i = this.f11029c.getResources().getConfiguration().orientation;
            int i2 = 0;
            if (i == 2) {
                if (rotation != 0 && rotation != 1) {
                    i2 = 8;
                }
            } else if (i == 1) {
                i2 = (rotation == 0 || rotation == 3) ? 1 : 9;
            }
            this.e = i2;
        }
        this.f11029c.setRequestedOrientation(this.e);
    }

    public void b() {
        this.f11030d.a(this.n);
    }

    public void c() {
        if (Build.VERSION.SDK_INT >= 23) {
            i();
        } else {
            this.f11030d.c();
        }
        this.j.b();
    }

    private void i() {
        if (androidx.core.content.a.b(this.f11029c, "android.permission.CAMERA") == 0) {
            this.f11030d.c();
        } else {
            if (this.p) {
                return;
            }
            androidx.core.app.a.a(this.f11029c, new String[]{"android.permission.CAMERA"}, f11028b);
            this.p = true;
        }
    }

    public void a(int i, String[] strArr, int[] iArr) {
        if (i == f11028b) {
            if (iArr.length > 0 && iArr[0] == 0) {
                this.f11030d.c();
                return;
            }
            k();
            if (this.g) {
                a(this.h);
            } else {
                f();
            }
        }
    }

    public void d() {
        this.j.c();
        this.f11030d.b();
    }

    public void e() {
        this.i = true;
        this.j.c();
        this.l.removeCallbacksAndMessages(null);
    }

    public void a(Bundle bundle) {
        bundle.putInt("SAVED_ORIENTATION_LOCK", this.e);
    }

    public static Intent a(b bVar, String str) {
        Intent intent = new Intent("com.google.zxing.client.android.SCAN");
        intent.addFlags(524288);
        intent.putExtra("SCAN_RESULT", bVar.toString());
        intent.putExtra("SCAN_RESULT_FORMAT", bVar.c().toString());
        byte[] bArrB = bVar.b();
        if (bArrB != null && bArrB.length > 0) {
            intent.putExtra("SCAN_RESULT_BYTES", bArrB);
        }
        Map<com.google.c.p, Object> mapD = bVar.d();
        if (mapD != null) {
            if (mapD.containsKey(com.google.c.p.UPC_EAN_EXTENSION)) {
                intent.putExtra("SCAN_RESULT_UPC_EAN_EXTENSION", mapD.get(com.google.c.p.UPC_EAN_EXTENSION).toString());
            }
            Number number = (Number) mapD.get(com.google.c.p.ORIENTATION);
            if (number != null) {
                intent.putExtra("SCAN_RESULT_ORIENTATION", number.intValue());
            }
            String str2 = (String) mapD.get(com.google.c.p.ERROR_CORRECTION_LEVEL);
            if (str2 != null) {
                intent.putExtra("SCAN_RESULT_ERROR_CORRECTION_LEVEL", str2);
            }
            Iterable iterable = (Iterable) mapD.get(com.google.c.p.BYTE_SEGMENTS);
            if (iterable != null) {
                int i = 0;
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    intent.putExtra("SCAN_RESULT_BYTE_SEGMENTS_" + i, (byte[]) it.next());
                    i++;
                }
            }
        }
        if (str != null) {
            intent.putExtra("SCAN_RESULT_IMAGE_PATH", str);
        }
        return intent;
    }

    private String b(b bVar) {
        if (this.f) {
            Bitmap bitmapA = bVar.a();
            try {
                File fileCreateTempFile = File.createTempFile("barcodeimage", ".jpg", this.f11029c.getCacheDir());
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                bitmapA.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                fileOutputStream.close();
                return fileCreateTempFile.getAbsolutePath();
            } catch (IOException e) {
                Log.w(f11027a, "Unable to create temporary file and store bitmap! " + e);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        this.f11029c.finish();
    }

    protected void f() {
        if (this.f11030d.getBarcodeView().j()) {
            j();
        } else {
            this.m = true;
        }
        this.f11030d.a();
        this.j.c();
    }

    private void k() {
        Intent intent = new Intent("com.google.zxing.client.android.SCAN");
        intent.putExtra("MISSING_CAMERA_PERMISSION", true);
        this.f11029c.setResult(0, intent);
    }

    protected void g() {
        Intent intent = new Intent("com.google.zxing.client.android.SCAN");
        intent.putExtra("TIMEOUT", true);
        this.f11029c.setResult(0, intent);
        f();
    }

    protected void a(b bVar) {
        this.f11029c.setResult(-1, a(bVar, b(bVar)));
        f();
    }

    protected void a(String str) {
        if (this.f11029c.isFinishing() || this.i || this.m) {
            return;
        }
        if (str.isEmpty()) {
            str = this.f11029c.getString(f.e.f9194c);
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f11029c);
        builder.setTitle(this.f11029c.getString(f.e.f9192a));
        builder.setMessage(str);
        builder.setPositiveButton(f.e.f9193b, new DialogInterface.OnClickListener() { // from class: com.journeyapps.barcodescanner.-$$Lambda$d$SOqi-R0YaM_MoecLB6noLtuXRPE
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.a(dialogInterface, i);
            }
        });
        builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.journeyapps.barcodescanner.-$$Lambda$d$F1kuS674bJMb-S_jvIPKvH10eT4
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.f$0.a(dialogInterface);
            }
        });
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface) {
        j();
    }

    public void a(boolean z, String str) {
        this.g = z;
        if (str == null) {
            str = BuildConfig.FLAVOR;
        }
        this.h = str;
    }
}
