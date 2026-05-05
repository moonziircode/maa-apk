package id.anteraja.maa.agent.service;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import com.karumi.dexter.BuildConfig;
import d.a.a;
import id.anteraja.maa.agent.utils.MyDialogActivity;
import id.anteraja.maa.common.app.CommonLib;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import net.sqlcipher.database.SQLiteDatabase;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J \u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¨\u0006\r"}, d2 = {"Lid/anteraja/maa/agent/service/NetworkService;", "Landroid/app/Service;", "()V", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onDestroy", BuildConfig.FLAVOR, "onStartCommand", BuildConfig.FLAVOR, "flags", "startId", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class NetworkService extends Service {
    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        j.c(intent, "intent");
        throw new UnsupportedOperationException("Not yet implemented");
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        j.c(intent, "intent");
        a.a(">>>NetworkService").c("Service started.", new Object[0]);
        Bundle extras = intent.getExtras();
        Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt("errorCode")) : null;
        Bundle extras2 = intent.getExtras();
        String string = extras2 != null ? extras2.getString("errMsg") : null;
        if (numValueOf != null && numValueOf.intValue() == 401) {
            Intent intent2 = new Intent(new CommonLib().a(), (Class<?>) MyDialogActivity.class);
            intent2.setFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
            intent2.putExtra("errMsg", string);
            new CommonLib().a().startActivity(intent2);
        }
        stopService(intent);
        return 1;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        a.a(">>>NetworkService").c("Service destroyed.", new Object[0]);
    }
}
