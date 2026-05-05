package id.anteraja.maa.agent.view.ui.delivery;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.x;
import androidx.navigation.t;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.response.DlvExcpRemark;
import id.anteraja.maa.agent.model.response.UmaxDlvDetails;
import id.anteraja.maa.agent.view.ui.ReschedulePickerBsdFragment;
import id.anteraja.maa.agent.view.ui.delivery.d;
import id.anteraja.maa.agent.viewmodel.DeliveryViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.w;
import java.io.File;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000M\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\u0006\u0010\u0017\u001a\u00020\u0012J&\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u001a\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001b\u0010\f\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\b\u001a\u0004\b\u000e\u0010\u000f¨\u0006\""}, d2 = {"Lid/anteraja/maa/agent/view/ui/delivery/FragmentExceptionDelivery;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/common/databinding/FragmentExceptionDeliveryBinding;", "getBinding", "()Lid/anteraja/maa/common/databinding/FragmentExceptionDeliveryBinding;", "binding$delegate", "Lkotlin/Lazy;", "dialogListener", "id/anteraja/maa/agent/view/ui/delivery/FragmentExceptionDelivery$dialogListener$1", "Lid/anteraja/maa/agent/view/ui/delivery/FragmentExceptionDelivery$dialogListener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/DeliveryViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/DeliveryViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "dpToPx", BuildConfig.FLAVOR, "dp", "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class FragmentExceptionDelivery extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15560a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(FragmentExceptionDelivery.class), "binding", "getBinding()Lid/anteraja/maa/common/databinding/FragmentExceptionDeliveryBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(FragmentExceptionDelivery.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/DeliveryViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f15561b = kotlin.i.a(new t());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f15562c = ae.a(this, kotlin.jvm.internal.t.b(DeliveryViewModel.class), new a(this), new b(this));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final u f15563d = new u();
    private HashMap e;

    /* JADX INFO: Access modifiers changed from: private */
    public final id.anteraja.maa.common.b.b f() {
        Lazy lazy = this.f15561b;
        KProperty kProperty = f15560a[0];
        return (id.anteraja.maa.common.b.b) lazy.b();
    }

    public final DeliveryViewModel a() {
        Lazy lazy = this.f15562c;
        KProperty kProperty = f15560a[1];
        return (DeliveryViewModel) lazy.b();
    }

    public void e() {
        HashMap map = this.e;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        e();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/common/databinding/FragmentExceptionDeliveryBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class t extends Lambda implements Function0<id.anteraja.maa.common.b.b> {
        t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final id.anteraja.maa.common.b.b a() {
            return id.anteraja.maa.common.b.b.a(FragmentExceptionDelivery.this.getLayoutInflater());
        }
    }

    public FragmentExceptionDelivery() {
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        id.anteraja.maa.common.b.b bVarF = f();
        kotlin.jvm.internal.j.a((Object) bVarF, "binding");
        return bVarF.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        a().y();
        a().C();
        a().D();
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        fVarRequireActivity.getOnBackPressedDispatcher().a(getViewLifecycleOwner(), new v(true));
        b();
        c();
        d();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"id/anteraja/maa/agent/view/ui/delivery/FragmentExceptionDelivery$onViewCreated$1", "Landroidx/activity/OnBackPressedCallback;", "handleOnBackPressed", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class v extends androidx.activity.c {
        v(boolean z) {
            super(z);
        }

        @Override // androidx.activity.c
        public void c() {
            FragmentExceptionDelivery.this.f().i.setText(BuildConfig.FLAVOR);
            ImageView imageView = FragmentExceptionDelivery.this.f().f16477b;
            kotlin.jvm.internal.j.a((Object) imageView, "binding.btnClearPic");
            imageView.setVisibility(8);
            FragmentExceptionDelivery.this.f().l.setImageResource(b.i.f11212b);
            FragmentExceptionDelivery.this.a().x();
            if (androidx.navigation.fragment.b.a(FragmentExceptionDelivery.this).c()) {
                return;
            }
            FragmentExceptionDelivery.this.requireActivity().finish();
        }
    }

    public final void b() {
        String bookingid;
        String waybillNo;
        TextView textView = f().s;
        kotlin.jvm.internal.j.a((Object) textView, "binding.tvAwb");
        UmaxDlvDetails umaxDlvDetailsA = a().b().a();
        textView.setText((umaxDlvDetailsA == null || (waybillNo = umaxDlvDetailsA.getWaybillNo()) == null) ? "-" : waybillNo);
        TextView textView2 = f().u;
        kotlin.jvm.internal.j.a((Object) textView2, "binding.tvBookingId");
        UmaxDlvDetails umaxDlvDetailsA2 = a().b().a();
        textView2.setText((umaxDlvDetailsA2 == null || (bookingid = umaxDlvDetailsA2.getBookingid()) == null) ? "-" : bookingid);
    }

    public final void c() {
        f().i.setOnClickListener(new c());
        f().g.setOnClickListener(new d());
        f().j.setOnClickListener(new e());
        f().f16477b.setOnClickListener(new f());
        f().f16478c.setOnClickListener(new g());
        f().f16476a.setOnClickListener(new h());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.navigation.o oVarA = id.anteraja.maa.agent.view.ui.delivery.d.a();
            kotlin.jvm.internal.j.a((Object) oVarA, "FragmentExceptionDeliver…tToExcDlvRemarkFragment()");
            androidx.navigation.t tVarA = new t.a().a(true).a(b.a.f11182a).b(b.a.f11183b).c(b.a.f11184c).d(b.a.f11185d).a();
            kotlin.jvm.internal.j.a((Object) tVarA, "NavOptions.Builder()\n   …\n                .build()");
            androidx.navigation.fragment.b.a(FragmentExceptionDelivery.this).a(oVarA, tVarA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15564a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15564a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15564a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15565a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f15565a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15565a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("rscDelivery", FragmentExceptionDelivery.this.a().q().a());
            ReschedulePickerBsdFragment reschedulePickerBsdFragment = new ReschedulePickerBsdFragment();
            reschedulePickerBsdFragment.setArguments(bundle);
            reschedulePickerBsdFragment.a(true);
            androidx.fragment.app.f fVarRequireActivity = FragmentExceptionDelivery.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            reschedulePickerBsdFragment.a(fVarRequireActivity.getSupportFragmentManager(), BuildConfig.FLAVOR);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FragmentExceptionDelivery.this.a().l().b((Boolean) null);
            d.a aVarA = id.anteraja.maa.agent.view.ui.delivery.d.a(R.styleable.AppCompatTheme_textAppearanceListItem);
            kotlin.jvm.internal.j.a((Object) aVarA, "FragmentExceptionDeliver…oPicDeliveryFragment(101)");
            androidx.navigation.fragment.b.a(FragmentExceptionDelivery.this).a(aVarA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FragmentExceptionDelivery.this.a().w();
            ImageView imageView = FragmentExceptionDelivery.this.f().f16477b;
            kotlin.jvm.internal.j.a((Object) imageView, "binding.btnClearPic");
            imageView.setVisibility(8);
            FragmentExceptionDelivery.this.f().l.setImageResource(b.i.f11212b);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FragmentExceptionDelivery.this.a().o().b(true);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FragmentExceptionDelivery.this.f().i.setText(BuildConfig.FLAVOR);
            ImageView imageView = FragmentExceptionDelivery.this.f().f16477b;
            kotlin.jvm.internal.j.a((Object) imageView, "binding.btnClearPic");
            imageView.setVisibility(8);
            FragmentExceptionDelivery.this.f().l.setImageResource(b.i.f11212b);
            FragmentExceptionDelivery.this.a().x();
            if (androidx.navigation.fragment.b.a(FragmentExceptionDelivery.this).c()) {
                return;
            }
            FragmentExceptionDelivery.this.requireActivity().finish();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements x<Boolean> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                FontButton fontButton = FragmentExceptionDelivery.this.f().f16478c;
                kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnConfirm");
                fontButton.setEnabled(false);
                FontButton fontButton2 = FragmentExceptionDelivery.this.f().f16478c;
                kotlin.jvm.internal.j.a((Object) fontButton2, "binding.btnConfirm");
                fontButton2.setText((CharSequence) null);
                ProgressBar progressBar = FragmentExceptionDelivery.this.f().m;
                kotlin.jvm.internal.j.a((Object) progressBar, "binding.loading");
                progressBar.setVisibility(0);
                return;
            }
            FontButton fontButton3 = FragmentExceptionDelivery.this.f().f16478c;
            kotlin.jvm.internal.j.a((Object) fontButton3, "binding.btnConfirm");
            fontButton3.setEnabled(FragmentExceptionDelivery.this.a().E());
            FontButton fontButton4 = FragmentExceptionDelivery.this.f().f16478c;
            kotlin.jvm.internal.j.a((Object) fontButton4, "binding.btnConfirm");
            fontButton4.setText("Konfirmasi Paket");
            ProgressBar progressBar2 = FragmentExceptionDelivery.this.f().m;
            kotlin.jvm.internal.j.a((Object) progressBar2, "binding.loading");
            progressBar2.setVisibility(8);
        }
    }

    public final void d() {
        a().e().a(getViewLifecycleOwner(), new i());
        a().b().a(getViewLifecycleOwner(), new l());
        a().f().a(getViewLifecycleOwner(), new m());
        a().p().a(getViewLifecycleOwner(), new n());
        a().t().a(getViewLifecycleOwner(), new o());
        a().s().a(getViewLifecycleOwner(), new p());
        a().q().a(getViewLifecycleOwner(), new q());
        a().o().a(getViewLifecycleOwner(), new r());
        a().s().a(getViewLifecycleOwner(), new s());
        a().t().a(getViewLifecycleOwner(), new j());
        a().q().a(getViewLifecycleOwner(), new k());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/UmaxDlvDetails;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class l<T> implements x<UmaxDlvDetails> {
        l() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(UmaxDlvDetails umaxDlvDetails) {
            if (umaxDlvDetails != null) {
                TextView textView = FragmentExceptionDelivery.this.f().s;
                kotlin.jvm.internal.j.a((Object) textView, "binding.tvAwb");
                textView.setText(umaxDlvDetails.getWaybillNo());
                TextView textView2 = FragmentExceptionDelivery.this.f().u;
                kotlin.jvm.internal.j.a((Object) textView2, "binding.tvBookingId");
                textView2.setText(umaxDlvDetails.getBookingid());
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class m<T> implements x<String> {
        m() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                androidx.fragment.app.f fVarRequireActivity = FragmentExceptionDelivery.this.requireActivity();
                kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                id.anteraja.maa.common.utils.m.a((Activity) fVarRequireActivity, true, Integer.valueOf(b.e.p), (CharSequence) str, "Coba lagi", "Tutup", false, (CustomDialogListener) FragmentExceptionDelivery.this.f15563d);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class n<T> implements x<Boolean> {
        n() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) throws ClassNotFoundException {
            if (bool != null ? bool.booleanValue() : false) {
                Context contextRequireContext = FragmentExceptionDelivery.this.requireContext();
                kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
                Class<?> cls = Class.forName("id.anteraja.maa.view.ui.MaaMainActivity");
                kotlin.jvm.internal.j.a((Object) cls, "Class.forName(\"id.antera…view.ui.MaaMainActivity\")");
                Intent intentA = w.a(contextRequireContext, cls);
                intentA.putExtra("openTasklist", true);
                intentA.putExtra("orderType", "Delivery");
                DlvExcpRemark dlvExcpRemarkA = FragmentExceptionDelivery.this.a().s().a();
                if (dlvExcpRemarkA != null && dlvExcpRemarkA.getRemarkCode() == 80) {
                    intentA.putExtra("subType", 1);
                    intentA.putExtra("msg", "Exception berhasil dibuat. Jangan lupa kembalikan paket ke HUB atau Staging");
                } else {
                    intentA.putExtra("subType", 0);
                    intentA.putExtra("msg", "Exception berhasil dibuat");
                }
                FragmentExceptionDelivery.this.requireActivity().startActivity(intentA);
                FragmentExceptionDelivery.this.requireActivity().finish();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/io/File;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class o<T> implements x<File> {
        o() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(File file) {
            FontButton fontButton = FragmentExceptionDelivery.this.f().f16478c;
            kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnConfirm");
            fontButton.setEnabled(FragmentExceptionDelivery.this.a().E());
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/DlvExcpRemark;", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class p<T> implements x<DlvExcpRemark> {
        p() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(DlvExcpRemark dlvExcpRemark) {
            FontButton fontButton = FragmentExceptionDelivery.this.f().f16478c;
            kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnConfirm");
            fontButton.setEnabled(FragmentExceptionDelivery.this.a().E());
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class q<T> implements x<String> {
        q() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            FontButton fontButton = FragmentExceptionDelivery.this.f().f16478c;
            kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnConfirm");
            fontButton.setEnabled(FragmentExceptionDelivery.this.a().E());
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class r<T> implements x<Boolean> {
        r() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                DeliveryViewModel deliveryViewModelA = FragmentExceptionDelivery.this.a();
                TextView textView = FragmentExceptionDelivery.this.f().s;
                kotlin.jvm.internal.j.a((Object) textView, "binding.tvAwb");
                deliveryViewModelA.f(textView.getText().toString());
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/DlvExcpRemark;", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class s<T> implements x<DlvExcpRemark> {
        s() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(DlvExcpRemark dlvExcpRemark) {
            if (dlvExcpRemark != null) {
                FragmentExceptionDelivery.this.f().i.setText(dlvExcpRemark.getRemarkCode() + " - " + dlvExcpRemark.getRemarkText());
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/io/File;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements x<File> {
        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(File file) {
            if (file != null) {
                com.bumptech.glide.b.a(FragmentExceptionDelivery.this.requireActivity()).a(file).a(0.25f).j().a(FragmentExceptionDelivery.this.a(80), FragmentExceptionDelivery.this.a(80)).a(FragmentExceptionDelivery.this.f().l);
                ImageView imageView = FragmentExceptionDelivery.this.f().f16477b;
                kotlin.jvm.internal.j.a((Object) imageView, "binding.btnClearPic");
                imageView.setVisibility(0);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class k<T> implements x<String> {
        k() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            FragmentExceptionDelivery.this.f().g.setText(str);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/delivery/FragmentExceptionDelivery$dialogListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class u implements CustomDialogListener {
        u() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.NO) {
                FragmentExceptionDelivery.this.requireActivity().finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int a(int i2) {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        Resources resources = fVarRequireActivity.getResources();
        kotlin.jvm.internal.j.a((Object) resources, "requireActivity().resources");
        return (int) TypedValue.applyDimension(1, i2, resources.getDisplayMetrics());
    }
}
