package com.esafirm.imagepicker.features;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.esafirm.imagepicker.a;
import com.esafirm.imagepicker.features.camera.DefaultCameraModule;
import com.esafirm.imagepicker.model.Folder;
import com.esafirm.imagepicker.model.Image;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class g extends com.esafirm.imagepicker.features.c.b<i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.esafirm.imagepicker.features.d.a f4540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DefaultCameraModule f4541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f4542c = new Handler(Looper.getMainLooper());

    g(com.esafirm.imagepicker.features.d.a aVar) {
        this.f4540a = aVar;
    }

    DefaultCameraModule a() {
        if (this.f4541b == null) {
            this.f4541b = new DefaultCameraModule();
        }
        return this.f4541b;
    }

    void a(DefaultCameraModule defaultCameraModule) {
        this.f4541b = defaultCameraModule;
    }

    void b() {
        this.f4540a.a();
    }

    void a(c cVar) {
        if (f()) {
            boolean zM = cVar.m();
            boolean zE = cVar.e();
            boolean zF = cVar.f();
            boolean zG = cVar.g();
            ArrayList<File> arrayListL = cVar.l();
            a(new Runnable() { // from class: com.esafirm.imagepicker.features.-$$Lambda$g$sV3hC2bUh6f0UeLbaxcWGdERd9s
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.g();
                }
            });
            this.f4540a.a(zM, zF, zE, zG, arrayListL, new AnonymousClass1());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() {
        d().a(true);
    }

    /* JADX INFO: renamed from: com.esafirm.imagepicker.features.g$1, reason: invalid class name */
    class AnonymousClass1 implements com.esafirm.imagepicker.features.c.c {
        AnonymousClass1() {
        }

        @Override // com.esafirm.imagepicker.features.c.c
        public void a(final List<Image> list, final List<Folder> list2) {
            g.this.a(new Runnable() { // from class: com.esafirm.imagepicker.features.-$$Lambda$g$1$Pt9NgoHPrjJ1Tq-OuAoJz7QM_ZY
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.b(list, list2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(List list, List list2) {
            boolean zIsEmpty;
            g.this.d().a(list, list2);
            if (list2 != null) {
                zIsEmpty = list2.isEmpty();
            } else {
                zIsEmpty = list.isEmpty();
            }
            if (zIsEmpty) {
                g.this.d().b();
            } else {
                g.this.d().a(false);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(Throwable th) {
            g.this.d().a(th);
        }

        @Override // com.esafirm.imagepicker.features.c.c
        public void a(final Throwable th) {
            g.this.a(new Runnable() { // from class: com.esafirm.imagepicker.features.-$$Lambda$g$1$pulQt2TeYjemgBUjlbsXUFgI42k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.b(th);
                }
            });
        }
    }

    void a(List<Image> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        int i = 0;
        while (i < list.size()) {
            if (!new File(list.get(i).getF4495d()).exists()) {
                list.remove(i);
                i--;
            }
            i++;
        }
        d().b(list);
    }

    void a(androidx.fragment.app.e eVar, com.esafirm.imagepicker.features.c.a aVar, int i) {
        Context applicationContext = eVar.getActivity().getApplicationContext();
        Intent intentA = a().a(eVar.getActivity(), aVar);
        if (intentA == null) {
            Toast.makeText(applicationContext, applicationContext.getString(a.f.f4458b), 1).show();
        } else {
            eVar.startActivityForResult(intentA, i);
        }
    }

    void a(Context context, Intent intent, final com.esafirm.imagepicker.features.c.a aVar) {
        a().a(context, intent, new com.esafirm.imagepicker.features.camera.c() { // from class: com.esafirm.imagepicker.features.-$$Lambda$g$N5OjaKqpOiCflKAzurzRSrFt134
            @Override // com.esafirm.imagepicker.features.camera.c
            public final void onImageReady(List list) {
                this.f$0.a(aVar, list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.esafirm.imagepicker.features.c.a aVar, List list) {
        if (com.esafirm.imagepicker.helper.a.a(aVar, true)) {
            d().b(list);
        } else {
            d().c();
        }
    }

    void c() {
        a().a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final Runnable runnable) {
        this.f4542c.post(new Runnable() { // from class: com.esafirm.imagepicker.features.-$$Lambda$g$o-74g84qdfQVWF-B5xuspN8rqJQ
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Runnable runnable) {
        if (f()) {
            runnable.run();
        }
    }
}
