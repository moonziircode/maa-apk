package id.anteraja.maa.agent.view.ui.topedremark;

import android.os.Bundle;
import androidx.appcompat.app.d;
import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaRemarksViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\n\u001a\u00020\bH\u0016J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lid/anteraja/maa/agent/view/ui/topedremark/MaaTopedRemarkActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "taskCode", BuildConfig.FLAVOR, "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaRemarksViewModel;", "bindViewModel", BuildConfig.FLAVOR, "initView", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaTopedRemarkActivity extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MaaRemarksViewModel f16353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f16354b;

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(b.g.av);
        String stringExtra = getIntent().getStringExtra("taskCode");
        if (stringExtra == null) {
            stringExtra = BuildConfig.FLAVOR;
        }
        this.f16354b = stringExtra;
        a();
        b();
    }

    private final void a() {
        ae aeVarA = new ah(this).a(MaaRemarksViewModel.class);
        j.a((Object) aeVarA, "ViewModelProvider(this).…rksViewModel::class.java)");
        MaaRemarksViewModel maaRemarksViewModel = (MaaRemarksViewModel) aeVarA;
        this.f16353a = maaRemarksViewModel;
        if (maaRemarksViewModel == null) {
            j.b("viewModel");
        }
        w<String> wVarK = maaRemarksViewModel.k();
        String str = this.f16354b;
        if (str == null) {
            j.b("taskCode");
        }
        wVarK.b(str);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements x<Boolean> {
        a() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaTopedRemarkActivity.this.setResult(-1);
                MaaTopedRemarkActivity.this.finish();
            }
        }
    }

    private final void b() {
        MaaRemarksViewModel maaRemarksViewModel = this.f16353a;
        if (maaRemarksViewModel == null) {
            j.b("viewModel");
        }
        maaRemarksViewModel.c().a(this, new a());
    }

    @Override // androidx.activity.b, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }
}
