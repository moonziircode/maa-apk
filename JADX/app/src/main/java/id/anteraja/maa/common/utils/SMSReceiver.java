package id.anteraja.maa.common.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: renamed from: id.anteraja.maa.common.utils.u, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\rB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lid/anteraja/maa/common/utils/SMSReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "otpListener", "Lid/anteraja/maa/common/utils/SMSReceiver$OTPReceiveListener;", "onReceive", BuildConfig.FLAVOR, "p0", "Landroid/content/Context;", "p1", "Landroid/content/Intent;", "setOTPListener", "otpListenerr", "OTPReceiveListener", "common_release"}, k = 1, mv = {1, 1, 15})
public final class SMSReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f16627a;

    /* JADX INFO: renamed from: id.anteraja.maa.common.utils.u$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\t"}, d2 = {"Lid/anteraja/maa/common/utils/SMSReceiver$OTPReceiveListener;", BuildConfig.FLAVOR, "onOTPReceived", BuildConfig.FLAVOR, "otp", BuildConfig.FLAVOR, "onOTPReceivedError", "error", "onOTPTimeOut", "common_release"}, k = 1, mv = {1, 1, 15})
    public interface a {
        void a(String str);

        void b(String str);

        void e();
    }

    public final void a(a aVar) {
        this.f16627a = aVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context p0, Intent p1) {
        a aVar;
        if (kotlin.jvm.internal.j.a((Object) "com.google.android.gms.auth.api.phone.SMS_RETRIEVED", (Object) (p1 != null ? p1.getAction() : null))) {
            Bundle extras = p1.getExtras();
            Object obj = extras != null ? extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS") : null;
            if (obj == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.google.android.gms.common.api.Status");
            }
            int iF = ((Status) obj).f();
            if (iF != 0) {
                if (iF == 7) {
                    a aVar2 = this.f16627a;
                    if (aVar2 != null) {
                        aVar2.b("NETWORK ERROR");
                        return;
                    }
                    return;
                }
                if (iF == 13) {
                    a aVar3 = this.f16627a;
                    if (aVar3 != null) {
                        aVar3.b("SOMETHING WENT WRONG");
                        return;
                    }
                    return;
                }
                if (iF != 15) {
                    if (iF == 17 && (aVar = this.f16627a) != null) {
                        aVar.b("API NOT CONNECTED");
                        return;
                    }
                    return;
                }
                a aVar4 = this.f16627a;
                if (aVar4 != null) {
                    aVar4.e();
                    return;
                }
                return;
            }
            Object obj2 = extras.get("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
            if (obj2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
            }
            String str = (String) obj2;
            StringBuilder sb = new StringBuilder();
            Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
            char[] charArray = str.toCharArray();
            kotlin.jvm.internal.j.b(charArray, "(this as java.lang.String).toCharArray()");
            boolean z = false;
            for (char c2 : charArray) {
                if (!Character.isDigit(c2)) {
                    if (z) {
                        break;
                    }
                } else {
                    sb.append(c2);
                    z = true;
                }
            }
            a aVar5 = this.f16627a;
            if (aVar5 != null) {
                String string = sb.toString();
                kotlin.jvm.internal.j.a((Object) string, "sb.toString()");
                aVar5.a(string);
            }
        }
    }
}
