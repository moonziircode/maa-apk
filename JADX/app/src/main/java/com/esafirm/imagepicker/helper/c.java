package com.esafirm.imagepicker.helper;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.esafirm.imagepicker.model.Image;
import com.karumi.dexter.BuildConfig;
import java.io.File;
import java.io.IOException;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static boolean a(String str) {
        return str == null || str.length() == 0;
    }

    private static File b(com.esafirm.imagepicker.features.h hVar, Context context) {
        File externalStoragePublicDirectory;
        File file;
        String strA = hVar.a();
        if (hVar.b()) {
            file = new File(strA);
        } else {
            if (Build.VERSION.SDK_INT >= 29) {
                externalStoragePublicDirectory = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
            } else {
                externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
            }
            file = new File(externalStoragePublicDirectory, strA);
        }
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        e.a().a("Oops! Failed create " + strA);
        return null;
    }

    public static File a(com.esafirm.imagepicker.features.h hVar, Context context) {
        File fileB = b(hVar, context);
        if (fileB == null) {
            return null;
        }
        String str = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS", Locale.getDefault()).format(new Date());
        File file = new File(fileB, "IMG_" + str + ".jpg");
        int i = 0;
        while (file.exists()) {
            i++;
            file = new File(fileB, "IMG_" + str + "(" + i + ").jpg");
        }
        return file;
    }

    public static String b(String str) {
        return str.contains(File.separator) ? str.substring(str.lastIndexOf(File.separator) + 1) : str;
    }

    public static void a(Context context, Intent intent, Uri uri) {
        Iterator<ResolveInfo> it = context.getPackageManager().queryIntentActivities(intent, 65536).iterator();
        while (it.hasNext()) {
            context.grantUriPermission(it.next().activityInfo.packageName, uri, 3);
        }
    }

    public static void a(Context context, Uri uri) {
        context.revokeUriPermission(uri, 3);
    }

    public static boolean a(Image image) {
        return c(image.getF4495d());
    }

    public static boolean c(String str) {
        return d(str).equalsIgnoreCase("gif");
    }

    public static boolean b(Image image) {
        String mimeTypeFromExtension;
        String strD = d(image.getF4495d());
        if (TextUtils.isEmpty(strD)) {
            mimeTypeFromExtension = URLConnection.guessContentTypeFromName(image.getF4495d());
        } else {
            mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(strD);
        }
        return mimeTypeFromExtension != null && mimeTypeFromExtension.startsWith("video");
    }

    public static String b(Context context, Uri uri) throws IOException {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(context, uri);
        Long lValueOf = Long.valueOf(Long.parseLong(mediaMetadataRetriever.extractMetadata(9)));
        mediaMetadataRetriever.release();
        long jLongValue = (lValueOf.longValue() / 1000) % 60;
        long jLongValue2 = (lValueOf.longValue() / 60000) % 60;
        long jLongValue3 = (lValueOf.longValue() / 3600000) % 24;
        return jLongValue3 > 0 ? String.format("%02d:%02d:%02d", Long.valueOf(jLongValue3), Long.valueOf(jLongValue2), Long.valueOf(jLongValue)) : String.format("%02d:%02d", Long.valueOf(jLongValue2), Long.valueOf(jLongValue));
    }

    private static String d(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        return !TextUtils.isEmpty(fileExtensionFromUrl) ? fileExtensionFromUrl : str.contains(".") ? str.substring(str.lastIndexOf(".") + 1, str.length()) : BuildConfig.FLAVOR;
    }
}
