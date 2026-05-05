package id.anteraja.maa.agent.view.ui.editorder;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.request.MaaCreateBizaTaskReqBody;
import id.anteraja.maa.agent.model.request.MaaCreateTaskRequestBody;
import id.anteraja.maa.agent.viewmodel.MaaEditOrderViewModel;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lid/anteraja/maa/agent/view/ui/editorder/MaaEditOrderActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaEditOrderViewModel;", "initView", BuildConfig.FLAVOR, "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaEditOrderActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MaaEditOrderViewModel f15675a;

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ae aeVarA = new ah(this).a(MaaEditOrderViewModel.class);
        j.a((Object) aeVarA, "ViewModelProvider(this).…derViewModel::class.java)");
        MaaEditOrderViewModel maaEditOrderViewModel = (MaaEditOrderViewModel) aeVarA;
        this.f15675a = maaEditOrderViewModel;
        if (maaEditOrderViewModel == null) {
            j.b("viewModel");
        }
        maaEditOrderViewModel.a(com.d.a.a.a.a("addressBookEnabled", false));
        setContentView(b.g.J);
        a();
    }

    private final void a() {
        if (getIntent().getBooleanExtra("MAA_MAA", false)) {
            Serializable serializableExtra = getIntent().getSerializableExtra("task");
            if (serializableExtra == null) {
                throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.request.MaaCreateBizaTaskReqBody");
            }
            MaaCreateBizaTaskReqBody maaCreateBizaTaskReqBody = (MaaCreateBizaTaskReqBody) serializableExtra;
            MaaEditOrderViewModel maaEditOrderViewModel = this.f15675a;
            if (maaEditOrderViewModel == null) {
                j.b("viewModel");
            }
            String stringExtra = getIntent().getStringExtra("clientInfo");
            if (stringExtra == null) {
                stringExtra = BuildConfig.FLAVOR;
            }
            maaEditOrderViewModel.a(maaCreateBizaTaskReqBody, stringExtra);
        } else {
            Serializable serializableExtra2 = getIntent().getSerializableExtra("task");
            if (serializableExtra2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.request.MaaCreateTaskRequestBody");
            }
            MaaCreateTaskRequestBody maaCreateTaskRequestBody = (MaaCreateTaskRequestBody) serializableExtra2;
            MaaEditOrderViewModel maaEditOrderViewModel2 = this.f15675a;
            if (maaEditOrderViewModel2 == null) {
                j.b("viewModel");
            }
            maaEditOrderViewModel2.a(maaCreateTaskRequestBody);
        }
        int intExtra = getIntent().getIntExtra("position", -1);
        MaaEditOrderViewModel maaEditOrderViewModel3 = this.f15675a;
        if (maaEditOrderViewModel3 == null) {
            j.b("viewModel");
        }
        maaEditOrderViewModel3.a(intExtra);
        MaaEditOrderViewModel maaEditOrderViewModel4 = this.f15675a;
        if (maaEditOrderViewModel4 == null) {
            j.b("viewModel");
        }
        maaEditOrderViewModel4.am();
        MaaEditOrderViewModel maaEditOrderViewModel5 = this.f15675a;
        if (maaEditOrderViewModel5 == null) {
            j.b("viewModel");
        }
        maaEditOrderViewModel5.aD();
        MaaEditOrderViewModel maaEditOrderViewModel6 = this.f15675a;
        if (maaEditOrderViewModel6 == null) {
            j.b("viewModel");
        }
        maaEditOrderViewModel6.a((Context) this);
    }

    @Override // androidx.activity.b, android.app.Activity
    public void onBackPressed() {
        MaaEditOrderViewModel maaEditOrderViewModel = this.f15675a;
        if (maaEditOrderViewModel == null) {
            j.b("viewModel");
        }
        maaEditOrderViewModel.ax();
        super.onBackPressed();
    }
}
