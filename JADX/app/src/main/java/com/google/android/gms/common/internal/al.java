package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.internal.i;

/* JADX INFO: loaded from: classes.dex */
final class al implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ ak f5120a;

    private al(ak akVar) {
        this.f5120a = akVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            synchronized (this.f5120a.f5116a) {
                i.a aVar = (i.a) message.obj;
                am amVar = (am) this.f5120a.f5116a.get(aVar);
                if (amVar != null && amVar.c()) {
                    if (amVar.a()) {
                        amVar.b("GmsClientSupervisor");
                    }
                    this.f5120a.f5116a.remove(aVar);
                }
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        synchronized (this.f5120a.f5116a) {
            i.a aVar2 = (i.a) message.obj;
            am amVar2 = (am) this.f5120a.f5116a.get(aVar2);
            if (amVar2 != null && amVar2.b() == 3) {
                String strValueOf = String.valueOf(aVar2);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 47);
                sb.append("Timeout waiting for ServiceConnection callback ");
                sb.append(strValueOf);
                Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                ComponentName componentNameE = amVar2.e();
                if (componentNameE == null) {
                    componentNameE = aVar2.b();
                }
                if (componentNameE == null) {
                    componentNameE = new ComponentName((String) q.a(aVar2.a()), "unknown");
                }
                amVar2.onServiceDisconnected(componentNameE);
            }
        }
        return true;
    }
}
