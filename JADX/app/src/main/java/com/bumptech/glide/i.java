package com.bumptech.glide;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.widget.ImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class i<TranscodeType> extends com.bumptech.glide.f.a<i<TranscodeType>> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final com.bumptech.glide.f.f f3914a = new com.bumptech.glide.f.f().a(com.bumptech.glide.load.b.j.f4103c).a(f.LOW).b(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f3915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f3916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Class<TranscodeType> f3917d;
    private final b e;
    private final d f;
    private k<?, ? super TranscodeType> g;
    private Object h;
    private List<com.bumptech.glide.f.e<TranscodeType>> i;
    private i<TranscodeType> j;
    private i<TranscodeType> k;
    private Float l;
    private boolean m = true;
    private boolean n;
    private boolean o;

    @Override // com.bumptech.glide.f.a
    public /* synthetic */ com.bumptech.glide.f.a b(com.bumptech.glide.f.a aVar) {
        return a((com.bumptech.glide.f.a<?>) aVar);
    }

    protected i(b bVar, j jVar, Class<TranscodeType> cls, Context context) {
        this.e = bVar;
        this.f3916c = jVar;
        this.f3917d = cls;
        this.f3915b = context;
        this.g = jVar.b(cls);
        this.f = bVar.e();
        a(jVar.j());
        a((com.bumptech.glide.f.a<?>) jVar.k());
    }

    private void a(List<com.bumptech.glide.f.e<Object>> list) {
        Iterator<com.bumptech.glide.f.e<Object>> it = list.iterator();
        while (it.hasNext()) {
            b((com.bumptech.glide.f.e) it.next());
        }
    }

    public i<TranscodeType> a(com.bumptech.glide.f.a<?> aVar) {
        com.bumptech.glide.h.j.a(aVar);
        return (i) super.b(aVar);
    }

    public i<TranscodeType> a(k<?, ? super TranscodeType> kVar) {
        this.g = (k) com.bumptech.glide.h.j.a(kVar);
        this.m = false;
        return this;
    }

    public i<TranscodeType> a(com.bumptech.glide.f.e<TranscodeType> eVar) {
        this.i = null;
        return b((com.bumptech.glide.f.e) eVar);
    }

    public i<TranscodeType> b(com.bumptech.glide.f.e<TranscodeType> eVar) {
        if (eVar != null) {
            if (this.i == null) {
                this.i = new ArrayList();
            }
            this.i.add(eVar);
        }
        return this;
    }

    public i<TranscodeType> a(float f) {
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.l = Float.valueOf(f);
        return this;
    }

    public i<TranscodeType> a(Object obj) {
        return b(obj);
    }

    private i<TranscodeType> b(Object obj) {
        this.h = obj;
        this.n = true;
        return this;
    }

    public i<TranscodeType> a(Bitmap bitmap) {
        return b(bitmap).a((com.bumptech.glide.f.a<?>) com.bumptech.glide.f.f.b(com.bumptech.glide.load.b.j.f4102b));
    }

    public i<TranscodeType> a(String str) {
        return b(str);
    }

    public i<TranscodeType> a(Uri uri) {
        return b(uri);
    }

    public i<TranscodeType> a(File file) {
        return b(file);
    }

    public i<TranscodeType> a(Integer num) {
        return b(num).a((com.bumptech.glide.f.a<?>) com.bumptech.glide.f.f.b(com.bumptech.glide.g.a.a(this.f3915b)));
    }

    @Override // com.bumptech.glide.f.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public i<TranscodeType> clone() {
        i<TranscodeType> iVar = (i) super.clone();
        iVar.g = iVar.g.clone();
        return iVar;
    }

    public <Y extends com.bumptech.glide.f.a.h<TranscodeType>> Y a(Y y) {
        return (Y) a(y, (com.bumptech.glide.f.e) null, com.bumptech.glide.h.e.a());
    }

    <Y extends com.bumptech.glide.f.a.h<TranscodeType>> Y a(Y y, com.bumptech.glide.f.e<TranscodeType> eVar, Executor executor) {
        return (Y) a(y, eVar, this, executor);
    }

    private <Y extends com.bumptech.glide.f.a.h<TranscodeType>> Y a(Y y, com.bumptech.glide.f.e<TranscodeType> eVar, com.bumptech.glide.f.a<?> aVar, Executor executor) {
        com.bumptech.glide.h.j.a(y);
        if (!this.n) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        com.bumptech.glide.f.c cVarB = b(y, eVar, aVar, executor);
        com.bumptech.glide.f.c cVarA = y.a();
        if (cVarB.a(cVarA) && !a(aVar, cVarA)) {
            if (!((com.bumptech.glide.f.c) com.bumptech.glide.h.j.a(cVarA)).d()) {
                cVarA.a();
            }
            return y;
        }
        this.f3916c.a((com.bumptech.glide.f.a.h<?>) y);
        y.a(cVarB);
        this.f3916c.a(y, cVarB);
        return y;
    }

    private boolean a(com.bumptech.glide.f.a<?> aVar, com.bumptech.glide.f.c cVar) {
        return !aVar.y() && cVar.e();
    }

    public com.bumptech.glide.f.a.i<ImageView, TranscodeType> a(ImageView imageView) {
        com.bumptech.glide.f.a aVarE;
        com.bumptech.glide.h.k.a();
        com.bumptech.glide.h.j.a(imageView);
        if (!d() && c() && imageView.getScaleType() != null) {
            switch (AnonymousClass1.f3918a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVarE = clone().e();
                    break;
                case 2:
                    aVarE = clone().i();
                    break;
                case 3:
                case 4:
                case 5:
                    aVarE = clone().g();
                    break;
                case 6:
                    aVarE = clone().i();
                    break;
                default:
                    aVarE = this;
                    break;
            }
        } else {
            aVarE = this;
        }
        return (com.bumptech.glide.f.a.i) a(this.f.a(imageView, this.f3917d), null, aVarE, com.bumptech.glide.h.e.a());
    }

    /* JADX INFO: renamed from: com.bumptech.glide.i$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3918a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f3919b;

        static {
            int[] iArr = new int[f.values().length];
            f3919b = iArr;
            try {
                iArr[f.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3919b[f.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3919b[f.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3919b[f.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f3918a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3918a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3918a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3918a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3918a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3918a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3918a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3918a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private f b(f fVar) {
        int i = AnonymousClass1.f3919b[fVar.ordinal()];
        if (i == 1) {
            return f.NORMAL;
        }
        if (i == 2) {
            return f.HIGH;
        }
        if (i == 3 || i == 4) {
            return f.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + B());
    }

    private com.bumptech.glide.f.c b(com.bumptech.glide.f.a.h<TranscodeType> hVar, com.bumptech.glide.f.e<TranscodeType> eVar, com.bumptech.glide.f.a<?> aVar, Executor executor) {
        return a(new Object(), hVar, eVar, (com.bumptech.glide.f.d) null, this.g, aVar.B(), aVar.C(), aVar.E(), aVar, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private com.bumptech.glide.f.c a(Object obj, com.bumptech.glide.f.a.h<TranscodeType> hVar, com.bumptech.glide.f.e<TranscodeType> eVar, com.bumptech.glide.f.d dVar, k<?, ? super TranscodeType> kVar, f fVar, int i, int i2, com.bumptech.glide.f.a<?> aVar, Executor executor) {
        com.bumptech.glide.f.d dVar2;
        com.bumptech.glide.f.d bVar;
        if (this.k != null) {
            bVar = new com.bumptech.glide.f.b(obj, dVar);
            dVar2 = bVar;
        } else {
            dVar2 = null;
            bVar = dVar;
        }
        com.bumptech.glide.f.c cVarB = b(obj, hVar, eVar, bVar, kVar, fVar, i, i2, aVar, executor);
        if (dVar2 == null) {
            return cVarB;
        }
        int iC = this.k.C();
        int iE = this.k.E();
        if (com.bumptech.glide.h.k.a(i, i2) && !this.k.D()) {
            iC = aVar.C();
            iE = aVar.E();
        }
        i<TranscodeType> iVar = this.k;
        com.bumptech.glide.f.b bVar2 = dVar2;
        bVar2.a(cVarB, iVar.a(obj, hVar, eVar, bVar2, iVar.g, iVar.B(), iC, iE, this.k, executor));
        return bVar2;
    }

    private com.bumptech.glide.f.c b(Object obj, com.bumptech.glide.f.a.h<TranscodeType> hVar, com.bumptech.glide.f.e<TranscodeType> eVar, com.bumptech.glide.f.d dVar, k<?, ? super TranscodeType> kVar, f fVar, int i, int i2, com.bumptech.glide.f.a<?> aVar, Executor executor) {
        f fVarB;
        i<TranscodeType> iVar = this.j;
        if (iVar != null) {
            if (this.o) {
                throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
            }
            k<?, ? super TranscodeType> kVar2 = iVar.m ? kVar : iVar.g;
            if (iVar.A()) {
                fVarB = this.j.B();
            } else {
                fVarB = b(fVar);
            }
            f fVar2 = fVarB;
            int iC = this.j.C();
            int iE = this.j.E();
            if (com.bumptech.glide.h.k.a(i, i2) && !this.j.D()) {
                iC = aVar.C();
                iE = aVar.E();
            }
            com.bumptech.glide.f.i iVar2 = new com.bumptech.glide.f.i(obj, dVar);
            com.bumptech.glide.f.c cVarA = a(obj, hVar, eVar, aVar, iVar2, kVar, fVar, i, i2, executor);
            this.o = true;
            i<TranscodeType> iVar3 = this.j;
            com.bumptech.glide.f.c cVarA2 = iVar3.a(obj, hVar, eVar, iVar2, kVar2, fVar2, iC, iE, iVar3, executor);
            this.o = false;
            iVar2.a(cVarA, cVarA2);
            return iVar2;
        }
        if (this.l != null) {
            com.bumptech.glide.f.i iVar4 = new com.bumptech.glide.f.i(obj, dVar);
            iVar4.a(a(obj, hVar, eVar, aVar, iVar4, kVar, fVar, i, i2, executor), a(obj, hVar, eVar, aVar.clone().b(this.l.floatValue()), iVar4, kVar, b(fVar), i, i2, executor));
            return iVar4;
        }
        return a(obj, hVar, eVar, aVar, dVar, kVar, fVar, i, i2, executor);
    }

    private com.bumptech.glide.f.c a(Object obj, com.bumptech.glide.f.a.h<TranscodeType> hVar, com.bumptech.glide.f.e<TranscodeType> eVar, com.bumptech.glide.f.a<?> aVar, com.bumptech.glide.f.d dVar, k<?, ? super TranscodeType> kVar, f fVar, int i, int i2, Executor executor) {
        Context context = this.f3915b;
        d dVar2 = this.f;
        return com.bumptech.glide.f.h.a(context, dVar2, obj, this.h, this.f3917d, aVar, i, i2, fVar, hVar, eVar, this.i, dVar, dVar2.c(), kVar.b(), executor);
    }
}
