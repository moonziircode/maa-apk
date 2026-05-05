package com.esafirm.imagepicker.features.d;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import com.esafirm.imagepicker.features.c.c;
import com.esafirm.imagepicker.model.Folder;
import com.esafirm.imagepicker.model.Image;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExecutorService f4522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f4523c = {"_id", "_display_name", "_data", "bucket_display_name"};

    public a(Context context) {
        this.f4521a = context.getApplicationContext();
    }

    public void a(boolean z, boolean z2, boolean z3, boolean z4, ArrayList<File> arrayList, c cVar) {
        b().execute(new RunnableC0114a(z, z2, z3, z4, arrayList, cVar));
    }

    public void a() {
        ExecutorService executorService = this.f4522b;
        if (executorService != null) {
            executorService.shutdown();
            this.f4522b = null;
        }
    }

    private ExecutorService b() {
        if (this.f4522b == null) {
            this.f4522b = Executors.newSingleThreadExecutor();
        }
        return this.f4522b;
    }

    /* JADX INFO: renamed from: com.esafirm.imagepicker.features.d.a$a, reason: collision with other inner class name */
    private class RunnableC0114a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f4525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f4526c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f4527d;
        private boolean e;
        private ArrayList<File> f;
        private c g;

        RunnableC0114a(boolean z, boolean z2, boolean z3, boolean z4, ArrayList<File> arrayList, c cVar) {
            this.f4525b = z;
            this.f4526c = z3;
            this.e = z4;
            this.f4527d = z2;
            this.f = arrayList;
            this.g = cVar;
        }

        private String a() {
            if (this.f4527d) {
                return "media_type=3";
            }
            if (this.f4526c) {
                return "media_type=1 OR media_type=3";
            }
            return null;
        }

        private Uri b() {
            if (this.f4527d || this.f4526c) {
                return MediaStore.Files.getContentUri("external");
            }
            return MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList<File> arrayList;
            Cursor cursorQuery = a.this.f4521a.getContentResolver().query(b(), a.this.f4523c, a(), null, "date_added");
            if (cursorQuery == null) {
                this.g.a(new NullPointerException());
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            HashMap map = this.f4525b ? new HashMap() : null;
            if (cursorQuery.moveToLast()) {
                do {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex(a.this.f4523c[2]));
                    File fileB = a.b(string);
                    if (fileB != null && (((arrayList = this.f) == null || !arrayList.contains(fileB)) && (this.e || !com.esafirm.imagepicker.helper.c.c(string)))) {
                        long j = cursorQuery.getLong(cursorQuery.getColumnIndex(a.this.f4523c[0]));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex(a.this.f4523c[1]));
                        String string3 = cursorQuery.getString(cursorQuery.getColumnIndex(a.this.f4523c[3]));
                        if (string3 == null) {
                            File parentFile = new File(string).getParentFile();
                            string3 = parentFile != null ? parentFile.getName() : "SDCARD";
                        }
                        if (string2 != null) {
                            Image image = new Image(j, string2, string);
                            arrayList2.add(image);
                            if (map != null && string3 != null) {
                                Folder folder = (Folder) map.get(string3);
                                if (folder == null) {
                                    folder = new Folder(string3);
                                    map.put(string3, folder);
                                }
                                folder.a().add(image);
                            }
                        }
                    }
                } while (cursorQuery.moveToPrevious());
            }
            cursorQuery.close();
            this.g.a(arrayList2, map != null ? new ArrayList(map.values()) : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static File b(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                return new File(str);
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
