package androidx.camera.a.a;

import android.util.Size;
import androidx.camera.a.a.af;
import androidx.camera.a.a.av;
import androidx.camera.a.a.bc;
import androidx.camera.a.a.v;
import androidx.camera.a.a.y;
import androidx.camera.a.av;
import androidx.camera.a.b.f;
import androidx.camera.a.b.g;
import androidx.camera.a.b.h;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class ar implements af, bc<androidx.camera.a.am>, androidx.camera.a.b.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y.a<ad> f974a = y.a.a("camerax.core.preview.imageInfoProcessor", ad.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y.a<w> f975b = y.a.a("camerax.core.preview.captureProcessor", w.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final aq f976c;

    @Override // androidx.camera.a.a.af
    public /* synthetic */ Size a(Size size) {
        return af.CC.$default$a(this, size);
    }

    @Override // androidx.camera.a.a.bc
    public /* synthetic */ av.d a(av.d dVar) {
        return bc.CC.$default$a(this, dVar);
    }

    @Override // androidx.camera.a.a.bc
    public /* synthetic */ av a(av avVar) {
        return bc.CC.$default$a(this, avVar);
    }

    @Override // androidx.camera.a.a.bc
    public /* synthetic */ v.b a(v.b bVar) {
        return bc.CC.$default$a(this, bVar);
    }

    @Override // androidx.camera.a.a.bc
    public /* synthetic */ v a(v vVar) {
        return bc.CC.$default$a(this, vVar);
    }

    @Override // androidx.camera.a.b.h
    public /* synthetic */ av.a a(av.a aVar) {
        return h.CC.$default$a(this, aVar);
    }

    @Override // androidx.camera.a.a.bc
    public /* synthetic */ androidx.camera.a.m a(androidx.camera.a.m mVar) {
        return bc.CC.$default$a(this, mVar);
    }

    @Override // androidx.camera.a.a.bc
    public /* synthetic */ androidx.core.f.a a(androidx.core.f.a aVar) {
        return bc.CC.$default$a(this, aVar);
    }

    @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
    public /* synthetic */ Object a(y.a aVar, y.c cVar) {
        return b_().a(aVar, cVar);
    }

    @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
    public /* synthetic */ Object a(y.a aVar, Object obj) {
        return b_().a((y.a<Object>) aVar, obj);
    }

    @Override // androidx.camera.a.b.f
    public /* synthetic */ String a(String str) {
        return f.CC.$default$a(this, str);
    }

    @Override // androidx.camera.a.a.af
    public /* synthetic */ List a(List list) {
        return af.CC.$default$a(this, list);
    }

    @Override // androidx.camera.a.b.g
    public /* synthetic */ Executor a(Executor executor) {
        return g.CC.$default$a(this, executor);
    }

    @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
    public /* synthetic */ void a(String str, y.b bVar) {
        b_().a(str, bVar);
    }

    @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
    public /* synthetic */ boolean a(y.a aVar) {
        return b_().a(aVar);
    }

    @Override // androidx.camera.a.a.af
    public /* synthetic */ int a_(int i) {
        return ((Integer) a(af.i_, Integer.valueOf(i))).intValue();
    }

    @Override // androidx.camera.a.a.af
    public /* synthetic */ Size b(Size size) {
        return af.CC.$default$b(this, size);
    }

    @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
    public /* synthetic */ Object b(y.a aVar) {
        return b_().b(aVar);
    }

    @Override // androidx.camera.a.a.bc
    public /* synthetic */ int c(int i) {
        return ((Integer) a(bc.f_, Integer.valueOf(i))).intValue();
    }

    @Override // androidx.camera.a.a.af
    public /* synthetic */ Size c(Size size) {
        return af.CC.$default$c(this, size);
    }

    @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
    public /* synthetic */ y.c c(y.a aVar) {
        return b_().c(aVar);
    }

    @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
    public /* synthetic */ Set c() {
        return b_().c();
    }

    @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
    public /* synthetic */ Set d(y.a aVar) {
        return b_().d(aVar);
    }

    @Override // androidx.camera.a.a.af
    public /* synthetic */ boolean h() {
        return a(af.h_);
    }

    @Override // androidx.camera.a.a.af
    public /* synthetic */ int i() {
        return ((Integer) b(af.h_)).intValue();
    }

    public ar(aq aqVar) {
        this.f976c = aqVar;
    }

    @Override // androidx.camera.a.a.au
    public y b_() {
        return this.f976c;
    }

    public ad a(ad adVar) {
        return (ad) a(f974a, adVar);
    }

    public w a(w wVar) {
        return (w) a(f975b, wVar);
    }

    @Override // androidx.camera.a.a.ae
    public int d() {
        return ((Integer) b(g_)).intValue();
    }
}
