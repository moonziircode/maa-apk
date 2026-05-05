package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, f> f10600a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f10601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10602c;

    private f(Context context, String str) {
        this.f10601b = context;
        this.f10602c = str;
    }

    public synchronized Void a(b bVar) throws IOException {
        FileOutputStream fileOutputStreamOpenFileOutput = this.f10601b.openFileOutput(this.f10602c, 0);
        try {
            fileOutputStreamOpenFileOutput.write(bVar.toString().getBytes("UTF-8"));
        } finally {
            fileOutputStreamOpenFileOutput.close();
        }
        return null;
    }

    public synchronized b a() throws IOException {
        FileInputStream fileInputStreamOpenFileInput;
        Throwable th;
        try {
            fileInputStreamOpenFileInput = this.f10601b.openFileInput(this.f10602c);
        } catch (FileNotFoundException | JSONException unused) {
            fileInputStreamOpenFileInput = null;
        } catch (Throwable th2) {
            fileInputStreamOpenFileInput = null;
            th = th2;
        }
        try {
            int iAvailable = fileInputStreamOpenFileInput.available();
            byte[] bArr = new byte[iAvailable];
            fileInputStreamOpenFileInput.read(bArr, 0, iAvailable);
            b bVarA = b.a(new JSONObject(new String(bArr, "UTF-8")));
            if (fileInputStreamOpenFileInput != null) {
                fileInputStreamOpenFileInput.close();
            }
            return bVarA;
        } catch (FileNotFoundException | JSONException unused2) {
            if (fileInputStreamOpenFileInput != null) {
                fileInputStreamOpenFileInput.close();
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            if (fileInputStreamOpenFileInput != null) {
                fileInputStreamOpenFileInput.close();
            }
            throw th;
        }
    }

    public synchronized Void b() {
        this.f10601b.deleteFile(this.f10602c);
        return null;
    }

    public static synchronized f a(Context context, String str) {
        Map<String, f> map;
        map = f10600a;
        if (!map.containsKey(str)) {
            map.put(str, new f(context, str));
        }
        return map.get(str);
    }

    String c() {
        return this.f10602c;
    }
}
