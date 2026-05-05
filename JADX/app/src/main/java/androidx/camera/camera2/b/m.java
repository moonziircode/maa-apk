package androidx.camera.camera2.b;

import android.content.Context;
import android.graphics.Point;
import android.util.Size;
import android.view.WindowManager;
import androidx.camera.a.a.an;
import androidx.camera.a.a.aq;
import androidx.camera.a.a.av;
import androidx.camera.a.a.bc;
import androidx.camera.a.a.bd;
import androidx.camera.a.a.v;

/* JADX INFO: loaded from: classes.dex */
public final class m implements bd {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Size f1555b = new Size(1920, 1080);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final WindowManager f1556a;

    public m(Context context) {
        this.f1556a = (WindowManager) context.getSystemService("window");
    }

    @Override // androidx.camera.a.a.bd
    public androidx.camera.a.a.y a(bd.a aVar) {
        an anVarA = an.a();
        av.b bVar = new av.b();
        bVar.a(1);
        if (aVar == bd.a.PREVIEW) {
            androidx.camera.camera2.b.a.c.e.a(bVar);
        }
        anVarA.b(bc.j, bVar.b());
        anVarA.b(bc.c_, l.f1554a);
        v.a aVar2 = new v.a();
        int i = AnonymousClass1.f1557a[aVar.ordinal()];
        if (i == 1) {
            aVar2.a(2);
        } else if (i == 2 || i == 3 || i == 4) {
            aVar2.a(1);
        }
        anVarA.b(bc.k, aVar2.c());
        anVarA.b(bc.m, aVar == bd.a.IMAGE_CAPTURE ? ab.f1467b : i.f1551a);
        if (aVar == bd.a.PREVIEW) {
            anVarA.b(androidx.camera.a.a.af.k_, a());
        }
        anVarA.b(androidx.camera.a.a.af.i_, Integer.valueOf(this.f1556a.getDefaultDisplay().getRotation()));
        return aq.b(anVarA);
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.b.m$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1557a;

        static {
            int[] iArr = new int[bd.a.values().length];
            f1557a = iArr;
            try {
                iArr[bd.a.IMAGE_CAPTURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1557a[bd.a.PREVIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1557a[bd.a.IMAGE_ANALYSIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1557a[bd.a.VIDEO_CAPTURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private Size a() {
        Size size;
        Point point = new Point();
        this.f1556a.getDefaultDisplay().getRealSize(point);
        if (point.x > point.y) {
            size = new Size(point.x, point.y);
        } else {
            size = new Size(point.y, point.x);
        }
        int width = size.getWidth() * size.getHeight();
        Size size2 = f1555b;
        return width > size2.getWidth() * size2.getHeight() ? size2 : size;
    }
}
