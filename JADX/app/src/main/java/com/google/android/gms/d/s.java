package com.google.android.gms.d;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Messenger f5297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f5298b;

    s(IBinder iBinder) throws RemoteException {
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if ("android.os.IMessenger".equals(interfaceDescriptor)) {
            this.f5297a = new Messenger(iBinder);
            this.f5298b = null;
        } else if ("com.google.android.gms.iid.IMessengerCompat".equals(interfaceDescriptor)) {
            this.f5298b = new e(iBinder);
            this.f5297a = null;
        } else {
            String strValueOf = String.valueOf(interfaceDescriptor);
            Log.w("MessengerIpcClient", strValueOf.length() != 0 ? "Invalid interface descriptor: ".concat(strValueOf) : new String("Invalid interface descriptor: "));
            throw new RemoteException();
        }
    }

    final void a(Message message) throws RemoteException {
        Messenger messenger = this.f5297a;
        if (messenger != null) {
            messenger.send(message);
            return;
        }
        e eVar = this.f5298b;
        if (eVar != null) {
            eVar.a(message);
            return;
        }
        throw new IllegalStateException("Both messengers are null");
    }
}
