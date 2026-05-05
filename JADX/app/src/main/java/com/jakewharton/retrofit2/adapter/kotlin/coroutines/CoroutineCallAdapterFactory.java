package com.jakewharton.retrofit2.adapter.kotlin.coroutines;

import c.c;
import c.d;
import c.h;
import c.m;
import c.n;
import com.karumi.dexter.BuildConfig;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.v;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.t;

/* JADX INFO: renamed from: com.c.a.a.a.a.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0003\r\u000e\u000fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J8\u0010\u0003\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0002\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/jakewharton/retrofit2/adapter/kotlin/coroutines/CoroutineCallAdapterFactory;", "Lretrofit2/CallAdapter$Factory;", "()V", "get", "Lretrofit2/CallAdapter;", "returnType", "Ljava/lang/reflect/Type;", "annotations", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "retrofit", "Lretrofit2/Retrofit;", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lretrofit2/CallAdapter;", "BodyCallAdapter", "Companion", "ResponseCallAdapter", "retrofit2-kotlin-coroutine-adapter"}, k = 1, mv = {1, 1, 13})
public final class CoroutineCallAdapterFactory extends c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f4420a = new b(null);

    /* JADX INFO: renamed from: com.c.a.a.a.a.a$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u0004H\u0087\u0002¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/jakewharton/retrofit2/adapter/kotlin/coroutines/CoroutineCallAdapterFactory$Companion;", BuildConfig.FLAVOR, "()V", "invoke", "Lcom/jakewharton/retrofit2/adapter/kotlin/coroutines/CoroutineCallAdapterFactory;", "create", "retrofit2-kotlin-coroutine-adapter"}, k = 1, mv = {1, 1, 13})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(g gVar) {
            this();
        }

        public final CoroutineCallAdapterFactory a() {
            return new CoroutineCallAdapterFactory(null);
        }
    }

    private CoroutineCallAdapterFactory() {
    }

    public /* synthetic */ CoroutineCallAdapterFactory(g gVar) {
        this();
    }

    @Override // c.c.a
    public c.c<?, ?> a(Type type, Annotation[] annotationArr, n nVar) {
        j.c(type, "returnType");
        j.c(annotationArr, "annotations");
        j.c(nVar, "retrofit");
        if (!j.a(Deferred.class, c.a.b(type))) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type typeB = c.a.b(0, (ParameterizedType) type);
            if (j.a(c.a.b(typeB), m.class)) {
                if (typeB instanceof ParameterizedType) {
                    Type typeB2 = c.a.b(0, (ParameterizedType) typeB);
                    j.a((Object) typeB2, "getParameterUpperBound(0, responseType)");
                    return new c(typeB2);
                }
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<out Foo>");
            }
            j.a((Object) typeB, "responseType");
            return new a(typeB);
        }
        throw new IllegalStateException("Deferred return type must be parameterized as Deferred<Foo> or Deferred<out Foo>");
    }

    /* JADX INFO: renamed from: com.c.a.a.a.a.a$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0016J\b\u0010\u0004\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/jakewharton/retrofit2/adapter/kotlin/coroutines/CoroutineCallAdapterFactory$BodyCallAdapter;", "T", "Lretrofit2/CallAdapter;", "Lkotlinx/coroutines/Deferred;", "responseType", "Ljava/lang/reflect/Type;", "(Ljava/lang/reflect/Type;)V", "adapt", "call", "Lretrofit2/Call;", "retrofit2-kotlin-coroutine-adapter"}, k = 1, mv = {1, 1, 13})
    private static final class a<T> implements c.c<T, Deferred<? extends T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Type f4421a;

        /* JADX INFO: renamed from: com.c.a.a.a.a.a$a$a, reason: collision with other inner class name */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "T", "it", BuildConfig.FLAVOR, "invoke"}, k = 3, mv = {1, 1, 13})
        static final class C0109a extends Lambda implements Function1<Throwable, v> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CompletableDeferred f4422a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c.b f4423b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0109a(CompletableDeferred completableDeferred, c.b bVar) {
                super(1);
                this.f4422a = completableDeferred;
                this.f4423b = bVar;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ v a(Throwable th) {
                a2(th);
                return v.f17480a;
            }

            /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
            public final void a2(Throwable th) {
                if (this.f4422a.l()) {
                    this.f4423b.b();
                }
            }
        }

        public a(Type type) {
            j.c(type, "responseType");
            this.f4421a = type;
        }

        @Override // c.c
        /* JADX INFO: renamed from: a, reason: from getter */
        public Type getF4425a() {
            return this.f4421a;
        }

        @Override // c.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Deferred<T> b(c.b<T> bVar) {
            j.c(bVar, "call");
            CompletableDeferred completableDeferredA = t.a(null, 1, null);
            completableDeferredA.a((Function1<? super Throwable, v>) new C0109a(completableDeferredA, bVar));
            bVar.a(new b(completableDeferredA));
            return completableDeferredA;
        }

        /* JADX INFO: renamed from: com.c.a.a.a.a.a$a$b */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J$\u0010\b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¨\u0006\u000b"}, d2 = {"com/jakewharton/retrofit2/adapter/kotlin/coroutines/CoroutineCallAdapterFactory$BodyCallAdapter$adapt$2", "Lretrofit2/Callback;", "onFailure", BuildConfig.FLAVOR, "call", "Lretrofit2/Call;", "t", BuildConfig.FLAVOR, "onResponse", "response", "Lretrofit2/Response;", "retrofit2-kotlin-coroutine-adapter"}, k = 1, mv = {1, 1, 13})
        public static final class b implements d<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CompletableDeferred f4424a;

            b(CompletableDeferred completableDeferred) {
                this.f4424a = completableDeferred;
            }

            @Override // c.d
            public void a(c.b<T> bVar, Throwable th) {
                j.c(bVar, "call");
                j.c(th, "t");
                this.f4424a.a(th);
            }

            @Override // c.d
            public void a(c.b<T> bVar, m<T> mVar) {
                j.c(bVar, "call");
                j.c(mVar, "response");
                if (mVar.d()) {
                    CompletableDeferred completableDeferred = this.f4424a;
                    T tE = mVar.e();
                    if (tE == null) {
                        j.a();
                    }
                    completableDeferred.a(tE);
                    return;
                }
                this.f4424a.a((Throwable) new h(mVar));
            }
        }
    }

    /* JADX INFO: renamed from: com.c.a.a.a.a.a$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u001a\u0012\u0004\u0012\u0002H\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u00030\u0002B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\"\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/jakewharton/retrofit2/adapter/kotlin/coroutines/CoroutineCallAdapterFactory$ResponseCallAdapter;", "T", "Lretrofit2/CallAdapter;", "Lkotlinx/coroutines/Deferred;", "Lretrofit2/Response;", "responseType", "Ljava/lang/reflect/Type;", "(Ljava/lang/reflect/Type;)V", "adapt", "call", "Lretrofit2/Call;", "retrofit2-kotlin-coroutine-adapter"}, k = 1, mv = {1, 1, 13})
    private static final class c<T> implements c.c<T, Deferred<? extends m<T>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Type f4425a;

        /* JADX INFO: renamed from: com.c.a.a.a.a.a$c$a */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "T", "it", BuildConfig.FLAVOR, "invoke"}, k = 3, mv = {1, 1, 13})
        static final class a extends Lambda implements Function1<Throwable, v> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CompletableDeferred f4426a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c.b f4427b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(CompletableDeferred completableDeferred, c.b bVar) {
                super(1);
                this.f4426a = completableDeferred;
                this.f4427b = bVar;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ v a(Throwable th) {
                a2(th);
                return v.f17480a;
            }

            /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
            public final void a2(Throwable th) {
                if (this.f4426a.l()) {
                    this.f4427b.b();
                }
            }
        }

        public c(Type type) {
            j.c(type, "responseType");
            this.f4425a = type;
        }

        @Override // c.c
        /* JADX INFO: renamed from: a, reason: from getter */
        public Type getF4425a() {
            return this.f4425a;
        }

        @Override // c.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Deferred<m<T>> b(c.b<T> bVar) {
            j.c(bVar, "call");
            CompletableDeferred completableDeferredA = t.a(null, 1, null);
            completableDeferredA.a((Function1<? super Throwable, v>) new a(completableDeferredA, bVar));
            bVar.a(new b(completableDeferredA));
            return completableDeferredA;
        }

        /* JADX INFO: renamed from: com.c.a.a.a.a.a$c$b */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J$\u0010\b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¨\u0006\u000b"}, d2 = {"com/jakewharton/retrofit2/adapter/kotlin/coroutines/CoroutineCallAdapterFactory$ResponseCallAdapter$adapt$2", "Lretrofit2/Callback;", "onFailure", BuildConfig.FLAVOR, "call", "Lretrofit2/Call;", "t", BuildConfig.FLAVOR, "onResponse", "response", "Lretrofit2/Response;", "retrofit2-kotlin-coroutine-adapter"}, k = 1, mv = {1, 1, 13})
        public static final class b implements d<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CompletableDeferred f4428a;

            b(CompletableDeferred completableDeferred) {
                this.f4428a = completableDeferred;
            }

            @Override // c.d
            public void a(c.b<T> bVar, Throwable th) {
                j.c(bVar, "call");
                j.c(th, "t");
                this.f4428a.a(th);
            }

            @Override // c.d
            public void a(c.b<T> bVar, m<T> mVar) {
                j.c(bVar, "call");
                j.c(mVar, "response");
                this.f4428a.a(mVar);
            }
        }
    }
}
