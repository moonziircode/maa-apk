package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.dn;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.view.adapter.MaaViewPagerAdapter;
import id.anteraja.maa.agent.viewmodel.MaaSerahInfoViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.CustomReprintDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.printer.BluetoothPrinterExecuteActivity;
import id.anteraja.printer.MaaPrintState;
import id.anteraja.printer.OnPrintingListener;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000]\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u001c\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020'H\u0002J\b\u0010)\u001a\u00020'H\u0002J\u0010\u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020,H\u0016J\u0012\u0010-\u001a\u00020'2\b\u0010.\u001a\u0004\u0018\u00010/H\u0014J\b\u00100\u001a\u00020'H\u0014J\b\u00101\u001a\u00020'H\u0014J\b\u00102\u001a\u00020'H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0010\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u00020!X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u00063"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaSerahInfoActivity;", "Lid/anteraja/printer/BluetoothPrinterExecuteActivity;", "Lid/anteraja/printer/OnPrintingListener;", "()V", "adapterMaa", "Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;", "getAdapterMaa", "()Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;", "setAdapterMaa", "(Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;)V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaSerahInfoBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaSerahInfoBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaSerahInfoBinding;)V", "bluetoothAdapter", "Landroid/bluetooth/BluetoothAdapter;", "kotlin.jvm.PlatformType", "getBluetoothAdapter", "()Landroid/bluetooth/BluetoothAdapter;", "dialog", "Landroidx/appcompat/app/AlertDialog;", "getDialog", "()Landroidx/appcompat/app/AlertDialog;", "setDialog", "(Landroidx/appcompat/app/AlertDialog;)V", "dialogReprintListener", "id/anteraja/maa/agent/view/ui/MaaSerahInfoActivity$dialogReprintListener$1", "Lid/anteraja/maa/agent/view/ui/MaaSerahInfoActivity$dialogReprintListener$1;", "serah", "Lid/anteraja/maa/agent/model/MaaTask;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaSerahInfoViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaSerahInfoViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaSerahInfoViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "isPrinting", "state", "Lid/anteraja/printer/MaaPrintState;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onResume", "selectTab", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSerahInfoActivity extends BluetoothPrinterExecuteActivity implements OnPrintingListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaViewPagerAdapter f13917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public dn f13918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MaaSerahInfoViewModel f13919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.appcompat.app.c f13920d;
    private MaaTask g;
    private final BluetoothAdapter e = BluetoothAdapter.getDefaultAdapter();
    private final f h = new f();

    public final dn a() {
        dn dnVar = this.f13918b;
        if (dnVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return dnVar;
    }

    public final MaaSerahInfoViewModel b() {
        MaaSerahInfoViewModel maaSerahInfoViewModel = this.f13919c;
        if (maaSerahInfoViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaSerahInfoViewModel;
    }

    public final androidx.appcompat.app.c c() {
        androidx.appcompat.app.c cVar = this.f13920d;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("dialog");
        }
        return cVar;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final BluetoothAdapter getE() {
        return this.e;
    }

    @Override // id.anteraja.printer.OnPrintingListener
    public void a(MaaPrintState maaPrintState) {
        kotlin.jvm.internal.j.c(maaPrintState, "state");
        if (maaPrintState == MaaPrintState.PRINTING) {
            Log.d(">> PRINTING", "Print state TRUE");
            return;
        }
        Log.d(">> PRINTING", "Print state FALSE");
        androidx.appcompat.app.c cVar = this.f13920d;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("dialog");
        }
        cVar.dismiss();
        if (maaPrintState == MaaPrintState.FAILED) {
            id.anteraja.maa.common.utils.m.b(this, false, (32 & 4) != 0 ? (Integer) null : 0, "Print Gagal", (32 & 16) != 0 ? "Yes" : "Tutup", (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, null);
        } else {
            id.anteraja.maa.common.utils.m.b(this, false, (32 & 4) != 0 ? (Integer) null : 0, "Print AWB Berhasil", (32 & 16) != 0 ? "Yes" : "Tutup", (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, null);
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        MaaSerahInfoActivity maaSerahInfoActivity = this;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(maaSerahInfoActivity, b.g.an, (androidx.databinding.d) null);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ity_maa_serah_info, null)");
        this.f13918b = (dn) viewDataBindingA;
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaSerahInfoViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…nfoViewModel::class.java)");
        this.f13919c = (MaaSerahInfoViewModel) aeVarA;
        this.f13920d = UiHelper.f16652a.b(maaSerahInfoActivity, "Mohon Tunggu,", "Sedang Proses Printing");
        e();
        g();
        h();
    }

    private final void e() {
        Intent intent = getIntent();
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("serah") : null;
        if (serializableExtra == null) {
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.MaaTask");
        }
        this.g = (MaaTask) serializableExtra;
        dn dnVar = this.f13918b;
        if (dnVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView = dnVar.i;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvStatus");
        fontTextView.setText("Menunggu Anteraja");
        MaaSerahInfoViewModel maaSerahInfoViewModel = this.f13919c;
        if (maaSerahInfoViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaTask maaTask = this.g;
        if (maaTask == null) {
            kotlin.jvm.internal.j.b("serah");
        }
        maaSerahInfoViewModel.a(maaTask);
        MaaSerahSenderFragment maaSerahSenderFragment = new MaaSerahSenderFragment();
        MaaSerahRecipientFragment maaSerahRecipientFragment = new MaaSerahRecipientFragment();
        androidx.fragment.app.n supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.a((Object) supportFragmentManager, "supportFragmentManager");
        MaaViewPagerAdapter maaViewPagerAdapter = new MaaViewPagerAdapter(supportFragmentManager);
        this.f13917a = maaViewPagerAdapter;
        if (maaViewPagerAdapter == null) {
            kotlin.jvm.internal.j.b("adapterMaa");
        }
        String string = getString(b.l.aZ);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_label_pengirim)");
        maaViewPagerAdapter.a(maaSerahSenderFragment, string);
        MaaViewPagerAdapter maaViewPagerAdapter2 = this.f13917a;
        if (maaViewPagerAdapter2 == null) {
            kotlin.jvm.internal.j.b("adapterMaa");
        }
        String string2 = getString(b.l.aY);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_label_penerima)");
        maaViewPagerAdapter2.a(maaSerahRecipientFragment, string2);
        dn dnVar2 = this.f13918b;
        if (dnVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ViewPager viewPager = dnVar2.j;
        viewPager.setOffscreenPageLimit(2);
        MaaViewPagerAdapter maaViewPagerAdapter3 = this.f13917a;
        if (maaViewPagerAdapter3 == null) {
            kotlin.jvm.internal.j.b("adapterMaa");
        }
        viewPager.setAdapter(maaViewPagerAdapter3);
        dn dnVar3 = this.f13918b;
        if (dnVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TabLayout tabLayout = dnVar3.g;
        dn dnVar4 = this.f13918b;
        if (dnVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        tabLayout.setupWithViewPager(dnVar4.j);
        i();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaSerahInfoActivity.this.onBackPressed();
        }
    }

    private final void g() {
        dn dnVar = this.f13918b;
        if (dnVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dnVar.f11343c.setOnClickListener(new a());
        dn dnVar2 = this.f13918b;
        if (dnVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dnVar2.f11344d.setOnClickListener(new b());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (MaaSerahInfoActivity.this.getE() == null || MaaSerahInfoActivity.this.getE().isEnabled()) {
                if (MaaSerahInfoActivity.this.f()) {
                    MaaSerahInfoActivity.this.b().n();
                }
            } else {
                MaaSerahInfoActivity.this.startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 1010);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements androidx.lifecycle.x<String> {
        c() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            MaaSerahInfoActivity.this.c().dismiss();
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaSerahInfoActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            uiHelper.a(viewD, str);
        }
    }

    private final void h() {
        MaaSerahInfoViewModel maaSerahInfoViewModel = this.f13919c;
        if (maaSerahInfoViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaSerahInfoActivity maaSerahInfoActivity = this;
        maaSerahInfoViewModel.g().a(maaSerahInfoActivity, new c());
        MaaSerahInfoViewModel maaSerahInfoViewModel2 = this.f13919c;
        if (maaSerahInfoViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSerahInfoViewModel2.h().a(maaSerahInfoActivity, new d());
        MaaSerahInfoViewModel maaSerahInfoViewModel3 = this.f13919c;
        if (maaSerahInfoViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSerahInfoViewModel3.i().a(maaSerahInfoActivity, new e());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements androidx.lifecycle.x<Boolean> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaSerahInfoActivity maaSerahInfoActivity = MaaSerahInfoActivity.this;
                String string = CommonLib.f16471b.a().getString(b.l.ay);
                kotlin.jvm.internal.j.a((Object) string, "CommonLib.mContext.getSt…ing.maa_label_cetak_lagi)");
                String string2 = CommonLib.f16471b.a().getString(b.l.az);
                kotlin.jvm.internal.j.a((Object) string2, "CommonLib.mContext.getSt…maa_label_cetak_sekarang)");
                id.anteraja.maa.common.utils.m.a((Activity) maaSerahInfoActivity, true, string, string2, (CustomReprintDialogListener) MaaSerahInfoActivity.this.h);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<Boolean> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (!bool.booleanValue() || MaaSerahInfoActivity.this.c().isShowing()) {
                return;
            }
            MaaSerahInfoActivity.this.c().show();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaSerahInfoActivity$dialogReprintListener$1", "Lid/anteraja/maa/common/utils/CustomReprintDialogListener;", "onButtonReprintClicked", BuildConfig.FLAVOR, "isAwbChecked", BuildConfig.FLAVOR, "isResihecked", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class f implements CustomReprintDialogListener {
        f() {
        }

        @Override // id.anteraja.maa.common.utils.CustomReprintDialogListener
        public void a(boolean z, boolean z2) throws UnsupportedEncodingException {
            MaaSerahInfoActivity.this.b().a(z, z2);
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
        MaaSerahInfoViewModel maaSerahInfoViewModel = this.f13919c;
        if (maaSerahInfoViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSerahInfoViewModel.a((OnPrintingListener) this);
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onPause() {
        super.onPause();
        MaaSerahInfoViewModel maaSerahInfoViewModel = this.f13919c;
        if (maaSerahInfoViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSerahInfoViewModel.o();
    }

    private final void i() {
        dn dnVar = this.f13918b;
        if (dnVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TabLayout.f fVarA = dnVar.g.a(0);
        dn dnVar2 = this.f13918b;
        if (dnVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        TabLayout tabLayout = dnVar2.g;
        kotlin.jvm.internal.j.a((Object) tabLayout, "binding.tlInfo");
        tabLayout.setTabGravity(0);
        if (fVarA == null) {
            kotlin.jvm.internal.j.a();
        }
        fVarA.f();
    }
}
