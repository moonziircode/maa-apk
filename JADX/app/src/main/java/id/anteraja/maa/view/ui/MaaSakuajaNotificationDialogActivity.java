package id.anteraja.maa.view.ui;

import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.R;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.model.MaaNotificationPayload;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lid/anteraja/maa/view/ui/MaaSakuajaNotificationDialogActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/databinding/ActivityMaaSakuajaNotificationDialogBinding;", "getBinding", "()Lid/anteraja/maa/databinding/ActivityMaaSakuajaNotificationDialogBinding;", "setBinding", "(Lid/anteraja/maa/databinding/ActivityMaaSakuajaNotificationDialogBinding;)V", "initViewEvent", BuildConfig.FLAVOR, "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "app_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSakuajaNotificationDialogActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.anteraja.maa.b.c f16916a;

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, R.layout.activity_maa_sakuaja_notification_dialog);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…uaja_notification_dialog)");
        this.f16916a = (id.anteraja.maa.b.c) viewDataBindingA;
        setTitle(BuildConfig.FLAVOR);
        MaaNotificationPayload maaNotificationPayload = (MaaNotificationPayload) new com.google.gson.f().a(getIntent().getStringExtra("data"), MaaNotificationPayload.class);
        id.anteraja.maa.b.c cVar = this.f16916a;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView = cVar.f16418c;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.labelContent");
        fontTextView.setText(maaNotificationPayload.getBody());
        a();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaSakuajaNotificationDialogActivity.this.finish();
        }
    }

    public final void a() {
        id.anteraja.maa.b.c cVar = this.f16916a;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        cVar.f16419d.setOnClickListener(new a());
    }
}
