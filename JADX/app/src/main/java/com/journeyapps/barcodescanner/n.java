package com.journeyapps.barcodescanner;

import android.content.Context;
import android.view.OrientationEventListener;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes2.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WindowManager f11051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private OrientationEventListener f11052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m f11053d;

    public void a(Context context, m mVar) {
        a();
        Context applicationContext = context.getApplicationContext();
        this.f11053d = mVar;
        this.f11051b = (WindowManager) applicationContext.getSystemService("window");
        OrientationEventListener orientationEventListener = new OrientationEventListener(applicationContext, 3) { // from class: com.journeyapps.barcodescanner.n.1
            @Override // android.view.OrientationEventListener
            public void onOrientationChanged(int i) {
                int rotation;
                WindowManager windowManager = n.this.f11051b;
                m mVar2 = n.this.f11053d;
                if (n.this.f11051b == null || mVar2 == null || (rotation = windowManager.getDefaultDisplay().getRotation()) == n.this.f11050a) {
                    return;
                }
                n.this.f11050a = rotation;
                mVar2.a(rotation);
            }
        };
        this.f11052c = orientationEventListener;
        orientationEventListener.enable();
        this.f11050a = this.f11051b.getDefaultDisplay().getRotation();
    }

    public void a() {
        OrientationEventListener orientationEventListener = this.f11052c;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
        this.f11052c = null;
        this.f11051b = null;
        this.f11053d = null;
    }
}
