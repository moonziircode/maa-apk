package id.anteraja.maa.agent.view.ui.paymentclaim;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.x;
import com.google.android.material.textfield.TextInputLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.hp;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.viewmodel.PaymentClaimViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import kotlin.text.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020!H\u0002J\b\u0010#\u001a\u00020!H\u0002J\u0006\u0010$\u001a\u00020%J\u0006\u0010&\u001a\u00020%J\u0006\u0010'\u001a\u00020%J\u0006\u0010(\u001a\u00020%J&\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u001a\u00101\u001a\u00020!2\u0006\u00102\u001a\u00020*2\b\u0010/\u001a\u0004\u0018\u000100H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\b\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000f\"\u0004\b\u001c\u0010\u0011R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010\u0011¨\u00063"}, d2 = {"Lid/anteraja/maa/agent/view/ui/paymentclaim/ItemDetailsFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentItemDetailBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentItemDetailBinding;", "binding$delegate", "Lkotlin/Lazy;", "dimensionTextWatcher", "id/anteraja/maa/agent/view/ui/paymentclaim/ItemDetailsFragment$dimensionTextWatcher$1", "Lid/anteraja/maa/agent/view/ui/paymentclaim/ItemDetailsFragment$dimensionTextWatcher$1;", "height", BuildConfig.FLAVOR, "getHeight", "()Ljava/lang/String;", "setHeight", "(Ljava/lang/String;)V", "length", "getLength", "setLength", "viewModel", "Lid/anteraja/maa/agent/viewmodel/PaymentClaimViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/PaymentClaimViewModel;", "viewModel$delegate", "weight", "getWeight", "setWeight", "width", "getWidth", "setWidth", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "isDataValid", BuildConfig.FLAVOR, "isDimensionValid", "isUpdate", "isWeightValid", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ItemDetailsFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15903a = {t.a(new r(t.b(ItemDetailsFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentItemDetailBinding;")), t.a(new r(t.b(ItemDetailsFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/PaymentClaimViewModel;"))};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f15906d;
    private String e;
    private String f;
    private String g;
    private HashMap i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f15904b = kotlin.i.a(new h());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f15905c = ae.a(this, t.b(PaymentClaimViewModel.class), new a(this), new b(this));
    private final i h = new i();

    /* JADX INFO: Access modifiers changed from: private */
    public final hp j() {
        Lazy lazy = this.f15904b;
        KProperty kProperty = f15903a[0];
        return (hp) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PaymentClaimViewModel k() {
        Lazy lazy = this.f15905c;
        KProperty kProperty = f15903a[1];
        return (PaymentClaimViewModel) lazy.b();
    }

    public void i() {
        HashMap map = this.i;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        i();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentItemDetailBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class h extends Lambda implements Function0<hp> {
        h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final hp a() {
            return hp.a(ItemDetailsFragment.this.getLayoutInflater());
        }
    }

    public ItemDetailsFragment() {
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getF15906d() {
        return this.f15906d;
    }

    public final void a(String str) {
        this.f15906d = str;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getE() {
        return this.e;
    }

    public final void b(String str) {
        this.e = str;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getF() {
        return this.f;
    }

    public final void c(String str) {
        this.f = str;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getG() {
        return this.g;
    }

    public final void d(String str) {
        this.g = str;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.c(inflater, "inflater");
        m();
        hp hpVarJ = j();
        j.a((Object) hpVarJ, "binding");
        return hpVarJ.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        l();
        n();
        m();
    }

    private final void l() {
        Object length;
        Object width;
        Object height;
        ArrayList<MaaDropoffItem> items;
        MaaDropoffItem maaDropoffItem;
        ArrayList<MaaDropoffItem> items2;
        MaaDropoffItem maaDropoffItem2;
        ArrayList<MaaDropoffItem> items3;
        MaaDropoffItem maaDropoffItem3;
        ArrayList<MaaDropoffItem> items4;
        MaaDropoffItem maaDropoffItem4;
        ArrayList<MaaDropoffItem> items5;
        MaaDropoffItem maaDropoffItem5;
        ArrayList<MaaDropoffItem> items6;
        MaaDropoffItem maaDropoffItem6;
        ArrayList<MaaDropoffItem> items7;
        MaaDropoffItem maaDropoffItem7;
        ArrayList<MaaDropoffItem> items8;
        MaaDropoffItem maaDropoffItem8;
        MaaTask maaTaskA = k().b().a();
        this.f15906d = String.valueOf(maaTaskA != null ? Double.valueOf(maaTaskA.getParcelTotalWeight()) : null);
        MaaTask maaTaskA2 = k().b().a();
        this.e = String.valueOf((maaTaskA2 == null || (items8 = maaTaskA2.getItems()) == null || (maaDropoffItem8 = (MaaDropoffItem) kotlin.collections.j.d((List) items8)) == null) ? null : maaDropoffItem8.getHeight());
        MaaTask maaTaskA3 = k().b().a();
        this.g = String.valueOf((maaTaskA3 == null || (items7 = maaTaskA3.getItems()) == null || (maaDropoffItem7 = (MaaDropoffItem) kotlin.collections.j.d((List) items7)) == null) ? null : maaDropoffItem7.getLength());
        MaaTask maaTaskA4 = k().b().a();
        this.f = String.valueOf((maaTaskA4 == null || (items6 = maaTaskA4.getItems()) == null || (maaDropoffItem6 = (MaaDropoffItem) kotlin.collections.j.d((List) items6)) == null) ? null : maaDropoffItem6.getWidth());
        FontEditText fontEditText = j().i;
        MaaTask maaTaskA5 = k().b().a();
        fontEditText.setText((maaTaskA5 == null || (items5 = maaTaskA5.getItems()) == null || (maaDropoffItem5 = (MaaDropoffItem) kotlin.collections.j.d((List) items5)) == null) ? null : maaDropoffItem5.getItemName());
        FontEditText fontEditText2 = j().e;
        MaaTask maaTaskA6 = k().b().a();
        fontEditText2.setText((maaTaskA6 == null || (items4 = maaTaskA6.getItems()) == null || (maaDropoffItem4 = (MaaDropoffItem) kotlin.collections.j.d((List) items4)) == null) ? null : maaDropoffItem4.getItemCategory());
        FontEditText fontEditText3 = j().k;
        MaaTask maaTaskA7 = k().b().a();
        fontEditText3.setText(String.valueOf(maaTaskA7 != null ? Double.valueOf(maaTaskA7.getParcelTotalWeight()) : null));
        FontEditText fontEditText4 = j().g;
        MaaTask maaTaskA8 = k().b().a();
        fontEditText4.setText(String.valueOf(maaTaskA8 != null ? maaTaskA8.getItemValue() : null));
        FontEditText fontEditText5 = j().h;
        MaaTask maaTaskA9 = k().b().a();
        if (maaTaskA9 == null || (items3 = maaTaskA9.getItems()) == null || (maaDropoffItem3 = (MaaDropoffItem) kotlin.collections.j.d((List) items3)) == null || (length = maaDropoffItem3.getLength()) == null) {
            length = 0;
        }
        fontEditText5.setText(length.toString());
        FontEditText fontEditText6 = j().n;
        MaaTask maaTaskA10 = k().b().a();
        if (maaTaskA10 == null || (items2 = maaTaskA10.getItems()) == null || (maaDropoffItem2 = (MaaDropoffItem) kotlin.collections.j.d((List) items2)) == null || (width = maaDropoffItem2.getWidth()) == null) {
            width = 0;
        }
        fontEditText6.setText(width.toString());
        FontEditText fontEditText7 = j().f;
        MaaTask maaTaskA11 = k().b().a();
        if (maaTaskA11 == null || (items = maaTaskA11.getItems()) == null || (maaDropoffItem = (MaaDropoffItem) kotlin.collections.j.d((List) items)) == null || (height = maaDropoffItem.getHeight()) == null) {
            height = 0;
        }
        fontEditText7.setText(height.toString());
        TextInputLayout textInputLayout = j().v;
        j.a((Object) textInputLayout, "binding.tilName");
        textInputLayout.setEnabled(false);
        TextInputLayout textInputLayout2 = j().r;
        j.a((Object) textInputLayout2, "binding.tilCategory");
        textInputLayout2.setEnabled(false);
        TextInputLayout textInputLayout3 = j().t;
        j.a((Object) textInputLayout3, "binding.tilItemValue");
        textInputLayout3.setEnabled(false);
        j().i.setTextColor(-7829368);
        j().e.setTextColor(-7829368);
        j().g.setTextColor(-7829368);
        j().k.addTextChangedListener(this.h);
        j().h.addTextChangedListener(this.h);
        j().n.addTextChangedListener(this.h);
        j().f.addTextChangedListener(this.h);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "onChanged", "(Ljava/lang/Double;)V"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements x<Double> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Double d2) {
            Double dB;
            Double dB2;
            Double dB3;
            Double dB4;
            if (d2 != null) {
                d2.doubleValue();
                MaaTask maaTaskA = ItemDetailsFragment.this.k().b().a();
                if (maaTaskA != null) {
                    PaymentClaimViewModel paymentClaimViewModelK = ItemDetailsFragment.this.k();
                    String f15906d = ItemDetailsFragment.this.getF15906d();
                    double dDoubleValue = 0.0d;
                    double dDoubleValue2 = (f15906d == null || (dB4 = n.b(f15906d)) == null) ? 0.0d : dB4.doubleValue();
                    String f = ItemDetailsFragment.this.getF();
                    double dDoubleValue3 = (f == null || (dB3 = n.b(f)) == null) ? 0.0d : dB3.doubleValue();
                    String e = ItemDetailsFragment.this.getE();
                    double dDoubleValue4 = (e == null || (dB2 = n.b(e)) == null) ? 0.0d : dB2.doubleValue();
                    String g = ItemDetailsFragment.this.getG();
                    if (g != null && (dB = n.b(g)) != null) {
                        dDoubleValue = dB.doubleValue();
                    }
                    j.a((Object) maaTaskA, "task");
                    paymentClaimViewModelK.b(dDoubleValue2, dDoubleValue3, dDoubleValue4, dDoubleValue, maaTaskA);
                }
            }
        }
    }

    private final void m() {
        k().l().a(getViewLifecycleOwner(), new e());
        k().n().a(getViewLifecycleOwner(), new f());
        k().r().a(getViewLifecycleOwner(), new g());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15907a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15907a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15907a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15908a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f15908a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15908a.requireActivity();
            j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements x<Boolean> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool == null || !bool.booleanValue()) {
                return;
            }
            androidx.navigation.fragment.b.a(ItemDetailsFragment.this).c();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements x<Boolean> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (bool != null) {
                if (bool.booleanValue()) {
                    ProgressBar progressBar = ItemDetailsFragment.this.j().p;
                    j.a((Object) progressBar, "binding.loading");
                    progressBar.setVisibility(0);
                    FontTextView fontTextView = ItemDetailsFragment.this.j().f11554d;
                    j.a((Object) fontTextView, "binding.btnNext");
                    fontTextView.setText(BuildConfig.FLAVOR);
                    FontTextView fontTextView2 = ItemDetailsFragment.this.j().f11554d;
                    j.a((Object) fontTextView2, "binding.btnNext");
                    fontTextView2.setEnabled(false);
                    return;
                }
                ProgressBar progressBar2 = ItemDetailsFragment.this.j().p;
                j.a((Object) progressBar2, "binding.loading");
                progressBar2.setVisibility(8);
                FontTextView fontTextView3 = ItemDetailsFragment.this.j().f11554d;
                j.a((Object) fontTextView3, "binding.btnNext");
                fontTextView3.setText("Lanjutkan");
                FontTextView fontTextView4 = ItemDetailsFragment.this.j().f11554d;
                j.a((Object) fontTextView4, "binding.btnNext");
                fontTextView4.setEnabled(true);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.navigation.fragment.b.a(ItemDetailsFragment.this).c();
        }
    }

    private final void n() {
        j().f11553c.setOnClickListener(new c());
        j().f11554d.setOnClickListener(new d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Double dB;
            Double dB2;
            Double dB3;
            Double dB4;
            ItemDetailsFragment itemDetailsFragment = ItemDetailsFragment.this;
            FontEditText fontEditText = itemDetailsFragment.j().k;
            j.a((Object) fontEditText, "binding.etWeight");
            itemDetailsFragment.a(String.valueOf(fontEditText.getText()));
            ItemDetailsFragment itemDetailsFragment2 = ItemDetailsFragment.this;
            FontEditText fontEditText2 = itemDetailsFragment2.j().n;
            j.a((Object) fontEditText2, "binding.etWidth");
            itemDetailsFragment2.c(String.valueOf(fontEditText2.getText()));
            ItemDetailsFragment itemDetailsFragment3 = ItemDetailsFragment.this;
            FontEditText fontEditText3 = itemDetailsFragment3.j().h;
            j.a((Object) fontEditText3, "binding.etLength");
            itemDetailsFragment3.d(String.valueOf(fontEditText3.getText()));
            ItemDetailsFragment itemDetailsFragment4 = ItemDetailsFragment.this;
            FontEditText fontEditText4 = itemDetailsFragment4.j().f;
            j.a((Object) fontEditText4, "binding.etHeight");
            itemDetailsFragment4.b(String.valueOf(fontEditText4.getText()));
            if (ItemDetailsFragment.this.f() && ItemDetailsFragment.this.h()) {
                if (ItemDetailsFragment.this.e()) {
                    MaaTask maaTaskA = ItemDetailsFragment.this.k().b().a();
                    if (maaTaskA != null) {
                        PaymentClaimViewModel paymentClaimViewModelK = ItemDetailsFragment.this.k();
                        String f15906d = ItemDetailsFragment.this.getF15906d();
                        double dDoubleValue = 0.0d;
                        double dDoubleValue2 = (f15906d == null || (dB4 = n.b(f15906d)) == null) ? 0.0d : dB4.doubleValue();
                        String f = ItemDetailsFragment.this.getF();
                        double dDoubleValue3 = (f == null || (dB3 = n.b(f)) == null) ? 0.0d : dB3.doubleValue();
                        String e = ItemDetailsFragment.this.getE();
                        double dDoubleValue4 = (e == null || (dB2 = n.b(e)) == null) ? 0.0d : dB2.doubleValue();
                        String g = ItemDetailsFragment.this.getG();
                        if (g != null && (dB = n.b(g)) != null) {
                            dDoubleValue = dB.doubleValue();
                        }
                        j.a((Object) maaTaskA, "it");
                        paymentClaimViewModelK.a(dDoubleValue2, dDoubleValue3, dDoubleValue4, dDoubleValue, maaTaskA);
                        return;
                    }
                    return;
                }
                androidx.navigation.fragment.b.a(ItemDetailsFragment.this).c();
            }
        }
    }

    public final boolean e() {
        ArrayList<MaaDropoffItem> items;
        MaaDropoffItem maaDropoffItem;
        Double dB;
        ArrayList<MaaDropoffItem> items2;
        MaaDropoffItem maaDropoffItem2;
        Double dB2;
        ArrayList<MaaDropoffItem> items3;
        MaaDropoffItem maaDropoffItem3;
        Double dB3;
        Double dB4;
        String str = this.f15906d;
        double dDoubleValue = 0.0d;
        double dDoubleValue2 = (str == null || (dB4 = n.b(str)) == null) ? 0.0d : dB4.doubleValue();
        MaaTask maaTaskA = k().b().a();
        if (maaTaskA == null || dDoubleValue2 != maaTaskA.getParcelTotalWeight()) {
            return true;
        }
        String str2 = this.e;
        double dDoubleValue3 = (str2 == null || (dB3 = n.b(str2)) == null) ? 0.0d : dB3.doubleValue();
        MaaTask maaTaskA2 = k().b().a();
        Double width = null;
        if (!j.a(dDoubleValue3, (maaTaskA2 == null || (items3 = maaTaskA2.getItems()) == null || (maaDropoffItem3 = (MaaDropoffItem) kotlin.collections.j.d((List) items3)) == null) ? null : maaDropoffItem3.getHeight())) {
            return true;
        }
        String str3 = this.g;
        double dDoubleValue4 = (str3 == null || (dB2 = n.b(str3)) == null) ? 0.0d : dB2.doubleValue();
        MaaTask maaTaskA3 = k().b().a();
        if (!j.a(dDoubleValue4, (maaTaskA3 == null || (items2 = maaTaskA3.getItems()) == null || (maaDropoffItem2 = (MaaDropoffItem) kotlin.collections.j.d((List) items2)) == null) ? null : maaDropoffItem2.getLength())) {
            return true;
        }
        String str4 = this.f;
        if (str4 != null && (dB = n.b(str4)) != null) {
            dDoubleValue = dB.doubleValue();
        }
        MaaTask maaTaskA4 = k().b().a();
        if (maaTaskA4 != null && (items = maaTaskA4.getItems()) != null && (maaDropoffItem = (MaaDropoffItem) kotlin.collections.j.d((List) items)) != null) {
            width = maaDropoffItem.getWidth();
        }
        return j.a(dDoubleValue, width) ^ true;
    }

    public final boolean f() {
        TextInputLayout textInputLayout = j().x;
        j.a((Object) textInputLayout, "binding.tilWeight");
        CharSequence charSequence = (CharSequence) null;
        textInputLayout.setError(charSequence);
        TextInputLayout textInputLayout2 = j().A;
        j.a((Object) textInputLayout2, "binding.tilWidth");
        textInputLayout2.setError(charSequence);
        TextInputLayout textInputLayout3 = j().s;
        j.a((Object) textInputLayout3, "binding.tilHeight");
        textInputLayout3.setError(charSequence);
        TextInputLayout textInputLayout4 = j().u;
        j.a((Object) textInputLayout4, "binding.tilLength");
        textInputLayout4.setError(charSequence);
        String str = this.f15906d;
        if (str == null || n.a((CharSequence) str)) {
            TextInputLayout textInputLayout5 = j().x;
            j.a((Object) textInputLayout5, "binding.tilWeight");
            textInputLayout5.setError(CommonLib.f16471b.a().getString(b.l.N));
        } else if (g()) {
            return true;
        }
        return false;
    }

    public final boolean g() {
        TextInputLayout textInputLayout = j().x;
        j.a((Object) textInputLayout, "binding.tilWeight");
        textInputLayout.setError((CharSequence) null);
        String str = this.f15906d;
        if (str == null) {
            return true;
        }
        if (!new Regex("-?\\d+(\\.\\d+)?").a(str)) {
            TextInputLayout textInputLayout2 = j().x;
            j.a((Object) textInputLayout2, "binding.tilWeight");
            textInputLayout2.setError(CommonLib.f16471b.a().getString(b.l.ao));
        } else {
            if (((int) Double.parseDouble(str)) > 0) {
                return true;
            }
            TextInputLayout textInputLayout3 = j().x;
            j.a((Object) textInputLayout3, "binding.tilWeight");
            textInputLayout3.setError("Berat masih kosong");
        }
        return false;
    }

    public final boolean h() {
        TextInputLayout textInputLayout = j().u;
        j.a((Object) textInputLayout, "binding.tilLength");
        CharSequence charSequence = (CharSequence) null;
        textInputLayout.setError(charSequence);
        TextInputLayout textInputLayout2 = j().s;
        j.a((Object) textInputLayout2, "binding.tilHeight");
        textInputLayout2.setError(charSequence);
        TextInputLayout textInputLayout3 = j().A;
        j.a((Object) textInputLayout3, "binding.tilWidth");
        textInputLayout3.setError(charSequence);
        String str = this.g;
        if (!(str == null || n.a((CharSequence) str))) {
            String str2 = this.f;
            if (!(str2 == null || n.a((CharSequence) str2))) {
                String str3 = this.e;
                if (!(str3 == null || n.a((CharSequence) str3))) {
                    String str4 = this.g;
                    if (str4 == null) {
                        j.a();
                    }
                    if (!new Regex("-?\\d+(\\.\\d+)?").a(str4)) {
                        TextInputLayout textInputLayout4 = j().u;
                        j.a((Object) textInputLayout4, "binding.tilLength");
                        textInputLayout4.setError(CommonLib.f16471b.a().getString(b.l.ao));
                    } else {
                        String str5 = this.f;
                        if (str5 == null) {
                            j.a();
                        }
                        if (!new Regex("-?\\d+(\\.\\d+)?").a(str5)) {
                            TextInputLayout textInputLayout5 = j().A;
                            j.a((Object) textInputLayout5, "binding.tilWidth");
                            textInputLayout5.setError(CommonLib.f16471b.a().getString(b.l.ao));
                        } else {
                            String str6 = this.e;
                            if (str6 == null) {
                                j.a();
                            }
                            if (new Regex("-?\\d+(\\.\\d+)?").a(str6)) {
                                return true;
                            }
                            TextInputLayout textInputLayout6 = j().s;
                            j.a((Object) textInputLayout6, "binding.tilHeight");
                            textInputLayout6.setError(CommonLib.f16471b.a().getString(b.l.ao));
                        }
                    }
                    return false;
                }
            }
        }
        String str7 = (String) null;
        this.g = str7;
        this.f = str7;
        this.e = str7;
        return true;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/paymentclaim/ItemDetailsFragment$dimensionTextWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class i implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        i() {
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
        @Override // android.text.TextWatcher
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onTextChanged(java.lang.CharSequence r19, int r20, int r21, int r22) {
            /*
                Method dump skipped, instruction units count: 311
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.paymentclaim.ItemDetailsFragment.i.onTextChanged(java.lang.CharSequence, int, int, int):void");
        }
    }
}
