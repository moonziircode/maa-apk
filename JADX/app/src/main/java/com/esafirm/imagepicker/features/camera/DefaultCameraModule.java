package com.esafirm.imagepicker.features.camera;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.esafirm.imagepicker.helper.UriUtils;
import com.esafirm.imagepicker.helper.c;
import com.esafirm.imagepicker.helper.e;
import com.esafirm.imagepicker.model.ImageFactory;
import com.karumi.dexter.BuildConfig;
import java.io.File;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.esafirm.imagepicker.features.a.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\nJ\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0002J\b\u0010\u0018\u001a\u00020\u0013H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/esafirm/imagepicker/features/camera/DefaultCameraModule;", "Lcom/esafirm/imagepicker/features/camera/CameraModule;", "Ljava/io/Serializable;", "()V", "currentImagePath", BuildConfig.FLAVOR, "currentUri", "createCameraUri", "Landroid/net/Uri;", "appContext", "Landroid/content/Context;", "imageFile", "Ljava/io/File;", "getCameraIntent", "Landroid/content/Intent;", "context", "config", "Lcom/esafirm/imagepicker/features/common/BaseConfig;", "getImage", BuildConfig.FLAVOR, "intent", "imageReadyListener", "Lcom/esafirm/imagepicker/features/camera/OnImageReadyListener;", "prepareForNewIntent", "removeImage", "imagepicker_release"}, k = 1, mv = {1, 4, 0})
public final class DefaultCameraModule implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4504b;

    public Intent a(Context context, com.esafirm.imagepicker.features.c.a aVar) {
        j.d(context, "context");
        j.d(aVar, "config");
        b();
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        File fileA = c.a(aVar.q(), context);
        if (!aVar.r() || fileA == null) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        j.b(applicationContext, "appContext");
        Uri uriA = a(applicationContext, fileA);
        intent.putExtra("output", uriA);
        c.a(context, intent, uriA);
        this.f4504b = String.valueOf(uriA);
        return intent;
    }

    private final void b() {
        String str = (String) null;
        this.f4503a = str;
        this.f4504b = str;
    }

    private final Uri a(Context context, File file) {
        this.f4503a = "file:" + file.getAbsolutePath();
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", file.getName());
            contentValues.put("mime_type", "image/jpeg");
            return context.getContentResolver().insert(MediaStore.Images.Media.getContentUri("external_primary"), contentValues);
        }
        return UriUtils.f4555a.a(context, file);
    }

    public void a(Context context, Intent intent, c cVar) {
        j.d(context, "context");
        if (cVar == null) {
            throw new IllegalStateException("OnImageReadyListener must not be null".toString());
        }
        String str = this.f4503a;
        if (str == null) {
            e.a().c("currentImagePath null. This happen if you haven't call #getCameraIntent() or the activity is being recreated");
            cVar.onImageReady(null);
        } else {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                MediaScannerConnection.scanFile(context.getApplicationContext(), new String[]{uri.getPath()}, null, new a(cVar, context, uri));
            }
        }
    }

    /* JADX INFO: renamed from: com.esafirm.imagepicker.features.a.b$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "path", BuildConfig.FLAVOR, "uri", "Landroid/net/Uri;", "onScanCompleted"}, k = 3, mv = {1, 4, 0})
    static final class a implements MediaScannerConnection.OnScanCompletedListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f4506b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f4507c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Uri f4508d;

        a(c cVar, Context context, Uri uri) {
            this.f4506b = cVar;
            this.f4507c = context;
            this.f4508d = uri;
        }

        @Override // android.media.MediaScannerConnection.OnScanCompletedListener
        public final void onScanCompleted(String str, Uri uri) {
            e.a().a("File " + str + " was scanned successfully: " + uri);
            if (str == null) {
                e.a().a("This should not happen, go back to Immediate implementation");
            }
            if (uri == null) {
                e.a().a("scanFile is failed. Uri is null");
            }
            if (str == null) {
                str = DefaultCameraModule.this.f4503a;
                j.a((Object) str);
            }
            if (uri == null) {
                uri = Uri.parse(DefaultCameraModule.this.f4504b);
            }
            c cVar = this.f4506b;
            j.b(uri, "finalUri");
            cVar.onImageReady(ImageFactory.a(uri, str));
            c.a(this.f4507c, this.f4508d);
        }
    }

    public void a() {
        String str = this.f4503a;
        if (str != null) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        }
    }
}
