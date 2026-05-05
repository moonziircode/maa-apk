package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.view.adapter.MaaViewPagerAdapter;
import id.anteraja.maa.agent.view.ui.topedremark.MaaTopedRemarkActivity;
import id.anteraja.maa.agent.viewmodel.MaaDropoffViewAndEditViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.CustomReprintDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.printer.BluetoothPrinterExecuteActivity;
import id.anteraja.printer.MaaPrintState;
import id.anteraja.printer.OnPrintingListener;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0081\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0003\u001c\u001f'\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u00105\u001a\u000206H\u0002J\b\u00107\u001a\u000206H\u0002J\b\u00108\u001a\u000206H\u0002J\b\u00109\u001a\u000206H\u0002J\u0010\u0010:\u001a\u0002062\u0006\u0010;\u001a\u00020<H\u0016J\"\u0010=\u001a\u0002062\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020?2\b\u0010A\u001a\u0004\u0018\u00010BH\u0014J\u0012\u0010C\u001a\u0002062\b\u0010D\u001a\u0004\u0018\u00010EH\u0014J\b\u0010F\u001a\u000206H\u0014J\b\u0010G\u001a\u000206H\u0014J\b\u0010H\u001a\u000206H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0010\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001dR\u0010\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010 R\u001a\u0010!\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010#\"\u0004\b$\u0010%R\u0010\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0004\n\u0002\u0010(R\u001a\u0010)\u001a\u00020*X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u0010/\u001a\u000200X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u0006I"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaDropoffCetakAwbTopedActivity;", "Lid/anteraja/printer/BluetoothPrinterExecuteActivity;", "Lid/anteraja/printer/OnPrintingListener;", "()V", "adapterMaa", "Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;", "getAdapterMaa", "()Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;", "setAdapterMaa", "(Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;)V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaDropoffCetakAwbTopedBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaDropoffCetakAwbTopedBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaDropoffCetakAwbTopedBinding;)V", "bluetoothAdapter", "Landroid/bluetooth/BluetoothAdapter;", "kotlin.jvm.PlatformType", "getBluetoothAdapter", "()Landroid/bluetooth/BluetoothAdapter;", "dialog", "Landroidx/appcompat/app/AlertDialog;", "getDialog", "()Landroidx/appcompat/app/AlertDialog;", "setDialog", "(Landroidx/appcompat/app/AlertDialog;)V", "dialogListener", "id/anteraja/maa/agent/view/ui/MaaDropoffCetakAwbTopedActivity$dialogListener$1", "Lid/anteraja/maa/agent/view/ui/MaaDropoffCetakAwbTopedActivity$dialogListener$1;", "dialogPrintListener", "id/anteraja/maa/agent/view/ui/MaaDropoffCetakAwbTopedActivity$dialogPrintListener$1", "Lid/anteraja/maa/agent/view/ui/MaaDropoffCetakAwbTopedActivity$dialogPrintListener$1;", "isInit", BuildConfig.FLAVOR, "()Z", "setInit", "(Z)V", "listener", "id/anteraja/maa/agent/view/ui/MaaDropoffCetakAwbTopedActivity$listener$1", "Lid/anteraja/maa/agent/view/ui/MaaDropoffCetakAwbTopedActivity$listener$1;", "task", "Lid/anteraja/maa/agent/model/MaaTask;", "getTask", "()Lid/anteraja/maa/agent/model/MaaTask;", "setTask", "(Lid/anteraja/maa/agent/model/MaaTask;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaDropoffViewAndEditViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaDropoffViewAndEditViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaDropoffViewAndEditViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "createCustomDialog", "initView", "isPrinting", "state", "Lid/anteraja/printer/MaaPrintState;", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onResume", "selectTab", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDropoffCetakAwbTopedActivity extends BluetoothPrinterExecuteActivity implements OnPrintingListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaViewPagerAdapter f13514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public id.anteraja.maa.agent.b.ba f13515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MaaDropoffViewAndEditViewModel f13516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MaaTask f13517d;
    public androidx.appcompat.app.c e;
    private boolean g = true;
    private final BluetoothAdapter h = BluetoothAdapter.getDefaultAdapter();
    private final j i = new j();
    private final h j = new h();
    private final i k = new i();

    public final id.anteraja.maa.agent.b.ba a() {
        id.anteraja.maa.agent.b.ba baVar = this.f13515b;
        if (baVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return baVar;
    }

    public final MaaDropoffViewAndEditViewModel b() {
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f13516c;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaDropoffViewAndEditViewModel;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getG() {
        return this.g;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final BluetoothAdapter getH() {
        return this.h;
    }

    public final androidx.appcompat.app.c e() {
        androidx.appcompat.app.c cVar = this.e;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("dialog");
        }
        return cVar;
    }

    @Override // id.anteraja.printer.OnPrintingListener
    public void a(MaaPrintState maaPrintState) {
        kotlin.jvm.internal.j.c(maaPrintState, "state");
        if (maaPrintState == MaaPrintState.PRINTING) {
            d.a.a.a(">> PRINTING").a("Print state TRUE", new Object[0]);
            return;
        }
        d.a.a.a(">> PRINTING").a("Print state FALSE", new Object[0]);
        androidx.appcompat.app.c cVar = this.e;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("dialog");
        }
        cVar.dismiss();
        if (maaPrintState == MaaPrintState.FAILED) {
            id.anteraja.maa.common.utils.m.b(this, false, (32 & 4) != 0 ? (Integer) null : 0, "Print Gagal", (32 & 16) != 0 ? "Yes" : "Scan Sekarang", (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, this.j);
        } else {
            id.anteraja.maa.common.utils.m.b(this, false, (32 & 4) != 0 ? (Integer) null : 0, "Print AWB Berhasil", (32 & 16) != 0 ? "Yes" : "Scan Sekarang", (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, this.j);
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        MaaDropoffCetakAwbTopedActivity maaDropoffCetakAwbTopedActivity = this;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(maaDropoffCetakAwbTopedActivity, b.g.F);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…_dropoff_cetak_awb_toped)");
        this.f13515b = (id.anteraja.maa.agent.b.ba) viewDataBindingA;
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaDropoffViewAndEditViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ditViewModel::class.java)");
        this.f13516c = (MaaDropoffViewAndEditViewModel) aeVarA;
        Serializable serializableExtra = getIntent().getSerializableExtra("task");
        if (serializableExtra == null) {
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.MaaTask");
        }
        this.f13517d = (MaaTask) serializableExtra;
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f13516c;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaTask maaTask = this.f13517d;
        if (maaTask == null) {
            kotlin.jvm.internal.j.b("task");
        }
        maaDropoffViewAndEditViewModel.b(maaTask);
        id.anteraja.maa.agent.b.ba baVar = this.f13515b;
        if (baVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel2 = this.f13516c;
        if (maaDropoffViewAndEditViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        baVar.a(maaDropoffViewAndEditViewModel2);
        id.anteraja.maa.agent.b.ba baVar2 = this.f13515b;
        if (baVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        baVar2.a((androidx.lifecycle.p) this);
        this.e = UiHelper.f16652a.b(maaDropoffCetakAwbTopedActivity, "Mohon Tunggu,", "Sedang Proses Printing");
        g();
        h();
        i();
    }

    private final void g() {
        MaaShipperDropoffCetakAwbTopedFragment maaShipperDropoffCetakAwbTopedFragment = new MaaShipperDropoffCetakAwbTopedFragment();
        MaaRecipientDropoffCetakAwbTopedFragment maaRecipientDropoffCetakAwbTopedFragment = new MaaRecipientDropoffCetakAwbTopedFragment();
        androidx.fragment.app.n supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.a((Object) supportFragmentManager, "supportFragmentManager");
        MaaViewPagerAdapter maaViewPagerAdapter = new MaaViewPagerAdapter(supportFragmentManager);
        this.f13514a = maaViewPagerAdapter;
        if (maaViewPagerAdapter == null) {
            kotlin.jvm.internal.j.b("adapterMaa");
        }
        String string = getString(b.l.aZ);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_label_pengirim)");
        maaViewPagerAdapter.a(maaShipperDropoffCetakAwbTopedFragment, string);
        MaaViewPagerAdapter maaViewPagerAdapter2 = this.f13514a;
        if (maaViewPagerAdapter2 == null) {
            kotlin.jvm.internal.j.b("adapterMaa");
        }
        String string2 = getString(b.l.aY);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_label_penerima)");
        maaViewPagerAdapter2.a(maaRecipientDropoffCetakAwbTopedFragment, string2);
        id.anteraja.maa.agent.b.ba baVar = this.f13515b;
        if (baVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ViewPager viewPager = baVar.o;
        viewPager.setOffscreenPageLimit(2);
        MaaViewPagerAdapter maaViewPagerAdapter3 = this.f13514a;
        if (maaViewPagerAdapter3 == null) {
            kotlin.jvm.internal.j.b("adapterMaa");
        }
        viewPager.setAdapter(maaViewPagerAdapter3);
        id.anteraja.maa.agent.b.ba baVar2 = this.f13515b;
        if (baVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TabLayout tabLayout = baVar2.j;
        id.anteraja.maa.agent.b.ba baVar3 = this.f13515b;
        if (baVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        tabLayout.setupWithViewPager(baVar3.o);
        k();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDropoffCetakAwbTopedActivity$bindViewEvent$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", BuildConfig.FLAVOR, "state", BuildConfig.FLAVOR, "onPageScrolled", "position", "positionOffset", BuildConfig.FLAVOR, "positionOffsetPixels", "onPageSelected", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a implements ViewPager.f {
        @Override // androidx.viewpager.widget.ViewPager.f
        public void a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.f
        public void b(int i) {
        }

        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.f
        public void a(int i) {
            if (MaaDropoffCetakAwbTopedActivity.this.getG()) {
                return;
            }
            if (i == 0) {
                MaaDropoffCetakAwbTopedActivity.this.b().s().b(0);
                MaaDropoffCetakAwbTopedActivity.this.b().z().b(8);
            } else {
                MaaDropoffCetakAwbTopedActivity.this.b().s().b(8);
                MaaDropoffCetakAwbTopedActivity.this.b().z().b(0);
            }
        }
    }

    private final void h() {
        id.anteraja.maa.agent.b.ba baVar = this.f13515b;
        if (baVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        baVar.o.a(new a());
        id.anteraja.maa.agent.b.ba baVar2 = this.f13515b;
        if (baVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        baVar2.f11257c.setOnClickListener(new b());
        id.anteraja.maa.agent.b.ba baVar3 = this.f13515b;
        if (baVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        baVar3.e.setOnClickListener(new c());
        id.anteraja.maa.agent.b.ba baVar4 = this.f13515b;
        if (baVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        baVar4.f11258d.setOnClickListener(new d());
        id.anteraja.maa.agent.b.ba baVar5 = this.f13515b;
        if (baVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        baVar5.f.setOnClickListener(new e());
        this.g = false;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDropoffCetakAwbTopedActivity.this.onBackPressed();
            UiHelper.f16652a.a((Activity) MaaDropoffCetakAwbTopedActivity.this);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UiHelper.f16652a.a((Activity) MaaDropoffCetakAwbTopedActivity.this);
            Intent intentC = id.anteraja.maa.common.utils.w.c(MaaDropoffCetakAwbTopedActivity.this, MaaTopedRemarkActivity.class);
            intentC.putExtra("taskCode", MaaDropoffCetakAwbTopedActivity.this.b().an().getTaskCode());
            MaaDropoffCetakAwbTopedActivity.this.startActivityForResult(intentC, 1011);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (MaaDropoffCetakAwbTopedActivity.this.b().ap() && MaaDropoffCetakAwbTopedActivity.this.b().at()) {
                BluetoothAdapter h = MaaDropoffCetakAwbTopedActivity.this.getH();
                kotlin.jvm.internal.j.a((Object) h, "bluetoothAdapter");
                if (h.isEnabled()) {
                    if (MaaDropoffCetakAwbTopedActivity.this.f()) {
                        MaaDropoffCetakAwbTopedActivity maaDropoffCetakAwbTopedActivity = MaaDropoffCetakAwbTopedActivity.this;
                        String string = CommonLib.f16471b.a().getString(b.l.ax);
                        kotlin.jvm.internal.j.a((Object) string, "CommonLib.mContext.getSt…R.string.maa_label_cetak)");
                        id.anteraja.maa.common.utils.m.a((Activity) maaDropoffCetakAwbTopedActivity, true, BuildConfig.FLAVOR, string, (CustomReprintDialogListener) MaaDropoffCetakAwbTopedActivity.this.k);
                    }
                } else {
                    MaaDropoffCetakAwbTopedActivity.this.startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 1010);
                    return;
                }
            }
            UiHelper.f16652a.a((Activity) MaaDropoffCetakAwbTopedActivity.this);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (MaaDropoffCetakAwbTopedActivity.this.b().ap() && MaaDropoffCetakAwbTopedActivity.this.b().at()) {
                MaaDropoffCetakAwbTopedActivity.this.b().ay();
            }
            UiHelper.f16652a.a((Activity) MaaDropoffCetakAwbTopedActivity.this);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<String> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            MaaDropoffCetakAwbTopedActivity.this.e().dismiss();
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaDropoffCetakAwbTopedActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            uiHelper.a(viewD, str);
        }
    }

    private final void i() {
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f13516c;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaDropoffCetakAwbTopedActivity maaDropoffCetakAwbTopedActivity = this;
        maaDropoffViewAndEditViewModel.ag().a(maaDropoffCetakAwbTopedActivity, new f());
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel2 = this.f13516c;
        if (maaDropoffViewAndEditViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel2.ae().a(maaDropoffCetakAwbTopedActivity, new g());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<Boolean> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                new Handler().postDelayed(new Runnable() { // from class: id.anteraja.maa.agent.view.ui.MaaDropoffCetakAwbTopedActivity.g.1
                    @Override // java.lang.Runnable
                    public final void run() throws UnsupportedEncodingException {
                        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModelB = MaaDropoffCetakAwbTopedActivity.this.b();
                        Boolean boolA = MaaDropoffCetakAwbTopedActivity.this.b().m().a();
                        if (boolA == null) {
                            boolA = true;
                        }
                        boolean zBooleanValue = boolA.booleanValue();
                        Boolean boolA2 = MaaDropoffCetakAwbTopedActivity.this.b().n().a();
                        if (boolA2 == null) {
                            boolA2 = false;
                        }
                        maaDropoffViewAndEditViewModelB.a(zBooleanValue, boolA2.booleanValue());
                    }
                }, 1000L);
            }
        }
    }

    private final void j() {
        Integer numValueOf = Integer.valueOf(b.e.v);
        String string = getString(b.l.bD);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_msg_dropoff_success)");
        String string2 = getString(b.l.D);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_button_close)");
        id.anteraja.maa.common.utils.m.b(this, false, (32 & 4) != 0 ? (Integer) null : numValueOf, string, (32 & 16) != 0 ? "Yes" : string2, (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, this.i);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDropoffCetakAwbTopedActivity$listener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class j implements CustomDialogListener {
        j() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                MaaDropoffCetakAwbTopedActivity.this.finish();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDropoffCetakAwbTopedActivity$dialogListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class h implements CustomDialogListener {
        h() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                Intent intentC = id.anteraja.maa.common.utils.w.c(MaaDropoffCetakAwbTopedActivity.this, MaaRevampDropoffScanActivity.class);
                intentC.putExtra("label", MaaDropoffCetakAwbTopedActivity.this.b().am());
                intentC.putExtra("task", MaaDropoffCetakAwbTopedActivity.this.b().an());
                MaaDropoffCetakAwbTopedActivity.this.startActivityForResult(intentC, 1007);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDropoffCetakAwbTopedActivity$dialogPrintListener$1", "Lid/anteraja/maa/common/utils/CustomReprintDialogListener;", "onButtonReprintClicked", BuildConfig.FLAVOR, "isAwbChecked", BuildConfig.FLAVOR, "isResihecked", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class i implements CustomReprintDialogListener {
        i() {
        }

        @Override // id.anteraja.maa.common.utils.CustomReprintDialogListener
        public void a(boolean z, boolean z2) {
            MaaDropoffCetakAwbTopedActivity.this.b().b(z, z2);
            if (!MaaDropoffCetakAwbTopedActivity.this.e().isShowing()) {
                MaaDropoffCetakAwbTopedActivity.this.e().show();
            }
            MaaDropoffCetakAwbTopedActivity.this.b().au();
        }
    }

    @Override // androidx.fragment.app.f, androidx.activity.b, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 1007) {
            j();
        } else if (resultCode == -1 && requestCode == 1011) {
            UiHelper.f16652a.a((Activity) this);
            finish();
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f13516c;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel.a((OnPrintingListener) this);
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onPause() {
        super.onPause();
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f13516c;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel.az();
    }

    private final void k() {
        id.anteraja.maa.agent.b.ba baVar = this.f13515b;
        if (baVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TabLayout.f fVarA = baVar.j.a(0);
        id.anteraja.maa.agent.b.ba baVar2 = this.f13515b;
        if (baVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TabLayout tabLayout = baVar2.j;
        kotlin.jvm.internal.j.a((Object) tabLayout, "binding.tlInfo");
        tabLayout.setTabGravity(0);
        if (fVarA == null) {
            kotlin.jvm.internal.j.a();
        }
        fVarA.f();
    }
}
