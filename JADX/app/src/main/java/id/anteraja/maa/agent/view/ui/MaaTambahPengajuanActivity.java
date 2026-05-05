package id.anteraja.maa.agent.view.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.dv;
import id.anteraja.maa.agent.viewmodel.MaaTambahPengajuanViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontEditText;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0004\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0011\u001a\u00020\u000fH\u0002J\"\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\u0012\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\b\u0010\u001b\u001a\u00020\u000fH\u0002J\b\u0010\u001c\u001a\u00020\u000fH\u0002R\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaTambahPengajuanActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "awbRollListener", "id/anteraja/maa/agent/view/ui/MaaTambahPengajuanActivity$awbRollListener$1", "Lid/anteraja/maa/agent/view/ui/MaaTambahPengajuanActivity$awbRollListener$1;", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaTambahPengajuanBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaTambahPengajuanBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaTambahPengajuanBinding;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaTambahPengajuanViewModel;", "bindView", BuildConfig.FLAVOR, "bindViewModel", "initView", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "proceedToAwbRollConfirmationDialog", "proceedToAwbRollSuccessDialog", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaTambahPengajuanActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static androidx.appcompat.app.c f13989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f13990c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public dv f13991a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MaaTambahPengajuanViewModel f13992d;
    private final b e = new b();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaTambahPengajuanActivity$Companion;", BuildConfig.FLAVOR, "()V", "dialog", "Landroidx/appcompat/app/AlertDialog;", "getDialog", "()Landroidx/appcompat/app/AlertDialog;", "setDialog", "(Landroidx/appcompat/app/AlertDialog;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public static final /* synthetic */ MaaTambahPengajuanViewModel a(MaaTambahPengajuanActivity maaTambahPengajuanActivity) {
        MaaTambahPengajuanViewModel maaTambahPengajuanViewModel = maaTambahPengajuanActivity.f13992d;
        if (maaTambahPengajuanViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaTambahPengajuanViewModel;
    }

    public final dv a() {
        dv dvVar = this.f13991a;
        if (dvVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return dvVar;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaTambahPengajuanViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…uanViewModel::class.java)");
        this.f13992d = (MaaTambahPengajuanViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.ar);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ity_maa_tambah_pengajuan)");
        this.f13991a = (dv) viewDataBindingA;
        b();
        c();
        d();
    }

    private final void b() {
        f13989b = UiHelper.f16652a.b(this);
        if (com.d.a.a.a.a("IS_AWB_ROLL_ENABLED", false)) {
            return;
        }
        dv dvVar = this.f13991a;
        if (dvVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RadioButton radioButton = dvVar.j;
        kotlin.jvm.internal.j.a((Object) radioButton, "binding.rbAwbRoll");
        radioButton.setVisibility(8);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaTambahPengajuanActivity.this.onBackPressed();
        }
    }

    private final void c() {
        dv dvVar = this.f13991a;
        if (dvVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dvVar.f11360c.setOnClickListener(new c());
        dv dvVar2 = this.f13991a;
        if (dvVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dvVar2.k.setOnCheckedChangeListener(new d());
        dv dvVar3 = this.f13991a;
        if (dvVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        dvVar3.f11361d.setOnClickListener(new e());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaTambahPengajuanActivity$bindView$2", "Landroid/widget/RadioGroup$OnCheckedChangeListener;", "onCheckedChanged", BuildConfig.FLAVOR, "group", "Landroid/widget/RadioGroup;", "checkedId", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class d implements RadioGroup.OnCheckedChangeListener {
        d() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup group, int checkedId) {
            if (checkedId == b.f.lz) {
                MaaTambahPengajuanActivity.a(MaaTambahPengajuanActivity.this).c().b(MaaTambahPengajuanViewModel.a.AWB_ROLL);
                return;
            }
            if (checkedId == b.f.lD) {
                MaaTambahPengajuanActivity.a(MaaTambahPengajuanActivity.this).c().b(MaaTambahPengajuanViewModel.a.TUTUP_TOKO);
            } else if (checkedId == b.f.lC) {
                MaaTambahPengajuanActivity.a(MaaTambahPengajuanActivity.this).c().b(MaaTambahPengajuanViewModel.a.PUTUS_KONTRAK);
            } else {
                MaaTambahPengajuanActivity.a(MaaTambahPengajuanActivity.this).c().b(MaaTambahPengajuanViewModel.a.BELUM_PILIH);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (MaaTambahPengajuanActivity.a(MaaTambahPengajuanActivity.this).c().a() == MaaTambahPengajuanViewModel.a.TUTUP_TOKO) {
                MaaTambahPengajuanActivity.this.startActivityForResult(new Intent(MaaTambahPengajuanActivity.this, (Class<?>) MaaTutupTokoFormActivity.class), 0);
                return;
            }
            if (MaaTambahPengajuanActivity.a(MaaTambahPengajuanActivity.this).c().a() == MaaTambahPengajuanViewModel.a.PUTUS_KONTRAK) {
                MaaTambahPengajuanActivity.this.startActivityForResult(new Intent(MaaTambahPengajuanActivity.this, (Class<?>) MaaTerminateContractActivity.class), 0);
                return;
            }
            if (MaaTambahPengajuanActivity.a(MaaTambahPengajuanActivity.this).c().a() == MaaTambahPengajuanViewModel.a.AWB_ROLL) {
                FontEditText fontEditText = MaaTambahPengajuanActivity.this.a().h;
                kotlin.jvm.internal.j.a((Object) fontEditText, "binding.etAwbRoll");
                Editable text = fontEditText.getText();
                if (!(text == null || text.length() == 0)) {
                    try {
                        FontEditText fontEditText2 = MaaTambahPengajuanActivity.this.a().h;
                        kotlin.jvm.internal.j.a((Object) fontEditText2, "binding.etAwbRoll");
                        if (Integer.parseInt(String.valueOf(fontEditText2.getText())) >= 1) {
                            MaaTambahPengajuanActivity.this.e();
                        } else {
                            MaaTambahPengajuanActivity.a(MaaTambahPengajuanActivity.this).b().b("Jumlah AWB Rolls tidak boleh kurang dari 1");
                        }
                        return;
                    } catch (Exception e) {
                        e.printStackTrace();
                        MaaTambahPengajuanActivity.a(MaaTambahPengajuanActivity.this).b().b("AWB Rolls yang dimasukan tidak valid");
                        return;
                    }
                }
                MaaTambahPengajuanActivity.a(MaaTambahPengajuanActivity.this).b().b("Jumlah AWB Rolls belum diisi");
                return;
            }
            MaaTambahPengajuanActivity.a(MaaTambahPengajuanActivity.this).b().b("Pengajuan belum dipilih");
        }
    }

    private final void d() {
        MaaTambahPengajuanViewModel maaTambahPengajuanViewModel = this.f13992d;
        if (maaTambahPengajuanViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaTambahPengajuanActivity maaTambahPengajuanActivity = this;
        maaTambahPengajuanViewModel.b().a(maaTambahPengajuanActivity, new f());
        MaaTambahPengajuanViewModel maaTambahPengajuanViewModel2 = this.f13992d;
        if (maaTambahPengajuanViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaTambahPengajuanViewModel2.c().a(maaTambahPengajuanActivity, new g());
        MaaTambahPengajuanViewModel maaTambahPengajuanViewModel3 = this.f13992d;
        if (maaTambahPengajuanViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaTambahPengajuanViewModel3.e().a(maaTambahPengajuanActivity, new h());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<String> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            if (str != null) {
                UiHelper uiHelper = UiHelper.f16652a;
                View viewD = MaaTambahPengajuanActivity.this.a().d();
                kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
                uiHelper.a(viewD, str);
                MaaTambahPengajuanActivity.a(MaaTambahPengajuanActivity.this).b().b((String) null);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/viewmodel/MaaTambahPengajuanViewModel$PengajuanTerpilih;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<MaaTambahPengajuanViewModel.a> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(MaaTambahPengajuanViewModel.a aVar) {
            if (aVar != null && aVar.equals(MaaTambahPengajuanViewModel.a.AWB_ROLL)) {
                ConstraintLayout constraintLayout = MaaTambahPengajuanActivity.this.a().e;
                kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clAwbRoll");
                constraintLayout.setVisibility(0);
            } else {
                ConstraintLayout constraintLayout2 = MaaTambahPengajuanActivity.this.a().e;
                kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clAwbRoll");
                constraintLayout2.setVisibility(8);
                MaaTambahPengajuanActivity.this.a().h.setText(BuildConfig.FLAVOR);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<Boolean> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaTambahPengajuanActivity.this.f();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        id.anteraja.maa.common.utils.m.c(this, true, (68 & 4) != 0 ? (Integer) null : null, "Apakah Anda ingin mengajukan\npermintaan ini?", (68 & 16) != 0 ? "Yes" : "Ya", (68 & 32) != 0 ? "No" : "Tidak", (68 & 64) != 0, this.e);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaTambahPengajuanActivity$awbRollListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class b implements CustomDialogListener {
        b() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (au.$EnumSwitchMapping$0[button.ordinal()] != 1) {
                return;
            }
            FontEditText fontEditText = MaaTambahPengajuanActivity.this.a().h;
            kotlin.jvm.internal.j.a((Object) fontEditText, "binding.etAwbRoll");
            MaaTambahPengajuanActivity.a(MaaTambahPengajuanActivity.this).a(Integer.parseInt(String.valueOf(fontEditText.getText())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        id.anteraja.maa.common.utils.m.c(this, false, (68 & 4) != 0 ? (Integer) null : Integer.valueOf(b.e.w), "Request Anda berhasil dibuat!", (68 & 16) != 0 ? "Yes" : "Close", (68 & 32) != 0 ? "No" : null, (68 & 64) != 0, new i());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaTambahPengajuanActivity$proceedToAwbRollSuccessDialog$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class i implements CustomDialogListener {
        i() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            MaaTambahPengajuanActivity.this.finish();
        }
    }

    @Override // androidx.fragment.app.f, androidx.activity.b, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 0 && resultCode == -1) {
            finish();
        }
        super.onActivityResult(requestCode, resultCode, data);
    }
}
