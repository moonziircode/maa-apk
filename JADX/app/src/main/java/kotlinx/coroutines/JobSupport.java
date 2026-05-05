package kotlinx.coroutines;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.b.internal.CoroutineStackFrame;
import kotlin.coroutines.b.internal.DebugMetadata;
import kotlin.coroutines.b.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.OpDescriptor;

/* JADX INFO: renamed from: kotlinx.coroutines.bu, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0001\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0017\u0018\u00002\u00020X2\u00020\u00172\u00030\u0081\u00012\u00030Å\u0001:\u0006Ô\u0001Õ\u0001Ö\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u0005H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u001dJ\u0019\u0010!\u001a\u00020\u00012\b\u0010 \u001a\u0004\u0018\u00010\rH\u0017¢\u0006\u0004\b!\u0010\"J\u001f\u0010!\u001a\u00020\u00112\u000e\u0010 \u001a\n\u0018\u00010#j\u0004\u0018\u0001`$H\u0016¢\u0006\u0004\b!\u0010%J\u0017\u0010&\u001a\u00020\u00012\b\u0010 \u001a\u0004\u0018\u00010\r¢\u0006\u0004\b&\u0010\"J\u0019\u0010)\u001a\u00020\u00012\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b*\u0010+J\u001b\u0010,\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\b.\u0010\"J\u000f\u00100\u001a\u00020/H\u0014¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b2\u0010\"J!\u00105\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b5\u00106J)\u0010;\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u0002072\u0006\u00109\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010=\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b=\u0010>J(\u0010C\u001a\u00020@2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010/2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\rH\u0080\b¢\u0006\u0004\bA\u0010BJ#\u0010D\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u0002072\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\bD\u0010EJ\u0019\u0010F\u001a\u0004\u0018\u0001082\u0006\u0010\u0014\u001a\u000203H\u0002¢\u0006\u0004\bF\u0010GJ\u0011\u0010H\u001a\u00060#j\u0002`$¢\u0006\u0004\bH\u0010IJ\u0013\u0010J\u001a\u00060#j\u0002`$H\u0016¢\u0006\u0004\bJ\u0010IJ\u0011\u0010M\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\bK\u0010LJ\u000f\u0010N\u001a\u0004\u0018\u00010\r¢\u0006\u0004\bN\u0010OJ'\u0010P\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0014\u001a\u0002072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0002¢\u0006\u0004\bP\u0010QJ\u0019\u0010R\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0014\u001a\u000203H\u0002¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020\u00012\u0006\u0010T\u001a\u00020\rH\u0014¢\u0006\u0004\bU\u0010\"J\u0017\u0010W\u001a\u00020\u00112\u0006\u0010T\u001a\u00020\rH\u0010¢\u0006\u0004\bV\u0010+J\u0019\u0010\\\u001a\u00020\u00112\b\u0010Y\u001a\u0004\u0018\u00010XH\u0000¢\u0006\u0004\bZ\u0010[JF\u0010e\u001a\u00020d2\u0006\u0010]\u001a\u00020\u00012\u0006\u0010^\u001a\u00020\u00012'\u0010c\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b`\u0012\b\ba\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00110_j\u0002`b¢\u0006\u0004\be\u0010fJ6\u0010e\u001a\u00020d2'\u0010c\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b`\u0012\b\ba\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00110_j\u0002`b¢\u0006\u0004\be\u0010gJ\u0013\u0010h\u001a\u00020\u0011H\u0086@ø\u0001\u0000¢\u0006\u0004\bh\u0010\u001dJ\u000f\u0010i\u001a\u00020\u0001H\u0002¢\u0006\u0004\bi\u0010jJ\u0013\u0010k\u001a\u00020\u0011H\u0082@ø\u0001\u0000¢\u0006\u0004\bk\u0010\u001dJ&\u0010n\u001a\u00020m2\u0014\u0010l\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00110_H\u0082\b¢\u0006\u0004\bn\u0010oJ\u001b\u0010p\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\bp\u0010-J\u0019\u0010r\u001a\u00020\u00012\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\bq\u0010(J\u001b\u0010t\u001a\u0004\u0018\u00010\u00052\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\bs\u0010-JD\u0010u\u001a\u0006\u0012\u0002\b\u00030\t2'\u0010c\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b`\u0012\b\ba\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00110_j\u0002`b2\u0006\u0010]\u001a\u00020\u0001H\u0002¢\u0006\u0004\bu\u0010vJ\u000f\u0010x\u001a\u00020/H\u0010¢\u0006\u0004\bw\u00101J\u001f\u0010y\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\by\u0010zJ2\u0010|\u001a\u00020\u0011\"\u000e\b\u0000\u0010{\u0018\u0001*\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\b\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\rH\u0082\b¢\u0006\u0004\b|\u0010zJ\u0019\u0010]\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b]\u0010+J\u0019\u0010}\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b}\u0010\u0016J\u0010\u0010\u0080\u0001\u001a\u00020\u0011H\u0010¢\u0006\u0004\b~\u0010\u007fJ\u001a\u0010\u0083\u0001\u001a\u00020\u00112\b\u0010\u0082\u0001\u001a\u00030\u0081\u0001¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001b\u0010\u0086\u0001\u001a\u00020\u00112\u0007\u0010\u0014\u001a\u00030\u0085\u0001H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001e\u0010\u0088\u0001\u001a\u00020\u00112\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\tH\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001JI\u0010\u008e\u0001\u001a\u00020\u0011\"\u0005\b\u0000\u0010\u008a\u00012\u000e\u0010\u008c\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u008b\u00012\u001d\u0010l\u001a\u0019\b\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00000\u008d\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050_ø\u0001\u0000¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001JX\u0010\u0093\u0001\u001a\u00020\u0011\"\u0004\b\u0000\u0010{\"\u0005\b\u0001\u0010\u008a\u00012\u000e\u0010\u008c\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010\u008b\u00012$\u0010l\u001a \b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00010\u008d\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0090\u0001H\u0000ø\u0001\u0000¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001e\u0010\u0095\u0001\u001a\u00020\u00112\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0000¢\u0006\u0006\b\u0094\u0001\u0010\u0089\u0001JX\u0010\u0097\u0001\u001a\u00020\u0011\"\u0004\b\u0000\u0010{\"\u0005\b\u0001\u0010\u008a\u00012\u000e\u0010\u008c\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010\u008b\u00012$\u0010l\u001a \b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00010\u008d\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0090\u0001H\u0000ø\u0001\u0000¢\u0006\u0006\b\u0096\u0001\u0010\u0092\u0001J\u000f\u0010\u0098\u0001\u001a\u00020\u0001¢\u0006\u0005\b\u0098\u0001\u0010jJ\u001d\u0010\u009a\u0001\u001a\u00030\u0099\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u001c\u0010\u009c\u0001\u001a\u00020/2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u0011\u0010\u009e\u0001\u001a\u00020/H\u0007¢\u0006\u0005\b\u009e\u0001\u00101J\u0011\u0010\u009f\u0001\u001a\u00020/H\u0016¢\u0006\u0005\b\u009f\u0001\u00101J$\u0010 \u0001\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b \u0001\u0010¡\u0001J\"\u0010¢\u0001\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u0002032\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0006\b¢\u0001\u0010£\u0001J(\u0010¤\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b¤\u0001\u0010¥\u0001J&\u0010¦\u0001\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u0002032\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b¦\u0001\u0010§\u0001J-\u0010¨\u0001\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u0002072\u0006\u0010\u0018\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0082\u0010¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0019\u0010«\u0001\u001a\u0004\u0018\u000108*\u00030ª\u0001H\u0002¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001f\u0010\u00ad\u0001\u001a\u00020\u0011*\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0005\b\u00ad\u0001\u0010zJ&\u0010®\u0001\u001a\u00060#j\u0002`$*\u00020\r2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010/H\u0004¢\u0006\u0006\b®\u0001\u0010¯\u0001R\u001d\u0010³\u0001\u001a\t\u0012\u0004\u0012\u00020X0°\u00018F@\u0006¢\u0006\b\u001a\u0006\b±\u0001\u0010²\u0001R\u001a\u0010µ\u0001\u001a\u0004\u0018\u00010\r8D@\u0004X\u0084\u0004¢\u0006\u0007\u001a\u0005\b´\u0001\u0010OR\u0018\u0010·\u0001\u001a\u00020\u00018D@\u0004X\u0084\u0004¢\u0006\u0007\u001a\u0005\b¶\u0001\u0010jR\u0018\u0010¹\u0001\u001a\u00020\u00018P@\u0010X\u0090\u0004¢\u0006\u0007\u001a\u0005\b¸\u0001\u0010jR\u0018\u0010º\u0001\u001a\u00020\u00018V@\u0016X\u0096\u0004¢\u0006\u0007\u001a\u0005\bº\u0001\u0010jR\u0015\u0010»\u0001\u001a\u00020\u00018F@\u0006¢\u0006\u0007\u001a\u0005\b»\u0001\u0010jR\u0015\u0010¼\u0001\u001a\u00020\u00018F@\u0006¢\u0006\u0007\u001a\u0005\b¼\u0001\u0010jR\u0015\u0010½\u0001\u001a\u00020\u00018F@\u0006¢\u0006\u0007\u001a\u0005\b½\u0001\u0010jR\u0018\u0010¾\u0001\u001a\u00020\u00018T@\u0014X\u0094\u0004¢\u0006\u0007\u001a\u0005\b¾\u0001\u0010jR\u001b\u0010Â\u0001\u001a\u0007\u0012\u0002\b\u00030¿\u00018F@\u0006¢\u0006\b\u001a\u0006\bÀ\u0001\u0010Á\u0001R\u0018\u0010Ä\u0001\u001a\u00020\u00018P@\u0010X\u0090\u0004¢\u0006\u0007\u001a\u0005\bÃ\u0001\u0010jR\u0017\u0010È\u0001\u001a\u00030Å\u00018F@\u0006¢\u0006\b\u001a\u0006\bÆ\u0001\u0010Ç\u0001R.\u0010Î\u0001\u001a\u0004\u0018\u00010\u00192\t\u0010É\u0001\u001a\u0004\u0018\u00010\u00198@@@X\u0080\u000e¢\u0006\u0010\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00058@@\u0000X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÏ\u0001\u0010LR \u0010Ñ\u0001\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010\u00058B@\u0002X\u0082\u0004¢\u0006\u0007\u001a\u0005\bÐ\u0001\u0010>R\u001d\u0010Ò\u0001\u001a\u00020\u0001*\u0002038B@\u0002X\u0082\u0004¢\u0006\b\u001a\u0006\bÒ\u0001\u0010Ó\u0001\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006×\u0001"}, d2 = {"Lkotlinx/coroutines/JobSupport;", BuildConfig.FLAVOR, "active", "<init>", "(Z)V", BuildConfig.FLAVOR, "expect", "Lkotlinx/coroutines/NodeList;", "list", "Lkotlinx/coroutines/JobNode;", "node", "addLastAtomic", "(Ljava/lang/Object;Lkotlinx/coroutines/NodeList;Lkotlinx/coroutines/JobNode;)Z", BuildConfig.FLAVOR, "rootCause", BuildConfig.FLAVOR, "exceptions", BuildConfig.FLAVOR, "addSuppressedExceptions", "(Ljava/lang/Throwable;Ljava/util/List;)V", "state", "afterCompletion", "(Ljava/lang/Object;)V", "Lkotlinx/coroutines/ChildJob;", "child", "Lkotlinx/coroutines/ChildHandle;", "attachChild", "(Lkotlinx/coroutines/ChildJob;)Lkotlinx/coroutines/ChildHandle;", "awaitInternal$kotlinx_coroutines_core", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitInternal", "awaitSuspend", "cause", "cancel", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "(Ljava/util/concurrent/CancellationException;)V", "cancelCoroutine", "cancelImpl$kotlinx_coroutines_core", "(Ljava/lang/Object;)Z", "cancelImpl", "cancelInternal", "(Ljava/lang/Throwable;)V", "cancelMakeCompleting", "(Ljava/lang/Object;)Ljava/lang/Object;", "cancelParent", BuildConfig.FLAVOR, "cancellationExceptionMessage", "()Ljava/lang/String;", "childCancelled", "Lkotlinx/coroutines/Incomplete;", "update", "completeStateFinalization", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;)V", "Lkotlinx/coroutines/JobSupport$Finishing;", "Lkotlinx/coroutines/ChildHandleNode;", "lastChild", "proposedUpdate", "continueCompleting", "(Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)V", "createCauseException", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "message", "Lkotlinx/coroutines/JobCancellationException;", "defaultCancellationException$kotlinx_coroutines_core", "(Ljava/lang/String;Ljava/lang/Throwable;)Lkotlinx/coroutines/JobCancellationException;", "defaultCancellationException", "finalizeFinishingState", "(Lkotlinx/coroutines/JobSupport$Finishing;Ljava/lang/Object;)Ljava/lang/Object;", "firstChild", "(Lkotlinx/coroutines/Incomplete;)Lkotlinx/coroutines/ChildHandleNode;", "getCancellationException", "()Ljava/util/concurrent/CancellationException;", "getChildJobCancellationCause", "getCompletedInternal$kotlinx_coroutines_core", "()Ljava/lang/Object;", "getCompletedInternal", "getCompletionExceptionOrNull", "()Ljava/lang/Throwable;", "getFinalRootCause", "(Lkotlinx/coroutines/JobSupport$Finishing;Ljava/util/List;)Ljava/lang/Throwable;", "getOrPromoteCancellingList", "(Lkotlinx/coroutines/Incomplete;)Lkotlinx/coroutines/NodeList;", "exception", "handleJobException", "handleOnCompletionException$kotlinx_coroutines_core", "handleOnCompletionException", "Lkotlinx/coroutines/Job;", "parent", "initParentJobInternal$kotlinx_coroutines_core", "(Lkotlinx/coroutines/Job;)V", "initParentJobInternal", "onCancelling", "invokeImmediately", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/CompletionHandler;", "handler", "Lkotlinx/coroutines/DisposableHandle;", "invokeOnCompletion", "(ZZLkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "join", "joinInternal", "()Z", "joinSuspend", "block", BuildConfig.FLAVOR, "loopOnState", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Void;", "makeCancelling", "makeCompleting$kotlinx_coroutines_core", "makeCompleting", "makeCompletingOnce$kotlinx_coroutines_core", "makeCompletingOnce", "makeNode", "(Lkotlin/jvm/functions/Function1;Z)Lkotlinx/coroutines/JobNode;", "nameString$kotlinx_coroutines_core", "nameString", "notifyCancelling", "(Lkotlinx/coroutines/NodeList;Ljava/lang/Throwable;)V", "T", "notifyHandlers", "onCompletionInternal", "onStartInternal$kotlinx_coroutines_core", "()V", "onStartInternal", "Lkotlinx/coroutines/ParentJob;", "parentJob", "parentCancelled", "(Lkotlinx/coroutines/ParentJob;)V", "Lkotlinx/coroutines/Empty;", "promoteEmptyToNodeList", "(Lkotlinx/coroutines/Empty;)V", "promoteSingleToNodeList", "(Lkotlinx/coroutines/JobNode;)V", "R", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "Lkotlin/coroutines/Continuation;", "registerSelectClause0", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function2;", "registerSelectClause1Internal$kotlinx_coroutines_core", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "registerSelectClause1Internal", "removeNode$kotlinx_coroutines_core", "removeNode", "selectAwaitCompletion$kotlinx_coroutines_core", "selectAwaitCompletion", "start", BuildConfig.FLAVOR, "startInternal", "(Ljava/lang/Object;)I", "stateString", "(Ljava/lang/Object;)Ljava/lang/String;", "toDebugString", "toString", "tryFinalizeSimpleState", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;)Z", "tryMakeCancelling", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Throwable;)Z", "tryMakeCompleting", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "tryMakeCompletingSlowPath", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;)Ljava/lang/Object;", "tryWaitForChild", "(Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)Z", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "nextChild", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Lkotlinx/coroutines/ChildHandleNode;", "notifyCompletion", "toCancellationException", "(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException;", "Lkotlin/sequences/Sequence;", "getChildren", "()Lkotlin/sequences/Sequence;", "children", "getCompletionCause", "completionCause", "getCompletionCauseHandled", "completionCauseHandled", "getHandlesException$kotlinx_coroutines_core", "handlesException", "isActive", "isCancelled", "isCompleted", "isCompletedExceptionally", "isScopedCoroutine", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "key", "getOnCancelComplete$kotlinx_coroutines_core", "onCancelComplete", "Lkotlinx/coroutines/selects/SelectClause0;", "getOnJoin", "()Lkotlinx/coroutines/selects/SelectClause0;", "onJoin", "value", "getParentHandle$kotlinx_coroutines_core", "()Lkotlinx/coroutines/ChildHandle;", "setParentHandle$kotlinx_coroutines_core", "(Lkotlinx/coroutines/ChildHandle;)V", "parentHandle", "getState$kotlinx_coroutines_core", "getExceptionOrNull", "exceptionOrNull", "isCancelling", "(Lkotlinx/coroutines/Incomplete;)Z", "AwaitContinuation", "ChildCompletion", "Finishing", "kotlinx-coroutines-core"}, k = 1, mv = {1, 4, 0})
public class JobSupport implements Job, ParentJob, ChildJob {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f17571a = AtomicReferenceFieldUpdater.newUpdater(JobSupport.class, Object.class, "_state");
    private volatile Object _parentHandle;
    private volatile Object _state;

    public boolean V_() {
        return false;
    }

    /* JADX INFO: renamed from: W_ */
    public boolean getF17569a() {
        return true;
    }

    protected void c(Object obj) {
    }

    protected void d(Throwable th) {
    }

    protected void e(Object obj) {
    }

    protected boolean e(Throwable th) {
        return false;
    }

    public void h() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String i() {
        return "Job was cancelled";
    }

    protected boolean t() {
        return false;
    }

    public JobSupport(boolean z) {
        this._state = z ? bv.g : bv.f;
        this._parentHandle = null;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <R> R fold(R r, Function2<? super R, ? super CoroutineContext.b, ? extends R> function2) {
        return (R) Job.a.a(this, r, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.b, kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.b> E get(CoroutineContext.c<E> cVar) {
        return (E) Job.a.a(this, cVar);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.c<?> cVar) {
        return Job.a.b(this, cVar);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return Job.a.a(this, coroutineContext);
    }

    @Override // kotlin.coroutines.CoroutineContext.b
    public final CoroutineContext.c<?> getKey() {
        return Job.f17566b;
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.bu$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H\u0016¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/internal/LockFreeLinkedListNode$makeCondAddOp$1", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "prepare", BuildConfig.FLAVOR, "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 4, 0})
    public static final class d extends LockFreeLinkedListNode.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LockFreeLinkedListNode f17575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ JobSupport f17576b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f17577c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(LockFreeLinkedListNode lockFreeLinkedListNode, LockFreeLinkedListNode lockFreeLinkedListNode2, JobSupport jobSupport, Object obj) {
            super(lockFreeLinkedListNode2);
            this.f17575a = lockFreeLinkedListNode;
            this.f17576b = jobSupport;
            this.f17577c = obj;
        }

        @Override // kotlinx.coroutines.internal.AtomicOp
        public Object a(LockFreeLinkedListNode lockFreeLinkedListNode) {
            if (this.f17576b.q() == this.f17577c) {
                return null;
            }
            return kotlinx.coroutines.internal.k.a();
        }
    }

    public final ChildHandle p() {
        return (ChildHandle) this._parentHandle;
    }

    public final void a(ChildHandle childHandle) {
        this._parentHandle = childHandle;
    }

    public final void a(Job job) {
        if (an.a()) {
            if (!(p() == null)) {
                throw new AssertionError();
            }
        }
        if (job == null) {
            a((ChildHandle) NonDisposableHandle.f17587a);
            return;
        }
        job.n();
        ChildHandle childHandleA = job.a(this);
        a(childHandleA);
        if (r()) {
            childHandleA.a();
            a((ChildHandle) NonDisposableHandle.f17587a);
        }
    }

    @Override // kotlinx.coroutines.Job
    public boolean e() {
        Object objQ = q();
        return (objQ instanceof Incomplete) && ((Incomplete) objQ).getF17546a();
    }

    public final boolean r() {
        return !(q() instanceof Incomplete);
    }

    @Override // kotlinx.coroutines.Job
    public final boolean l() {
        Object objQ = q();
        return (objQ instanceof CompletedExceptionally) || ((objQ instanceof c) && ((c) objQ).f());
    }

    private final Object a(c cVar, Object obj) throws Throwable {
        boolean zF;
        Throwable thA;
        boolean z = true;
        if (an.a()) {
            if (!(q() == cVar)) {
                throw new AssertionError();
            }
        }
        if (an.a() && !(!cVar.e())) {
            throw new AssertionError();
        }
        if (an.a() && !cVar.c()) {
            throw new AssertionError();
        }
        CompletedExceptionally completedExceptionally = (CompletedExceptionally) (!(obj instanceof CompletedExceptionally) ? null : obj);
        Throwable th = completedExceptionally != null ? completedExceptionally.f17674a : null;
        synchronized (cVar) {
            zF = cVar.f();
            List<Throwable> listB = cVar.b(th);
            thA = a(cVar, (List<? extends Throwable>) listB);
            if (thA != null) {
                a(thA, (List<? extends Throwable>) listB);
            }
        }
        if (thA != null && thA != th) {
            obj = new CompletedExceptionally(thA, false, 2, null);
        }
        if (thA != null) {
            if (!f(thA) && !e(thA)) {
                z = false;
            }
            if (z) {
                Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
                ((CompletedExceptionally) obj).c();
            }
        }
        if (!zF) {
            d(thA);
        }
        c(obj);
        boolean zCompareAndSet = f17571a.compareAndSet(this, cVar, bv.a(obj));
        if (an.a() && !zCompareAndSet) {
            throw new AssertionError();
        }
        b(cVar, obj);
        return obj;
    }

    private final Throwable a(c cVar, List<? extends Throwable> list) {
        Object next;
        Object obj = null;
        if (list.isEmpty()) {
            if (!cVar.f()) {
                return null;
            }
            return new JobCancellationException(i(), (Throwable) null, this);
        }
        List<? extends Throwable> list2 = list;
        Iterator<T> it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!(((Throwable) next) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = list.get(0);
        if (th2 instanceof TimeoutCancellationException) {
            Iterator<T> it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                Throwable th3 = (Throwable) next2;
                if (th3 != th2 && (th3 instanceof TimeoutCancellationException)) {
                    obj = next2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    private final void a(Throwable th, List<? extends Throwable> list) {
        if (list.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        Throwable thA = !an.c() ? th : kotlinx.coroutines.internal.u.a(th);
        for (Throwable thA2 : list) {
            if (an.c()) {
                thA2 = kotlinx.coroutines.internal.u.a(thA2);
            }
            if (thA2 != th && thA2 != thA && !(thA2 instanceof CancellationException) && setNewSetFromMap.add(thA2)) {
                kotlin.a.a(th, thA2);
            }
        }
    }

    private final boolean a(Incomplete incomplete, Object obj) throws Throwable {
        if (an.a()) {
            if (!((incomplete instanceof Empty) || (incomplete instanceof JobNode))) {
                throw new AssertionError();
            }
        }
        if (an.a() && !(!(obj instanceof CompletedExceptionally))) {
            throw new AssertionError();
        }
        if (!f17571a.compareAndSet(this, incomplete, bv.a(obj))) {
            return false;
        }
        d((Throwable) null);
        c(obj);
        b(incomplete, obj);
        return true;
    }

    private final void b(Incomplete incomplete, Object obj) throws Throwable {
        ChildHandle childHandleP = p();
        if (childHandleP != null) {
            childHandleP.a();
            a((ChildHandle) NonDisposableHandle.f17587a);
        }
        if (!(obj instanceof CompletedExceptionally)) {
            obj = null;
        }
        CompletedExceptionally completedExceptionally = (CompletedExceptionally) obj;
        Throwable th = completedExceptionally != null ? completedExceptionally.f17674a : null;
        if (incomplete instanceof JobNode) {
            try {
                ((JobNode) incomplete).a(th);
                return;
            } catch (Throwable th2) {
                a_(new CompletionHandlerException("Exception in completion handler " + incomplete + " for " + this, th2));
                return;
            }
        }
        NodeList f17574a = incomplete.getF17561a();
        if (f17574a != null) {
            b(f17574a, th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void a(kotlinx.coroutines.NodeList r8, java.lang.Throwable r9) throws java.lang.Throwable {
        /*
            r7 = this;
            r7.d(r9)
            r0 = 0
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            kotlinx.coroutines.internal.j r8 = (kotlinx.coroutines.internal.LockFreeLinkedListHead) r8
            java.lang.Object r1 = r8.e()
        */
        //  java.lang.String r2 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
        /*
            java.util.Objects.requireNonNull(r1, r2)
            kotlinx.coroutines.internal.l r1 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r1
        L13:
            boolean r2 = kotlin.jvm.internal.j.a(r1, r8)
            r2 = r2 ^ 1
            if (r2 == 0) goto L5a
            boolean r2 = r1 instanceof kotlinx.coroutines.JobCancellingNode
            if (r2 == 0) goto L55
            r2 = r1
            kotlinx.coroutines.bt r2 = (kotlinx.coroutines.JobNode) r2
            r2.a(r9)     // Catch: java.lang.Throwable -> L26
            goto L55
        L26:
            r3 = move-exception
            if (r0 == 0) goto L2f
            kotlin.a.a(r0, r3)
            if (r0 == 0) goto L2f
            goto L55
        L2f:
            r0 = r7
            kotlinx.coroutines.bu r0 = (kotlinx.coroutines.JobSupport) r0
            kotlinx.coroutines.z r4 = new kotlinx.coroutines.z
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Exception in completion handler "
            r5.append(r6)
            r5.append(r2)
            java.lang.String r2 = " for "
            r5.append(r2)
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            r4.<init>(r0, r3)
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            kotlin.v r0 = kotlin.v.f17480a
            r0 = r4
        L55:
            kotlinx.coroutines.internal.l r1 = r1.f()
            goto L13
        L5a:
            if (r0 == 0) goto L5f
            r7.a_(r0)
        L5f:
            r7.f(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobSupport.a(kotlinx.coroutines.by, java.lang.Throwable):void");
    }

    private final boolean f(Throwable th) {
        if (t()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        ChildHandle childHandleP = p();
        return (childHandleP == null || childHandleP == NonDisposableHandle.f17587a) ? z : childHandleP.b(th) || z;
    }

    private final int a(Object obj) {
        if (obj instanceof Empty) {
            if (((Empty) obj).getF17546a()) {
                return 0;
            }
            if (!f17571a.compareAndSet(this, obj, bv.g)) {
                return -1;
            }
            h();
            return 1;
        }
        if (!(obj instanceof InactiveNodeList)) {
            return 0;
        }
        if (!f17571a.compareAndSet(this, obj, ((InactiveNodeList) obj).getF17561a())) {
            return -1;
        }
        h();
        return 1;
    }

    @Override // kotlinx.coroutines.Job
    public final CancellationException m() {
        Object objQ = q();
        if (objQ instanceof c) {
            Throwable thD = ((c) objQ).d();
            if (thD != null) {
                CancellationException cancellationExceptionA = a(thD, ao.b(this) + " is cancelling");
                if (cancellationExceptionA != null) {
                    return cancellationExceptionA;
                }
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        if (objQ instanceof Incomplete) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        if (objQ instanceof CompletedExceptionally) {
            return a(this, ((CompletedExceptionally) objQ).f17674a, null, 1, null);
        }
        return new JobCancellationException(ao.b(this) + " has completed normally", null, this);
    }

    public static /* synthetic */ CancellationException a(JobSupport jobSupport, Throwable th, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i & 1) != 0) {
            str = (String) null;
        }
        return jobSupport.a(th, str);
    }

    protected final CancellationException a(Throwable th, String str) {
        CancellationException cancellationException = (CancellationException) (!(th instanceof CancellationException) ? null : th);
        if (cancellationException != null) {
            return cancellationException;
        }
        if (str == null) {
            str = i();
        }
        return new JobCancellationException(str, th, this);
    }

    @Override // kotlinx.coroutines.Job
    public final DisposableHandle a(Function1<? super Throwable, kotlin.v> function1) {
        return a(false, true, function1);
    }

    @Override // kotlinx.coroutines.Job
    public final DisposableHandle a(boolean z, boolean z2, Function1<? super Throwable, kotlin.v> function1) {
        JobNode<?> jobNodeA = (JobNode) null;
        while (true) {
            Object objQ = q();
            if (objQ instanceof Empty) {
                Empty empty = (Empty) objQ;
                if (empty.getF17546a()) {
                    if (jobNodeA == null) {
                        jobNodeA = a(function1, z);
                    }
                    if (f17571a.compareAndSet(this, objQ, jobNodeA)) {
                        return jobNodeA;
                    }
                } else {
                    a(empty);
                }
            } else if (objQ instanceof Incomplete) {
                NodeList f17574a = ((Incomplete) objQ).getF17561a();
                if (f17574a == null) {
                    Objects.requireNonNull(objQ, "null cannot be cast to non-null type kotlinx.coroutines.JobNode<*>");
                    b((JobNode<?>) objQ);
                } else {
                    Throwable thD = (Throwable) null;
                    JobNode<?> jobNode = NonDisposableHandle.f17587a;
                    if (z && (objQ instanceof c)) {
                        synchronized (objQ) {
                            thD = ((c) objQ).d();
                            if (thD == null || ((function1 instanceof ChildHandleNode) && !((c) objQ).c())) {
                                if (jobNodeA == null) {
                                    jobNodeA = a(function1, z);
                                }
                                if (a(objQ, f17574a, jobNodeA)) {
                                    if (thD == null) {
                                        return jobNodeA;
                                    }
                                    jobNode = jobNodeA;
                                }
                            }
                            kotlin.v vVar = kotlin.v.f17480a;
                        }
                    }
                    if (thD != null) {
                        if (z2) {
                            function1.a(thD);
                        }
                        return jobNode;
                    }
                    if (jobNodeA == null) {
                        jobNodeA = a(function1, z);
                    }
                    if (a(objQ, f17574a, jobNodeA)) {
                        return jobNodeA;
                    }
                }
            } else {
                if (z2) {
                    if (!(objQ instanceof CompletedExceptionally)) {
                        objQ = null;
                    }
                    CompletedExceptionally completedExceptionally = (CompletedExceptionally) objQ;
                    function1.a(completedExceptionally != null ? completedExceptionally.f17674a : null);
                }
                return NonDisposableHandle.f17587a;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final kotlinx.coroutines.JobNode<?> a(kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.v> r5, boolean r6) {
        /*
            r4 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            if (r6 == 0) goto L3a
            boolean r6 = r5 instanceof kotlinx.coroutines.JobCancellingNode
            if (r6 != 0) goto La
            goto Lb
        La:
            r2 = r5
        Lb:
            kotlinx.coroutines.bp r2 = (kotlinx.coroutines.JobCancellingNode) r2
            if (r2 == 0) goto L2c
            boolean r6 = kotlinx.coroutines.an.a()
            if (r6 == 0) goto L29
            J extends kotlinx.coroutines.bn r6 = r2.f17570b
            r3 = r4
            kotlinx.coroutines.bu r3 = (kotlinx.coroutines.JobSupport) r3
            if (r6 != r3) goto L1d
            goto L1e
        L1d:
            r0 = 0
        L1e:
            if (r0 == 0) goto L21
            goto L29
        L21:
            java.lang.AssertionError r5 = new java.lang.AssertionError
            r5.<init>()
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            throw r5
        L29:
            if (r2 == 0) goto L2c
            goto L37
        L2c:
            kotlinx.coroutines.bl r6 = new kotlinx.coroutines.bl
            r0 = r4
            kotlinx.coroutines.bn r0 = (kotlinx.coroutines.Job) r0
            r6.<init>(r0, r5)
            r2 = r6
            kotlinx.coroutines.bp r2 = (kotlinx.coroutines.JobCancellingNode) r2
        L37:
            kotlinx.coroutines.bt r2 = (kotlinx.coroutines.JobNode) r2
            goto L70
        L3a:
            boolean r6 = r5 instanceof kotlinx.coroutines.JobNode
            if (r6 != 0) goto L3f
            goto L40
        L3f:
            r2 = r5
        L40:
            kotlinx.coroutines.bt r2 = (kotlinx.coroutines.JobNode) r2
            if (r2 == 0) goto L65
            boolean r6 = kotlinx.coroutines.an.a()
            if (r6 == 0) goto L62
            J extends kotlinx.coroutines.bn r6 = r2.f17570b
            r3 = r4
            kotlinx.coroutines.bu r3 = (kotlinx.coroutines.JobSupport) r3
            if (r6 != r3) goto L56
            boolean r6 = r2 instanceof kotlinx.coroutines.JobCancellingNode
            if (r6 != 0) goto L56
            goto L57
        L56:
            r0 = 0
        L57:
            if (r0 == 0) goto L5a
            goto L62
        L5a:
            java.lang.AssertionError r5 = new java.lang.AssertionError
            r5.<init>()
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            throw r5
        L62:
            if (r2 == 0) goto L65
            goto L70
        L65:
            kotlinx.coroutines.bm r6 = new kotlinx.coroutines.bm
            r0 = r4
            kotlinx.coroutines.bn r0 = (kotlinx.coroutines.Job) r0
            r6.<init>(r0, r5)
            r2 = r6
            kotlinx.coroutines.bt r2 = (kotlinx.coroutines.JobNode) r2
        L70:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobSupport.a(kotlin.f.a.b, boolean):kotlinx.coroutines.bt");
    }

    private final boolean a(Object obj, NodeList nodeList, JobNode<?> jobNode) {
        int iA;
        NodeList nodeList2 = nodeList;
        JobNode<?> jobNode2 = jobNode;
        d dVar = new d(jobNode2, jobNode2, this, obj);
        do {
            iA = nodeList2.g().a(jobNode2, nodeList2, dVar);
            if (iA == 1) {
                return true;
            }
        } while (iA != 2);
        return false;
    }

    private final void a(Empty empty) {
        NodeList nodeList = new NodeList();
        f17571a.compareAndSet(this, empty, empty.getF17546a() ? nodeList : new InactiveNodeList(nodeList));
    }

    private final void b(JobNode<?> jobNode) {
        jobNode.a((LockFreeLinkedListNode) new NodeList());
        f17571a.compareAndSet(this, jobNode, jobNode.f());
    }

    public void b(Throwable th) throws Throwable {
        f((Object) th);
    }

    @Override // kotlinx.coroutines.ChildJob
    public final void a(ParentJob parentJob) throws Throwable {
        f(parentJob);
    }

    public boolean c(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return f((Object) th) && getF17569a();
    }

    public final boolean f(Object obj) throws Throwable {
        Object objJ = bv.f17583b;
        if (V_() && (objJ = d(obj)) == bv.f17582a) {
            return true;
        }
        if (objJ == bv.f17583b) {
            objJ = j(obj);
        }
        if (objJ == bv.f17583b || objJ == bv.f17582a) {
            return true;
        }
        if (objJ == bv.f17585d) {
            return false;
        }
        e(objJ);
        return true;
    }

    @Override // kotlinx.coroutines.ParentJob
    public CancellationException s() {
        Throwable thD;
        Object objQ = q();
        if (objQ instanceof c) {
            thD = ((c) objQ).d();
        } else if (objQ instanceof CompletedExceptionally) {
            thD = ((CompletedExceptionally) objQ).f17674a;
        } else {
            if (objQ instanceof Incomplete) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objQ).toString());
            }
            thD = null;
        }
        CancellationException cancellationException = (CancellationException) (thD instanceof CancellationException ? thD : null);
        if (cancellationException != null) {
            return cancellationException;
        }
        return new JobCancellationException("Parent job is " + l(objQ), thD, this);
    }

    private final Throwable i(Object obj) {
        if (!(obj != null ? obj instanceof Throwable : true)) {
            Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
            return ((ParentJob) obj).s();
        }
        if (obj != null) {
            return (Throwable) obj;
        }
        return new JobCancellationException(i(), (Throwable) null, this);
    }

    private final Object j(Object obj) throws Throwable {
        Throwable thI = (Throwable) null;
        while (true) {
            Object objQ = q();
            if (!(objQ instanceof c)) {
                if (!(objQ instanceof Incomplete)) {
                    return bv.f17585d;
                }
                if (thI == null) {
                    thI = i(obj);
                }
                Incomplete incomplete = (Incomplete) objQ;
                if (incomplete.getF17546a()) {
                    if (a(incomplete, thI)) {
                        return bv.f17583b;
                    }
                } else {
                    Object objA = a(objQ, new CompletedExceptionally(thI, false, 2, null));
                    if (objA != bv.f17583b) {
                        if (objA != bv.f17584c) {
                            return objA;
                        }
                    } else {
                        throw new IllegalStateException(("Cannot happen in " + objQ).toString());
                    }
                }
            } else {
                synchronized (objQ) {
                    if (((c) objQ).e()) {
                        return bv.f17585d;
                    }
                    boolean zF = ((c) objQ).f();
                    if (obj != null || !zF) {
                        if (thI == null) {
                            thI = i(obj);
                        }
                        ((c) objQ).c(thI);
                    }
                    Throwable thD = zF ^ true ? ((c) objQ).d() : null;
                    if (thD != null) {
                        a(((c) objQ).getF17561a(), thD);
                    }
                    return bv.f17583b;
                }
            }
        }
    }

    private final NodeList a(Incomplete incomplete) {
        NodeList f17574a = incomplete.getF17561a();
        if (f17574a != null) {
            return f17574a;
        }
        if (incomplete instanceof Empty) {
            return new NodeList();
        }
        if (incomplete instanceof JobNode) {
            b((JobNode<?>) incomplete);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + incomplete).toString());
    }

    private final boolean a(Incomplete incomplete, Throwable th) throws Throwable {
        if (an.a() && !(!(incomplete instanceof c))) {
            throw new AssertionError();
        }
        if (an.a() && !incomplete.getF17546a()) {
            throw new AssertionError();
        }
        NodeList nodeListA = a(incomplete);
        if (nodeListA == null) {
            return false;
        }
        if (!f17571a.compareAndSet(this, incomplete, new c(nodeListA, false, th))) {
            return false;
        }
        a(nodeListA, th);
        return true;
    }

    private final Object a(Object obj, Object obj2) {
        if (!(obj instanceof Incomplete)) {
            return bv.f17583b;
        }
        if ((!(obj instanceof Empty) && !(obj instanceof JobNode)) || (obj instanceof ChildHandleNode) || (obj2 instanceof CompletedExceptionally)) {
            return c((Incomplete) obj, obj2);
        }
        return a((Incomplete) obj, obj2) ? obj2 : bv.f17584c;
    }

    private final Object c(Incomplete incomplete, Object obj) throws Throwable {
        NodeList nodeListA = a(incomplete);
        if (nodeListA == null) {
            return bv.f17584c;
        }
        c cVar = (c) (!(incomplete instanceof c) ? null : incomplete);
        if (cVar == null) {
            cVar = new c(nodeListA, false, null);
        }
        synchronized (cVar) {
            if (cVar.c()) {
                return bv.f17583b;
            }
            cVar.a(true);
            if (cVar != incomplete && !f17571a.compareAndSet(this, incomplete, cVar)) {
                return bv.f17584c;
            }
            if (an.a() && !(!cVar.e())) {
                throw new AssertionError();
            }
            boolean zF = cVar.f();
            CompletedExceptionally completedExceptionally = (CompletedExceptionally) (!(obj instanceof CompletedExceptionally) ? null : obj);
            if (completedExceptionally != null) {
                cVar.c(completedExceptionally.f17674a);
            }
            Throwable thD = true ^ zF ? cVar.d() : null;
            kotlin.v vVar = kotlin.v.f17480a;
            if (thD != null) {
                a(nodeListA, thD);
            }
            ChildHandleNode childHandleNodeB = b(incomplete);
            if (childHandleNodeB != null && a(cVar, childHandleNodeB, obj)) {
                return bv.f17582a;
            }
            return a(cVar, obj);
        }
    }

    private final Throwable k(Object obj) {
        if (!(obj instanceof CompletedExceptionally)) {
            obj = null;
        }
        CompletedExceptionally completedExceptionally = (CompletedExceptionally) obj;
        if (completedExceptionally != null) {
            return completedExceptionally.f17674a;
        }
        return null;
    }

    private final ChildHandleNode b(Incomplete incomplete) {
        ChildHandleNode childHandleNode = (ChildHandleNode) (!(incomplete instanceof ChildHandleNode) ? null : incomplete);
        if (childHandleNode != null) {
            return childHandleNode;
        }
        NodeList f17574a = incomplete.getF17561a();
        if (f17574a != null) {
            return a((LockFreeLinkedListNode) f17574a);
        }
        return null;
    }

    private final boolean a(c cVar, ChildHandleNode childHandleNode, Object obj) {
        while (Job.a.a(childHandleNode.f17661a, false, false, new b(this, cVar, childHandleNode, obj), 1, null) == NonDisposableHandle.f17587a) {
            childHandleNode = a((LockFreeLinkedListNode) childHandleNode);
            if (childHandleNode == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(c cVar, ChildHandleNode childHandleNode, Object obj) {
        if (an.a()) {
            if (!(q() == cVar)) {
                throw new AssertionError();
            }
        }
        ChildHandleNode childHandleNodeA = a((LockFreeLinkedListNode) childHandleNode);
        if (childHandleNodeA == null || !a(cVar, childHandleNodeA, obj)) {
            e(a(cVar, obj));
        }
    }

    private final ChildHandleNode a(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.d()) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.g();
        }
        while (true) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.f();
            if (!lockFreeLinkedListNode.d()) {
                if (lockFreeLinkedListNode instanceof ChildHandleNode) {
                    return (ChildHandleNode) lockFreeLinkedListNode;
                }
                if (lockFreeLinkedListNode instanceof NodeList) {
                    return null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.bu$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlin/sequences/SequenceScope;", "Lkotlinx/coroutines/ChildJob;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 0})
    @DebugMetadata(b = "JobSupport.kt", c = {949, 951}, d = "invokeSuspend", e = "kotlinx.coroutines.JobSupport$children$1")
    static final class e extends RestrictedSuspendLambda implements Function2<SequenceScope<? super ChildJob>, Continuation<? super kotlin.v>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f17578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f17579b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f17580c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f17581d;
        Object e;
        Object f;
        int g;
        private SequenceScope i;

        e(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object a(SequenceScope<? super ChildJob> sequenceScope, Continuation<? super kotlin.v> continuation) {
            return ((e) a((Object) sequenceScope, (Continuation<?>) continuation)).a(kotlin.v.f17480a);
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Continuation<kotlin.v> a(Object obj, Continuation<?> continuation) {
            e eVar = JobSupport.this.new e(continuation);
            eVar.i = (SequenceScope) obj;
            return eVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0086  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0088 -> B:27:0x00a4). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00a1 -> B:27:0x00a4). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object a(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.b.a()
                int r1 = r12.g
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L3b
                if (r1 == r3) goto L32
                if (r1 != r2) goto L2a
                java.lang.Object r1 = r12.f
                kotlinx.coroutines.o r1 = (kotlinx.coroutines.ChildHandleNode) r1
                java.lang.Object r1 = r12.e
                kotlinx.coroutines.internal.l r1 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r1
                java.lang.Object r4 = r12.f17581d
                kotlinx.coroutines.internal.j r4 = (kotlinx.coroutines.internal.LockFreeLinkedListHead) r4
                java.lang.Object r5 = r12.f17580c
                kotlinx.coroutines.by r5 = (kotlinx.coroutines.NodeList) r5
                java.lang.Object r6 = r12.f17579b
                java.lang.Object r7 = r12.f17578a
                kotlin.k.f r7 = (kotlin.sequences.SequenceScope) r7
                kotlin.p.a(r13)
                r13 = r12
                goto La4
            L2a:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L32:
                java.lang.Object r0 = r12.f17578a
                kotlin.k.f r0 = (kotlin.sequences.SequenceScope) r0
                kotlin.p.a(r13)
                goto La9
            L3b:
                kotlin.p.a(r13)
                kotlin.k.f r13 = r12.i
                kotlinx.coroutines.bu r1 = kotlinx.coroutines.JobSupport.this
                java.lang.Object r1 = r1.q()
                boolean r4 = r1 instanceof kotlinx.coroutines.ChildHandleNode
                if (r4 == 0) goto L5c
                r2 = r1
                kotlinx.coroutines.o r2 = (kotlinx.coroutines.ChildHandleNode) r2
                kotlinx.coroutines.p r2 = r2.f17661a
                r12.f17578a = r13
                r12.f17579b = r1
                r12.g = r3
                java.lang.Object r13 = r13.a(r2, r12)
                if (r13 != r0) goto La9
                return r0
            L5c:
                boolean r4 = r1 instanceof kotlinx.coroutines.Incomplete
                if (r4 == 0) goto La9
                r4 = r1
                kotlinx.coroutines.bi r4 = (kotlinx.coroutines.Incomplete) r4
                kotlinx.coroutines.by r4 = r4.getF17561a()
                if (r4 == 0) goto La9
                r5 = r4
                kotlinx.coroutines.internal.j r5 = (kotlinx.coroutines.internal.LockFreeLinkedListHead) r5
                java.lang.Object r6 = r5.e()
            */
            //  java.lang.String r7 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
            /*
                java.util.Objects.requireNonNull(r6, r7)
                kotlinx.coroutines.internal.l r6 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r6
                r7 = r13
                r13 = r12
                r10 = r6
                r6 = r1
                r1 = r10
                r11 = r5
                r5 = r4
                r4 = r11
            L7f:
                boolean r8 = kotlin.jvm.internal.j.a(r1, r4)
                r8 = r8 ^ r3
                if (r8 == 0) goto La9
                boolean r8 = r1 instanceof kotlinx.coroutines.ChildHandleNode
                if (r8 == 0) goto La4
                r8 = r1
                kotlinx.coroutines.o r8 = (kotlinx.coroutines.ChildHandleNode) r8
                kotlinx.coroutines.p r9 = r8.f17661a
                r13.f17578a = r7
                r13.f17579b = r6
                r13.f17580c = r5
                r13.f17581d = r4
                r13.e = r1
                r13.f = r8
                r13.g = r2
                java.lang.Object r8 = r7.a(r9, r13)
                if (r8 != r0) goto La4
                return r0
            La4:
                kotlinx.coroutines.internal.l r1 = r1.f()
                goto L7f
            La9:
                kotlin.v r13 = kotlin.v.f17480a
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobSupport.e.a(java.lang.Object):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.Job
    public final Sequence<Job> o() {
        return kotlin.sequences.g.a(new e(null));
    }

    @Override // kotlinx.coroutines.Job
    public final ChildHandle a(ChildJob childJob) {
        DisposableHandle disposableHandleA = Job.a.a(this, true, false, new ChildHandleNode(this, childJob), 2, null);
        Objects.requireNonNull(disposableHandleA, "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
        return (ChildHandle) disposableHandleA;
    }

    public void a_(Throwable th) throws Throwable {
        throw th;
    }

    public String toString() {
        return u() + '@' + ao.a(this);
    }

    public final String u() {
        return j() + '{' + l(q()) + '}';
    }

    public String j() {
        return ao.b(this);
    }

    private final String l(Object obj) {
        if (!(obj instanceof c)) {
            return obj instanceof Incomplete ? ((Incomplete) obj).getF17546a() ? "Active" : "New" : obj instanceof CompletedExceptionally ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        return cVar.f() ? "Cancelling" : cVar.c() ? "Completing" : "Active";
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.bu$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0002\u0018\u00002\u00060\u0018j\u0002`,2\u00020-B!\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00050\rj\b\u0012\u0004\u0012\u00020\u0005`\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R(\u0010\u001e\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00188B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00038V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0013\u0010!\u001a\u00020\u00038F@\u0006¢\u0006\u0006\u001a\u0004\b!\u0010 R$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010 \"\u0004\b\"\u0010#R\u0013\u0010$\u001a\u00020\u00038F@\u0006¢\u0006\u0006\u001a\u0004\b$\u0010 R\u001c\u0010\u0002\u001a\u00020\u00018\u0016@\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0002\u0010%\u001a\u0004\b&\u0010'R(\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010\f¨\u0006+"}, d2 = {"Lkotlinx/coroutines/JobSupport$Finishing;", "Lkotlinx/coroutines/NodeList;", "list", BuildConfig.FLAVOR, "isCompleting", BuildConfig.FLAVOR, "rootCause", "<init>", "(Lkotlinx/coroutines/NodeList;ZLjava/lang/Throwable;)V", "exception", BuildConfig.FLAVOR, "addExceptionLocked", "(Ljava/lang/Throwable;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "allocateList", "()Ljava/util/ArrayList;", "proposedException", BuildConfig.FLAVOR, "sealLocked", "(Ljava/lang/Throwable;)Ljava/util/List;", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "value", "getExceptionsHolder", "()Ljava/lang/Object;", "setExceptionsHolder", "(Ljava/lang/Object;)V", "exceptionsHolder", "isActive", "()Z", "isCancelling", "setCompleting", "(Z)V", "isSealed", "Lkotlinx/coroutines/NodeList;", "getList", "()Lkotlinx/coroutines/NodeList;", "getRootCause", "()Ljava/lang/Throwable;", "setRootCause", "kotlinx-coroutines-core", "Lkotlinx/coroutines/internal/SynchronizedObject;", "Lkotlinx/coroutines/Incomplete;"}, k = 1, mv = {1, 4, 0})
    private static final class c implements Incomplete {
        private volatile Object _exceptionsHolder = null;
        private volatile int _isCompleting;
        private volatile Object _rootCause;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final NodeList f17574a;

        @Override // kotlinx.coroutines.Incomplete
        /* JADX INFO: renamed from: X_, reason: from getter */
        public NodeList getF17561a() {
            return this.f17574a;
        }

        public c(NodeList nodeList, boolean z, Throwable th) {
            this.f17574a = nodeList;
            this._isCompleting = z ? 1 : 0;
            this._rootCause = th;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
        public final boolean c() {
            return this._isCompleting;
        }

        public final void a(boolean z) {
            this._isCompleting = z ? 1 : 0;
        }

        public final Throwable d() {
            return (Throwable) this._rootCause;
        }

        public final void a(Throwable th) {
            this._rootCause = th;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        private final Object get_exceptionsHolder() {
            return this._exceptionsHolder;
        }

        private final void a(Object obj) {
            this._exceptionsHolder = obj;
        }

        public final boolean e() {
            return get_exceptionsHolder() == bv.e;
        }

        public final boolean f() {
            return d() != null;
        }

        @Override // kotlinx.coroutines.Incomplete
        /* JADX INFO: renamed from: b */
        public boolean getF17546a() {
            return d() == null;
        }

        public final List<Throwable> b(Throwable th) {
            ArrayList<Throwable> arrayListH;
            Object obj = get_exceptionsHolder();
            if (obj == null) {
                arrayListH = h();
            } else if (obj instanceof Throwable) {
                ArrayList<Throwable> arrayListH2 = h();
                arrayListH2.add(obj);
                arrayListH = arrayListH2;
            } else {
                if (!(obj instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + obj).toString());
                }
                arrayListH = (ArrayList) obj;
            }
            Throwable thD = d();
            if (thD != null) {
                arrayListH.add(0, thD);
            }
            if (th != null && (!kotlin.jvm.internal.j.a(th, thD))) {
                arrayListH.add(th);
            }
            a(bv.e);
            return arrayListH;
        }

        public final void c(Throwable th) {
            Throwable thD = d();
            if (thD == null) {
                a(th);
                return;
            }
            if (th == thD) {
                return;
            }
            Object obj = get_exceptionsHolder();
            if (obj == null) {
                a((Object) th);
                return;
            }
            if (!(obj instanceof Throwable)) {
                if (obj instanceof ArrayList) {
                    ((ArrayList) obj).add(th);
                    return;
                }
                throw new IllegalStateException(("State is " + obj).toString());
            }
            if (th == obj) {
                return;
            }
            ArrayList<Throwable> arrayListH = h();
            arrayListH.add(obj);
            arrayListH.add(th);
            kotlin.v vVar = kotlin.v.f17480a;
            a(arrayListH);
        }

        private final ArrayList<Throwable> h() {
            return new ArrayList<>(4);
        }

        public String toString() {
            return "Finishing[cancelling=" + f() + ", completing=" + c() + ", rootCause=" + d() + ", exceptions=" + get_exceptionsHolder() + ", list=" + getF17561a() + ']';
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.bu$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lkotlinx/coroutines/JobSupport$ChildCompletion;", "Lkotlinx/coroutines/JobNode;", "Lkotlinx/coroutines/Job;", "parent", "Lkotlinx/coroutines/JobSupport;", "state", "Lkotlinx/coroutines/JobSupport$Finishing;", "child", "Lkotlinx/coroutines/ChildHandleNode;", "proposedUpdate", BuildConfig.FLAVOR, "(Lkotlinx/coroutines/JobSupport;Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)V", "invoke", BuildConfig.FLAVOR, "cause", BuildConfig.FLAVOR, "toString", BuildConfig.FLAVOR, "kotlinx-coroutines-core"}, k = 1, mv = {1, 4, 0})
    private static final class b extends JobNode<Job> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final JobSupport f17573a;
        private final c e;
        private final ChildHandleNode f;
        private final Object g;

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ kotlin.v a(Throwable th) {
            a2(th);
            return kotlin.v.f17480a;
        }

        public b(JobSupport jobSupport, c cVar, ChildHandleNode childHandleNode, Object obj) {
            super(childHandleNode.f17661a);
            this.f17573a = jobSupport;
            this.e = cVar;
            this.f = childHandleNode;
            this.g = obj;
        }

        @Override // kotlinx.coroutines.CompletionHandlerBase
        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(Throwable th) {
            this.f17573a.b(this.e, this.f, this.g);
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        public String toString() {
            return "ChildCompletion[" + this.f + ", " + this.g + ']';
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.bu$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lkotlinx/coroutines/JobSupport$AwaitContinuation;", "T", "Lkotlinx/coroutines/CancellableContinuationImpl;", "delegate", "Lkotlin/coroutines/Continuation;", "job", "Lkotlinx/coroutines/JobSupport;", "(Lkotlin/coroutines/Continuation;Lkotlinx/coroutines/JobSupport;)V", "getContinuationCancellationCause", BuildConfig.FLAVOR, "parent", "Lkotlinx/coroutines/Job;", "nameString", BuildConfig.FLAVOR, "kotlinx-coroutines-core"}, k = 1, mv = {1, 4, 0})
    private static final class a<T> extends CancellableContinuationImpl<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final JobSupport f17572b;

        @Override // kotlinx.coroutines.CancellableContinuationImpl
        protected String j() {
            return "AwaitContinuation";
        }

        public a(Continuation<? super T> continuation, JobSupport jobSupport) {
            super(continuation, 1);
            this.f17572b = jobSupport;
        }

        @Override // kotlinx.coroutines.CancellableContinuationImpl
        public Throwable a(Job job) {
            Throwable thD;
            Object objQ = this.f17572b.q();
            return (!(objQ instanceof c) || (thD = ((c) objQ).d()) == null) ? objQ instanceof CompletedExceptionally ? ((CompletedExceptionally) objQ).f17674a : job.m() : thD;
        }
    }

    public final Object b(Continuation<Object> continuation) throws Throwable {
        Object objQ;
        do {
            objQ = q();
            if (!(objQ instanceof Incomplete)) {
                if (objQ instanceof CompletedExceptionally) {
                    Throwable th = ((CompletedExceptionally) objQ).f17674a;
                    if (an.c() && (continuation instanceof CoroutineStackFrame)) {
                        throw kotlinx.coroutines.internal.u.b(th, (CoroutineStackFrame) continuation);
                    }
                    throw th;
                }
                return bv.b(objQ);
            }
        } while (a(objQ) < 0);
        return c(continuation);
    }

    final /* synthetic */ Object c(Continuation<Object> continuation) {
        a aVar = new a(kotlin.coroutines.intrinsics.b.a(continuation), this);
        k.a(aVar, a((Function1<? super Throwable, kotlin.v>) new ResumeAwaitOnCompletion(this, aVar)));
        Object objH = aVar.h();
        if (objH == kotlin.coroutines.intrinsics.b.a()) {
            kotlin.coroutines.b.internal.h.c(continuation);
        }
        return objH;
    }

    public final Object q() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof OpDescriptor)) {
                return obj;
            }
            ((OpDescriptor) obj).c(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void b(kotlinx.coroutines.NodeList r8, java.lang.Throwable r9) throws java.lang.Throwable {
        /*
            r7 = this;
            r0 = 0
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            kotlinx.coroutines.internal.j r8 = (kotlinx.coroutines.internal.LockFreeLinkedListHead) r8
            java.lang.Object r1 = r8.e()
        */
        //  java.lang.String r2 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
        /*
            java.util.Objects.requireNonNull(r1, r2)
            kotlinx.coroutines.internal.l r1 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r1
        L10:
            boolean r2 = kotlin.jvm.internal.j.a(r1, r8)
            r2 = r2 ^ 1
            if (r2 == 0) goto L57
            boolean r2 = r1 instanceof kotlinx.coroutines.JobNode
            if (r2 == 0) goto L52
            r2 = r1
            kotlinx.coroutines.bt r2 = (kotlinx.coroutines.JobNode) r2
            r2.a(r9)     // Catch: java.lang.Throwable -> L23
            goto L52
        L23:
            r3 = move-exception
            if (r0 == 0) goto L2c
            kotlin.a.a(r0, r3)
            if (r0 == 0) goto L2c
            goto L52
        L2c:
            r0 = r7
            kotlinx.coroutines.bu r0 = (kotlinx.coroutines.JobSupport) r0
            kotlinx.coroutines.z r4 = new kotlinx.coroutines.z
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Exception in completion handler "
            r5.append(r6)
            r5.append(r2)
            java.lang.String r2 = " for "
            r5.append(r2)
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            r4.<init>(r0, r3)
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            kotlin.v r0 = kotlin.v.f17480a
            r0 = r4
        L52:
            kotlinx.coroutines.internal.l r1 = r1.f()
            goto L10
        L57:
            if (r0 == 0) goto L5c
            r7.a_(r0)
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobSupport.b(kotlinx.coroutines.by, java.lang.Throwable):void");
    }

    @Override // kotlinx.coroutines.Job
    public final boolean n() {
        int iA;
        do {
            iA = a(q());
            if (iA == 0) {
                return false;
            }
        } while (iA != 1);
        return true;
    }

    public final void a(JobNode<?> jobNode) {
        Object objQ;
        do {
            objQ = q();
            if (!(objQ instanceof JobNode)) {
                if (!(objQ instanceof Incomplete) || ((Incomplete) objQ).getF17561a() == null) {
                    return;
                }
                jobNode.c();
                return;
            }
            if (objQ != jobNode) {
                return;
            }
        } while (!f17571a.compareAndSet(this, objQ, bv.g));
    }

    @Override // kotlinx.coroutines.Job
    public void a(CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(i(), (Throwable) null, this);
        }
        b(cancellationException);
    }

    private final Object d(Object obj) {
        Object objA;
        do {
            Object objQ = q();
            if (!(objQ instanceof Incomplete) || ((objQ instanceof c) && ((c) objQ).c())) {
                return bv.f17583b;
            }
            objA = a(objQ, new CompletedExceptionally(i(obj), false, 2, null));
        } while (objA == bv.f17584c);
        return objA;
    }

    public final boolean g(Object obj) {
        Object objA;
        do {
            objA = a(q(), obj);
            if (objA == bv.f17583b) {
                return false;
            }
            if (objA == bv.f17582a) {
                return true;
            }
        } while (objA == bv.f17584c);
        e(objA);
        return true;
    }

    public final Object h(Object obj) {
        Object objA;
        do {
            objA = a(q(), obj);
            if (objA == bv.f17583b) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, k(obj));
            }
        } while (objA == bv.f17584c);
        return objA;
    }
}
