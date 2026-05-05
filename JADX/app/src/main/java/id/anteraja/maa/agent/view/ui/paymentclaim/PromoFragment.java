package id.anteraja.maa.agent.view.ui.paymentclaim;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.b.a.b;
import com.google.android.material.textfield.TextInputEditText;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.kr;
import id.anteraja.maa.agent.model.MaaPromoCodeUi;
import id.anteraja.maa.agent.model.response.MaaRedeemPromoDetail;
import id.anteraja.maa.agent.view.adapter.PromoCodeItemAdapter;
import id.anteraja.maa.agent.viewmodel.PaymentClaimViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000k\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000*\u0003\n\u000f\u001e\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020&H\u0002J\u0010\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020\u0012H\u0002J\b\u0010*\u001a\u00020&H\u0002J\b\u0010+\u001a\u00020&H\u0002J\u0012\u0010,\u001a\u00020&2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J&\u0010/\u001a\u0004\u0018\u0001002\u0006\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u0001042\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\u001a\u00105\u001a\u00020&2\u0006\u00106\u001a\u0002002\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\u0010\u00107\u001a\u00020&2\u0006\u00108\u001a\u000209H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001fR\u001b\u0010 \u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\b\u001a\u0004\b\"\u0010#¨\u0006:"}, d2 = {"Lid/anteraja/maa/agent/view/ui/paymentclaim/PromoFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentPromoBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentPromoBinding;", "binding$delegate", "Lkotlin/Lazy;", "delPromoListener", "id/anteraja/maa/agent/view/ui/paymentclaim/PromoFragment$delPromoListener$1", "Lid/anteraja/maa/agent/view/ui/paymentclaim/PromoFragment$delPromoListener$1;", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/PromoCodeItemAdapter;", "listener", "id/anteraja/maa/agent/view/ui/paymentclaim/PromoFragment$listener$1", "Lid/anteraja/maa/agent/view/ui/paymentclaim/PromoFragment$listener$1;", "selectedPromo", BuildConfig.FLAVOR, "getSelectedPromo", "()Ljava/lang/String;", "setSelectedPromo", "(Ljava/lang/String;)V", "skeletonRecyclerView", "Lcom/ethanhua/skeleton/SkeletonScreen;", "getSkeletonRecyclerView", "()Lcom/ethanhua/skeleton/SkeletonScreen;", "setSkeletonRecyclerView", "(Lcom/ethanhua/skeleton/SkeletonScreen;)V", "textWatcher", "id/anteraja/maa/agent/view/ui/paymentclaim/PromoFragment$textWatcher$1", "Lid/anteraja/maa/agent/view/ui/paymentclaim/PromoFragment$textWatcher$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/PaymentClaimViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/PaymentClaimViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "confirmRemovePromo", "code", "initSkeletonRecyclerView", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "showLoading", "isLoading", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PromoFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15970a = {t.a(new r(t.b(PromoFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentPromoBinding;")), t.a(new r(t.b(PromoFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/PaymentClaimViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.b.a.f f15971b;
    private PromoCodeItemAdapter e;
    private String f;
    private HashMap j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f15972c = kotlin.i.a(new m());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f15973d = ae.a(this, t.b(PaymentClaimViewModel.class), new a(this), new b(this));
    private final o g = new o();
    private final n h = new n();
    private final p i = new p();

    /* JADX INFO: Access modifiers changed from: private */
    public final kr c() {
        Lazy lazy = this.f15972c;
        KProperty kProperty = f15970a[0];
        return (kr) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PaymentClaimViewModel d() {
        Lazy lazy = this.f15973d;
        KProperty kProperty = f15970a[1];
        return (PaymentClaimViewModel) lazy.b();
    }

    public void b() {
        HashMap map = this.j;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        b();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentPromoBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class m extends Lambda implements Function0<kr> {
        m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final kr a() {
            return kr.a(PromoFragment.this.getLayoutInflater());
        }
    }

    public PromoFragment() {
    }

    public static final /* synthetic */ PromoCodeItemAdapter c(PromoFragment promoFragment) {
        PromoCodeItemAdapter promoCodeItemAdapter = promoFragment.e;
        if (promoCodeItemAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        return promoCodeItemAdapter;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getF() {
        return this.f;
    }

    public final void a(String str) {
        this.f = str;
    }

    @Override // androidx.fragment.app.e
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        kr krVarC = c();
        kotlin.jvm.internal.j.a((Object) krVarC, "binding");
        return krVarC.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        e();
        g();
        f();
    }

    private final void e() {
        d().w();
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        this.e = new PromoCodeItemAdapter(fVarRequireActivity, this.g);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext());
        RecyclerView recyclerView = c().f;
        recyclerView.setLayoutManager(linearLayoutManager);
        PromoCodeItemAdapter promoCodeItemAdapter = this.e;
        if (promoCodeItemAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        recyclerView.setAdapter(promoCodeItemAdapter);
        h();
        c().e.addTextChangedListener(this.i);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PromoFragment.this.d().u();
            androidx.navigation.fragment.b.a(PromoFragment.this).c();
        }
    }

    private final void f() {
        c().f11791a.setOnClickListener(new c());
        c().f11792b.setOnClickListener(new d());
        c().f11793c.setOnClickListener(new e());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PaymentClaimViewModel paymentClaimViewModelD = PromoFragment.this.d();
            TextInputEditText textInputEditText = PromoFragment.this.c().e;
            kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etPromo");
            paymentClaimViewModelD.c(String.valueOf(textInputEditText.getText()));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15974a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15974a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15974a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15975a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f15975a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15975a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PromoFragment.this.d().t();
            androidx.navigation.fragment.b.a(PromoFragment.this).c();
        }
    }

    private final void g() {
        d().c().a(getViewLifecycleOwner(), new f());
        d().f().a(getViewLifecycleOwner(), new g());
        d().g().a(getViewLifecycleOwner(), new h());
        d().e().a(getViewLifecycleOwner(), new i());
        d().o().a(getViewLifecycleOwner(), new j());
        d().p().a(getViewLifecycleOwner(), new k());
        d().q().a(getViewLifecycleOwner(), new l());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaPromoCodeUi;", "Lkotlin/collections/ArrayList;", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements x<ArrayList<MaaPromoCodeUi>> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaPromoCodeUi> arrayList) {
            if (arrayList != null) {
                if (arrayList.isEmpty()) {
                    FontTextView fontTextView = PromoFragment.this.c().k;
                    kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvSearchNotFound");
                    fontTextView.setVisibility(0);
                } else {
                    FontTextView fontTextView2 = PromoFragment.this.c().k;
                    kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvSearchNotFound");
                    fontTextView2.setVisibility(8);
                }
                PromoFragment.c(PromoFragment.this).a(arrayList);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaRedeemPromoDetail;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements x<MaaRedeemPromoDetail> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(MaaRedeemPromoDetail maaRedeemPromoDetail) {
            if (maaRedeemPromoDetail == null) {
                PromoFragment.this.c().j.setText(BuildConfig.FLAVOR);
                TextView textView = PromoFragment.this.c().j;
                kotlin.jvm.internal.j.a((Object) textView, "binding.tvLabel2");
                textView.setVisibility(8);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaRedeemPromoDetail;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements x<MaaRedeemPromoDetail> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(MaaRedeemPromoDetail maaRedeemPromoDetail) {
            if (maaRedeemPromoDetail == null) {
                TextView textView = PromoFragment.this.c().i;
                kotlin.jvm.internal.j.a((Object) textView, "binding.tvLabel1");
                textView.setVisibility(8);
                TextView textView2 = PromoFragment.this.c().j;
                kotlin.jvm.internal.j.a((Object) textView2, "binding.tvLabel2");
                textView2.setVisibility(8);
                FontTextView fontTextView = PromoFragment.this.c().f11793c;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.btnSubmit");
                fontTextView.setEnabled(false);
                return;
            }
            try {
                PromoFragment.this.c().j.setText(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf((int) maaRedeemPromoDetail.getTotalPromo()))));
                TextView textView3 = PromoFragment.this.c().i;
                kotlin.jvm.internal.j.a((Object) textView3, "binding.tvLabel1");
                textView3.setVisibility(0);
                TextView textView4 = PromoFragment.this.c().j;
                kotlin.jvm.internal.j.a((Object) textView4, "binding.tvLabel2");
                textView4.setVisibility(0);
                FontTextView fontTextView2 = PromoFragment.this.c().f11793c;
                kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.btnSubmit");
                fontTextView2.setEnabled(true);
            } catch (Exception e) {
                d.a.a.a("Exception").a(e);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements x<String> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                UiHelper uiHelper = UiHelper.f16652a;
                kr krVarC = PromoFragment.this.c();
                kotlin.jvm.internal.j.a((Object) krVarC, "binding");
                ConstraintLayout constraintLayoutA = krVarC.a();
                kotlin.jvm.internal.j.a((Object) constraintLayoutA, "binding.root");
                uiHelper.a(constraintLayoutA, str);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements x<Boolean> {
        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool != null) {
                PromoFragment.this.a(bool.booleanValue());
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class k<T> implements x<Boolean> {
        k() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool != null) {
                PromoFragment.this.a(bool.booleanValue());
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class l<T> implements x<Boolean> {
        l() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool == null || !bool.booleanValue()) {
                return;
            }
            PromoFragment.this.c().e.setText(BuildConfig.FLAVOR);
            FontButton fontButton = PromoFragment.this.c().f11792b;
            kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnSearch");
            fontButton.setEnabled(false);
        }
    }

    private final void h() {
        b.a aVarA = com.b.a.d.a(c().f);
        PromoCodeItemAdapter promoCodeItemAdapter = this.e;
        if (promoCodeItemAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        com.b.a.b bVarA = aVarA.a(promoCodeItemAdapter).a(true).c(15).b(false).b(1200).a(1).d(b.g.eg).a();
        kotlin.jvm.internal.j.a((Object) bVarA, "Skeleton.bind(binding.rv…item)\n            .show()");
        this.f15971b = bVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        try {
            if (!z) {
                com.b.a.f fVar = this.f15971b;
                if (fVar == null) {
                    kotlin.jvm.internal.j.b("skeletonRecyclerView");
                }
                fVar.b();
                return;
            }
            com.b.a.f fVar2 = this.f15971b;
            if (fVar2 == null) {
                kotlin.jvm.internal.j.b("skeletonRecyclerView");
            }
            fVar2.a();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/paymentclaim/PromoFragment$listener$1", "Lid/anteraja/maa/agent/view/adapter/PromoCodeItemAdapter$ListListener;", "onClickedListener", BuildConfig.FLAVOR, "promoCode", "Lid/anteraja/maa/agent/model/MaaPromoCodeUi;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class o implements PromoCodeItemAdapter.a {
        o() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.PromoCodeItemAdapter.a
        public void a(MaaPromoCodeUi maaPromoCodeUi) {
            kotlin.jvm.internal.j.c(maaPromoCodeUi, "promoCode");
            if (PromoFragment.this.d().b().a() != null) {
                Boolean isActive = maaPromoCodeUi.getIsActive();
                if (!(isActive != null ? isActive.booleanValue() : false)) {
                    PromoFragment.this.d().c(maaPromoCodeUi.getCode());
                    RecyclerView recyclerView = PromoFragment.this.c().f;
                    kotlin.jvm.internal.j.a((Object) recyclerView, "binding.rvPromo");
                    RecyclerView.i layoutManager = recyclerView.getLayoutManager();
                    if (layoutManager == null) {
                        throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    }
                    ((LinearLayoutManager) layoutManager).b(0, 0);
                    return;
                }
                PromoFragment.this.a(maaPromoCodeUi.getCode());
                PromoFragment.this.b(maaPromoCodeUi.getCode());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        id.anteraja.maa.common.utils.m.c(fVarRequireActivity, true, null, "Apakah anda yakin untuk menghapus promo \"" + str + "\" ?", "Yes", "No", false, this.h);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/paymentclaim/PromoFragment$delPromoListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class n implements CustomDialogListener {
        n() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (id.anteraja.maa.agent.view.ui.paymentclaim.g.$EnumSwitchMapping$0[button.ordinal()] != 1) {
                return;
            }
            PaymentClaimViewModel paymentClaimViewModelD = PromoFragment.this.d();
            String f = PromoFragment.this.getF();
            if (f == null) {
                f = BuildConfig.FLAVOR;
            }
            paymentClaimViewModelD.a(f);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/paymentclaim/PromoFragment$textWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class p implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        p() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            FontButton fontButton = PromoFragment.this.c().f11792b;
            kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnSearch");
            Editable editable = s;
            boolean z = false;
            if (!(editable == null || kotlin.text.n.a(editable)) && s.length() > 3) {
                z = true;
            }
            fontButton.setEnabled(z);
        }
    }
}
