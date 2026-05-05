package id.anteraja.maa.agent.view.ui.editorder;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.appcompat.app.c;
import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.p;
import androidx.lifecycle.x;
import androidx.navigation.o;
import androidx.navigation.v;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.it;
import id.anteraja.maa.agent.model.MaaAddress;
import id.anteraja.maa.agent.view.ui.MaaDistrictActivity;
import id.anteraja.maa.agent.view.ui.MaaMapsActivity;
import id.anteraja.maa.agent.view.ui.MaaPickConsigneeAddressBookActivity;
import id.anteraja.maa.agent.viewmodel.MaaEditOrderViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.m;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.common.utils.w;
import id.anteraja.maa.db.service.model.District;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.text.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003*\u0001\u000e\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0017\u001a\u00020\u0015H\u0002J\b\u0010\u0018\u001a\u00020\u0015H\u0002J\"\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J&\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010'\u001a\u00020\u0015H\u0016J\u001a\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00020 2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0016\u0010*\u001a\u00020\u00152\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000b0,H\u0002J\b\u0010-\u001a\u00020\u0015H\u0002J\b\u0010.\u001a\u00020\u0015H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lid/anteraja/maa/agent/view/ui/editorder/MaaEditOrderRecipientFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentMaaEditOrderRecipientBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentMaaEditOrderRecipientBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentMaaEditOrderRecipientBinding;)V", "postalCodeList", "Ljava/util/ArrayList;", BuildConfig.FLAVOR, "Lkotlin/collections/ArrayList;", "saveAddressListener", "id/anteraja/maa/agent/view/ui/editorder/MaaEditOrderRecipientFragment$saveAddressListener$1", "Lid/anteraja/maa/agent/view/ui/editorder/MaaEditOrderRecipientFragment$saveAddressListener$1;", "spinnerArrayAdapter", "Landroid/widget/ArrayAdapter;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaEditOrderViewModel;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "confirmSaveAddress", "initView", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onViewCreated", "view", "populatePostalCodeList", "list", BuildConfig.FLAVOR, "refreshPostalCodeList", "setAddressBookVisibility", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaEditOrderRecipientFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public it f15710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayAdapter<String> f15711b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MaaEditOrderViewModel f15713d;
    private HashMap f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<String> f15712c = new ArrayList<>();
    private final l e = new l();

    public void b() {
        HashMap map = this.f;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        b();
    }

    public static final /* synthetic */ MaaEditOrderViewModel a(MaaEditOrderRecipientFragment maaEditOrderRecipientFragment) {
        MaaEditOrderViewModel maaEditOrderViewModel = maaEditOrderRecipientFragment.f15713d;
        if (maaEditOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaEditOrderViewModel;
    }

    public static final /* synthetic */ ArrayAdapter b(MaaEditOrderRecipientFragment maaEditOrderRecipientFragment) {
        ArrayAdapter<String> arrayAdapter = maaEditOrderRecipientFragment.f15711b;
        if (arrayAdapter == null) {
            kotlin.jvm.internal.j.b("spinnerArrayAdapter");
        }
        return arrayAdapter;
    }

    public final it a() {
        it itVar = this.f15710a;
        if (itVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return itVar;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        ae aeVarA = new ah(requireActivity()).a(MaaEditOrderViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(requir…derViewModel::class.java)");
        this.f15713d = (MaaEditOrderViewModel) aeVarA;
        it itVarA = it.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) itVarA, "FragmentMaaEditOrderReci…flater, container, false)");
        this.f15710a = itVarA;
        if (itVarA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        itVarA.a((p) this);
        it itVar = this.f15710a;
        if (itVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaEditOrderViewModel maaEditOrderViewModel = this.f15713d;
        if (maaEditOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        itVar.a(maaEditOrderViewModel);
        it itVar2 = this.f15710a;
        if (itVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return itVar2.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        MaaEditOrderViewModel maaEditOrderViewModel = this.f15713d;
        if (maaEditOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaEditOrderViewModel.aG();
        MaaEditOrderViewModel maaEditOrderViewModel2 = this.f15713d;
        if (maaEditOrderViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaEditOrderViewModel2.aH();
        c();
        d();
        e();
    }

    private final void c() {
        a(new ArrayList());
        h();
        g();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaEditOrderRecipientFragment.this.requireActivity().onBackPressed();
            UiHelper uiHelper = UiHelper.f16652a;
            androidx.fragment.app.f fVarRequireActivity = MaaEditOrderRecipientFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            uiHelper.a((Activity) fVarRequireActivity);
        }
    }

    private final void d() {
        it itVar = this.f15710a;
        if (itVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        itVar.f11647c.setOnClickListener(new a());
        it itVar2 = this.f15710a;
        if (itVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        itVar2.e.setOnClickListener(new b());
        it itVar3 = this.f15710a;
        if (itVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        itVar3.j.setOnClickListener(new c());
        it itVar4 = this.f15710a;
        if (itVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        itVar4.k.setOnClickListener(new d());
        it itVar5 = this.f15710a;
        if (itVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        itVar5.g.setOnClickListener(new e());
        it itVar6 = this.f15710a;
        if (itVar6 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        itVar6.u.setEndIconOnClickListener(new f());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (MaaEditOrderRecipientFragment.a(MaaEditOrderRecipientFragment.this).an()) {
                MaaEditOrderRecipientFragment.a(MaaEditOrderRecipientFragment.this).al();
                UiHelper uiHelper = UiHelper.f16652a;
                androidx.fragment.app.f fVarRequireActivity = MaaEditOrderRecipientFragment.this.requireActivity();
                kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                uiHelper.a((Activity) fVarRequireActivity);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = MaaEditOrderRecipientFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            MaaEditOrderRecipientFragment.this.startActivityForResult(w.c(fVarRequireActivity, MaaDistrictActivity.class), 1002);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            new c.a(MaaEditOrderRecipientFragment.this.requireContext()).a(MaaEditOrderRecipientFragment.b(MaaEditOrderRecipientFragment.this), new DialogInterface.OnClickListener() { // from class: id.anteraja.maa.agent.view.ui.editorder.MaaEditOrderRecipientFragment.d.1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    MaaEditOrderRecipientFragment.this.a().k.setText((CharSequence) MaaEditOrderRecipientFragment.this.f15712c.get(i));
                }
            }).b().show();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = MaaEditOrderRecipientFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            Intent intentC = w.c(fVarRequireActivity, MaaMapsActivity.class);
            String strAs = MaaEditOrderRecipientFragment.a(MaaEditOrderRecipientFragment.this).as();
            if (strAs != null) {
                intentC.putExtra("type", "update");
                intentC.putExtra("geoloc", strAs);
            }
            MaaEditOrderRecipientFragment.this.startActivityForResult(intentC, 1004);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.fragment.app.f fVarRequireActivity = MaaEditOrderRecipientFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            Intent intentC = w.c(fVarRequireActivity, MaaPickConsigneeAddressBookActivity.class);
            intentC.putExtra("labelTitle", "Pilih Penerima");
            MaaEditOrderRecipientFragment.this.startActivityForResult(intentC, 1020);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements x<Boolean> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaEditOrderRecipientFragment.a(MaaEditOrderRecipientFragment.this).Z().b(false);
                MaaEditOrderRecipientFragment.a(MaaEditOrderRecipientFragment.this).at();
                if (kotlin.jvm.internal.j.a((Object) MaaEditOrderRecipientFragment.a(MaaEditOrderRecipientFragment.this).af().a(), (Object) true)) {
                    MaaEditOrderRecipientFragment.this.f();
                    return;
                }
                if (MaaEditOrderRecipientFragment.a(MaaEditOrderRecipientFragment.this).getG() != null) {
                    o oVarB = id.anteraja.maa.agent.view.ui.editorder.c.b();
                    kotlin.jvm.internal.j.a((Object) oVarB, "MaaEditOrderRecipientFra…tToPlatformItemFragment()");
                    v.a(MaaEditOrderRecipientFragment.this.a().e).a(oVarB);
                } else {
                    o oVarA = id.anteraja.maa.agent.view.ui.editorder.c.a();
                    kotlin.jvm.internal.j.a((Object) oVarA, "MaaEditOrderRecipientFra…tFragmentToItemFragment()");
                    v.a(MaaEditOrderRecipientFragment.this.a().e).a(oVarA);
                }
            }
        }
    }

    private final void e() {
        MaaEditOrderViewModel maaEditOrderViewModel = this.f15713d;
        if (maaEditOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaEditOrderRecipientFragment maaEditOrderRecipientFragment = this;
        maaEditOrderViewModel.Z().a(maaEditOrderRecipientFragment, new g());
        MaaEditOrderViewModel maaEditOrderViewModel2 = this.f15713d;
        if (maaEditOrderViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaEditOrderViewModel2.i().a(maaEditOrderRecipientFragment, new h());
        MaaEditOrderViewModel maaEditOrderViewModel3 = this.f15713d;
        if (maaEditOrderViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaEditOrderViewModel3.aa().a(maaEditOrderRecipientFragment, new i());
        MaaEditOrderViewModel maaEditOrderViewModel4 = this.f15713d;
        if (maaEditOrderViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaEditOrderViewModel4.ag().a(getViewLifecycleOwner(), new j());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "list", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements x<List<? extends String>> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(List<String> list) {
            List<String> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                MaaEditOrderRecipientFragment.this.a(new ArrayList());
            } else {
                MaaEditOrderRecipientFragment.this.a(list);
            }
            MaaEditOrderRecipientFragment.this.h();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements x<String> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaEditOrderRecipientFragment.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaEditOrderRecipientFragment.a(MaaEditOrderRecipientFragment.this).aa().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements x<Boolean> {
        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (kotlin.jvm.internal.j.a((Object) bool, (Object) true)) {
                Toast.makeText(MaaEditOrderRecipientFragment.this.requireActivity(), "Alamat penerima telah tersimpan", 0).show();
                if (MaaEditOrderRecipientFragment.a(MaaEditOrderRecipientFragment.this).getG() != null) {
                    o oVarB = id.anteraja.maa.agent.view.ui.editorder.c.b();
                    kotlin.jvm.internal.j.a((Object) oVarB, "MaaEditOrderRecipientFra…tToPlatformItemFragment()");
                    v.a(MaaEditOrderRecipientFragment.this.a().e).a(oVarB);
                } else {
                    o oVarA = id.anteraja.maa.agent.view.ui.editorder.c.a();
                    kotlin.jvm.internal.j.a((Object) oVarA, "MaaEditOrderRecipientFra…tFragmentToItemFragment()");
                    v.a(MaaEditOrderRecipientFragment.this.a().e).a(oVarA);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        it itVar = this.f15710a;
        if (itVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        SwitchMaterial switchMaterial = itVar.q;
        kotlin.jvm.internal.j.a((Object) switchMaterial, "binding.smSaveAddress");
        if (switchMaterial.isChecked()) {
            androidx.fragment.app.f fVarRequireActivity = requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            m.c(fVarRequireActivity, true, null, "Apakah anda yakin untuk menyimpan alamat?", "Yes", "No", false, this.e);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/editorder/MaaEditOrderRecipientFragment$saveAddressListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class l implements CustomDialogListener {
        l() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            int i = id.anteraja.maa.agent.view.ui.editorder.b.$EnumSwitchMapping$0[button.ordinal()];
            if (i == 1) {
                MaaEditOrderRecipientFragment.a(MaaEditOrderRecipientFragment.this).a("RECEIVER");
                MaaEditOrderRecipientFragment.a(MaaEditOrderRecipientFragment.this).ai();
            } else {
                if (i != 2) {
                    return;
                }
                o oVarA = id.anteraja.maa.agent.view.ui.editorder.c.a();
                kotlin.jvm.internal.j.a((Object) oVarA, "MaaEditOrderRecipientFra…tFragmentToItemFragment()");
                v.a(MaaEditOrderRecipientFragment.this.a().e).a(oVarA);
            }
        }
    }

    private final void g() {
        MaaEditOrderViewModel maaEditOrderViewModel = this.f15713d;
        if (maaEditOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        if (maaEditOrderViewModel.getAB()) {
            return;
        }
        it itVar = this.f15710a;
        if (itVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        itVar.u.setEndIconMode(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(List<String> list) {
        ArrayList<String> arrayList = new ArrayList<>();
        this.f15712c = arrayList;
        arrayList.add(getString(b.l.f11215a));
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f15712c.add(list.get(i2));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"id/anteraja/maa/agent/view/ui/editorder/MaaEditOrderRecipientFragment$refreshPostalCodeList$1", "Landroid/widget/ArrayAdapter;", BuildConfig.FLAVOR, "getView", "Landroid/view/View;", "position", BuildConfig.FLAVOR, "convertView", "parent", "Landroid/view/ViewGroup;", "isEnabled", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class k extends ArrayAdapter<String> {
        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int position) {
            return position != 0;
        }

        k(Context context, int i, List list) {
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
    public final void h() {
        this.f15711b = new k(requireContext(), b.g.dY, this.f15712c);
    }

    @Override // androidx.fragment.app.e
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        String stringExtra;
        String stringExtra2;
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 1002) {
            if (data == null) {
                kotlin.jvm.internal.j.a();
            }
            Serializable serializableExtra = data.getSerializableExtra("paramDistrict");
            if (serializableExtra == null) {
                throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.db.service.model.MaaDistrict");
            }
            District district = (District) serializableExtra;
            MaaEditOrderViewModel maaEditOrderViewModel = this.f15713d;
            if (maaEditOrderViewModel == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            maaEditOrderViewModel.a(district);
            List<String> listB = n.b((CharSequence) district.getPostalCode(), new String[]{","}, false, 0, 6, (Object) null);
            MaaEditOrderViewModel maaEditOrderViewModel2 = this.f15713d;
            if (maaEditOrderViewModel2 == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            maaEditOrderViewModel2.c(district.getFullName());
            it itVar = this.f15710a;
            if (itVar == null) {
                kotlin.jvm.internal.j.b("binding");
            }
            TextInputEditText textInputEditText = itVar.k;
            kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etKodePos");
            textInputEditText.setText((CharSequence) null);
            MaaEditOrderViewModel maaEditOrderViewModel3 = this.f15713d;
            if (maaEditOrderViewModel3 == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            maaEditOrderViewModel3.a(listB);
            return;
        }
        if (resultCode != -1 || requestCode != 1004) {
            if (resultCode == -1 && requestCode == 1020) {
                if (data == null) {
                    kotlin.jvm.internal.j.a();
                }
                Serializable serializableExtra2 = data.getSerializableExtra("selectedAddress");
                if (serializableExtra2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.MaaAddress");
                }
                MaaAddress maaAddress = (MaaAddress) serializableExtra2;
                MaaEditOrderViewModel maaEditOrderViewModel4 = this.f15713d;
                if (maaEditOrderViewModel4 == null) {
                    kotlin.jvm.internal.j.b("viewModel");
                }
                maaEditOrderViewModel4.a(maaAddress);
                return;
            }
            return;
        }
        String str = BuildConfig.FLAVOR;
        if (data == null || (stringExtra = data.getStringExtra("address")) == null) {
            stringExtra = BuildConfig.FLAVOR;
        }
        if (data != null && (stringExtra2 = data.getStringExtra("geoloc")) != null) {
            str = stringExtra2;
        }
        MaaEditOrderViewModel maaEditOrderViewModel5 = this.f15713d;
        if (maaEditOrderViewModel5 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaEditOrderViewModel5.d(stringExtra);
        MaaEditOrderViewModel maaEditOrderViewModel6 = this.f15713d;
        if (maaEditOrderViewModel6 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaEditOrderViewModel6.e(str);
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        MaaEditOrderViewModel maaEditOrderViewModel = this.f15713d;
        if (maaEditOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaEditOrderViewModel.aG();
        MaaEditOrderViewModel maaEditOrderViewModel2 = this.f15713d;
        if (maaEditOrderViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaEditOrderViewModel2.aH();
    }
}
