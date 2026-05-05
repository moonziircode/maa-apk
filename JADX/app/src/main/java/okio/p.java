package okio;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"okio/Okio__JvmOkioKt", "okio/Okio__OkioKt"}, k = 4, mv = {1, 4, 0})
public final class p {
    public static final Sink a() {
        return r.a();
    }

    public static final Sink a(File file) throws FileNotFoundException {
        return q.a(file);
    }

    public static final Sink a(File file, boolean z) throws FileNotFoundException {
        return q.a(file, z);
    }

    public static final Sink a(OutputStream outputStream) {
        return q.a(outputStream);
    }

    public static final Sink a(Socket socket) throws IOException {
        return q.a(socket);
    }

    public static final Source a(InputStream inputStream) {
        return q.a(inputStream);
    }

    public static final BufferedSink a(Sink sink) {
        return r.a(sink);
    }

    public static final BufferedSource a(Source source) {
        return r.a(source);
    }

    public static final boolean a(AssertionError assertionError) {
        return q.a(assertionError);
    }

    public static final Source b(File file) throws FileNotFoundException {
        return q.b(file);
    }

    public static final Source b(Socket socket) throws IOException {
        return q.b(socket);
    }
}
