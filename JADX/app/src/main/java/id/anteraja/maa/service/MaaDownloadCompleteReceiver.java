package id.anteraja.maa.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import androidx.core.content.FileProvider;
import com.d.a.a.a;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.common.app.CommonLib;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.io.b;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.s;
import kotlin.text.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u001c\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u001a\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002¨\u0006\u0014"}, d2 = {"Lid/anteraja/maa/service/MaaDownloadCompleteReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "copyFile", BuildConfig.FLAVOR, "source", "Ljava/io/File;", "destPath", BuildConfig.FLAVOR, "onReceive", BuildConfig.FLAVOR, "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "writeToOutputStream", "ins", "Ljava/io/InputStream;", "os", "Ljava/io/OutputStream;", "app_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDownloadCompleteReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (Build.VERSION.SDK_INT >= 24) {
            if (a(new File(a.a("FILEPATH_DESTINATION", BuildConfig.FLAVOR)), a.a("PUBLIC_FILEPATH_DESTINATION", BuildConfig.FLAVOR))) {
                if (context == null) {
                    j.a();
                }
                StringBuilder sb = new StringBuilder();
                Context applicationContext = CommonLib.f16471b.a().getApplicationContext();
                j.a((Object) applicationContext, "CommonLib.mContext.applicationContext");
                sb.append(applicationContext.getPackageName().toString());
                sb.append(".provider");
                Uri uriA = FileProvider.a(context, sb.toString(), new File(a.a("FILEPATH_DESTINATION", BuildConfig.FLAVOR)));
                Intent intent2 = new Intent("android.intent.action.VIEW");
                intent2.setData(uriA);
                intent2.setFlags(268435459);
                a.b("IS_DOWNLOADING", false);
                context.startActivity(intent2);
                return;
            }
            return;
        }
        if (a(new File(a.a("FILEPATH_DESTINATION", BuildConfig.FLAVOR)), a.a("PUBLIC_FILEPATH_DESTINATION", BuildConfig.FLAVOR))) {
            String str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).toString() + "/";
            String strA = a.a("FILEPATH_DESTINATION", BuildConfig.FLAVOR);
            j.a((Object) strA, "Prefs.getString(\"FILEPATH_DESTINATION\", \"\")");
            Uri uri = Uri.parse("file://" + (str + n.d(strA, "/", null, 2, null)));
            j.a((Object) uri, "Uri.parse(\"file://$destination\")");
            Intent intent3 = new Intent("android.intent.action.VIEW");
            intent3.setFlags(335544320);
            intent3.setDataAndType(uri, "application/vnd.android.package-archive");
            if (context != null) {
                context.startActivity(intent3);
            }
            a.b("IS_DOWNLOADING", false);
        }
    }

    private final boolean a(File file, String str) {
        if (file.exists()) {
            File file2 = new File(str);
            try {
                FileOutputStream fileInputStream = new FileInputStream(file);
                Throwable th = (Throwable) null;
                try {
                    FileInputStream fileInputStream2 = fileInputStream;
                    fileInputStream = new FileOutputStream(file2);
                    Throwable th2 = (Throwable) null;
                    try {
                        a(fileInputStream2, fileInputStream);
                        b.a(fileInputStream, th2);
                        b.a(fileInputStream, th);
                        return true;
                    } finally {
                    }
                } finally {
                }
            } catch (IOException e) {
                d.a.a.a("TimberLog").c("Copy File Downloaded APK Exception", new Object[0]);
                e.printStackTrace();
            }
        }
        return false;
    }

    private final void a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[1024];
        s.b bVar = new s.b();
        if (inputStream != null) {
            while (true) {
                int i = inputStream.read(bArr);
                bVar.f17399a = i;
                if (i <= 0) {
                    break;
                } else {
                    outputStream.write(bArr, 0, bVar.f17399a);
                }
            }
        }
        outputStream.flush();
    }
}
