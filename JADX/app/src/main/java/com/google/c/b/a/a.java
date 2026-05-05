package com.google.c.b.a;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class a implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.journeyapps.barcodescanner.a.d f9161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.journeyapps.barcodescanner.a.e f9162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Sensor f9163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f9164d;
    private Handler e = new Handler();

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    public a(Context context, com.journeyapps.barcodescanner.a.d dVar, com.journeyapps.barcodescanner.a.e eVar) {
        this.f9164d = context;
        this.f9161a = dVar;
        this.f9162b = eVar;
    }

    public void a() {
        if (this.f9162b.h()) {
            SensorManager sensorManager = (SensorManager) this.f9164d.getSystemService("sensor");
            Sensor defaultSensor = sensorManager.getDefaultSensor(5);
            this.f9163c = defaultSensor;
            if (defaultSensor != null) {
                sensorManager.registerListener(this, defaultSensor, 3);
            }
        }
    }

    public void b() {
        if (this.f9163c != null) {
            ((SensorManager) this.f9164d.getSystemService("sensor")).unregisterListener(this);
            this.f9163c = null;
        }
    }

    private void a(final boolean z) {
        this.e.post(new Runnable() { // from class: com.google.c.b.a.-$$Lambda$a$bwDDANdlvFn4AESWZ5fx4rubJQ8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(boolean z) {
        this.f9161a.a(z);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        float f = sensorEvent.values[0];
        if (this.f9161a != null) {
            if (f <= 45.0f) {
                a(true);
            } else if (f >= 450.0f) {
                a(false);
            }
        }
    }
}
