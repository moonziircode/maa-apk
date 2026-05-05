package id.anteraja.maa.agent.view.ui.createordernew;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CompoundButton;
import androidx.appcompat.app.c;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.aj;
import androidx.navigation.NavArgsLazy;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.ld;
import id.anteraja.maa.agent.model.AddressInfo;
import id.anteraja.maa.agent.model.MaaAddress;
import id.anteraja.maa.agent.model.RecipientOrderDetail;
import id.anteraja.maa.agent.model.SenderRecipient;
import id.anteraja.maa.agent.view.ui.MaaDistrictActivity;
import id.anteraja.maa.agent.view.ui.MaaPickConsigneeAddressBookActivity;
import id.anteraja.maa.agent.view.ui.MaaPickShipperAddressBookActivity;
import id.anteraja.maa.agent.viewmodel.CreateOrderViewModel;
import id.anteraja.maa.agent.viewmodel.SenderRecipientViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.db.service.model.District;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003*\u0006\u0004\u001f\"%.1\u0018\u0000 Z2\u00020\u0001:\u0001ZB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010?\u001a\u00020@H\u0002J\b\u0010A\u001a\u00020@H\u0002J\b\u0010B\u001a\u00020@H\u0002J\b\u0010C\u001a\u00020@H\u0002J\b\u0010D\u001a\u00020@H\u0002J\b\u0010E\u001a\u00020FH\u0002J\"\u0010G\u001a\u00020@2\u0006\u0010H\u001a\u00020(2\u0006\u0010I\u001a\u00020(2\b\u0010J\u001a\u0004\u0018\u00010KH\u0016J&\u0010L\u001a\u0004\u0018\u00010M2\u0006\u0010N\u001a\u00020O2\b\u0010P\u001a\u0004\u0018\u00010Q2\b\u0010R\u001a\u0004\u0018\u00010SH\u0016J\u001a\u0010T\u001a\u00020@2\u0006\u0010U\u001a\u00020M2\b\u0010R\u001a\u0004\u0018\u00010SH\u0016J\u0016\u0010V\u001a\u00020@2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00070XH\u0002J\b\u0010Y\u001a\u00020@H\u0002R\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0010\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010 R\u0010\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0004\n\u0002\u0010#R\u0010\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0004\n\u0002\u0010&R\u001a\u0010'\u001a\u00020(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0010\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0004\n\u0002\u0010/R\u0010\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0004\n\u0002\u00102R\u001b\u00103\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010\u0017\u001a\u0004\b5\u00106R\u0014\u00108\u001a\b\u0012\u0004\u0012\u00020\u000709X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010:\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010\u0017\u001a\u0004\b<\u0010=¨\u0006["}, d2 = {"Lid/anteraja/maa/agent/view/ui/createordernew/SenderRecipientFragment;", "Landroidx/fragment/app/Fragment;", "()V", "addressTextWatcher", "id/anteraja/maa/agent/view/ui/createordernew/SenderRecipientFragment$addressTextWatcher$1", "Lid/anteraja/maa/agent/view/ui/createordernew/SenderRecipientFragment$addressTextWatcher$1;", "addressType", BuildConfig.FLAVOR, "getAddressType", "()Ljava/lang/String;", "setAddressType", "(Ljava/lang/String;)V", "args", "Lid/anteraja/maa/agent/view/ui/createordernew/SenderRecipientFragmentArgs;", "getArgs", "()Lid/anteraja/maa/agent/view/ui/createordernew/SenderRecipientFragmentArgs;", "args$delegate", "Landroidx/navigation/NavArgsLazy;", "binding", "Lid/anteraja/maa/agent/databinding/FragmentSenderBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentSenderBinding;", "binding$delegate", "Lkotlin/Lazy;", "district", "Lid/anteraja/maa/db/service/model/MaaDistrict;", "getDistrict", "()Lid/anteraja/maa/db/service/model/MaaDistrict;", "setDistrict", "(Lid/anteraja/maa/db/service/model/MaaDistrict;)V", "districtTextWatcher", "id/anteraja/maa/agent/view/ui/createordernew/SenderRecipientFragment$districtTextWatcher$1", "Lid/anteraja/maa/agent/view/ui/createordernew/SenderRecipientFragment$districtTextWatcher$1;", "nameTextWatcher", "id/anteraja/maa/agent/view/ui/createordernew/SenderRecipientFragment$nameTextWatcher$1", "Lid/anteraja/maa/agent/view/ui/createordernew/SenderRecipientFragment$nameTextWatcher$1;", "phoneTextWatcher", "id/anteraja/maa/agent/view/ui/createordernew/SenderRecipientFragment$phoneTextWatcher$1", "Lid/anteraja/maa/agent/view/ui/createordernew/SenderRecipientFragment$phoneTextWatcher$1;", "position", BuildConfig.FLAVOR, "getPosition", "()I", "setPosition", "(I)V", "postCodeTextWatcher", "id/anteraja/maa/agent/view/ui/createordernew/SenderRecipientFragment$postCodeTextWatcher$1", "Lid/anteraja/maa/agent/view/ui/createordernew/SenderRecipientFragment$postCodeTextWatcher$1;", "saveAddressListener", "id/anteraja/maa/agent/view/ui/createordernew/SenderRecipientFragment$saveAddressListener$1", "Lid/anteraja/maa/agent/view/ui/createordernew/SenderRecipientFragment$saveAddressListener$1;", "sharedViewModel", "Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;", "getSharedViewModel", "()Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;", "sharedViewModel$delegate", "spinnerArrayAdapter", "Landroid/widget/ArrayAdapter;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/SenderRecipientViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/SenderRecipientViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initLabel", "initSpinnerPostCode", "initView", "isFormValid", BuildConfig.FLAVOR, "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "setPostCodes", "list", BuildConfig.FLAVOR, "submitDetail", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class SenderRecipientFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15440a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(SenderRecipientFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentSenderBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(SenderRecipientFragment.class), "sharedViewModel", "getSharedViewModel()Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(SenderRecipientFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/SenderRecipientViewModel;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(SenderRecipientFragment.class), "args", "getArgs()Lid/anteraja/maa/agent/view/ui/createordernew/SenderRecipientFragmentArgs;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f15441b = new f(null);
    private static ArrayList<String> q = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f15442c = kotlin.i.a(new r());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f15443d = ae.a(this, kotlin.jvm.internal.t.b(CreateOrderViewModel.class), new a(this), new b(this));
    private final Lazy e;
    private final NavArgsLazy f;
    private ArrayAdapter<String> g;
    private String h;
    private int i;
    private District j;
    private final u k;
    private final v l;
    private final g m;
    private final s n;
    private final w o;
    private final x p;
    private HashMap r;

    /* JADX INFO: Access modifiers changed from: private */
    public final ld e() {
        Lazy lazy = this.f15442c;
        KProperty kProperty = f15440a[0];
        return (ld) lazy.b();
    }

    private final CreateOrderViewModel f() {
        Lazy lazy = this.f15443d;
        KProperty kProperty = f15440a[1];
        return (CreateOrderViewModel) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SenderRecipientViewModel g() {
        Lazy lazy = this.e;
        KProperty kProperty = f15440a[2];
        return (SenderRecipientViewModel) lazy.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final id.anteraja.maa.agent.view.ui.createordernew.w h() {
        NavArgsLazy navArgsLazy = this.f;
        KProperty kProperty = f15440a[3];
        return (id.anteraja.maa.agent.view.ui.createordernew.w) navArgsLazy.b();
    }

    public void d() {
        HashMap map = this.r;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        d();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentSenderBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class r extends Lambda implements Function0<ld> {
        r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ld a() {
            return ld.a(SenderRecipientFragment.this.getLayoutInflater());
        }
    }

    public SenderRecipientFragment() {
        d dVar = new d(this);
        this.e = ae.a(this, kotlin.jvm.internal.t.b(SenderRecipientViewModel.class), new e(dVar), (Function0) null);
        this.f = new NavArgsLazy(kotlin.jvm.internal.t.b(id.anteraja.maa.agent.view.ui.createordernew.w.class), new c(this));
        this.h = "SHIPPER";
        this.k = new u();
        this.l = new v();
        this.m = new g();
        this.n = new s();
        this.o = new w();
        this.p = new x();
    }

    public static final /* synthetic */ ArrayAdapter a(SenderRecipientFragment senderRecipientFragment) {
        ArrayAdapter<String> arrayAdapter = senderRecipientFragment.g;
        if (arrayAdapter == null) {
            kotlin.jvm.internal.j.b("spinnerArrayAdapter");
        }
        return arrayAdapter;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroid/os/Bundle;", "Args", "Landroidx/navigation/NavArgs;", "invoke", "androidx/navigation/fragment/FragmentNavArgsLazyKt$navArgs$1"}, k = 3, mv = {1, 1, 15})
    public static final class c extends Lambda implements Function0<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15446a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(androidx.fragment.app.e eVar) {
            super(0);
            this.f15446a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Bundle a() {
            Bundle arguments = this.f15446a.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.f15446a + " has null arguments");
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getH() {
        return this.h;
    }

    public final void a(District district) {
        this.j = district;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final District getJ() {
        return this.j;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        SenderRecipient senderRecipientA;
        List<RecipientOrderDetail> listA;
        RecipientOrderDetail recipientOrderDetail;
        kotlin.jvm.internal.j.c(inflater, "inflater");
        String strA = h().a();
        kotlin.jvm.internal.j.a((Object) strA, "args.addressType");
        this.h = strA;
        this.i = h().b();
        String str = this.h;
        int iHashCode = str.hashCode();
        if (iHashCode != -1515427519) {
            if (iHashCode == -26093073 && str.equals("RECEIVER") && (listA = f().h().a()) != null && (recipientOrderDetail = listA.get(this.i)) != null) {
                g().a(recipientOrderDetail.getRecipient());
            }
        } else if (str.equals("SHIPPER") && (senderRecipientA = f().g().a()) != null) {
            SenderRecipientViewModel senderRecipientViewModelG = g();
            kotlin.jvm.internal.j.a((Object) senderRecipientA, "it");
            senderRecipientViewModelG.a(senderRecipientA);
        }
        ld ldVarE = e();
        kotlin.jvm.internal.j.a((Object) ldVarE, "binding");
        return ldVarE.a();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class d extends Lambda implements Function0<androidx.fragment.app.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15447a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(androidx.fragment.app.e eVar) {
            super(0);
            this.f15447a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.fragment.app.e a() {
            return this.f15447a;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class e extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f15448a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Function0 function0) {
            super(0);
            this.f15448a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            ai viewModelStore = ((aj) this.f15448a.a()).getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        i();
        j();
        k();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15444a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15444a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15444a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15445a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f15445a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15445a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    private final void i() {
        a(new ArrayList());
        m();
        l();
    }

    private final void j() {
        e().e.addTextChangedListener(this.k);
        e().f.addTextChangedListener(this.l);
        e().f11821c.addTextChangedListener(this.m);
        e().f11822d.addTextChangedListener(this.n);
        e().f11822d.addTextChangedListener(this.o);
        e().f11819a.setOnClickListener(new h());
        e().f11822d.setOnClickListener(new i());
        e().g.setOnClickListener(new j());
        e().j.setOnCheckedChangeListener(new k());
        e().f11820b.setOnClickListener(new l());
        if (f().getU()) {
            TextInputLayout textInputLayout = e().m;
            kotlin.jvm.internal.j.a((Object) textInputLayout, "binding.tilName");
            textInputLayout.setEndIconMode(-1);
            e().m.setEndIconDrawable(b.e.t);
            FontTextView fontTextView = e().h;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.ftSaveAddress");
            fontTextView.setVisibility(0);
            SwitchMaterial switchMaterial = e().j;
            kotlin.jvm.internal.j.a((Object) switchMaterial, "binding.smSaveAddress");
            switchMaterial.setVisibility(0);
            e().m.setEndIconOnClickListener(new m());
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.navigation.fragment.b.a(SenderRecipientFragment.this).a(b.f.lk, false);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class i implements View.OnClickListener {
        i() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = SenderRecipientFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            SenderRecipientFragment.this.startActivityForResult(id.anteraja.maa.common.utils.w.c(fVarRequireActivity, MaaDistrictActivity.class), 1002);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            new c.a(SenderRecipientFragment.this.requireContext()).a(SenderRecipientFragment.a(SenderRecipientFragment.this), new DialogInterface.OnClickListener() { // from class: id.anteraja.maa.agent.view.ui.createordernew.SenderRecipientFragment.j.1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    SenderRecipientFragment.this.e().g.setText((CharSequence) SenderRecipientFragment.q.get(i));
                }
            }).b().show();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "buttonView", "Landroid/widget/CompoundButton;", "kotlin.jvm.PlatformType", "isChecked", BuildConfig.FLAVOR, "onCheckedChanged"}, k = 3, mv = {1, 1, 15})
    static final class k implements CompoundButton.OnCheckedChangeListener {
        k() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            SenderRecipientFragment.this.g().a(z);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class l implements View.OnClickListener {
        l() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SwitchMaterial switchMaterial = SenderRecipientFragment.this.e().j;
            kotlin.jvm.internal.j.a((Object) switchMaterial, "binding.smSaveAddress");
            if (!switchMaterial.isChecked()) {
                if (SenderRecipientFragment.this.o()) {
                    SenderRecipientFragment.this.n();
                    androidx.navigation.fragment.b.a(SenderRecipientFragment.this).a(b.f.lk, false);
                    return;
                }
                return;
            }
            androidx.fragment.app.f fVarRequireActivity = SenderRecipientFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            id.anteraja.maa.common.utils.m.c(fVarRequireActivity, true, null, "Apakah anda yakin untuk menyimpan alamat?", "Yes", "No", false, SenderRecipientFragment.this.p);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class m implements View.OnClickListener {
        m() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String h = SenderRecipientFragment.this.getH();
            int iHashCode = h.hashCode();
            if (iHashCode == -1515427519) {
                if (h.equals("SHIPPER")) {
                    androidx.fragment.app.f fVarRequireActivity = SenderRecipientFragment.this.requireActivity();
                    kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                    Intent intentC = id.anteraja.maa.common.utils.w.c(fVarRequireActivity, MaaPickShipperAddressBookActivity.class);
                    intentC.putExtra("labelTitle", "Pilih Pengirim");
                    SenderRecipientFragment.this.startActivityForResult(intentC, 1020);
                    return;
                }
                return;
            }
            if (iHashCode == -26093073 && h.equals("RECEIVER")) {
                androidx.fragment.app.f fVarRequireActivity2 = SenderRecipientFragment.this.requireActivity();
                kotlin.jvm.internal.j.a((Object) fVarRequireActivity2, "requireActivity()");
                Intent intentC2 = id.anteraja.maa.common.utils.w.c(fVarRequireActivity2, MaaPickConsigneeAddressBookActivity.class);
                intentC2.putExtra("labelTitle", "Pilih Penerima");
                SenderRecipientFragment.this.startActivityForResult(intentC2, 1020);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "list", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class n<T> implements androidx.lifecycle.x<List<? extends String>> {
        n() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(List<String> list) {
            List<String> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                SenderRecipientFragment.this.a(new ArrayList());
            } else {
                SenderRecipientFragment.this.a(list);
            }
            SenderRecipientFragment.this.m();
        }
    }

    private final void k() {
        g().b().a(getViewLifecycleOwner(), new n());
        g().c().a(getViewLifecycleOwner(), new o());
        g().e().a(getViewLifecycleOwner(), new p());
        g().f().a(getViewLifecycleOwner(), new q());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class o<T> implements androidx.lifecycle.x<Boolean> {
        o() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                androidx.navigation.fragment.b.a(SenderRecipientFragment.this).a(b.f.lk, false);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class p<T> implements androidx.lifecycle.x<String> {
        p() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                UiHelper uiHelper = UiHelper.f16652a;
                ld ldVarE = SenderRecipientFragment.this.e();
                kotlin.jvm.internal.j.a((Object) ldVarE, "binding");
                ConstraintLayout constraintLayoutA = ldVarE.a();
                kotlin.jvm.internal.j.a((Object) constraintLayoutA, "binding.root");
                uiHelper.a(constraintLayoutA, str);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/SenderRecipient;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class q<T> implements androidx.lifecycle.x<SenderRecipient> {
        q() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(SenderRecipient senderRecipient) {
            if (senderRecipient != null) {
                if (!kotlin.text.n.a((CharSequence) senderRecipient.getName())) {
                    SenderRecipientFragment senderRecipientFragment = SenderRecipientFragment.this;
                    UiHelper uiHelper = UiHelper.f16652a;
                    String districtCode = senderRecipient.getDistrictCode();
                    if (districtCode == null) {
                        districtCode = BuildConfig.FLAVOR;
                    }
                    senderRecipientFragment.a(uiHelper.a(districtCode));
                }
                SenderRecipientFragment.this.e().e.setText(senderRecipient.getName());
                SenderRecipientFragment.this.e().f.setText(senderRecipient.getPhone());
                SenderRecipientFragment.this.e().f11821c.setText(senderRecipient.getAddress());
                FontEditText fontEditText = SenderRecipientFragment.this.e().f11822d;
                District j = SenderRecipientFragment.this.getJ();
                fontEditText.setText(j != null ? j.getFullName() : null);
                SenderRecipientFragment.this.e().g.setText(senderRecipient.getPostcode());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(List<String> list) {
        ArrayList<String> arrayList = new ArrayList<>();
        q = arrayList;
        arrayList.add(getString(b.l.f11215a));
        q.addAll(list);
        m();
    }

    private final void l() {
        String str = this.h;
        int iHashCode = str.hashCode();
        if (iHashCode == -1515427519) {
            if (str.equals("SHIPPER")) {
                FontTextView fontTextView = e().p;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.toolbarTitle");
                fontTextView.setText(getString(b.l.h));
                FontTextView fontTextView2 = e().r;
                kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvLabelContact");
                fontTextView2.setText(getString(b.l.t));
                TextInputLayout textInputLayout = e().m;
                kotlin.jvm.internal.j.a((Object) textInputLayout, "binding.tilName");
                textInputLayout.setHint(getString(b.l.bl));
                FontTextView fontTextView3 = e().q;
                kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.tvLabelAddress");
                fontTextView3.setText(getString(b.l.f11217c));
                return;
            }
            return;
        }
        if (iHashCode == -26093073 && str.equals("RECEIVER")) {
            FontTextView fontTextView4 = e().p;
            kotlin.jvm.internal.j.a((Object) fontTextView4, "binding.toolbarTitle");
            fontTextView4.setText(getString(b.l.g));
            FontTextView fontTextView5 = e().r;
            kotlin.jvm.internal.j.a((Object) fontTextView5, "binding.tvLabelContact");
            fontTextView5.setText(getString(b.l.s));
            TextInputLayout textInputLayout2 = e().m;
            kotlin.jvm.internal.j.a((Object) textInputLayout2, "binding.tilName");
            textInputLayout2.setHint(getString(b.l.bj));
            FontTextView fontTextView6 = e().q;
            kotlin.jvm.internal.j.a((Object) fontTextView6, "binding.tvLabelAddress");
            fontTextView6.setText(getString(b.l.f11216b));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"id/anteraja/maa/agent/view/ui/createordernew/SenderRecipientFragment$initSpinnerPostCode$1", "Landroid/widget/ArrayAdapter;", BuildConfig.FLAVOR, "getView", "Landroid/view/View;", "position", BuildConfig.FLAVOR, "convertView", "parent", "Landroid/view/ViewGroup;", "isEnabled", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class t extends ArrayAdapter<String> {
        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int position) {
            return position != 0;
        }

        t(Context context, int i, List list) {
            super(context, i, list);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        this.g = new t(requireContext(), b.g.dY, q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n() {
        String code;
        String code2;
        String str = this.h;
        int iHashCode = str.hashCode();
        if (iHashCode == -1515427519) {
            if (str.equals("SHIPPER")) {
                CreateOrderViewModel createOrderViewModelF = f();
                FontEditText fontEditText = e().e;
                kotlin.jvm.internal.j.a((Object) fontEditText, "binding.etName");
                String strValueOf = String.valueOf(fontEditText.getText());
                FontEditText fontEditText2 = e().f;
                kotlin.jvm.internal.j.a((Object) fontEditText2, "binding.etPhone");
                String strValueOf2 = String.valueOf(fontEditText2.getText());
                FontEditText fontEditText3 = e().f11821c;
                kotlin.jvm.internal.j.a((Object) fontEditText3, "binding.etAddress");
                String strValueOf3 = String.valueOf(fontEditText3.getText());
                District district = this.j;
                String str2 = (district == null || (code = district.getCode()) == null) ? BuildConfig.FLAVOR : code;
                FontEditText fontEditText4 = e().g;
                kotlin.jvm.internal.j.a((Object) fontEditText4, "binding.etPostalCode");
                createOrderViewModelF.a(new SenderRecipient(strValueOf, strValueOf2, strValueOf3, str2, String.valueOf(fontEditText4.getText()), BuildConfig.FLAVOR));
                return;
            }
            return;
        }
        if (iHashCode == -26093073 && str.equals("RECEIVER")) {
            CreateOrderViewModel createOrderViewModelF2 = f();
            FontEditText fontEditText5 = e().e;
            kotlin.jvm.internal.j.a((Object) fontEditText5, "binding.etName");
            String strValueOf4 = String.valueOf(fontEditText5.getText());
            FontEditText fontEditText6 = e().f;
            kotlin.jvm.internal.j.a((Object) fontEditText6, "binding.etPhone");
            String strValueOf5 = String.valueOf(fontEditText6.getText());
            FontEditText fontEditText7 = e().f11821c;
            kotlin.jvm.internal.j.a((Object) fontEditText7, "binding.etAddress");
            String strValueOf6 = String.valueOf(fontEditText7.getText());
            District district2 = this.j;
            String str3 = (district2 == null || (code2 = district2.getCode()) == null) ? BuildConfig.FLAVOR : code2;
            FontEditText fontEditText8 = e().g;
            kotlin.jvm.internal.j.a((Object) fontEditText8, "binding.etPostalCode");
            createOrderViewModelF2.a(new SenderRecipient(strValueOf4, strValueOf5, strValueOf6, str3, String.valueOf(fontEditText8.getText()), BuildConfig.FLAVOR), this.i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean o() {
        FontEditText fontEditText = e().e;
        kotlin.jvm.internal.j.a((Object) fontEditText, "binding.etName");
        Editable text = fontEditText.getText();
        if (text == null || kotlin.text.n.a(text)) {
            TextInputLayout textInputLayout = e().m;
            kotlin.jvm.internal.j.a((Object) textInputLayout, "binding.tilName");
            textInputLayout.setError("Nama masih kosong");
            return false;
        }
        FontEditText fontEditText2 = e().f;
        kotlin.jvm.internal.j.a((Object) fontEditText2, "binding.etPhone");
        Editable text2 = fontEditText2.getText();
        if (text2 == null || kotlin.text.n.a(text2)) {
            TextInputLayout textInputLayout2 = e().n;
            kotlin.jvm.internal.j.a((Object) textInputLayout2, "binding.tilPhone");
            textInputLayout2.setError("Phone masih kosong");
            return false;
        }
        FontEditText fontEditText3 = e().f11821c;
        kotlin.jvm.internal.j.a((Object) fontEditText3, "binding.etAddress");
        Editable text3 = fontEditText3.getText();
        if (text3 == null || kotlin.text.n.a(text3)) {
            TextInputLayout textInputLayout3 = e().k;
            kotlin.jvm.internal.j.a((Object) textInputLayout3, "binding.tilAddress");
            textInputLayout3.setError("Alamat masih kosong");
            return false;
        }
        FontEditText fontEditText4 = e().f11822d;
        kotlin.jvm.internal.j.a((Object) fontEditText4, "binding.etDistrict");
        Editable text4 = fontEditText4.getText();
        if (text4 == null || kotlin.text.n.a(text4)) {
            TextInputLayout textInputLayout4 = e().l;
            kotlin.jvm.internal.j.a((Object) textInputLayout4, "binding.tilDistrict");
            textInputLayout4.setError("Kecamatan masih kosong");
            return false;
        }
        FontEditText fontEditText5 = e().g;
        kotlin.jvm.internal.j.a((Object) fontEditText5, "binding.etPostalCode");
        Editable text5 = fontEditText5.getText();
        if (!(text5 == null || kotlin.text.n.a(text5))) {
            return true;
        }
        TextInputLayout textInputLayout5 = e().o;
        kotlin.jvm.internal.j.a((Object) textInputLayout5, "binding.tilPostalCode");
        textInputLayout5.setError("Kode Pos masih kosong");
        return false;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/createordernew/SenderRecipientFragment$nameTextWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class u implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        u() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            if (s != null) {
                TextInputLayout textInputLayout = SenderRecipientFragment.this.e().m;
                kotlin.jvm.internal.j.a((Object) textInputLayout, "binding.tilName");
                textInputLayout.setError((CharSequence) null);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/createordernew/SenderRecipientFragment$phoneTextWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class v implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        v() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            if (s != null) {
                TextInputLayout textInputLayout = SenderRecipientFragment.this.e().n;
                kotlin.jvm.internal.j.a((Object) textInputLayout, "binding.tilPhone");
                textInputLayout.setError((CharSequence) null);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/createordernew/SenderRecipientFragment$addressTextWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class g implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        g() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            if (s != null) {
                TextInputLayout textInputLayout = SenderRecipientFragment.this.e().k;
                kotlin.jvm.internal.j.a((Object) textInputLayout, "binding.tilAddress");
                textInputLayout.setError((CharSequence) null);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/createordernew/SenderRecipientFragment$districtTextWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class s implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        s() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            if (s != null) {
                TextInputLayout textInputLayout = SenderRecipientFragment.this.e().l;
                kotlin.jvm.internal.j.a((Object) textInputLayout, "binding.tilDistrict");
                textInputLayout.setError((CharSequence) null);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/createordernew/SenderRecipientFragment$postCodeTextWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class w implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        w() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            if (s != null) {
                TextInputLayout textInputLayout = SenderRecipientFragment.this.e().o;
                kotlin.jvm.internal.j.a((Object) textInputLayout, "binding.tilPostalCode");
                textInputLayout.setError((CharSequence) null);
            }
        }
    }

    @Override // androidx.fragment.app.e
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ArrayList arrayList;
        String postalCode;
        ArrayList arrayList2;
        String postalCode2;
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 1002) {
            if (data == null) {
                kotlin.jvm.internal.j.a();
            }
            Serializable serializableExtra = data.getSerializableExtra("paramDistrict");
            if (serializableExtra == null) {
                throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.db.service.model.MaaDistrict");
            }
            this.j = (District) serializableExtra;
            FontEditText fontEditText = e().f11822d;
            District district = this.j;
            fontEditText.setText(district != null ? district.getFullName() : null);
            e().g.setText((CharSequence) null);
            District district2 = this.j;
            if (district2 == null || (postalCode2 = district2.getPostalCode()) == null || (arrayList2 = kotlin.text.n.b((CharSequence) postalCode2, new String[]{","}, false, 0, 6, (Object) null)) == null) {
                arrayList2 = new ArrayList();
            }
            a(arrayList2);
            return;
        }
        if (resultCode == -1 && requestCode == 1020) {
            if (data == null) {
                kotlin.jvm.internal.j.a();
            }
            Serializable serializableExtra2 = data.getSerializableExtra("selectedAddress");
            if (serializableExtra2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.MaaAddress");
            }
            MaaAddress maaAddress = (MaaAddress) serializableExtra2;
            this.j = new District(0, maaAddress.getAddressInfo().getDistrictName() + "," + maaAddress.getAddressInfo().getCityName() + "," + maaAddress.getAddressInfo().getProvinceName(), maaAddress.getAddressInfo().getDistrictCode(), maaAddress.getAddressInfo().getDistrictName(), BuildConfig.FLAVOR, maaAddress.getAddressInfo().getCityName(), BuildConfig.FLAVOR, maaAddress.getAddressInfo().getProvinceName(), maaAddress.getAddressInfo().getPostcode());
            e().e.setText(maaAddress.getName());
            e().f.setText(maaAddress.getPhone());
            e().f11821c.setText(maaAddress.getAddressInfo().getAddress());
            e().f11822d.setText(maaAddress.getAddressInfo().getDistrictName() + "," + maaAddress.getAddressInfo().getCityName() + "," + maaAddress.getAddressInfo().getProvinceName());
            e().g.setText(maaAddress.getAddressInfo().getPostcode());
            District district3 = this.j;
            if (district3 == null || (postalCode = district3.getPostalCode()) == null || (arrayList = kotlin.text.n.b((CharSequence) postalCode, new String[]{","}, false, 0, 6, (Object) null)) == null) {
                arrayList = new ArrayList();
            }
            a(arrayList);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/createordernew/SenderRecipientFragment$saveAddressListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class x implements CustomDialogListener {
        x() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            String provinceName;
            String cityName;
            String name;
            String code;
            kotlin.jvm.internal.j.c(button, "button");
            SenderRecipientFragment.this.n();
            int i = id.anteraja.maa.agent.view.ui.createordernew.v.$EnumSwitchMapping$0[button.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                androidx.navigation.fragment.b.a(SenderRecipientFragment.this).a(b.f.lk, false);
                return;
            }
            FontEditText fontEditText = SenderRecipientFragment.this.e().f;
            kotlin.jvm.internal.j.a((Object) fontEditText, "binding.etPhone");
            String strValueOf = String.valueOf(fontEditText.getText());
            FontEditText fontEditText2 = SenderRecipientFragment.this.e().e;
            kotlin.jvm.internal.j.a((Object) fontEditText2, "binding.etName");
            String strValueOf2 = String.valueOf(fontEditText2.getText());
            String h = SenderRecipientFragment.this.getH();
            FontEditText fontEditText3 = SenderRecipientFragment.this.e().f11821c;
            kotlin.jvm.internal.j.a((Object) fontEditText3, "binding.etAddress");
            String strValueOf3 = String.valueOf(fontEditText3.getText());
            FontEditText fontEditText4 = SenderRecipientFragment.this.e().g;
            kotlin.jvm.internal.j.a((Object) fontEditText4, "binding.etPostalCode");
            String strValueOf4 = String.valueOf(fontEditText4.getText());
            District j = SenderRecipientFragment.this.getJ();
            String str = (j == null || (code = j.getCode()) == null) ? BuildConfig.FLAVOR : code;
            District j2 = SenderRecipientFragment.this.getJ();
            String str2 = (j2 == null || (name = j2.getName()) == null) ? BuildConfig.FLAVOR : name;
            District j3 = SenderRecipientFragment.this.getJ();
            String str3 = (j3 == null || (cityName = j3.getCityName()) == null) ? BuildConfig.FLAVOR : cityName;
            District j4 = SenderRecipientFragment.this.getJ();
            SenderRecipientFragment.this.g().a(new MaaAddress(-1, strValueOf, strValueOf2, h, new AddressInfo(strValueOf3, strValueOf4, str, str2, str3, (j4 == null || (provinceName = j4.getProvinceName()) == null) ? BuildConfig.FLAVOR : provinceName, BuildConfig.FLAVOR)));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/ui/createordernew/SenderRecipientFragment$Companion;", BuildConfig.FLAVOR, "()V", "postCodes", "Ljava/util/ArrayList;", BuildConfig.FLAVOR, "Lkotlin/collections/ArrayList;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class f {
        private f() {
        }

        public /* synthetic */ f(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
