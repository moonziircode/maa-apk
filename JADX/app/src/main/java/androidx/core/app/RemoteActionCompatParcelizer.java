package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(androidx.versionedparcelable.b bVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f1849a = (IconCompat) bVar.b(remoteActionCompat.f1849a, 1);
        remoteActionCompat.f1850b = bVar.b(remoteActionCompat.f1850b, 2);
        remoteActionCompat.f1851c = bVar.b(remoteActionCompat.f1851c, 3);
        remoteActionCompat.f1852d = (PendingIntent) bVar.b(remoteActionCompat.f1852d, 4);
        remoteActionCompat.e = bVar.b(remoteActionCompat.e, 5);
        remoteActionCompat.f = bVar.b(remoteActionCompat.f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, androidx.versionedparcelable.b bVar) {
        bVar.a(false, false);
        bVar.a(remoteActionCompat.f1849a, 1);
        bVar.a(remoteActionCompat.f1850b, 2);
        bVar.a(remoteActionCompat.f1851c, 3);
        bVar.a(remoteActionCompat.f1852d, 4);
        bVar.a(remoteActionCompat.e, 5);
        bVar.a(remoteActionCompat.f, 6);
    }
}
