package com.google.b;

/* JADX INFO: loaded from: classes.dex */
final class aj implements bj {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final aq f8942b = new aq() { // from class: com.google.b.aj.1
        @Override // com.google.b.aq
        public boolean a(Class<?> cls) {
            return false;
        }

        @Override // com.google.b.aq
        public ap b(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final aq f8943a;

    public aj() {
        this(a());
    }

    private aj(aq aqVar) {
        this.f8943a = (aq) aa.a(aqVar, "messageInfoFactory");
    }

    @Override // com.google.b.bj
    public <T> bi<T> a(Class<T> cls) {
        bk.a((Class<?>) cls);
        ap apVarB = this.f8943a.b(cls);
        if (apVarB.b()) {
            if (y.class.isAssignableFrom(cls)) {
                return av.a(bk.c(), s.a(), apVarB.c());
            }
            return av.a(bk.a(), s.b(), apVarB.c());
        }
        return a(cls, apVarB);
    }

    private static <T> bi<T> a(Class<T> cls, ap apVar) {
        if (y.class.isAssignableFrom(cls)) {
            if (a(apVar)) {
                return au.a(cls, apVar, ay.b(), ah.b(), bk.c(), s.a(), ao.b());
            }
            return au.a(cls, apVar, ay.b(), ah.b(), bk.c(), null, ao.b());
        }
        if (a(apVar)) {
            return au.a(cls, apVar, ay.a(), ah.a(), bk.a(), s.b(), ao.a());
        }
        return au.a(cls, apVar, ay.a(), ah.a(), bk.b(), null, ao.a());
    }

    private static boolean a(ap apVar) {
        return apVar.a() == bc.PROTO2;
    }

    private static aq a() {
        return new a(x.a(), b());
    }

    private static class a implements aq {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private aq[] f8944a;

        a(aq... aqVarArr) {
            this.f8944a = aqVarArr;
        }

        @Override // com.google.b.aq
        public boolean a(Class<?> cls) {
            for (aq aqVar : this.f8944a) {
                if (aqVar.a(cls)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.b.aq
        public ap b(Class<?> cls) {
            for (aq aqVar : this.f8944a) {
                if (aqVar.a(cls)) {
                    return aqVar.b(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }
    }

    private static aq b() {
        try {
            return (aq) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return f8942b;
        }
    }
}
