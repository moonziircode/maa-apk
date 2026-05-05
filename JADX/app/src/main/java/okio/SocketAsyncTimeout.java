package okio;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: b.ab, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\b\u0010\b\u001a\u00020\tH\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lokio/SocketAsyncTimeout;", "Lokio/AsyncTimeout;", "socket", "Ljava/net/Socket;", "(Ljava/net/Socket;)V", "newTimeoutException", "Ljava/io/IOException;", "cause", "timedOut", BuildConfig.FLAVOR, "okio"}, k = 1, mv = {1, 4, 0})
final class SocketAsyncTimeout extends AsyncTimeout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Socket f3393a;

    public SocketAsyncTimeout(Socket socket) {
        j.d(socket, "socket");
        this.f3393a = socket;
    }

    @Override // okio.AsyncTimeout
    protected IOException a(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // okio.AsyncTimeout
    protected void a() {
        try {
            this.f3393a.close();
        } catch (AssertionError e) {
            if (p.a(e)) {
                q.f3425a.log(Level.WARNING, "Failed to close timed out socket " + this.f3393a, (Throwable) e);
                return;
            }
            throw e;
        } catch (Exception e2) {
            q.f3425a.log(Level.WARNING, "Failed to close timed out socket " + this.f3393a, (Throwable) e2);
        }
    }
}
