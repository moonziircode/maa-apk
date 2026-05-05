package id.anteraja.maa.agent.view.ui.createordernew;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.navigation.NavArgsLazy;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.kf;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0015\u001a\u00020\u0016J\u0012\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J&\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u001b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0010\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020$H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006%"}, d2 = {"Lid/anteraja/maa/agent/view/ui/createordernew/PaymentWaitingFragment;", "Landroidx/fragment/app/Fragment;", "()V", "args", "Lid/anteraja/maa/agent/view/ui/createordernew/PaymentWaitingFragmentArgs;", "getArgs", "()Lid/anteraja/maa/agent/view/ui/createordernew/PaymentWaitingFragmentArgs;", "args$delegate", "Landroidx/navigation/NavArgsLazy;", "binding", "Lid/anteraja/maa/agent/databinding/FragmentPaymentWaitingBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentPaymentWaitingBinding;", "binding$delegate", "Lkotlin/Lazy;", "mFirebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "getMFirebaseAnalytics", "()Lcom/google/firebase/analytics/FirebaseAnalytics;", "setMFirebaseAnalytics", "(Lcom/google/firebase/analytics/FirebaseAnalytics;)V", "bindViewEvent", BuildConfig.FLAVOR, "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "sendLogEvent", "event", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PaymentWaitingFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15377a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(PaymentWaitingFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentPaymentWaitingBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(PaymentWaitingFragment.class), "args", "getArgs()Lid/anteraja/maa/agent/view/ui/createordernew/PaymentWaitingFragmentArgs;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f15378b = kotlin.i.a(new c());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final NavArgsLazy f15379c = new NavArgsLazy(kotlin.jvm.internal.t.b(s.class), new a(this));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashMap f15380d;

    private final kf c() {
        Lazy lazy = this.f15378b;
        KProperty kProperty = f15377a[0];
        return (kf) lazy.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final s d() {
        NavArgsLazy navArgsLazy = this.f15379c;
        KProperty kProperty = f15377a[1];
        return (s) navArgsLazy.b();
    }

    public void b() {
        HashMap map = this.f15380d;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        b();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentPaymentWaitingBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class c extends Lambda implements Function0<kf> {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final kf a() {
            return kf.a(PaymentWaitingFragment.this.getLayoutInflater());
        }
    }

    @Override // androidx.fragment.app.e
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        kf kfVarC = c();
        kotlin.jvm.internal.j.a((Object) kfVarC, "binding");
        return kfVarC.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FontButton fontButton = c().f11724a;
        kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnNext");
        fontButton.setText(d().a());
        FontTextView fontTextView = c().e;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.label2");
        fontTextView.setText(d().b());
        a();
    }

    public final void a() {
        c().f11724a.setOnClickListener(new b());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws ClassNotFoundException {
            Context contextRequireContext = PaymentWaitingFragment.this.requireContext();
            kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
            Class<?> cls = Class.forName("id.anteraja.maa.view.ui.MaaMainActivity");
            kotlin.jvm.internal.j.a((Object) cls, "Class.forName(\"id.antera…view.ui.MaaMainActivity\")");
            Intent intentA = id.anteraja.maa.common.utils.w.a(contextRequireContext, cls);
            intentA.putExtra("openTasklist", true);
            PaymentWaitingFragment.this.requireActivity().startActivity(intentA);
            PaymentWaitingFragment.this.requireActivity().finish();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroid/os/Bundle;", "Args", "Landroidx/navigation/NavArgs;", "invoke", "androidx/navigation/fragment/FragmentNavArgsLazyKt$navArgs$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15381a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15381a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Bundle a() {
            Bundle arguments = this.f15381a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.f15381a + " has null arguments");
        }
    }
}
