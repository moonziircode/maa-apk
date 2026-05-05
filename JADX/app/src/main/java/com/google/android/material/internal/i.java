package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f8625c;
    private com.google.android.material.n.d f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextPaint f8623a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.material.n.f f8624b = new com.google.android.material.n.f() { // from class: com.google.android.material.internal.i.1
        @Override // com.google.android.material.n.f
        public void a(Typeface typeface, boolean z) {
            if (z) {
                return;
            }
            i.this.f8626d = true;
            a aVar = (a) i.this.e.get();
            if (aVar != null) {
                aVar.e();
            }
        }

        @Override // com.google.android.material.n.f
        public void a(int i) {
            i.this.f8626d = true;
            a aVar = (a) i.this.e.get();
            if (aVar != null) {
                aVar.e();
            }
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f8626d = true;
    private WeakReference<a> e = new WeakReference<>(null);

    public interface a {
        void e();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public i(a aVar) {
        a(aVar);
    }

    public void a(a aVar) {
        this.e = new WeakReference<>(aVar);
    }

    public TextPaint a() {
        return this.f8623a;
    }

    public void a(boolean z) {
        this.f8626d = z;
    }

    public float a(String str) {
        if (!this.f8626d) {
            return this.f8625c;
        }
        float fA = a((CharSequence) str);
        this.f8625c = fA;
        this.f8626d = false;
        return fA;
    }

    private float a(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f8623a.measureText(charSequence, 0, charSequence.length());
    }

    public com.google.android.material.n.d b() {
        return this.f;
    }

    public void a(com.google.android.material.n.d dVar, Context context) {
        if (this.f != dVar) {
            this.f = dVar;
            if (dVar != null) {
                dVar.c(context, this.f8623a, this.f8624b);
                a aVar = this.e.get();
                if (aVar != null) {
                    this.f8623a.drawableState = aVar.getState();
                }
                dVar.b(context, this.f8623a, this.f8624b);
                this.f8626d = true;
            }
            a aVar2 = this.e.get();
            if (aVar2 != null) {
                aVar2.e();
                aVar2.onStateChange(aVar2.getState());
            }
        }
    }

    public void a(Context context) {
        this.f.b(context, this.f8623a, this.f8624b);
    }
}
