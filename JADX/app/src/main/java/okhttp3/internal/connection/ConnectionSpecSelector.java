package okhttp3.internal.connection;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import okhttp3.ConnectionSpec;

/* JADX INFO: renamed from: okhttp3.internal.d.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\rH\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lokhttp3/internal/connection/ConnectionSpecSelector;", BuildConfig.FLAVOR, "connectionSpecs", BuildConfig.FLAVOR, "Lokhttp3/ConnectionSpec;", "(Ljava/util/List;)V", "isFallback", BuildConfig.FLAVOR, "isFallbackPossible", "nextModeIndex", BuildConfig.FLAVOR, "configureSecureSocket", "sslSocket", "Ljavax/net/ssl/SSLSocket;", "connectionFailed", "e", "Ljava/io/IOException;", "socket", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class ConnectionSpecSelector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f17844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f17845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<ConnectionSpec> f17847d;

    public ConnectionSpecSelector(List<ConnectionSpec> list) {
        j.d(list, "connectionSpecs");
        this.f17847d = list;
    }

    public final ConnectionSpec a(SSLSocket sSLSocket) throws IOException, CloneNotSupportedException {
        j.d(sSLSocket, "sslSocket");
        ConnectionSpec connectionSpec = (ConnectionSpec) null;
        int i = this.f17844a;
        int size = this.f17847d.size();
        while (true) {
            if (i >= size) {
                break;
            }
            ConnectionSpec connectionSpec2 = this.f17847d.get(i);
            if (connectionSpec2.a(sSLSocket)) {
                this.f17844a = i + 1;
                connectionSpec = connectionSpec2;
                break;
            }
            i++;
        }
        if (connectionSpec == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("Unable to find acceptable protocols. isFallback=");
            sb.append(this.f17846c);
            sb.append(',');
            sb.append(" modes=");
            sb.append(this.f17847d);
            sb.append(',');
            sb.append(" supported protocols=");
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            j.a(enabledProtocols);
            String string = Arrays.toString(enabledProtocols);
            j.b(string, "java.util.Arrays.toString(this)");
            sb.append(string);
            throw new UnknownServiceException(sb.toString());
        }
        this.f17845b = b(sSLSocket);
        connectionSpec.a(sSLSocket, this.f17846c);
        return connectionSpec;
    }

    public final boolean a(IOException iOException) {
        j.d(iOException, "e");
        this.f17846c = true;
        return (!this.f17845b || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException) || ((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException) || !(iOException instanceof SSLException)) ? false : true;
    }

    private final boolean b(SSLSocket sSLSocket) {
        int size = this.f17847d.size();
        for (int i = this.f17844a; i < size; i++) {
            if (this.f17847d.get(i).a(sSLSocket)) {
                return true;
            }
        }
        return false;
    }
}
