package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.Toast;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.cp;
import id.anteraja.maa.agent.model.MaaGetLabelResponse;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.printer.MaaPrinterManager;
import java.io.Serializable;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0002\u000f\u0018\u0018\u0000 *2\u00020\u0001:\u0001*B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\"\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010%H\u0014J\u0012\u0010&\u001a\u00020\u001f2\b\u0010'\u001a\u0004\u0018\u00010(H\u0014J\b\u0010)\u001a\u00020\u001fH\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0019\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006+"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaPrintAwbActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaPrintAwbBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaPrintAwbBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaPrintAwbBinding;)V", "bluetoothAdapter", "Landroid/bluetooth/BluetoothAdapter;", "kotlin.jvm.PlatformType", "getBluetoothAdapter", "()Landroid/bluetooth/BluetoothAdapter;", "dialodListener", "id/anteraja/maa/agent/view/ui/MaaPrintAwbActivity$dialodListener$1", "Lid/anteraja/maa/agent/view/ui/MaaPrintAwbActivity$dialodListener$1;", "dialog", "Landroidx/appcompat/app/AlertDialog;", "getDialog", "()Landroidx/appcompat/app/AlertDialog;", "setDialog", "(Landroidx/appcompat/app/AlertDialog;)V", "listener", "id/anteraja/maa/agent/view/ui/MaaPrintAwbActivity$listener$1", "Lid/anteraja/maa/agent/view/ui/MaaPrintAwbActivity$listener$1;", "printerManager", "Lid/anteraja/printer/MaaPrinterManager;", "getPrinterManager", "()Lid/anteraja/printer/MaaPrinterManager;", "bindViewEvent", BuildConfig.FLAVOR, "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPrintAwbActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f13738c = new a(null);
    private static MaaGetLabelResponse h;
    private static MaaTask i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.appcompat.app.c f13739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public cp f13740b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MaaPrinterManager f13741d = MaaPrinterManager.f11162a.a();
    private final BluetoothAdapter e = BluetoothAdapter.getDefaultAdapter();
    private final f f = new f();
    private final e g = new e();

    public final cp a() {
        cp cpVar = this.f13740b;
        if (cpVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return cpVar;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final MaaPrinterManager getF13741d() {
        return this.f13741d;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final BluetoothAdapter getE() {
        return this.e;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaPrintAwbActivity$Companion;", BuildConfig.FLAVOR, "()V", "label", "Lid/anteraja/maa/agent/model/MaaGetLabelResponse;", "maaTask", "Lid/anteraja/maa/agent/model/MaaTask;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Serializable serializableExtra = getIntent().getSerializableExtra("label");
        if (serializableExtra == null) {
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.MaaGetLabelResponse");
        }
        h = (MaaGetLabelResponse) serializableExtra;
        Serializable serializableExtra2 = getIntent().getSerializableExtra("maaTask");
        if (serializableExtra2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.MaaTask");
        }
        i = (MaaTask) serializableExtra2;
        MaaPrintAwbActivity maaPrintAwbActivity = this;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(maaPrintAwbActivity, b.g.ab);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…t.activity_maa_print_awb)");
        this.f13740b = (cp) viewDataBindingA;
        this.f13741d.a(this);
        this.f13739a = UiHelper.f16652a.b(maaPrintAwbActivity, "Mohon Tunggu,", "Sedang Proses Printing");
        f();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaPrintAwbActivity.this.onBackPressed();
            UiHelper.f16652a.a((Activity) MaaPrintAwbActivity.this);
        }
    }

    private final void f() {
        cp cpVar = this.f13740b;
        if (cpVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        cpVar.f11309c.setOnClickListener(new b());
        cp cpVar2 = this.f13740b;
        if (cpVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        cpVar2.f11310d.setOnClickListener(new c());
        cp cpVar3 = this.f13740b;
        if (cpVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        cpVar3.e.setOnClickListener(new d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String strB;
            Double packingPrice;
            Double insurancePrice;
            String string;
            UiHelper.f16652a.a((Activity) MaaPrintAwbActivity.this);
            BluetoothAdapter e = MaaPrintAwbActivity.this.getE();
            kotlin.jvm.internal.j.a((Object) e, "bluetoothAdapter");
            if (!e.isEnabled()) {
                MaaPrintAwbActivity.this.startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 1010);
                return;
            }
            TextInputLayout textInputLayout = MaaPrintAwbActivity.this.a().i;
            kotlin.jvm.internal.j.a((Object) textInputLayout, "binding.tilMacAddress");
            String string2 = null;
            textInputLayout.setError((CharSequence) null);
            TextInputEditText textInputEditText = MaaPrintAwbActivity.this.a().h;
            kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etMacAddress");
            Editable text = textInputEditText.getText();
            if (text != null && (string = text.toString()) != null) {
                Objects.requireNonNull(string, "null cannot be cast to non-null type kotlin.CharSequence");
                string2 = kotlin.text.n.b((CharSequence) string).toString();
            }
            String strA = id.anteraja.printer.b.a.a();
            String str = string2;
            if (!(str == null || str.length() == 0)) {
                Pair<Boolean, String> pairA = id.anteraja.printer.b.a.a(string2);
                if (pairA.a().booleanValue()) {
                    strB = pairA.b();
                } else {
                    TextInputLayout textInputLayout2 = MaaPrintAwbActivity.this.a().i;
                    kotlin.jvm.internal.j.a((Object) textInputLayout2, "binding.tilMacAddress");
                    textInputLayout2.setError("MAC address salah");
                    return;
                }
            } else {
                String str2 = strA;
                if (str2.length() > 0) {
                    strB = (String) kotlin.text.n.a((CharSequence) str2, new char[]{','}, false, 0, 6, (Object) null).get(1);
                } else {
                    TextInputLayout textInputLayout3 = MaaPrintAwbActivity.this.a().i;
                    kotlin.jvm.internal.j.a((Object) textInputLayout3, "binding.tilMacAddress");
                    textInputLayout3.setError("MAC address kosong");
                    return;
                }
            }
            MaaPrintAwbActivity.this.getF13741d().a(strB);
            MaaTask maaTask = MaaPrintAwbActivity.i;
            if (maaTask == null) {
                kotlin.jvm.internal.j.b("maaTask");
            }
            if (kotlin.jvm.internal.j.a((Object) maaTask.getOrderSource(), (Object) "CORE")) {
                MaaTask maaTask2 = MaaPrintAwbActivity.i;
                if (maaTask2 == null) {
                    kotlin.jvm.internal.j.b("maaTask");
                }
                maaTask2.getClientName();
            } else {
                MaaTask maaTask3 = MaaPrintAwbActivity.i;
                if (maaTask3 == null) {
                    kotlin.jvm.internal.j.b("maaTask");
                }
                maaTask3.getOrderSource();
            }
            MaaTask maaTask4 = MaaPrintAwbActivity.i;
            if (maaTask4 == null) {
                kotlin.jvm.internal.j.b("maaTask");
            }
            if (maaTask4.getPackingPrice() == null) {
                packingPrice = Double.valueOf(0.0d);
            } else {
                MaaTask maaTask5 = MaaPrintAwbActivity.i;
                if (maaTask5 == null) {
                    kotlin.jvm.internal.j.b("maaTask");
                }
                packingPrice = maaTask5.getPackingPrice();
            }
            MaaTask maaTask6 = MaaPrintAwbActivity.i;
            if (maaTask6 == null) {
                kotlin.jvm.internal.j.b("maaTask");
            }
            if (maaTask6.getInsurancePrice() == null) {
                insurancePrice = Double.valueOf(0.0d);
            } else {
                MaaTask maaTask7 = MaaPrintAwbActivity.i;
                if (maaTask7 == null) {
                    kotlin.jvm.internal.j.b("maaTask");
                }
                insurancePrice = maaTask7.getInsurancePrice();
            }
            MaaTask maaTask8 = MaaPrintAwbActivity.i;
            if (maaTask8 == null) {
                kotlin.jvm.internal.j.b("maaTask");
            }
            maaTask8.getDeliveryPrice();
            if (packingPrice == null) {
                kotlin.jvm.internal.j.a();
            }
            packingPrice.doubleValue();
            if (insurancePrice == null) {
                kotlin.jvm.internal.j.a();
            }
            insurancePrice.doubleValue();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Intent intentC = id.anteraja.maa.common.utils.w.c(MaaPrintAwbActivity.this, MaaDropoffScanActivity.class);
            MaaGetLabelResponse maaGetLabelResponse = MaaPrintAwbActivity.h;
            if (maaGetLabelResponse == null) {
                kotlin.jvm.internal.j.b("label");
            }
            intentC.putExtra("awb", maaGetLabelResponse.getWaybill());
            MaaPrintAwbActivity.this.startActivityForResult(intentC, 1007);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaPrintAwbActivity$listener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class f implements CustomDialogListener {
        f() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                MaaPrintAwbActivity.this.startActivity(id.anteraja.maa.common.utils.w.b(MaaPrintAwbActivity.this, MaaPrinterSettingActivity.class));
            }
        }
    }

    @Override // androidx.fragment.app.f, androidx.activity.b, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1007 && resultCode == -1) {
            setResult(-1);
            finish();
        } else if (requestCode == 1010) {
            if (resultCode == -1) {
                BluetoothAdapter bluetoothAdapter = this.e;
                kotlin.jvm.internal.j.a((Object) bluetoothAdapter, "bluetoothAdapter");
                if (bluetoothAdapter.isEnabled()) {
                    return;
                }
                Toast.makeText(this, "Bluetooth gagal diaktifkan", 0);
                return;
            }
            Toast.makeText(this, "Bluetooth gagal diaktifkan", 0);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaPrintAwbActivity$dialodListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class e implements CustomDialogListener {
        e() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            Button button2 = Button.YES;
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f13741d.a();
    }
}
