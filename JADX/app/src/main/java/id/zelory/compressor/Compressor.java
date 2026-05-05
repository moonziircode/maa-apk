package id.zelory.compressor;

import android.content.Context;
import com.karumi.dexter.BuildConfig;
import id.zelory.compressor.constraint.Compression;
import id.zelory.compressor.constraint.Constraint;
import id.zelory.compressor.constraint.d;
import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.b.internal.DebugMetadata;
import kotlin.coroutines.b.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.p;
import kotlin.v;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.e;

/* JADX INFO: renamed from: id.a.a.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JF\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\t2\u0019\b\u0002\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lid/zelory/compressor/Compressor;", BuildConfig.FLAVOR, "()V", "compress", "Ljava/io/File;", "context", "Landroid/content/Context;", "imageFile", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "compressionPatch", "Lkotlin/Function1;", "Lid/zelory/compressor/constraint/Compression;", BuildConfig.FLAVOR, "Lkotlin/ExtensionFunctionType;", "(Landroid/content/Context;Ljava/io/File;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "compressor_release"}, k = 1, mv = {1, 1, 16})
public final class Compressor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Compressor f11095a = new Compressor();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: id.a.a.a$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lid/zelory/compressor/constraint/Compression;", "invoke"}, k = 3, mv = {1, 1, 16})
    public static final class a extends Lambda implements Function1<Compression, v> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f11096a = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ v a(Compression compression) {
            a2(compression);
            return v.f17480a;
        }

        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
        public final void a2(Compression compression) {
            j.c(compression, "$receiver");
            d.a(compression, 0, 0, null, 0, 15, null);
        }
    }

    private Compressor() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object a(Compressor compressor, Context context, File file, CoroutineContext coroutineContext, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            coroutineContext = Dispatchers.c();
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if ((i & 8) != 0) {
            function1 = a.f11096a;
        }
        return compressor.a(context, file, coroutineContext2, function1, continuation);
    }

    /* JADX INFO: renamed from: id.a.a.a$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
    @DebugMetadata(b = "Compressor.kt", c = {}, d = "invokeSuspend", e = "id.zelory.compressor.Compressor$compress$3")
    static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1 f11098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f11099c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ File f11100d;
        private CoroutineScope e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Function1 function1, Context context, File file, Continuation continuation) {
            super(2, continuation);
            this.f11098b = function1;
            this.f11099c = context;
            this.f11100d = file;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object a(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
            return ((b) a((Object) coroutineScope, (Continuation<?>) continuation)).a(v.f17480a);
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Continuation<v> a(Object obj, Continuation<?> continuation) {
            j.c(continuation, "completion");
            b bVar = new b(this.f11098b, this.f11099c, this.f11100d, continuation);
            bVar.e = (CoroutineScope) obj;
            return bVar;
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Object a(Object obj) {
            kotlin.coroutines.intrinsics.b.a();
            if (this.f11097a == 0) {
                p.a(obj);
                Compression compression = new Compression();
                this.f11098b.a(compression);
                File fileA = id.zelory.compressor.b.a(this.f11099c, this.f11100d);
                for (Constraint constraint : compression.a()) {
                    while (!constraint.a(fileA)) {
                        fileA = constraint.b(fileA);
                    }
                }
                return fileA;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object a(Context context, File file, CoroutineContext coroutineContext, Function1<? super Compression, v> function1, Continuation<? super File> continuation) {
        return e.a(coroutineContext, new b(function1, context, file, null), continuation);
    }
}
