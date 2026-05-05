package id.anteraja.maa.agent.view.ui.createordernew;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ScrollView;
import androidx.appcompat.app.c;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.aj;
import androidx.navigation.NavArgsLazy;
import com.google.android.material.textfield.TextInputLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.hp;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.MaaTariff;
import id.anteraja.maa.agent.model.RecipientOrderDetail;
import id.anteraja.maa.agent.model.response.MaaItemCategory;
import id.anteraja.maa.agent.viewmodel.CreateOrderViewModel;
import id.anteraja.maa.agent.viewmodel.ItemDetailViewModel;
import id.anteraja.maa.common.utils.Constants;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0002\u0015\u0018\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020%H\u0002J\b\u0010'\u001a\u00020%H\u0002J\b\u0010(\u001a\u00020)H\u0002J&\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u000101H\u0016J\u001a\u00102\u001a\u00020%2\u0006\u00103\u001a\u00020+2\b\u00100\u001a\u0004\u0018\u000101H\u0016J\b\u00104\u001a\u00020%H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\b\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u001f\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\b\u001a\u0004\b!\u0010\"¨\u00065"}, d2 = {"Lid/anteraja/maa/agent/view/ui/createordernew/ItemDetailFragment;", "Landroidx/fragment/app/Fragment;", "()V", "activityViewModel", "Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;", "getActivityViewModel", "()Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "args", "Lid/anteraja/maa/agent/view/ui/createordernew/ItemDetailFragmentArgs;", "getArgs", "()Lid/anteraja/maa/agent/view/ui/createordernew/ItemDetailFragmentArgs;", "args$delegate", "Landroidx/navigation/NavArgsLazy;", "binding", "Lid/anteraja/maa/agent/databinding/FragmentItemDetailBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentItemDetailBinding;", "binding$delegate", "dimensionTextWatcher", "id/anteraja/maa/agent/view/ui/createordernew/ItemDetailFragment$dimensionTextWatcher$1", "Lid/anteraja/maa/agent/view/ui/createordernew/ItemDetailFragment$dimensionTextWatcher$1;", "itemValueTextWatcher", "id/anteraja/maa/agent/view/ui/createordernew/ItemDetailFragment$itemValueTextWatcher$1", "Lid/anteraja/maa/agent/view/ui/createordernew/ItemDetailFragment$itemValueTextWatcher$1;", "position", BuildConfig.FLAVOR, "spinnerCategoryAdapter", "Landroid/widget/ArrayAdapter;", BuildConfig.FLAVOR, "viewModel", "Lid/anteraja/maa/agent/viewmodel/ItemDetailViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/ItemDetailViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "isFormValid", BuildConfig.FLAVOR, "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "populateCategoryList", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ItemDetailFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15283a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(ItemDetailFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentItemDetailBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(ItemDetailFragment.class), "activityViewModel", "getActivityViewModel()Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(ItemDetailFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/ItemDetailViewModel;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(ItemDetailFragment.class), "args", "getArgs()Lid/anteraja/maa/agent/view/ui/createordernew/ItemDetailFragmentArgs;"))};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayAdapter<String> f15285c;
    private final Lazy e;
    private final NavArgsLazy f;
    private int g;
    private final l h;
    private final k i;
    private HashMap j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f15284b = kotlin.i.a(new j());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f15286d = ae.a(this, kotlin.jvm.internal.t.b(CreateOrderViewModel.class), new a(this), new b(this));

    /* JADX INFO: Access modifiers changed from: private */
    public final hp b() {
        Lazy lazy = this.f15284b;
        KProperty kProperty = f15283a[0];
        return (hp) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CreateOrderViewModel c() {
        Lazy lazy = this.f15286d;
        KProperty kProperty = f15283a[1];
        return (CreateOrderViewModel) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ItemDetailViewModel d() {
        Lazy lazy = this.e;
        KProperty kProperty = f15283a[2];
        return (ItemDetailViewModel) lazy.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final id.anteraja.maa.agent.view.ui.createordernew.i e() {
        NavArgsLazy navArgsLazy = this.f;
        KProperty kProperty = f15283a[3];
        return (id.anteraja.maa.agent.view.ui.createordernew.i) navArgsLazy.b();
    }

    public void a() {
        HashMap map = this.j;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentItemDetailBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class j extends Lambda implements Function0<hp> {
        j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final hp a() {
            return hp.a(ItemDetailFragment.this.getLayoutInflater());
        }
    }

    public ItemDetailFragment() {
        d dVar = new d(this);
        this.e = ae.a(this, kotlin.jvm.internal.t.b(ItemDetailViewModel.class), new e(dVar), (Function0) null);
        this.f = new NavArgsLazy(kotlin.jvm.internal.t.b(id.anteraja.maa.agent.view.ui.createordernew.i.class), new c(this));
        this.h = new l();
        this.i = new k();
    }

    public static final /* synthetic */ ArrayAdapter a(ItemDetailFragment itemDetailFragment) {
        ArrayAdapter<String> arrayAdapter = itemDetailFragment.f15285c;
        if (arrayAdapter == null) {
            kotlin.jvm.internal.j.b("spinnerCategoryAdapter");
        }
        return arrayAdapter;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroid/os/Bundle;", "Args", "Landroidx/navigation/NavArgs;", "invoke", "androidx/navigation/fragment/FragmentNavArgsLazyKt$navArgs$1"}, k = 3, mv = {1, 1, 15})
    public static final class c extends Lambda implements Function0<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15289a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(androidx.fragment.app.e eVar) {
            super(0);
            this.f15289a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Bundle a() {
            Bundle arguments = this.f15289a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.f15289a + " has null arguments");
        }
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        this.g = e().a();
        ItemDetailViewModel itemDetailViewModelD = d();
        List<RecipientOrderDetail> listA = c().h().a();
        itemDetailViewModelD.a(listA != null ? listA.get(this.g) : null);
        hp hpVarB = b();
        kotlin.jvm.internal.j.a((Object) hpVarB, "binding");
        hpVarB.a((androidx.lifecycle.p) this);
        hp hpVarB2 = b();
        kotlin.jvm.internal.j.a((Object) hpVarB2, "binding");
        hpVarB2.a(d());
        hp hpVarB3 = b();
        kotlin.jvm.internal.j.a((Object) hpVarB3, "binding");
        return hpVarB3.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        f();
        g();
        h();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class d extends Lambda implements Function0<androidx.fragment.app.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15290a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(androidx.fragment.app.e eVar) {
            super(0);
            this.f15290a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.fragment.app.e a() {
            return this.f15290a;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class e extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f15291a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Function0 function0) {
            super(0);
            this.f15291a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            ai viewModelStore = ((aj) this.f15291a.a()).getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }

    private final void f() {
        d().e();
        i();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.navigation.fragment.b.a(ItemDetailFragment.this).a(b.f.lk, false);
        }
    }

    private final void g() {
        b().f11553c.setOnClickListener(new f());
        b().e.setOnClickListener(new g());
        b().f11554d.setOnClickListener(new h());
        b().k.addTextChangedListener(this.i);
        b().h.addTextChangedListener(this.i);
        b().n.addTextChangedListener(this.i);
        b().f.addTextChangedListener(this.i);
        b().g.addTextChangedListener(this.h);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            new c.a(ItemDetailFragment.this.requireContext()).a(ItemDetailFragment.a(ItemDetailFragment.this), new DialogInterface.OnClickListener() { // from class: id.anteraja.maa.agent.view.ui.createordernew.ItemDetailFragment.g.1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    ArrayList<MaaItemCategory> arrayListA = ItemDetailFragment.this.c().b().a();
                    if (arrayListA == null) {
                        kotlin.jvm.internal.j.a();
                    }
                    MaaItemCategory maaItemCategory = arrayListA.get(i);
                    kotlin.jvm.internal.j.a((Object) maaItemCategory, "activityViewModel.itemCategories.value!![which]");
                    MaaItemCategory maaItemCategory2 = maaItemCategory;
                    ItemDetailFragment.this.d().a(maaItemCategory2);
                    ItemDetailFragment.this.b().e.setText(maaItemCategory2.getDescriptionId());
                }
            }).b().show();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15287a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15287a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15287a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String strA;
            if (ItemDetailFragment.this.j()) {
                Regex regexC = Constants.f16514a.c();
                FontEditText fontEditText = ItemDetailFragment.this.b().g;
                kotlin.jvm.internal.j.a((Object) fontEditText, "binding.etItemValue");
                if (kotlin.jvm.internal.j.a((Object) regexC.a(String.valueOf(fontEditText.getText()), BuildConfig.FLAVOR), (Object) BuildConfig.FLAVOR)) {
                    strA = "0";
                } else {
                    Regex regexC2 = Constants.f16514a.c();
                    FontEditText fontEditText2 = ItemDetailFragment.this.b().g;
                    kotlin.jvm.internal.j.a((Object) fontEditText2, "binding.etItemValue");
                    strA = regexC2.a(String.valueOf(fontEditText2.getText()), BuildConfig.FLAVOR);
                }
                CreateOrderViewModel createOrderViewModelC = ItemDetailFragment.this.c();
                FontEditText fontEditText3 = ItemDetailFragment.this.b().i;
                kotlin.jvm.internal.j.a((Object) fontEditText3, "binding.etName");
                String strValueOf = String.valueOf(fontEditText3.getText());
                FontEditText fontEditText4 = ItemDetailFragment.this.b().e;
                kotlin.jvm.internal.j.a((Object) fontEditText4, "binding.etCategory");
                String strValueOf2 = String.valueOf(fontEditText4.getText());
                Integer numValueOf = Integer.valueOf(Integer.parseInt(strA));
                FontEditText fontEditText5 = ItemDetailFragment.this.b().k;
                kotlin.jvm.internal.j.a((Object) fontEditText5, "binding.etWeight");
                double d2 = Double.parseDouble(String.valueOf(fontEditText5.getText()));
                FontEditText fontEditText6 = ItemDetailFragment.this.b().n;
                kotlin.jvm.internal.j.a((Object) fontEditText6, "binding.etWidth");
                Double dB = kotlin.text.n.b(String.valueOf(fontEditText6.getText()));
                FontEditText fontEditText7 = ItemDetailFragment.this.b().f;
                kotlin.jvm.internal.j.a((Object) fontEditText7, "binding.etHeight");
                Double dB2 = kotlin.text.n.b(String.valueOf(fontEditText7.getText()));
                FontEditText fontEditText8 = ItemDetailFragment.this.b().h;
                kotlin.jvm.internal.j.a((Object) fontEditText8, "binding.etLength");
                createOrderViewModelC.a(new MaaDropoffItem(strValueOf, null, strValueOf2, numValueOf, d2, dB, dB2, kotlin.text.n.b(String.valueOf(fontEditText8.getText())), false), ItemDetailFragment.this.g);
                ItemDetailFragment.this.c().a(new MaaTariff(BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, 0.0d, 0.0d, null, null, null, BuildConfig.FLAVOR), ItemDetailFragment.this.g);
                CreateOrderViewModel createOrderViewModelC2 = ItemDetailFragment.this.c();
                FontEditText fontEditText9 = ItemDetailFragment.this.b().j;
                kotlin.jvm.internal.j.a((Object) fontEditText9, "binding.etNote");
                createOrderViewModelC2.d(String.valueOf(fontEditText9.getText()), ItemDetailFragment.this.g);
                androidx.navigation.fragment.b.a(ItemDetailFragment.this).a(b.f.lk, false);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15288a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f15288a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15288a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/RecipientOrderDetail;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements androidx.lifecycle.x<RecipientOrderDetail> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(RecipientOrderDetail recipientOrderDetail) {
            String strValueOf;
            String strValueOf2;
            String strValueOf3;
            String strValueOf4;
            if (kotlin.text.n.a((CharSequence) recipientOrderDetail.getItem().getItemName())) {
                return;
            }
            ItemDetailFragment.this.b().i.setText(recipientOrderDetail.getItem().getItemName());
            ItemDetailFragment.this.b().e.setText(recipientOrderDetail.getItem().getItemCategory());
            ItemDetailFragment.this.b().k.setText(String.valueOf(recipientOrderDetail.getItem().getWeight()));
            FontEditText fontEditText = ItemDetailFragment.this.b().g;
            Integer declaredValue = recipientOrderDetail.getItem().getDeclaredValue();
            fontEditText.setText((declaredValue == null || (strValueOf4 = String.valueOf(declaredValue.intValue())) == null) ? BuildConfig.FLAVOR : strValueOf4);
            FontEditText fontEditText2 = ItemDetailFragment.this.b().h;
            Double length = recipientOrderDetail.getItem().getLength();
            fontEditText2.setText((length == null || (strValueOf3 = String.valueOf(length.doubleValue())) == null) ? BuildConfig.FLAVOR : strValueOf3);
            FontEditText fontEditText3 = ItemDetailFragment.this.b().n;
            Double width = recipientOrderDetail.getItem().getWidth();
            fontEditText3.setText((width == null || (strValueOf2 = String.valueOf(width.doubleValue())) == null) ? BuildConfig.FLAVOR : strValueOf2);
            FontEditText fontEditText4 = ItemDetailFragment.this.b().f;
            Double height = recipientOrderDetail.getItem().getHeight();
            fontEditText4.setText((height == null || (strValueOf = String.valueOf(height.doubleValue())) == null) ? BuildConfig.FLAVOR : strValueOf);
            ItemDetailFragment.this.b().j.setText(recipientOrderDetail.getNote());
        }
    }

    private final void h() {
        d().b().a(getViewLifecycleOwner(), new i());
    }

    private final void i() {
        ArrayList arrayList = new ArrayList();
        c().b().a();
        ArrayList<MaaItemCategory> arrayListA = c().b().a();
        if (arrayListA == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) arrayListA, "activityViewModel.itemCategories.value!!");
        int size = arrayListA.size();
        for (int i2 = 0; i2 < size; i2++) {
            ArrayList<MaaItemCategory> arrayListA2 = c().b().a();
            if (arrayListA2 == null) {
                kotlin.jvm.internal.j.a();
            }
            arrayList.add(arrayListA2.get(i2).getDescriptionId());
        }
        this.f15285c = new m(arrayList, requireContext(), b.g.dY, arrayList);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"id/anteraja/maa/agent/view/ui/createordernew/ItemDetailFragment$populateCategoryList$2", "Landroid/widget/ArrayAdapter;", BuildConfig.FLAVOR, "getView", "Landroid/view/View;", "position", BuildConfig.FLAVOR, "convertView", "parent", "Landroid/view/ViewGroup;", "isEnabled", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class m extends ArrayAdapter<String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f15301b;

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int position) {
            return position != 0;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(ArrayList arrayList, Context context, int i, List list) {
            super(context, i, list);
            this.f15301b = arrayList;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            kotlin.jvm.internal.j.c(parent, "parent");
            View view = super.getView(position, convertView, parent);
            kotlin.jvm.internal.j.a((Object) view, "super.getView(position, convertView, parent)");
            if (view != null) {
                FontTextView fontTextView = (FontTextView) view;
                if (position == 0) {
                    fontTextView.setTextColor(-7829368);
                } else {
                    fontTextView.setTextColor(-16777216);
                }
                return view;
            }
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.common.utils.ui.FontTextView");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/createordernew/ItemDetailFragment$itemValueTextWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class l implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        l() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            if (!kotlin.jvm.internal.j.a((Object) String.valueOf(s), (Object) BuildConfig.FLAVOR)) {
                String strValueOf = String.valueOf(s);
                ItemDetailFragment.this.d().c().b(StringUtils.f16651a.d(kotlin.jvm.internal.j.a((Object) Constants.f16514a.c().a(strValueOf, BuildConfig.FLAVOR), (Object) BuildConfig.FLAVOR) ? "0" : Constants.f16514a.c().a(strValueOf, BuildConfig.FLAVOR)));
                FontEditText fontEditText = ItemDetailFragment.this.b().g;
                FontEditText fontEditText2 = ItemDetailFragment.this.b().g;
                kotlin.jvm.internal.j.a((Object) fontEditText2, "binding.etItemValue");
                Editable text = fontEditText2.getText();
                if (text == null) {
                    kotlin.jvm.internal.j.a();
                }
                fontEditText.setSelection(text.length());
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/createordernew/ItemDetailFragment$dimensionTextWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class k implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        k() {
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
        @Override // android.text.TextWatcher
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onTextChanged(java.lang.CharSequence r19, int r20, int r21, int r22) {
            /*
                Method dump skipped, instruction units count: 372
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.createordernew.ItemDetailFragment.k.onTextChanged(java.lang.CharSequence, int, int, int):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean j() {
        TextInputLayout textInputLayout = b().v;
        kotlin.jvm.internal.j.a((Object) textInputLayout, "binding.tilName");
        CharSequence charSequence = (CharSequence) null;
        textInputLayout.setError(charSequence);
        TextInputLayout textInputLayout2 = b().r;
        kotlin.jvm.internal.j.a((Object) textInputLayout2, "binding.tilCategory");
        textInputLayout2.setError(charSequence);
        TextInputLayout textInputLayout3 = b().x;
        kotlin.jvm.internal.j.a((Object) textInputLayout3, "binding.tilWeight");
        textInputLayout3.setError(charSequence);
        FontEditText fontEditText = b().i;
        kotlin.jvm.internal.j.a((Object) fontEditText, "binding.etName");
        Editable text = fontEditText.getText();
        if (text == null || kotlin.text.n.a(text)) {
            TextInputLayout textInputLayout4 = b().v;
            kotlin.jvm.internal.j.a((Object) textInputLayout4, "binding.tilName");
            textInputLayout4.setError("Nama masih kosong");
            ScrollView scrollView = b().q;
            kotlin.jvm.internal.j.a((Object) scrollView, "binding.svContent");
            scrollView.scrollTo(0, scrollView.getTop());
            return false;
        }
        FontEditText fontEditText2 = b().e;
        kotlin.jvm.internal.j.a((Object) fontEditText2, "binding.etCategory");
        Editable text2 = fontEditText2.getText();
        if (text2 == null || kotlin.text.n.a(text2)) {
            TextInputLayout textInputLayout5 = b().r;
            kotlin.jvm.internal.j.a((Object) textInputLayout5, "binding.tilCategory");
            textInputLayout5.setError("Kategori masih kosong");
            return false;
        }
        FontEditText fontEditText3 = b().k;
        kotlin.jvm.internal.j.a((Object) fontEditText3, "binding.etWeight");
        Editable text3 = fontEditText3.getText();
        if (!(text3 == null || kotlin.text.n.a(text3))) {
            FontEditText fontEditText4 = b().k;
            kotlin.jvm.internal.j.a((Object) fontEditText4, "binding.etWeight");
            if (((int) Double.parseDouble(String.valueOf(fontEditText4.getText()))) > 0) {
                return true;
            }
        }
        TextInputLayout textInputLayout6 = b().x;
        kotlin.jvm.internal.j.a((Object) textInputLayout6, "binding.tilWeight");
        textInputLayout6.setError("Berat masih kosong");
        return false;
    }
}
