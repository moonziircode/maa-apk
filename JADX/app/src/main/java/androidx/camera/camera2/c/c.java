package androidx.camera.camera2.c;

import androidx.camera.a.a.am;
import androidx.camera.a.a.an;
import androidx.camera.a.a.aq;
import androidx.camera.a.a.au;
import androidx.camera.a.a.y;
import androidx.camera.a.r;
import androidx.camera.camera2.c.c;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class c implements au {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f1597a;

    @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
    public /* synthetic */ Object a(y.a aVar, y.c cVar) {
        return b_().a(aVar, cVar);
    }

    @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
    public /* synthetic */ Object a(y.a aVar, Object obj) {
        return b_().a((y.a<Object>) aVar, obj);
    }

    @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
    public /* synthetic */ void a(String str, y.b bVar) {
        b_().a(str, bVar);
    }

    @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
    public /* synthetic */ boolean a(y.a aVar) {
        return b_().a(aVar);
    }

    @Override // androidx.camera.a.a.au, androidx.camera.a.a.y
    public /* synthetic */ Object b(y.a aVar) {
        return b_().b(aVar);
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

    public c(y yVar) {
        this.f1597a = yVar;
    }

    @Override // androidx.camera.a.a.au
    public y b_() {
        return this.f1597a;
    }

    public static final class a implements r<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final an f1598a = an.a();

        public static a a(final y yVar) {
            final a aVar = new a();
            yVar.a("camera2.captureRequest.option.", new y.b() { // from class: androidx.camera.camera2.c.-$$Lambda$c$a$VWNN2QOrJ2_UH7PJacqh8Ehp0qU
                @Override // androidx.camera.a.a.y.b
                public final boolean onOptionMatched(y.a aVar2) {
                    return c.a.a(this.f$0, yVar, aVar2);
                }
            });
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean a(a aVar, y yVar, y.a aVar2) {
            aVar.a().a(aVar2, yVar.c(aVar2), yVar.b(aVar2));
            return true;
        }

        @Override // androidx.camera.a.r
        public am a() {
            return this.f1598a;
        }

        public c b() {
            return new c(aq.b(this.f1598a));
        }
    }
}
