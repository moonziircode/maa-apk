package rx.c.c;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import rx.b;
import rx.g;

/* JADX INFO: loaded from: classes2.dex */
public class k extends rx.g implements rx.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final rx.j f18413a = new rx.j() { // from class: rx.c.c.k.3
        @Override // rx.j
        public void ag_() {
        }

        @Override // rx.j
        public boolean b() {
            return false;
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final rx.j f18414b = rx.g.d.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final rx.g f18415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final rx.e<rx.d<rx.b>> f18416d;
    private final rx.j e;

    public k(rx.b.d<rx.d<rx.d<rx.b>>, rx.b> dVar, rx.g gVar) {
        this.f18415c = gVar;
        rx.f.a aVarB = rx.f.a.b();
        this.f18416d = new rx.d.a(aVarB);
        this.e = dVar.a(aVarB.a()).a();
    }

    @Override // rx.j
    public void ag_() {
        this.e.ag_();
    }

    @Override // rx.j
    public boolean b() {
        return this.e.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // rx.g
    public g.a createWorker() {
        final g.a aVarCreateWorker = this.f18415c.createWorker();
        rx.c.a.b bVarB = rx.c.a.b.b();
        final rx.d.a aVar = new rx.d.a(bVarB);
        Object objA = bVarB.a((rx.b.d) new rx.b.d<a, rx.b>() { // from class: rx.c.c.k.1
            @Override // rx.b.d
            public rx.b a(final a aVar2) {
                return rx.b.a(new b.a() { // from class: rx.c.c.k.1.1
                    @Override // rx.b.b
                    public void a(rx.c cVar) {
                        cVar.a(aVar2);
                        aVar2.b(aVarCreateWorker, cVar);
                    }
                });
            }
        });
        g.a aVar2 = new g.a() { // from class: rx.c.c.k.2

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final AtomicBoolean f18424d = new AtomicBoolean();

            @Override // rx.j
            public void ag_() {
                if (this.f18424d.compareAndSet(false, true)) {
                    aVarCreateWorker.ag_();
                    aVar.ah_();
                }
            }

            @Override // rx.j
            public boolean b() {
                return this.f18424d.get();
            }
        };
        this.f18416d.b(objA);
        return aVar2;
    }

    static abstract class a extends AtomicReference<rx.j> implements rx.j {
        protected abstract rx.j a(g.a aVar, rx.c cVar);

        public a() {
            super(k.f18413a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(g.a aVar, rx.c cVar) {
            rx.j jVar = get();
            if (jVar != k.f18414b && jVar == k.f18413a) {
                rx.j jVarA = a(aVar, cVar);
                if (compareAndSet(k.f18413a, jVarA)) {
                    return;
                }
                jVarA.ag_();
            }
        }

        @Override // rx.j
        public boolean b() {
            return get().b();
        }

        @Override // rx.j
        public void ag_() {
            rx.j jVar;
            rx.j jVar2 = k.f18414b;
            do {
                jVar = get();
                if (jVar == k.f18414b) {
                    return;
                }
            } while (!compareAndSet(jVar, jVar2));
            if (jVar != k.f18413a) {
                jVar.ag_();
            }
        }
    }
}
