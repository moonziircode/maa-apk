package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lid/anteraja/maa/agent/model/response/HttpExceptionResponse;", "Ljava/io/Serializable;", "error", "Lid/anteraja/maa/agent/model/response/ErrorInfo;", "(Lid/anteraja/maa/agent/model/response/ErrorInfo;)V", "getError", "()Lid/anteraja/maa/agent/model/response/ErrorInfo;", "component1", "copy", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", BuildConfig.FLAVOR, "toString", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class HttpExceptionResponse implements Serializable {
    private final ErrorInfo error;

    public static /* synthetic */ HttpExceptionResponse copy$default(HttpExceptionResponse httpExceptionResponse, ErrorInfo errorInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            errorInfo = httpExceptionResponse.error;
        }
        return httpExceptionResponse.copy(errorInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ErrorInfo getError() {
        return this.error;
    }

    public final HttpExceptionResponse copy(ErrorInfo error) {
        j.c(error, "error");
        return new HttpExceptionResponse(error);
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof HttpExceptionResponse) && j.a(this.error, ((HttpExceptionResponse) other).error);
        }
        return true;
    }

    public int hashCode() {
        ErrorInfo errorInfo = this.error;
        if (errorInfo != null) {
            return errorInfo.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "HttpExceptionResponse(error=" + this.error + ")";
    }

    public HttpExceptionResponse(ErrorInfo errorInfo) {
        j.c(errorInfo, "error");
        this.error = errorInfo;
    }

    public final ErrorInfo getError() {
        return this.error;
    }
}
