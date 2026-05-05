package id.anteraja.maa.agent.view.ui.editorder;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.PopupWindow;
import androidx.appcompat.app.c;
import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import androidx.navigation.v;
import com.google.android.material.textfield.TextInputEditText;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.ir;
import id.anteraja.maa.agent.model.response.MaaItemCategory;
import id.anteraja.maa.agent.viewmodel.MaaEditOrderViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.CustomSpinnerDialogListener;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.db.service.model.MaaPackaging;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000_\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t*\u0003\n\r\u0010\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u001bH\u0002J\b\u0010\u001d\u001a\u00020\u001bH\u0002J&\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u001a\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010(\u001a\u00020\u001bH\u0002J\b\u0010)\u001a\u00020\u001bH\u0002J\u0010\u0010*\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u001fH\u0002J\b\u0010,\u001a\u00020\u001bH\u0002J\u0010\u0010-\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u001fH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lid/anteraja/maa/agent/view/ui/editorder/MaaEditOrderItemFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentMaaEditOrderItemBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentMaaEditOrderItemBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentMaaEditOrderItemBinding;)V", "dialogListener", "id/anteraja/maa/agent/view/ui/editorder/MaaEditOrderItemFragment$dialogListener$1", "Lid/anteraja/maa/agent/view/ui/editorder/MaaEditOrderItemFragment$dialogListener$1;", "dimensionTextWatcher", "id/anteraja/maa/agent/view/ui/editorder/MaaEditOrderItemFragment$dimensionTextWatcher$1", "Lid/anteraja/maa/agent/view/ui/editorder/MaaEditOrderItemFragment$dimensionTextWatcher$1;", "itemValueTextWatcher", "id/anteraja/maa/agent/view/ui/editorder/MaaEditOrderItemFragment$itemValueTextWatcher$1", "Lid/anteraja/maa/agent/view/ui/editorder/MaaEditOrderItemFragment$itemValueTextWatcher$1;", "popupTotalWeight", "Landroid/widget/PopupWindow;", "spinnerCategoryAdapter", "Landroid/widget/ArrayAdapter;", BuildConfig.FLAVOR, "spinnerItemValueAdapter", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaEditOrderViewModel;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "populateCategoryList", "populateItemValueList", "showActualWeightDialog", "anchorView", "showPackingSpinnerDialog", "showTotalWeightInfoDialog", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaEditOrderItemFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ir f15687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayAdapter<String> f15688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayAdapter<String> f15689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MaaEditOrderViewModel f15690d;
    private PopupWindow e;
    private final j f = new j();
    private final l g = new l();
    private final k h = new k();
    private HashMap i;

    public void b() {
        HashMap map = this.i;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        b();
    }

    public static final /* synthetic */ MaaEditOrderViewModel a(MaaEditOrderItemFragment maaEditOrderItemFragment) {
        MaaEditOrderViewModel maaEditOrderViewModel = maaEditOrderItemFragment.f15690d;
        if (maaEditOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaEditOrderViewModel;
    }

    public static final /* synthetic */ ArrayAdapter b(MaaEditOrderItemFragment maaEditOrderItemFragment) {
        ArrayAdapter<String> arrayAdapter = maaEditOrderItemFragment.f15688b;
        if (arrayAdapter == null) {
            kotlin.jvm.internal.j.b("spinnerCategoryAdapter");
        }
        return arrayAdapter;
    }

    public final ir a() {
        ir irVar = this.f15687a;
        if (irVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return irVar;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        ae aeVarA = new ah(requireActivity()).a(MaaEditOrderViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(requir…derViewModel::class.java)");
        this.f15690d = (MaaEditOrderViewModel) aeVarA;
        ir irVarA = ir.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) irVarA, "FragmentMaaEditOrderItem…flater, container, false)");
        this.f15687a = irVarA;
        if (irVarA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        irVarA.a((androidx.lifecycle.p) this);
        ir irVar = this.f15687a;
        if (irVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaEditOrderViewModel maaEditOrderViewModel = this.f15690d;
        if (maaEditOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        irVar.a(maaEditOrderViewModel);
        ir irVar2 = this.f15687a;
        if (irVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return irVar2.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        d();
        e();
        c();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements x<String> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaEditOrderItemFragment.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaEditOrderItemFragment.a(MaaEditOrderItemFragment.this).aa().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void c() {
        MaaEditOrderViewModel maaEditOrderViewModel = this.f15690d;
        if (maaEditOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaEditOrderItemFragment maaEditOrderItemFragment = this;
        maaEditOrderViewModel.aa().a(maaEditOrderItemFragment, new g());
        MaaEditOrderViewModel maaEditOrderViewModel2 = this.f15690d;
        if (maaEditOrderViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaEditOrderViewModel2.z().a(requireActivity(), new h());
        MaaEditOrderViewModel maaEditOrderViewModel3 = this.f15690d;
        if (maaEditOrderViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaEditOrderViewModel3.y().a(maaEditOrderItemFragment, new i());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Double;)V"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements x<Double> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Double d2) {
            if (d2 != null) {
                String strD = StringUtils.f16651a.d(String.valueOf((int) d2.doubleValue()));
                CheckBox checkBox = MaaEditOrderItemFragment.this.a().f;
                kotlin.jvm.internal.j.a((Object) checkBox, "binding.cbInsurance");
                checkBox.setText(CommonLib.f16471b.a().getString(b.l.aP, strD));
            }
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
                if (MaaEditOrderItemFragment.a(MaaEditOrderItemFragment.this).az()) {
                    MaaEditOrderItemFragment.a(MaaEditOrderItemFragment.this).aA();
                    return;
                }
                return;
            }
            MaaEditOrderItemFragment.a(MaaEditOrderItemFragment.this).aB();
        }
    }

    private final void d() {
        f();
        g();
        MaaEditOrderViewModel maaEditOrderViewModel = this.f15690d;
        if (maaEditOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaEditOrderViewModel.ay();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaEditOrderItemFragment.this.requireActivity().onBackPressed();
            UiHelper uiHelper = UiHelper.f16652a;
            androidx.fragment.app.f fVarRequireActivity = MaaEditOrderItemFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            uiHelper.a((Activity) fVarRequireActivity);
        }
    }

    private final void e() {
        ir irVar = this.f15687a;
        if (irVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        irVar.f11633c.setOnClickListener(new a());
        ir irVar2 = this.f15687a;
        if (irVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        irVar2.j.setOnClickListener(new b());
        ir irVar3 = this.f15687a;
        if (irVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        irVar3.f11634d.setOnClickListener(new c());
        ir irVar4 = this.f15687a;
        if (irVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        irVar4.o.setOnClickListener(new d());
        ir irVar5 = this.f15687a;
        if (irVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        irVar5.y.setOnClickListener(new e());
        ir irVar6 = this.f15687a;
        if (irVar6 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        irVar6.z.setOnClickListener(new f());
        ir irVar7 = this.f15687a;
        if (irVar7 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        irVar7.p.addTextChangedListener(this.g);
        ir irVar8 = this.f15687a;
        if (irVar8 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        irVar8.i.addTextChangedListener(this.h);
        ir irVar9 = this.f15687a;
        if (irVar9 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        irVar9.l.addTextChangedListener(this.h);
        ir irVar10 = this.f15687a;
        if (irVar10 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        irVar10.s.addTextChangedListener(this.h);
        ir irVar11 = this.f15687a;
        if (irVar11 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        irVar11.k.addTextChangedListener(this.h);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            new c.a(MaaEditOrderItemFragment.this.requireContext()).a(MaaEditOrderItemFragment.b(MaaEditOrderItemFragment.this), new DialogInterface.OnClickListener() { // from class: id.anteraja.maa.agent.view.ui.editorder.MaaEditOrderItemFragment.b.1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    MaaEditOrderViewModel maaEditOrderViewModelA = MaaEditOrderItemFragment.a(MaaEditOrderItemFragment.this);
                    ArrayList<MaaItemCategory> arrayListA = MaaEditOrderItemFragment.a(MaaEditOrderItemFragment.this).F().a();
                    if (arrayListA == null) {
                        kotlin.jvm.internal.j.a();
                    }
                    MaaItemCategory maaItemCategory = arrayListA.get(i);
                    kotlin.jvm.internal.j.a((Object) maaItemCategory, "viewModel.itemCategories.value!![which]");
                    maaEditOrderViewModelA.a(maaItemCategory);
                }
            }).b().show();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (MaaEditOrderItemFragment.a(MaaEditOrderItemFragment.this).ao() && MaaEditOrderItemFragment.a(MaaEditOrderItemFragment.this).aq()) {
                MaaEditOrderItemFragment.a(MaaEditOrderItemFragment.this).au();
                MaaEditOrderItemFragment.a(MaaEditOrderItemFragment.this).ax();
                androidx.navigation.o oVarA = id.anteraja.maa.agent.view.ui.editorder.a.a();
                kotlin.jvm.internal.j.a((Object) oVarA, "MaaEditOrderItemFragment…gmentToDurationFragment()");
                v.a(view).a(oVarA);
            }
            UiHelper uiHelper = UiHelper.f16652a;
            androidx.fragment.app.f fVarRequireActivity = MaaEditOrderItemFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            uiHelper.a((Activity) fVarRequireActivity);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaEditOrderItemFragment.this.h();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaEditOrderItemFragment maaEditOrderItemFragment = MaaEditOrderItemFragment.this;
            kotlin.jvm.internal.j.a((Object) view, "it");
            maaEditOrderItemFragment.a(view);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaEditOrderItemFragment maaEditOrderItemFragment = MaaEditOrderItemFragment.this;
            kotlin.jvm.internal.j.a((Object) view, "it");
            maaEditOrderItemFragment.b(view);
        }
    }

    private final void f() {
        ArrayList arrayList = new ArrayList();
        MaaEditOrderViewModel maaEditOrderViewModel = this.f15690d;
        if (maaEditOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaEditOrderViewModel.F().a();
        MaaEditOrderViewModel maaEditOrderViewModel2 = this.f15690d;
        if (maaEditOrderViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        ArrayList<MaaItemCategory> arrayListA = maaEditOrderViewModel2.F().a();
        if (arrayListA == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) arrayListA, "viewModel.itemCategories.value!!");
        int size = arrayListA.size();
        for (int i2 = 0; i2 < size; i2++) {
            MaaEditOrderViewModel maaEditOrderViewModel3 = this.f15690d;
            if (maaEditOrderViewModel3 == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            ArrayList<MaaItemCategory> arrayListA2 = maaEditOrderViewModel3.F().a();
            if (arrayListA2 == null) {
                kotlin.jvm.internal.j.a();
            }
            arrayList.add(arrayListA2.get(i2).getDescriptionId());
        }
        this.f15688b = new m(arrayList, requireContext(), b.g.dY, arrayList);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"id/anteraja/maa/agent/view/ui/editorder/MaaEditOrderItemFragment$populateCategoryList$2", "Landroid/widget/ArrayAdapter;", BuildConfig.FLAVOR, "getView", "Landroid/view/View;", "position", BuildConfig.FLAVOR, "convertView", "parent", "Landroid/view/ViewGroup;", "isEnabled", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class m extends ArrayAdapter<String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f15705b;

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int position) {
            return position != 0;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(ArrayList arrayList, Context context, int i, List list) {
            super(context, i, list);
            this.f15705b = arrayList;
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

    private final void g() {
        new ArrayList();
        MaaEditOrderViewModel maaEditOrderViewModel = this.f15690d;
        if (maaEditOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        ArrayList<String> arrayListA = maaEditOrderViewModel.n().a();
        Context contextRequireContext = requireContext();
        int i2 = b.g.dY;
        if (arrayListA == null) {
            kotlin.jvm.internal.j.a();
        }
        this.f15689c = new n(arrayListA, contextRequireContext, i2, arrayListA, this);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\f¸\u0006\u0000"}, d2 = {"id/anteraja/maa/agent/view/ui/editorder/MaaEditOrderItemFragment$populateItemValueList$1$1", "Landroid/widget/ArrayAdapter;", BuildConfig.FLAVOR, "getView", "Landroid/view/View;", "position", BuildConfig.FLAVOR, "convertView", "parent", "Landroid/view/ViewGroup;", "isEnabled", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class n extends ArrayAdapter<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f15706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaEditOrderItemFragment f15707b;

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int i) {
            return i != 0;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(ArrayList arrayList, Context context, int i, List list, MaaEditOrderItemFragment maaEditOrderItemFragment) {
            super(context, i, list);
            this.f15706a = arrayList;
            this.f15707b = maaEditOrderItemFragment;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            kotlin.jvm.internal.j.c(viewGroup, "parent");
            View view2 = super.getView(i, view, viewGroup);
            kotlin.jvm.internal.j.a((Object) view2, "super.getView(position, convertView, parent)");
            if (view2 != null) {
                FontTextView fontTextView = (FontTextView) view2;
                if (i == 0) {
                    fontTextView.setTextColor(-7829368);
                } else {
                    fontTextView.setTextColor(-16777216);
                }
                return view2;
            }
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.common.utils.ui.FontTextView");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        id.anteraja.maa.common.utils.m.a((Activity) fVarRequireActivity, true, (CustomSpinnerDialogListener) this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(View view) {
        UiHelper uiHelper = UiHelper.f16652a;
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        uiHelper.a((Activity) fVarRequireActivity);
        View viewInflate = getLayoutInflater().inflate(b.g.bb, (ViewGroup) null);
        this.e = new PopupWindow(viewInflate, -2, -2, true);
        viewInflate.setOnTouchListener(new p());
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        PopupWindow popupWindow = this.e;
        if (popupWindow != null) {
            androidx.fragment.app.f fVarRequireActivity2 = requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity2, "requireActivity()");
            Window window = fVarRequireActivity2.getWindow();
            kotlin.jvm.internal.j.a((Object) window, "requireActivity().window");
            popupWindow.showAtLocation(window.getDecorView(), 8388659, view.getWidth(), iArr[1] + view.getHeight());
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/view/View;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "Landroid/view/MotionEvent;", "onTouch"}, k = 3, mv = {1, 1, 15})
    static final class p implements View.OnTouchListener {
        p() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow = MaaEditOrderItemFragment.this.e;
            if (popupWindow == null) {
                return true;
            }
            popupWindow.dismiss();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(View view) {
        UiHelper uiHelper = UiHelper.f16652a;
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        uiHelper.a((Activity) fVarRequireActivity);
        View viewInflate = getLayoutInflater().inflate(b.g.bc, (ViewGroup) null);
        this.e = new PopupWindow(viewInflate, -2, -2, true);
        viewInflate.setOnTouchListener(new o());
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        PopupWindow popupWindow = this.e;
        if (popupWindow != null) {
            androidx.fragment.app.f fVarRequireActivity2 = requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity2, "requireActivity()");
            Window window = fVarRequireActivity2.getWindow();
            kotlin.jvm.internal.j.a((Object) window, "requireActivity().window");
            popupWindow.showAtLocation(window.getDecorView(), 8388659, view.getWidth(), iArr[1] + view.getHeight());
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/view/View;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "Landroid/view/MotionEvent;", "onTouch"}, k = 3, mv = {1, 1, 15})
    static final class o implements View.OnTouchListener {
        o() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow = MaaEditOrderItemFragment.this.e;
            if (popupWindow == null) {
                return true;
            }
            popupWindow.dismiss();
            return true;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/editorder/MaaEditOrderItemFragment$dialogListener$1", "Lid/anteraja/maa/common/utils/CustomSpinnerDialogListener;", "onItemSelected", BuildConfig.FLAVOR, "packaging", "Lid/anteraja/maa/db/service/model/MaaPackaging;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class j implements CustomSpinnerDialogListener {
        j() {
        }

        @Override // id.anteraja.maa.common.utils.CustomSpinnerDialogListener
        public void a(MaaPackaging maaPackaging) {
            kotlin.jvm.internal.j.c(maaPackaging, "packaging");
            w<String> wVarE = MaaEditOrderItemFragment.a(MaaEditOrderItemFragment.this).E();
            Context contextA = CommonLib.f16471b.a();
            int i = b.l.bb;
            String label = maaPackaging.getLabel();
            Objects.requireNonNull(label, "null cannot be cast to non-null type java.lang.String");
            String lowerCase = label.toLowerCase();
            kotlin.jvm.internal.j.b(lowerCase, "(this as java.lang.String).toLowerCase()");
            wVarE.b(contextA.getString(i, kotlin.text.n.e(lowerCase), StringUtils.f16651a.d(maaPackaging.getPrice())));
            MaaEditOrderItemFragment.a(MaaEditOrderItemFragment.this).C().b(maaPackaging.getLabel());
            MaaEditOrderItemFragment.a(MaaEditOrderItemFragment.this).D().b(Double.valueOf(Double.parseDouble(maaPackaging.getPrice())));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/editorder/MaaEditOrderItemFragment$itemValueTextWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class l implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        l() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            if (!kotlin.jvm.internal.j.a((Object) String.valueOf(s), (Object) BuildConfig.FLAVOR)) {
                String strValueOf = String.valueOf(s);
                Regex regex = new Regex("[^A-Za-z0-9 ]");
                String str = strValueOf;
                String strA = kotlin.jvm.internal.j.a((Object) regex.a(str, BuildConfig.FLAVOR), (Object) BuildConfig.FLAVOR) ? "0" : regex.a(str, BuildConfig.FLAVOR);
                MaaEditOrderItemFragment.a(MaaEditOrderItemFragment.this).l().b(StringUtils.f16651a.d(strA));
                MaaEditOrderItemFragment.a(MaaEditOrderItemFragment.this).m().b(Double.valueOf(Double.parseDouble(strA)));
                TextInputEditText textInputEditText = MaaEditOrderItemFragment.this.a().p;
                TextInputEditText textInputEditText2 = MaaEditOrderItemFragment.this.a().p;
                kotlin.jvm.internal.j.a((Object) textInputEditText2, "binding.etValueItem");
                Editable text = textInputEditText2.getText();
                if (text == null) {
                    kotlin.jvm.internal.j.a();
                }
                textInputEditText.setSelection(text.length());
            }
            MaaEditOrderItemFragment.a(MaaEditOrderItemFragment.this).aC();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/editorder/MaaEditOrderItemFragment$dimensionTextWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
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
                Method dump skipped, instruction units count: 347
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.editorder.MaaEditOrderItemFragment.k.onTextChanged(java.lang.CharSequence, int, int, int):void");
        }
    }
}
