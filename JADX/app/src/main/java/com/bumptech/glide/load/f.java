package com.bumptech.glide.load;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.d.a.w;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    private interface a {
        int a(ImageHeaderParser imageHeaderParser) throws IOException;
    }

    private interface b {
        ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) throws IOException;
    }

    public static ImageHeaderParser.ImageType a(List<ImageHeaderParser> list, final InputStream inputStream, com.bumptech.glide.load.b.a.b bVar) throws IOException {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new w(inputStream, bVar);
        }
        inputStream.mark(5242880);
        return a(list, new b() { // from class: com.bumptech.glide.load.f.1
            @Override // com.bumptech.glide.load.f.b
            public ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) throws IOException {
                try {
                    return imageHeaderParser.a(inputStream);
                } finally {
                    inputStream.reset();
                }
            }
        });
    }

    public static ImageHeaderParser.ImageType a(List<ImageHeaderParser> list, final ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        return a(list, new b() { // from class: com.bumptech.glide.load.f.2
            @Override // com.bumptech.glide.load.f.b
            public ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) throws IOException {
                return imageHeaderParser.a(byteBuffer);
            }
        });
    }

    public static ImageHeaderParser.ImageType a(List<ImageHeaderParser> list, final com.bumptech.glide.load.a.m mVar, final com.bumptech.glide.load.b.a.b bVar) throws IOException {
        return a(list, new b() { // from class: com.bumptech.glide.load.f.3
            @Override // com.bumptech.glide.load.f.b
            public ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) throws Throwable {
                w wVar;
                w wVar2 = null;
                try {
                    wVar = new w(new FileInputStream(mVar.a().getFileDescriptor()), bVar);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    ImageHeaderParser.ImageType imageTypeA = imageHeaderParser.a(wVar);
                    try {
                        wVar.close();
                    } catch (IOException unused) {
                    }
                    mVar.a();
                    return imageTypeA;
                } catch (Throwable th2) {
                    th = th2;
                    wVar2 = wVar;
                    if (wVar2 != null) {
                        try {
                            wVar2.close();
                        } catch (IOException unused2) {
                        }
                    }
                    mVar.a();
                    throw th;
                }
            }
        });
    }

    private static ImageHeaderParser.ImageType a(List<ImageHeaderParser> list, b bVar) throws IOException {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ImageHeaderParser.ImageType imageTypeA = bVar.a(list.get(i));
            if (imageTypeA != ImageHeaderParser.ImageType.UNKNOWN) {
                return imageTypeA;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    public static int b(List<ImageHeaderParser> list, final InputStream inputStream, final com.bumptech.glide.load.b.a.b bVar) throws IOException {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new w(inputStream, bVar);
        }
        inputStream.mark(5242880);
        return a(list, new a() { // from class: com.bumptech.glide.load.f.4
            @Override // com.bumptech.glide.load.f.a
            public int a(ImageHeaderParser imageHeaderParser) throws IOException {
                try {
                    return imageHeaderParser.a(inputStream, bVar);
                } finally {
                    inputStream.reset();
                }
            }
        });
    }

    public static int b(List<ImageHeaderParser> list, final com.bumptech.glide.load.a.m mVar, final com.bumptech.glide.load.b.a.b bVar) throws IOException {
        return a(list, new a() { // from class: com.bumptech.glide.load.f.5
            @Override // com.bumptech.glide.load.f.a
            public int a(ImageHeaderParser imageHeaderParser) throws Throwable {
                w wVar;
                w wVar2 = null;
                try {
                    wVar = new w(new FileInputStream(mVar.a().getFileDescriptor()), bVar);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    int iA = imageHeaderParser.a(wVar, bVar);
                    try {
                        wVar.close();
                    } catch (IOException unused) {
                    }
                    mVar.a();
                    return iA;
                } catch (Throwable th2) {
                    th = th2;
                    wVar2 = wVar;
                    if (wVar2 != null) {
                        try {
                            wVar2.close();
                        } catch (IOException unused2) {
                        }
                    }
                    mVar.a();
                    throw th;
                }
            }
        });
    }

    private static int a(List<ImageHeaderParser> list, a aVar) throws IOException {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int iA = aVar.a(list.get(i));
            if (iA != -1) {
                return iA;
            }
        }
        return -1;
    }
}
