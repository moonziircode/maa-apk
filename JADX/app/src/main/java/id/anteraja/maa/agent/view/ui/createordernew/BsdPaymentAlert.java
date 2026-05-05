package id.anteraja.maa.agent.view.ui.createordernew;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.navigation.NavArgsLazy;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.gj;
import id.anteraja.maa.agent.view.ui.createordernew.c;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\u0012\u0010\u0012\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J&\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u001a\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u001d"}, d2 = {"Lid/anteraja/maa/agent/view/ui/createordernew/BsdPaymentAlert;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "args", "Lid/anteraja/maa/agent/view/ui/createordernew/BsdPaymentAlertArgs;", "getArgs", "()Lid/anteraja/maa/agent/view/ui/createordernew/BsdPaymentAlertArgs;", "args$delegate", "Landroidx/navigation/NavArgsLazy;", "binding", "Lid/anteraja/maa/agent/databinding/FragmentBsdPaymentAlertBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentBsdPaymentAlertBinding;", "binding$delegate", "Lkotlin/Lazy;", "bindViewEvent", BuildConfig.FLAVOR, "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class BsdPaymentAlert extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15233a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(BsdPaymentAlert.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentBsdPaymentAlertBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(BsdPaymentAlert.class), "args", "getArgs()Lid/anteraja/maa/agent/view/ui/createordernew/BsdPaymentAlertArgs;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f15234b = kotlin.i.a(new c());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final NavArgsLazy f15235c = new NavArgsLazy(kotlin.jvm.internal.t.b(id.anteraja.maa.agent.view.ui.createordernew.b.class), new a(this));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashMap f15236d;

    private final gj h() {
        Lazy lazy = this.f15234b;
        KProperty kProperty = f15233a[0];
        return (gj) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final id.anteraja.maa.agent.view.ui.createordernew.b i() {
        NavArgsLazy navArgsLazy = this.f15235c;
        KProperty kProperty = f15233a[1];
        return (id.anteraja.maa.agent.view.ui.createordernew.b) navArgsLazy.b();
    }

    public void g() {
        HashMap map = this.f15236d;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        g();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentBsdPaymentAlertBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class c extends Lambda implements Function0<gj> {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final gj a() {
            return gj.a(BsdPaymentAlert.this.getLayoutInflater());
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        a(0, b.m.f11219a);
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        gj gjVarH = h();
        kotlin.jvm.internal.j.a((Object) gjVarH, "binding");
        return gjVarH.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        j();
        k();
    }

    private final void j() {
        Dialog dialogC = c();
        if (dialogC != null && (dialogC instanceof com.google.android.material.bottomsheet.a)) {
            dialogC.setCancelable(false);
            dialogC.setCanceledOnTouchOutside(false);
        }
        String strA = i().a();
        kotlin.jvm.internal.j.a((Object) strA, "args.msg");
        if (!kotlin.text.n.a((CharSequence) strA)) {
            FontTextView fontTextView = h().f11470c;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvTitle");
            fontTextView.setText("Sorry ..");
            FontTextView fontTextView2 = h().f11469b;
            kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvContent");
            fontTextView2.setText(i().a());
            FontTextView fontTextView3 = h().f11468a;
            kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.btnSubmit");
            fontTextView3.setText("Tutup");
            return;
        }
        FontTextView fontTextView4 = h().f11470c;
        kotlin.jvm.internal.j.a((Object) fontTextView4, "binding.tvTitle");
        fontTextView4.setText(getString(b.l.e));
        FontTextView fontTextView5 = h().f11469b;
        kotlin.jvm.internal.j.a((Object) fontTextView5, "binding.tvContent");
        fontTextView5.setText(getString(b.l.cd));
        FontTextView fontTextView6 = h().f11468a;
        kotlin.jvm.internal.j.a((Object) fontTextView6, "binding.btnSubmit");
        fontTextView6.setText("Selesai");
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroid/os/Bundle;", "Args", "Landroidx/navigation/NavArgs;", "invoke", "androidx/navigation/fragment/FragmentNavArgsLazyKt$navArgs$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15237a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15237a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Bundle a() {
            Bundle arguments = this.f15237a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.f15237a + " has null arguments");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String strA = BsdPaymentAlert.this.i().a();
            kotlin.jvm.internal.j.a((Object) strA, "args.msg");
            if (!kotlin.text.n.a((CharSequence) strA)) {
                BsdPaymentAlert.this.a();
                return;
            }
            c.a aVarA = id.anteraja.maa.agent.view.ui.createordernew.c.a(BsdPaymentAlert.this.getString(b.l.bn), BsdPaymentAlert.this.getString(b.l.cb));
            kotlin.jvm.internal.j.a((Object) aVarA, "BsdPaymentAlertDirection…ayment_instruction_note))");
            androidx.navigation.fragment.b.a(BsdPaymentAlert.this).a(aVarA);
        }
    }

    private final void k() {
        h().f11468a.setOnClickListener(new b());
    }
}
