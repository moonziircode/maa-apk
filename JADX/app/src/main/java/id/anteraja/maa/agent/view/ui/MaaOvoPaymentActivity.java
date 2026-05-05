package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.bz;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.b.internal.DebugMetadata;
import kotlin.coroutines.b.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.cf;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\u0006\u0010\u001a\u001a\u00020\u0017J\u0012\u0010\u001b\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaOvoPaymentActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lkotlinx/coroutines/CoroutineScope;", "()V", "activity", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "setActivity", "(Landroid/app/Activity;)V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaOvoPaymentBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaOvoPaymentBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaOvoPaymentBinding;)V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "job", "Lkotlinx/coroutines/CompletableJob;", "bindviewEvent", BuildConfig.FLAVOR, "checkStatus", "Lkotlinx/coroutines/Job;", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaOvoPaymentActivity extends androidx.appcompat.app.d implements CoroutineScope {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public bz f13667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CompletableJob f13668b = cf.a(null, 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CoroutineContext f13669c = Dispatchers.b().plus(this.f13668b);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Activity f13670d;

    public final void d() {
    }

    public final bz b() {
        bz bzVar = this.f13667a;
        if (bzVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return bzVar;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: a, reason: from getter */
    public CoroutineContext getF13669c() {
        return this.f13669c;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Activity getF13670d() {
        return this.f13670d;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        MaaOvoPaymentActivity maaOvoPaymentActivity = this;
        this.f13670d = maaOvoPaymentActivity;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(maaOvoPaymentActivity, b.g.T, (androidx.databinding.d) null);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ity_maa_ovo_payment,null)");
        this.f13667a = (bz) viewDataBindingA;
        d();
        e();
        f();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaOvoPaymentActivity.this.onBackPressed();
        }
    }

    public final void e() {
        bz bzVar = this.f13667a;
        if (bzVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bzVar.f11292c.setOnClickListener(new a());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(b = "MaaOvoPaymentActivity.kt", c = {R.styleable.AppCompatTheme_imageButtonStyle}, d = "invokeSuspend", e = "id.anteraja.maa.agent.view.ui.MaaOvoPaymentActivity$checkStatus$1")
    static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super kotlin.v>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f13672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f13673b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f13674c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f13675d;
        int e;
        int f;
        private CoroutineScope h;

        b(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object a(CoroutineScope coroutineScope, Continuation<? super kotlin.v> continuation) {
            return ((b) a((Object) coroutineScope, (Continuation<?>) continuation)).a(kotlin.v.f17480a);
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Continuation<kotlin.v> a(Object obj, Continuation<?> continuation) {
            kotlin.jvm.internal.j.c(continuation, "completion");
            b bVar = MaaOvoPaymentActivity.this.new b(continuation);
            bVar.h = (CoroutineScope) obj;
            return bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x003b  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0084  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x007f -> B:13:0x0082). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object a(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.b.a()
                int r1 = r9.f
                r2 = 1
                if (r1 == 0) goto L24
                if (r1 != r2) goto L1c
                int r1 = r9.f13675d
                int r3 = r9.f13674c
                java.lang.Object r4 = r9.f13673b
                kotlin.f.b.s$b r4 = (kotlin.f.b.s.b) r4
                java.lang.Object r5 = r9.f13672a
                kotlinx.coroutines.ai r5 = (kotlinx.coroutines.CoroutineScope) r5
                kotlin.p.a(r10)
                r10 = r9
                goto L82
            L1c:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L24:
                kotlin.p.a(r10)
                kotlinx.coroutines.ai r10 = r9.h
                kotlin.f.b.s$b r1 = new kotlin.f.b.s$b
                r1.<init>()
                r3 = 2
                r1.f17399a = r3
                int r3 = r1.f17399a
                r4 = 0
                r5 = r10
                r4 = r1
                r1 = r3
                r3 = 0
                r10 = r9
            L39:
                if (r3 >= r1) goto L84
                java.lang.Integer r6 = kotlin.coroutines.b.internal.b.a(r3)
                java.lang.Number r6 = (java.lang.Number) r6
                int r6 = r6.intValue()
                id.anteraja.maa.agent.view.ui.MaaOvoPaymentActivity r7 = id.anteraja.maa.agent.view.ui.MaaOvoPaymentActivity.this
                id.anteraja.maa.agent.b.bz r7 = r7.b()
                id.anteraja.maa.common.utils.ui.FontTextView r7 = r7.l
                java.lang.String r8 = "binding.tvSecondCountdown"
                kotlin.jvm.internal.j.a(r7, r8)
                int r8 = r4.f17399a
                java.lang.String r8 = java.lang.String.valueOf(r8)
                java.lang.CharSequence r8 = (java.lang.CharSequence) r8
                r7.setText(r8)
                int r7 = r4.f17399a
                int r7 = r7 - r2
                r4.f17399a = r7
                int r7 = r4.f17399a
                java.lang.String r7 = java.lang.String.valueOf(r7)
                java.lang.String r8 = ">>>counter "
                android.util.Log.e(r8, r7)
                r7 = 1000(0x3e8, double:4.94E-321)
                r10.f13672a = r5
                r10.f13673b = r4
                r10.f13674c = r3
                r10.f13675d = r1
                r10.e = r6
                r10.f = r2
                java.lang.Object r6 = kotlinx.coroutines.at.a(r7, r10)
                if (r6 != r0) goto L82
                return r0
            L82:
                int r3 = r3 + r2
                goto L39
            L84:
                android.content.Intent r0 = new android.content.Intent
                id.anteraja.maa.agent.view.ui.MaaOvoPaymentActivity r1 = id.anteraja.maa.agent.view.ui.MaaOvoPaymentActivity.this
                android.app.Activity r1 = r1.getF13670d()
                android.content.Context r1 = (android.content.Context) r1
                java.lang.Class<id.anteraja.maa.agent.view.ui.MaaDropoffCetakAwbActivity> r2 = id.anteraja.maa.agent.view.ui.MaaDropoffCetakAwbActivity.class
                r0.<init>(r1, r2)
                java.lang.String r1 = "status"
                java.lang.String r2 = "success"
                r0.putExtra(r1, r2)
                id.anteraja.maa.agent.view.ui.MaaOvoPaymentActivity r10 = id.anteraja.maa.agent.view.ui.MaaOvoPaymentActivity.this
                r10.startActivity(r0)
                kotlin.v r10 = kotlin.v.f17480a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.MaaOvoPaymentActivity.b.a(java.lang.Object):java.lang.Object");
        }
    }

    private final Job f() {
        return kotlinx.coroutines.f.a(this, null, null, new b(null), 3, null);
    }
}
