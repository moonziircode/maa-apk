package com.poovam.pinedittextfield;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* JADX INFO: renamed from: com.poovam.pinedittextfield.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/poovam/pinedittextfield/HighlightType;", BuildConfig.FLAVOR, "code", BuildConfig.FLAVOR, "(Ljava/lang/String;II)V", "getCode", "()I", "ALL_FIELDS", "CURRENT_FIELD", "COMPLETED_FIELDS", "NO_FIELDS", "Companion", "app_release"}, k = 1, mv = {1, 4, 2})
public enum HighlightType {
    ALL_FIELDS(0),
    CURRENT_FIELD(1),
    COMPLETED_FIELDS(2),
    NO_FIELDS(3);

    public static final a e = new a(null);
    private final int g;

    HighlightType(int i) {
        this.g = i;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getG() {
        return this.g;
    }

    /* JADX INFO: renamed from: com.poovam.pinedittextfield.a$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/poovam/pinedittextfield/HighlightType$Companion;", BuildConfig.FLAVOR, "()V", "getEnum", "Lcom/poovam/pinedittextfield/HighlightType;", "code", BuildConfig.FLAVOR, "app_release"}, k = 1, mv = {1, 4, 2})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final HighlightType a(int i) {
            for (HighlightType highlightType : HighlightType.values()) {
                if (highlightType.getG() == i) {
                    return highlightType;
                }
            }
            return HighlightType.ALL_FIELDS;
        }
    }
}
