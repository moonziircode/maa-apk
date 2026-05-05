package com.google.android.gms.f.d;

import com.google.android.gms.f.d.fa;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class fa<M extends fa<M>> extends ff {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected fc f5573a;

    @Override // com.google.android.gms.f.d.ff
    protected int a() {
        if (this.f5573a != null) {
            for (int i = 0; i < this.f5573a.a(); i++) {
                this.f5573a.a(i).a();
            }
        }
        return 0;
    }

    @Override // com.google.android.gms.f.d.ff
    public void a(ey eyVar) throws IOException {
        if (this.f5573a == null) {
            return;
        }
        for (int i = 0; i < this.f5573a.a(); i++) {
            this.f5573a.a(i).a(eyVar);
        }
    }

    @Override // com.google.android.gms.f.d.ff
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public M clone() throws CloneNotSupportedException {
        M m = (M) super.clone();
        fe.a(this, m);
        return m;
    }

    @Override // com.google.android.gms.f.d.ff
    /* JADX INFO: renamed from: c */
    public /* synthetic */ ff clone() throws CloneNotSupportedException {
        return (fa) clone();
    }
}
