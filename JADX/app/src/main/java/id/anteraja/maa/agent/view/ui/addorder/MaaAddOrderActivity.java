package id.anteraja.maa.agent.view.ui.addorder;

import android.app.Activity;
import android.os.Bundle;
import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.x;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.ExtInfo;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.model.MaaTaskList;
import id.anteraja.maa.agent.viewmodel.MaaCreateOrderViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomNoIconDialogListener;
import id.anteraja.maa.common.utils.m;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\tH\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u000b\u001a\u00020\tH\u0016J\u0012\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\b\u0010\u000f\u001a\u00020\tH\u0002R\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lid/anteraja/maa/agent/view/ui/addorder/MaaAddOrderActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "failedListener", "id/anteraja/maa/agent/view/ui/addorder/MaaAddOrderActivity$failedListener$1", "Lid/anteraja/maa/agent/view/ui/addorder/MaaAddOrderActivity$failedListener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaCreateOrderViewModel;", "bindViewModel", BuildConfig.FLAVOR, "initView", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "showDialogFailed", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaAddOrderActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MaaCreateOrderViewModel f14214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f14215b = new b();

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ae aeVarA = new ah(this).a(MaaCreateOrderViewModel.class);
        j.a((Object) aeVarA, "ViewModelProvider(this).…derViewModel::class.java)");
        MaaCreateOrderViewModel maaCreateOrderViewModel = (MaaCreateOrderViewModel) aeVarA;
        this.f14214a = maaCreateOrderViewModel;
        if (maaCreateOrderViewModel == null) {
            j.b("viewModel");
        }
        maaCreateOrderViewModel.b(com.d.a.a.a.a("addressBookEnabled", false));
        setContentView(b.g.l);
        a();
        b();
    }

    private final void a() {
        String bizaGroup;
        Serializable serializableExtra = getIntent().getSerializableExtra("parentTask");
        if (serializableExtra == null) {
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.MaaTaskList");
        }
        MaaTaskList maaTaskList = (MaaTaskList) serializableExtra;
        boolean zA = j.a((Object) maaTaskList.getOrderSource(), (Object) "MAA_MAA");
        String str = BuildConfig.FLAVOR;
        if (zA) {
            MaaCreateOrderViewModel maaCreateOrderViewModel = this.f14214a;
            if (maaCreateOrderViewModel == null) {
                j.b("viewModel");
            }
            String client = maaTaskList.getClient();
            ExtInfo extInfo = ((MaaTask) kotlin.collections.j.d((List) maaTaskList.getTasks())).getExtInfo();
            if (extInfo == null || (bizaGroup = extInfo.getBizaGroup()) == null) {
                bizaGroup = BuildConfig.FLAVOR;
            }
            maaCreateOrderViewModel.a(client, bizaGroup);
        }
        MaaCreateOrderViewModel maaCreateOrderViewModel2 = this.f14214a;
        if (maaCreateOrderViewModel2 == null) {
            j.b("viewModel");
        }
        maaCreateOrderViewModel2.a(((MaaTask) kotlin.collections.j.d((List) maaTaskList.getTasks())).getShipperInfo());
        MaaCreateOrderViewModel maaCreateOrderViewModel3 = this.f14214a;
        if (maaCreateOrderViewModel3 == null) {
            j.b("viewModel");
        }
        String flightNumber = ((MaaTask) kotlin.collections.j.d((List) maaTaskList.getTasks())).getFlightNumber();
        if (flightNumber != null) {
            str = flightNumber;
        }
        maaCreateOrderViewModel3.g(str);
        MaaCreateOrderViewModel maaCreateOrderViewModel4 = this.f14214a;
        if (maaCreateOrderViewModel4 == null) {
            j.b("viewModel");
        }
        maaCreateOrderViewModel4.aW();
        MaaCreateOrderViewModel maaCreateOrderViewModel5 = this.f14214a;
        if (maaCreateOrderViewModel5 == null) {
            j.b("viewModel");
        }
        maaCreateOrderViewModel5.bG();
        MaaCreateOrderViewModel maaCreateOrderViewModel6 = this.f14214a;
        if (maaCreateOrderViewModel6 == null) {
            j.b("viewModel");
        }
        maaCreateOrderViewModel6.bA();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements x<String> {
        a() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            MaaAddOrderActivity.this.c();
        }
    }

    private final void b() {
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f14214a;
        if (maaCreateOrderViewModel == null) {
            j.b("viewModel");
        }
        maaCreateOrderViewModel.h().a(this, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        MaaAddOrderActivity maaAddOrderActivity = this;
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f14214a;
        if (maaCreateOrderViewModel == null) {
            j.b("viewModel");
        }
        String strA = maaCreateOrderViewModel.h().a();
        if (strA == null) {
            strA = "Request Failed";
        }
        m.a((Activity) maaAddOrderActivity, false, (CharSequence) str, (CharSequence) strA, "Tutup", BuildConfig.FLAVOR, false, (CustomNoIconDialogListener) this.f14215b);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/addorder/MaaAddOrderActivity$failedListener$1", "Lid/anteraja/maa/common/utils/CustomNoIconDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class b implements CustomNoIconDialogListener {
        b() {
        }

        @Override // id.anteraja.maa.common.utils.CustomNoIconDialogListener
        public void a(Button button) {
            j.c(button, "button");
            if (button == Button.YES) {
                MaaAddOrderActivity.this.finish();
            }
        }
    }

    @Override // androidx.activity.b, android.app.Activity
    public void onBackPressed() {
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f14214a;
        if (maaCreateOrderViewModel == null) {
            j.b("viewModel");
        }
        maaCreateOrderViewModel.bx();
        super.onBackPressed();
    }
}
