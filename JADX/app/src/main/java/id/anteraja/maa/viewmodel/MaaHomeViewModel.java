package id.anteraja.maa.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.af;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import d.a.a;
import id.anteraja.maa.R;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.MaaHistoryTracking;
import id.anteraja.maa.agent.model.MaaSettingsResponseBody;
import id.anteraja.maa.agent.model.NonFirebaseNotifDetail;
import id.anteraja.maa.agent.model.NonFirebaseNotifResponse;
import id.anteraja.maa.agent.model.request.TodayAchievementReqBody;
import id.anteraja.maa.agent.model.response.Achievement;
import id.anteraja.maa.agent.model.response.DisplayOutCmsnResp;
import id.anteraja.maa.agent.model.response.MaaEnableTransactionResp;
import id.anteraja.maa.agent.model.response.MaaEnableTransactionResponseBody;
import id.anteraja.maa.agent.model.response.MaaTrackingResponseBody;
import id.anteraja.maa.agent.model.response.TodayAchievementResp;
import id.anteraja.maa.agent.network.CommissionApi;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.agent.network.MaaSummaryApi;
import id.anteraja.maa.agent.utils.MaaLoginUserUtil;
import id.anteraja.maa.base.MaaMainViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.db.service.model.MaaItemValue;
import id.anteraja.maa.db.service.model.MaaPackaging;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.model.NonFirebaseNotifDb;
import id.anteraja.maa.db.service.model.UserPreference;
import id.anteraja.maa.db.service.repository.MaaItemValueRepository;
import id.anteraja.maa.db.service.repository.MaaNotificationRepository;
import id.anteraja.maa.db.service.repository.MaaPackagingsRepository;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import id.anteraja.maa.db.service.repository.NonFirebaseNotifRepository;
import id.anteraja.maa.db.service.repository.UserPreferenceRepository;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.b.internal.DebugMetadata;
import kotlin.coroutines.b.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.v;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: renamed from: id.anteraja.maa.f.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 Ð\u00012\u00020\u0001:\u0002Ð\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0011\u0010\u009c\u0001\u001a\u00030\u009d\u00012\u0007\u0010\u009e\u0001\u001a\u00020\u0014J\b\u0010\u009f\u0001\u001a\u00030\u009d\u0001J\u0007\u0010 \u0001\u001a\u00020\u0005J\b\u0010¡\u0001\u001a\u00030\u009d\u0001J\b\u0010¢\u0001\u001a\u00030\u009d\u0001J\n\u0010£\u0001\u001a\u00030\u009d\u0001H\u0002J\b\u0010¤\u0001\u001a\u00030\u009d\u0001J\n\u0010¥\u0001\u001a\u00030\u009d\u0001H\u0002J\b\u0010¦\u0001\u001a\u00030\u009d\u0001J\b\u0010§\u0001\u001a\u00030\u009d\u0001J\b\u0010\u008f\u0001\u001a\u00030\u009d\u0001J+\u0010¨\u0001\u001a\u00030\u009d\u00012\u0007\u0010©\u0001\u001a\u00020\u00142\r\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00020c0Y2\t\u0010«\u0001\u001a\u0004\u0018\u00010\u0014J\t\u0010¬\u0001\u001a\u00020\u0005H\u0002J\b\u0010\u00ad\u0001\u001a\u00030\u009d\u0001J\u0014\u0010®\u0001\u001a\u00030\u009d\u00012\b\u0010¯\u0001\u001a\u00030°\u0001H\u0002J\u0012\u0010±\u0001\u001a\u00030\u009d\u00012\b\u0010²\u0001\u001a\u00030³\u0001J\u0012\u0010´\u0001\u001a\u00030\u009d\u00012\b\u0010¯\u0001\u001a\u00030°\u0001J\u0012\u0010µ\u0001\u001a\u00030\u009d\u00012\b\u0010²\u0001\u001a\u00030³\u0001J\n\u0010¶\u0001\u001a\u00030\u009d\u0001H\u0014J\u0012\u0010·\u0001\u001a\u00030\u009d\u00012\b\u0010¯\u0001\u001a\u00030°\u0001J\u0012\u0010¸\u0001\u001a\u00030\u009d\u00012\b\u0010²\u0001\u001a\u00030¹\u0001J\u0012\u0010º\u0001\u001a\u00030\u009d\u00012\b\u0010¯\u0001\u001a\u00030°\u0001J\u0014\u0010»\u0001\u001a\u00030\u009d\u00012\b\u0010¯\u0001\u001a\u00030°\u0001H\u0002J\u0014\u0010¼\u0001\u001a\u00030\u009d\u00012\b\u0010²\u0001\u001a\u00030½\u0001H\u0002J\u0014\u0010¾\u0001\u001a\u00030\u009d\u00012\b\u0010¿\u0001\u001a\u00030°\u0001H\u0002J\u001f\u0010À\u0001\u001a\u00030\u009d\u00012\b\u0010²\u0001\u001a\u00030Á\u00012\t\u0010«\u0001\u001a\u0004\u0018\u00010\u0014H\u0002J\u0014\u0010Â\u0001\u001a\u00030\u009d\u00012\b\u0010¯\u0001\u001a\u00030°\u0001H\u0002J\u0014\u0010Ã\u0001\u001a\u00030\u009d\u00012\b\u0010²\u0001\u001a\u00030Ä\u0001H\u0002J\u0014\u0010Å\u0001\u001a\u00030\u009d\u00012\b\u0010¯\u0001\u001a\u00030°\u0001H\u0002J\u0014\u0010Æ\u0001\u001a\u00030\u009d\u00012\b\u0010²\u0001\u001a\u00030\u0089\u0001H\u0002J\u0014\u0010Ç\u0001\u001a\u00030\u009d\u00012\b\u0010¯\u0001\u001a\u00030°\u0001H\u0002J\u0014\u0010È\u0001\u001a\u00030\u009d\u00012\b\u0010²\u0001\u001a\u00030É\u0001H\u0002J\b\u0010Ê\u0001\u001a\u00030\u009d\u0001J\b\u0010Ë\u0001\u001a\u00030\u009d\u0001J\n\u0010Ì\u0001\u001a\u00030\u009d\u0001H\u0002J\u0011\u0010Í\u0001\u001a\u00030\u009d\u00012\u0007\u0010Î\u0001\u001a\u00020UJ\u0011\u0010Ï\u0001\u001a\u00030\u009d\u00012\u0007\u0010«\u0001\u001a\u00020\u0014R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0014\u0010\u0016\u001a\u00020\u0014X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0007R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0007R\u001e\u0010\u001f\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u0014X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0014\u0010'\u001a\u00020\u0014X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0018R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0007R\u001a\u0010+\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001c\u00101\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0018\"\u0004\b3\u00104R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020,0\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u0007R\u0017\u00109\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\u0007R\u0017\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\u0007R\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\u0007R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010\u0007R\u001a\u0010A\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\n\"\u0004\bB\u0010\fR\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u0007R#\u0010D\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050E0\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010\u0007R\u0017\u0010F\u001a\b\u0012\u0004\u0012\u00020,0\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010\u0007R\u0017\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\u0007R\u0017\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u0010\u0007R\u001a\u0010I\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010\n\"\u0004\bJ\u0010\fR\u0017\u0010K\u001a\b\u0012\u0004\u0012\u00020,0\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u0010\u0007R\u0017\u0010M\u001a\b\u0012\u0004\u0012\u00020,0\u0004¢\u0006\b\n\u0000\u001a\u0004\bN\u0010\u0007R\u0010\u0010O\u001a\u0004\u0018\u00010PX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010Q\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010\u0018\"\u0004\bS\u00104R\u000e\u0010T\u001a\u00020UX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020WX\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010X\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020Z\u0018\u00010Y0\u0004¢\u0006\b\n\u0000\u001a\u0004\b[\u0010\u0007R\u001d\u0010\\\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Z0Y0\u0004¢\u0006\b\n\u0000\u001a\u0004\b]\u0010\u0007R\u0017\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\b_\u0010\u0007R\u0017\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\ba\u0010\u0007R\u0017\u0010b\u001a\b\u0012\u0004\u0012\u00020c0\u0004¢\u0006\b\n\u0000\u001a\u0004\bd\u0010\u0007R\u0017\u0010e\u001a\b\u0012\u0004\u0012\u00020,0\u0004¢\u0006\b\n\u0000\u001a\u0004\bf\u0010\u0007R\u0017\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\bh\u0010\u0007R\u0014\u0010i\u001a\u00020\u0014X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bj\u0010\u0018R\u0017\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\bl\u0010\u0007R\u0010\u0010m\u001a\u0004\u0018\u00010nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010o\u001a\u00020p8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\u001e\u0010u\u001a\u00020v8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR\u001a\u0010{\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010.\"\u0004\b}\u00100R\u0017\u0010~\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010\u0007R\u0019\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0081\u0001\u0010\u0007R\u0019\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0083\u0001\u0010\u0007R\u0019\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0085\u0001\u0010\u0007R\u0019\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0087\u0001\u0010\u0007R\u001a\u0010\u0088\u0001\u001a\t\u0012\u0005\u0012\u00030\u0089\u00010\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u008a\u0001\u0010\u0007R-\u0010\u008b\u0001\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0005\u0012\u00030\u008d\u00010\u008c\u0001j\n\u0012\u0005\u0012\u00030\u008d\u0001`\u008e\u00010\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u008f\u0001\u0010\u0007R\u0019\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00020,0\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0091\u0001\u0010\u0007R\u0019\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020,0\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0093\u0001\u0010\u0007R\u0019\u0010\u0094\u0001\u001a\b\u0012\u0004\u0012\u00020,0\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0095\u0001\u0010\u0007R\u0019\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0097\u0001\u0010\u0007R\u0019\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0099\u0001\u0010\u0007R\u0016\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020P0\u009b\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Ñ\u0001"}, d2 = {"Lid/anteraja/maa/viewmodel/MaaHomeViewModel;", "Lid/anteraja/maa/base/MaaMainViewModel;", "()V", "accessGranted", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getAccessGranted", "()Landroidx/lifecycle/MutableLiveData;", "addressBookEnabled", "getAddressBookEnabled", "()Z", "setAddressBookEnabled", "(Z)V", "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "awbKey", BuildConfig.FLAVOR, "getAwbKey", "cariOrder", "getCariOrder", "()Ljava/lang/String;", "cashEnabled", "getCashEnabled", "cmsnEnabled", "getCmsnEnabled", "commisionTotal", "getCommisionTotal", "commissionApi", "Lid/anteraja/maa/agent/network/CommissionApi;", "getCommissionApi", "()Lid/anteraja/maa/agent/network/CommissionApi;", "setCommissionApi", "(Lid/anteraja/maa/agent/network/CommissionApi;)V", "createOrder", "getCreateOrder", "createOrderBiza", "getCreateOrderBiza", "createOrderEnabled", "getCreateOrderEnabled", "currentPage", BuildConfig.FLAVOR, "getCurrentPage", "()I", "setCurrentPage", "(I)V", "dbLastSync", "getDbLastSync", "setDbLastSync", "(Ljava/lang/String;)V", "disposable", "Lio/reactivex/disposables/Disposable;", "downloadProgress", "getDownloadProgress", "dropoff", "getDropoff", "dropoffSerah", "getDropoffSerah", "errorMessage", "getErrorMessage", "finishDownload", "getFinishDownload", "isFirst", "setFirst", "isInsertingOrderSetting", "isLogoutTriggered", "Lkotlin/Pair;", "isOrderSetUpdate", "isProgressRunning", "isTrackingCheckFinished", "isUpdate", "setUpdate", "lastSize", "getLastSize", "left", "getLeft", "loginUserUtil", "Lid/anteraja/maa/db/service/model/MaaUser;", "mSelectedMenu", "getMSelectedMenu", "setMSelectedMenu", "mUserPreferenceRepository", "Lid/anteraja/maa/db/service/repository/UserPreferenceRepository;", "nonFirebaseRepo", "Lid/anteraja/maa/db/service/repository/NonFirebaseNotifRepository;", "notifDbList", BuildConfig.FLAVOR, "Lid/anteraja/maa/db/service/model/NonFirebaseNotifDb;", "getNotifDbList", "notifUiList", "getNotifUiList", "orderPrefVersion", "getOrderPrefVersion", "passwordHasChanged", "getPasswordHasChanged", "priorityNotif", "Lid/anteraja/maa/agent/model/NonFirebaseNotifDetail;", "getPriorityNotif", "right", "getRight", "sakuAjaBalance", "getSakuAjaBalance", "scanOrder", "getScanOrder", "startDownloadUpdate", "getStartDownloadUpdate", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "summaryApi", "Lid/anteraja/maa/agent/network/MaaSummaryApi;", "getSummaryApi", "()Lid/anteraja/maa/agent/network/MaaSummaryApi;", "setSummaryApi", "(Lid/anteraja/maa/agent/network/MaaSummaryApi;)V", "taskApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "getTaskApi", "()Lid/anteraja/maa/agent/network/MaaDropoffApi;", "setTaskApi", "(Lid/anteraja/maa/agent/network/MaaDropoffApi;)V", "tempPage", "getTempPage", "setTempPage", "titip", "getTitip", "titipDeliveryEnabled", "getTitipDeliveryEnabled", "titipPickupEnabled", "getTitipPickupEnabled", "titipSerah", "getTitipSerah", "today", "getToday", "trackingDetails", "Lid/anteraja/maa/agent/model/response/MaaTrackingResponseBody;", "getTrackingDetails", "trackingList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaHistoryTracking;", "Lkotlin/collections/ArrayList;", "getTrackingList", "unreadIconVisibilty", "getUnreadIconVisibilty", "unreadNotifs", "getUnreadNotifs", "updateProgressVisibility", "getUpdateProgressVisibility", "updateUrl", "getUpdateUrl", "userName", "getUserName", "userRepo", "Landroidx/lifecycle/LiveData;", "checkAccess", BuildConfig.FLAVOR, "selectedMenu", "checkAgentStatus", "checkLoggedIn", "clearTracking", "count", "countUnreadNotif", "getAgentSettings", "getDisplayOutCmsn", "getNotifsDb", "getSummary", "insertNotifs", "lastUpdate", "data", "transactionType", "isPackagingEmpty", "logout", "onAllowCreateOrderFailed", "e", BuildConfig.FLAVOR, "onAllowCreateOrderSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaEnableTransactionResponseBody;", "onCheckAgentStatusFailed", "onCheckAgentStatusSuccess", "onCleared", "onGetAgentSettingsFailed", "onGetAgentSettingsSuccess", "Lid/anteraja/maa/agent/model/MaaSettingsResponseBody;", "onGetCommisionFailed", "onGetDisplayFailed", "onGetDisplaySuccess", "Lid/anteraja/maa/agent/model/response/DisplayOutCmsnResp;", "onGetNotifFailed", "error", "onGetNotifSuccess", "Lid/anteraja/maa/agent/model/NonFirebaseNotifResponse;", "onGetSummaryFailed", "onGetSummarySuccess", "Lid/anteraja/maa/agent/model/response/TodayAchievementResp;", "onGetTrackingListFailed", "onGetTrackingListSuccess", "onLogoutFailed", "onLogoutSuccess", "Lid/anteraja/maa/agent/model/CommonResponse;", "setAccountInfo", "setMenuType", "setUserName", "setUserPreferenceRepository", "userPreferenceRepository", "syncNotif", "Companion", "app_release"}, k = 1, mv = {1, 1, 15})
public final class MaaHomeViewModel extends MaaMainViewModel {
    public static final a e = new a(null);
    private boolean A;
    private final w<Boolean> B;
    private String C;
    private final w<Boolean> D;
    private final w<Boolean> E;
    private final w<String> F;
    private final w<String> G;
    private final w<String> H;
    private final w<String> I;
    private final w<Integer> J;
    private final w<MaaTrackingResponseBody> K;
    private final w<ArrayList<MaaHistoryTracking>> L;
    private final w<Boolean> M;
    private final w<Pair<Boolean, Boolean>> N;
    private final MaaUser O;
    private final LiveData<MaaUser> P;
    private final boolean Q;
    private final w<Boolean> R;
    private final w<String> S;
    private final w<Integer> T;
    private final w<Integer> U;
    private final w<Boolean> V;
    private final w<Boolean> W;
    private final NonFirebaseNotifRepository X;
    private final w<Integer> Y;
    private final w<List<NonFirebaseNotifDb>> Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaSummaryApi f16780a;
    private final w<List<NonFirebaseNotifDb>> aa;
    private final w<NonFirebaseNotifDetail> ab;
    private String ac;
    private final w<Integer> ad;
    private boolean ae;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaAgentApi f16781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MaaDropoffApi f16782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CommissionApi f16783d;
    private io.b.b.a f;
    private io.b.b.b g;
    private UserPreferenceRepository h;
    private final String i = "CARI_ORDER";
    private final String j = "CREATE_ORDER";
    private final String k = "CREATE_ORDER_BIZA";
    private final String l = "SCAN_ORDER";
    private final w<Integer> m = new w<>(8);
    private final w<Integer> n = new w<>(8);
    private final w<Integer> o = new w<>(0);
    private final w<Boolean> p = new w<>(null);
    private final w<Boolean> q = new w<>(null);
    private final w<Boolean> r = new w<>(null);
    private final w<String> s = new w<>("0");
    private final w<String> t = new w<>("0");
    private final w<String> u = new w<>("0");
    private final w<String> v = new w<>("0");
    private final w<String> w = new w<>("0");
    private final w<String> x = new w<>();
    private final w<String> y;
    private final w<Boolean> z;

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(Throwable th) {
    }

    public MaaHomeViewModel() {
        MaaUser maaUserA;
        String hasChangedPassword;
        Boolean boolValueOf = null;
        w<String> wVar = new w<>();
        this.y = wVar;
        this.z = new w<>(true);
        this.B = new w<>(false);
        this.D = new w<>(false);
        this.E = new w<>(false);
        this.F = new w<>();
        this.G = new w<>();
        this.H = new w<>("1");
        this.I = new w<>();
        this.J = new w<>(0);
        this.K = new w<>();
        this.L = new w<>();
        this.M = new w<>(false);
        this.N = new w<>(new Pair(false, false));
        LiveData<MaaUser> liveDataD = MaaLoginUserUtil.f12718d.d();
        this.O = liveDataD != null ? liveDataD.a() : null;
        LiveData<MaaUser> liveDataA = MaaUserRepository.f16690a.a().a();
        this.P = liveDataA;
        this.Q = com.d.a.a.a.a("cashEnabled", false);
        w<Boolean> wVar2 = new w<>();
        this.R = wVar2;
        this.S = new w<>();
        this.T = new w<>(0);
        this.U = new w<>(0);
        this.V = new w<>(false);
        this.W = new w<>(true);
        this.X = new NonFirebaseNotifRepository();
        this.Y = new w<>(0);
        this.Z = new w<>(null);
        this.aa = new w<>();
        this.ab = new w<>();
        this.ac = BuildConfig.FLAVOR;
        this.ad = new w<>(0);
        this.ae = true;
        MaaUser maaUserA2 = liveDataA.a();
        if (!kotlin.jvm.internal.j.a((Object) (maaUserA2 != null ? maaUserA2.getHasChangedPassword() : null), (Object) BuildConfig.FLAVOR) && (maaUserA = liveDataA.a()) != null && (hasChangedPassword = maaUserA.getHasChangedPassword()) != null) {
            boolValueOf = Boolean.valueOf(Boolean.parseBoolean(hasChangedPassword));
        }
        wVar2.b(boolValueOf);
        wVar.b(StringUtils.f16651a.j("EEEE, dd MMMM yyyy"));
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.a$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/viewmodel/MaaHomeViewModel$Companion;", BuildConfig.FLAVOR, "()V", "SIZE", BuildConfig.FLAVOR, "app_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getJ() {
        return this.j;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getL() {
        return this.l;
    }

    public final w<Integer> e() {
        return this.m;
    }

    public final w<Integer> f() {
        return this.n;
    }

    public final w<Integer> g() {
        return this.o;
    }

    public final w<Boolean> h() {
        return this.q;
    }

    public final w<Boolean> i() {
        return this.r;
    }

    public final w<String> j() {
        return this.s;
    }

    public final w<String> k() {
        return this.t;
    }

    public final w<String> l() {
        return this.u;
    }

    public final w<String> m() {
        return this.v;
    }

    public final w<String> n() {
        return this.w;
    }

    public final w<String> o() {
        return this.x;
    }

    public final w<String> p() {
        return this.y;
    }

    public final w<Boolean> q() {
        return this.z;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final boolean getA() {
        return this.A;
    }

    public final w<Boolean> s() {
        return this.B;
    }

    public final void a(String str) {
        this.C = str;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getC() {
        return this.C;
    }

    public final w<Boolean> u() {
        return this.D;
    }

    public final w<String> v() {
        return this.F;
    }

    public final w<String> w() {
        return this.G;
    }

    public final w<String> x() {
        return this.H;
    }

    public final w<String> y() {
        return this.I;
    }

    public final w<Integer> z() {
        return this.J;
    }

    public final w<ArrayList<MaaHistoryTracking>> A() {
        return this.L;
    }

    public final w<Boolean> B() {
        return this.M;
    }

    public final w<Pair<Boolean, Boolean>> C() {
        return this.N;
    }

    public final w<Boolean> D() {
        return this.R;
    }

    public final w<String> E() {
        return this.S;
    }

    public final w<Boolean> F() {
        return this.V;
    }

    public final w<Integer> G() {
        return this.Y;
    }

    public final w<List<NonFirebaseNotifDb>> H() {
        return this.Z;
    }

    public final w<List<NonFirebaseNotifDb>> I() {
        return this.aa;
    }

    public final w<NonFirebaseNotifDetail> J() {
        return this.ab;
    }

    public final boolean K() {
        return this.O != null;
    }

    public final void a(UserPreferenceRepository userPreferenceRepository) {
        kotlin.jvm.internal.j.c(userPreferenceRepository, "userPreferenceRepository");
        this.h = userPreferenceRepository;
    }

    public final void L() {
        V();
        if (this.R.a() == null) {
            P();
        }
        if (U()) {
            R();
        }
    }

    private final boolean U() {
        List<MaaPackaging> listA = MaaPackagingsRepository.f16687a.a().a().a();
        if (listA == null) {
            kotlin.jvm.internal.j.a();
        }
        return listA.isEmpty();
    }

    public final void M() {
        int iValueOf;
        this.Z.b(this.X.b().a());
        this.ac = this.X.a();
        w<Integer> wVar = this.Y;
        List<NonFirebaseNotifDb> listA = this.Z.a();
        if (listA == null) {
            iValueOf = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listA) {
                if (!((NonFirebaseNotifDb) obj).getRead()) {
                    arrayList.add(obj);
                }
            }
            iValueOf = Integer.valueOf(arrayList.size());
        }
        wVar.b(iValueOf);
    }

    private final void V() {
        Integer numA = MaaNotificationRepository.f16685a.a().b().a();
        if (numA == null) {
            numA = 0;
        }
        kotlin.jvm.internal.j.a((Object) numA, "MaaNotificationRepositor…icationCount().value ?: 0");
        this.m.b(numA.intValue() <= 0 ? 8 : 0);
    }

    public final void c(String str) {
        kotlin.jvm.internal.j.c(str, "transactionType");
        MaaAgentApi maaAgentApi = this.f16781b;
        if (maaAgentApi == null) {
            kotlin.jvm.internal.j.b("agentApi");
        }
        io.b.b.b bVarA = maaAgentApi.a(40).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new o(str), new p());
        kotlin.jvm.internal.j.a((Object) bVarA, "commision\n            .o…{ onGetNotifFailed(it) })");
        io.b.b.a aVar = this.f;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.a$o */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/NonFirebaseNotifResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class o<T> implements io.b.d.d<NonFirebaseNotifResponse> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f16801b;

        o(String str) {
            this.f16801b = str;
        }

        @Override // io.b.d.d
        public final void a(NonFirebaseNotifResponse nonFirebaseNotifResponse) {
            MaaHomeViewModel maaHomeViewModel = MaaHomeViewModel.this;
            kotlin.jvm.internal.j.a((Object) nonFirebaseNotifResponse, "it");
            maaHomeViewModel.a(nonFirebaseNotifResponse, this.f16801b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.a$p */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class p<T> implements io.b.d.d<Throwable> {
        p() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaHomeViewModel maaHomeViewModel = MaaHomeViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaHomeViewModel.c(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(NonFirebaseNotifResponse nonFirebaseNotifResponse, String str) {
        if (kotlin.jvm.internal.j.a((Object) nonFirebaseNotifResponse.getInfo(), (Object) "OK")) {
            this.ab.b(nonFirebaseNotifResponse.getContent().getPriorityNotification());
            if (str == null) {
                return;
            }
            int iHashCode = str.hashCode();
            if (iHashCode == 2252048) {
                if (!str.equals("INIT") || nonFirebaseNotifResponse.getContent().getLastUpdate() == null || nonFirebaseNotifResponse.getContent().getDetail() == null) {
                    return;
                }
                try {
                    String lastUpdate = nonFirebaseNotifResponse.getContent().getLastUpdate();
                    if (lastUpdate == null) {
                        kotlin.jvm.internal.j.a();
                    }
                    List<NonFirebaseNotifDetail> detail = nonFirebaseNotifResponse.getContent().getDetail();
                    if (detail == null) {
                        kotlin.jvm.internal.j.a();
                    }
                    a(lastUpdate, detail, "INIT");
                    return;
                } catch (Exception e2) {
                    this.F.b(e2.getMessage());
                    return;
                }
            }
            if (iHashCode == 2560667 && str.equals("SYNC") && nonFirebaseNotifResponse.getContent().getLastUpdate() != null && nonFirebaseNotifResponse.getContent().getDetail() != null) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault());
                Date date = simpleDateFormat.parse(this.ac);
                Date date2 = simpleDateFormat.parse(nonFirebaseNotifResponse.getContent().getLastUpdate());
                if (date == null || (!kotlin.jvm.internal.j.a(date, date2))) {
                    try {
                        List<NonFirebaseNotifDetail> detail2 = nonFirebaseNotifResponse.getContent().getDetail();
                        if (detail2 == null) {
                            kotlin.jvm.internal.j.a();
                        }
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : detail2) {
                            NonFirebaseNotifDetail nonFirebaseNotifDetail = (NonFirebaseNotifDetail) obj;
                            List<NonFirebaseNotifDb> listA = this.Z.a();
                            if (listA == null) {
                                kotlin.jvm.internal.j.a();
                            }
                            kotlin.jvm.internal.j.a((Object) listA, "notifDbList.value!!");
                            List<NonFirebaseNotifDb> list = listA;
                            boolean z = false;
                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                Iterator<T> it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    if (kotlin.jvm.internal.j.a((Object) nonFirebaseNotifDetail.getId(), (Object) ((NonFirebaseNotifDb) it.next()).getNotificationId())) {
                                        z = true;
                                        break;
                                    }
                                }
                            }
                            if (!z) {
                                arrayList.add(obj);
                            }
                        }
                        ArrayList arrayList2 = arrayList;
                        if (!arrayList2.isEmpty()) {
                            String lastUpdate2 = nonFirebaseNotifResponse.getContent().getLastUpdate();
                            if (lastUpdate2 == null) {
                                kotlin.jvm.internal.j.a();
                            }
                            a(lastUpdate2, arrayList2, "SYNC");
                        }
                    } catch (Exception e3) {
                        this.F.b(e3.getMessage());
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.F;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.a$l */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(b = "MaaHomeViewModel.kt", c = {}, d = "invokeSuspend", e = "id.anteraja.maa.viewmodel.MaaHomeViewModel$insertNotifs$1")
    static final class l extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super v>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16794a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f16796c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f16797d;
        private CoroutineScope e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(List list, String str, Continuation continuation) {
            super(2, continuation);
            this.f16796c = list;
            this.f16797d = str;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object a(CoroutineScope coroutineScope, Continuation<? super v> continuation) {
            return ((l) a((Object) coroutineScope, (Continuation<?>) continuation)).a(v.f17480a);
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Continuation<v> a(Object obj, Continuation<?> continuation) {
            kotlin.jvm.internal.j.c(continuation, "completion");
            l lVar = MaaHomeViewModel.this.new l(this.f16796c, this.f16797d, continuation);
            lVar.e = (CoroutineScope) obj;
            return lVar;
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Object a(Object obj) {
            kotlin.coroutines.intrinsics.b.a();
            if (this.f16794a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.p.a(obj);
            NonFirebaseNotifRepository nonFirebaseNotifRepository = MaaHomeViewModel.this.X;
            List<NonFirebaseNotifDetail> list = this.f16796c;
            ArrayList arrayList = new ArrayList(kotlin.collections.j.a((Iterable) list, 10));
            for (NonFirebaseNotifDetail nonFirebaseNotifDetail : list) {
                arrayList.add(new NonFirebaseNotifDb(0, nonFirebaseNotifDetail.getId(), this.f16797d, nonFirebaseNotifDetail.getTitle(), nonFirebaseNotifDetail.getFileUrl(), nonFirebaseNotifDetail.getDesc(), nonFirebaseNotifDetail.getValidFrom(), false));
            }
            nonFirebaseNotifRepository.a(arrayList);
            return v.f17480a;
        }
    }

    public final void a(String str, List<NonFirebaseNotifDetail> list, String str2) {
        int iValueOf;
        List<NonFirebaseNotifDb> listB;
        NonFirebaseNotifDb nonFirebaseNotifDbCopy;
        kotlin.jvm.internal.j.c(str, "lastUpdate");
        kotlin.jvm.internal.j.c(list, "data");
        kotlinx.coroutines.f.a(af.a(this), Dispatchers.c(), null, new l(list, str, null), 2, null);
        if (str2 != null) {
            int iHashCode = str2.hashCode();
            if (iHashCode != 2252048) {
                if (iHashCode == 2560667 && str2.equals("SYNC")) {
                    List<NonFirebaseNotifDetail> list2 = list;
                    ArrayList arrayList = new ArrayList(kotlin.collections.j.a((Iterable) list2, 10));
                    for (NonFirebaseNotifDetail nonFirebaseNotifDetail : list2) {
                        arrayList.add(new NonFirebaseNotifDb(0, nonFirebaseNotifDetail.getId(), str, nonFirebaseNotifDetail.getTitle(), nonFirebaseNotifDetail.getFileUrl(), nonFirebaseNotifDetail.getDesc(), nonFirebaseNotifDetail.getValidFrom(), false));
                    }
                    ArrayList arrayList2 = arrayList;
                    List<NonFirebaseNotifDb> listA = this.aa.a();
                    if (listA != null) {
                        List<NonFirebaseNotifDb> list3 = listA;
                        ArrayList arrayList3 = new ArrayList(kotlin.collections.j.a((Iterable) list3, 10));
                        for (NonFirebaseNotifDb nonFirebaseNotifDb : list3) {
                            if (nonFirebaseNotifDb != null) {
                                nonFirebaseNotifDbCopy = nonFirebaseNotifDb.copy((255 & 1) != 0 ? nonFirebaseNotifDb.id : 0, (255 & 2) != 0 ? nonFirebaseNotifDb.notificationId : null, (255 & 4) != 0 ? nonFirebaseNotifDb.lastSyncTime : null, (255 & 8) != 0 ? nonFirebaseNotifDb.title : null, (255 & 16) != 0 ? nonFirebaseNotifDb.fileUrl : null, (255 & 32) != 0 ? nonFirebaseNotifDb.description : null, (255 & 64) != 0 ? nonFirebaseNotifDb.validFrom : null, (255 & 128) != 0 ? nonFirebaseNotifDb.read : false);
                            } else {
                                nonFirebaseNotifDbCopy = null;
                            }
                            arrayList3.add(nonFirebaseNotifDbCopy);
                        }
                        listB = kotlin.collections.j.b((Collection) arrayList3);
                    } else {
                        listB = null;
                    }
                    if (listB != null) {
                        listB.addAll(0, arrayList2);
                    }
                    this.aa.b(listB);
                }
            } else if (str2.equals("INIT")) {
                w<List<NonFirebaseNotifDb>> wVar = this.aa;
                List<NonFirebaseNotifDetail> list4 = list;
                ArrayList arrayList4 = new ArrayList(kotlin.collections.j.a((Iterable) list4, 10));
                for (NonFirebaseNotifDetail nonFirebaseNotifDetail2 : list4) {
                    arrayList4.add(new NonFirebaseNotifDb(0, nonFirebaseNotifDetail2.getId(), str, nonFirebaseNotifDetail2.getTitle(), nonFirebaseNotifDetail2.getFileUrl(), nonFirebaseNotifDetail2.getDesc(), nonFirebaseNotifDetail2.getValidFrom(), false));
                }
                wVar.b(arrayList4);
            }
        }
        w<Integer> wVar2 = this.Y;
        List<NonFirebaseNotifDb> listA2 = this.aa.a();
        if (listA2 == null) {
            iValueOf = 0;
        } else {
            ArrayList arrayList5 = new ArrayList();
            for (Object obj : listA2) {
                if (!((NonFirebaseNotifDb) obj).getRead()) {
                    arrayList5.add(obj);
                }
            }
            iValueOf = Integer.valueOf(arrayList5.size());
        }
        wVar2.b(iValueOf);
    }

    public final void N() {
        String createOrderEnabled;
        String mitraDispatchDeliveryEnabled;
        String mitraTitipPickupEnabled;
        w<Boolean> wVar = this.q;
        MaaUser maaUserA = this.P.a();
        boolean zValueOf = false;
        wVar.b((maaUserA == null || (mitraTitipPickupEnabled = maaUserA.getMitraTitipPickupEnabled()) == null) ? false : Boolean.valueOf(Boolean.parseBoolean(mitraTitipPickupEnabled)));
        w<Boolean> wVar2 = this.r;
        MaaUser maaUserA2 = this.P.a();
        wVar2.b((maaUserA2 == null || (mitraDispatchDeliveryEnabled = maaUserA2.getMitraDispatchDeliveryEnabled()) == null) ? false : Boolean.valueOf(Boolean.parseBoolean(mitraDispatchDeliveryEnabled)));
        w<Boolean> wVar3 = this.p;
        MaaUser maaUserA3 = this.P.a();
        if (maaUserA3 != null && (createOrderEnabled = maaUserA3.getCreateOrderEnabled()) != null) {
            zValueOf = Boolean.valueOf(Boolean.parseBoolean(createOrderEnabled));
        }
        wVar3.b(zValueOf);
    }

    public final void O() {
        if (K()) {
            W();
            Q();
            X();
        }
    }

    private final void W() {
        MaaUser maaUser = this.O;
        w<String> wVar = this.x;
        StringBuilder sb = new StringBuilder();
        sb.append("Hi, ");
        sb.append(maaUser != null ? maaUser.getName() : null);
        wVar.b(sb.toString());
    }

    private final void X() {
        MaaUser maaUserA = this.P.a();
        if (maaUserA == null) {
            kotlin.jvm.internal.j.a();
        }
        String agentId = maaUserA.getAgentId();
        HashMap map = new HashMap();
        CommissionApi commissionApi = this.f16783d;
        if (commissionApi == null) {
            kotlin.jvm.internal.j.b("commissionApi");
        }
        io.b.b.b bVarA = commissionApi.a(agentId, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new h(), new i());
        kotlin.jvm.internal.j.a((Object) bVarA, "submission\n             …onGetDisplayFailed(it) })");
        io.b.b.a aVar = this.f;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.a$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/DisplayOutCmsnResp;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements io.b.d.d<DisplayOutCmsnResp> {
        h() {
        }

        @Override // io.b.d.d
        public final void a(DisplayOutCmsnResp displayOutCmsnResp) {
            MaaHomeViewModel maaHomeViewModel = MaaHomeViewModel.this;
            kotlin.jvm.internal.j.a((Object) displayOutCmsnResp, "it");
            maaHomeViewModel.a(displayOutCmsnResp);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.a$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements io.b.d.d<Throwable> {
        i() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaHomeViewModel maaHomeViewModel = MaaHomeViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaHomeViewModel.d(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(DisplayOutCmsnResp displayOutCmsnResp) {
        if (kotlin.jvm.internal.j.a((Object) displayOutCmsnResp.getInfo(), (Object) "OK")) {
            this.B.b(Boolean.valueOf(displayOutCmsnResp.getContent().getToggleDisplayOut()));
        }
    }

    public final void P() {
        HashMap map = new HashMap();
        MaaUser maaUserA = this.P.a();
        if (maaUserA == null) {
            kotlin.jvm.internal.j.a();
        }
        String agentStaffId = maaUserA.getAgentStaffId();
        MaaAgentApi maaAgentApi = this.f16781b;
        if (maaAgentApi == null) {
            kotlin.jvm.internal.j.b("agentApi");
        }
        io.b.b.b bVarA = maaAgentApi.b(agentStaffId, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new d(), new e());
        kotlin.jvm.internal.j.a((Object) bVarA, "submission\n            .…kAgentStatusFailed(it) })");
        io.b.b.a aVar = this.f;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.a$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaEnableTransactionResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<MaaEnableTransactionResponseBody> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(MaaEnableTransactionResponseBody maaEnableTransactionResponseBody) {
            MaaHomeViewModel maaHomeViewModel = MaaHomeViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaEnableTransactionResponseBody, "it");
            maaHomeViewModel.a(maaEnableTransactionResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.a$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<Throwable> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaHomeViewModel maaHomeViewModel = MaaHomeViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaHomeViewModel.a(th);
        }
    }

    public final void a(MaaEnableTransactionResponseBody maaEnableTransactionResponseBody) {
        kotlin.jvm.internal.j.c(maaEnableTransactionResponseBody, "response");
        if (kotlin.jvm.internal.j.a((Object) maaEnableTransactionResponseBody.getInfo(), (Object) "OK") && (!kotlin.jvm.internal.j.a((Object) this.R.a(), (Object) true))) {
            this.R.b(Boolean.valueOf(maaEnableTransactionResponseBody.getContent().getHasChangedPassword()));
        }
    }

    public final void a(Throwable th) {
        kotlin.jvm.internal.j.c(th, "e");
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.F;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.E.b(false);
    }

    public final void d(String str) {
        kotlin.jvm.internal.j.c(str, "selectedMenu");
        Boolean boolA = this.E.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.E.b(true);
        this.C = str;
        MaaUser maaUserA = this.P.a();
        if (maaUserA == null) {
            kotlin.jvm.internal.j.a();
        }
        String agentStaffId = maaUserA.getAgentStaffId();
        HashMap map = new HashMap();
        MaaAgentApi maaAgentApi = this.f16781b;
        if (maaAgentApi == null) {
            kotlin.jvm.internal.j.b("agentApi");
        }
        io.b.b.b bVarA = maaAgentApi.b(agentStaffId, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new b(), new c());
        kotlin.jvm.internal.j.a((Object) bVarA, "submission\n             …wCreateOrderFailed(it) })");
        io.b.b.a aVar = this.f;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.a$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaEnableTransactionResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<MaaEnableTransactionResponseBody> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(MaaEnableTransactionResponseBody maaEnableTransactionResponseBody) {
            MaaHomeViewModel maaHomeViewModel = MaaHomeViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaEnableTransactionResponseBody, "it");
            maaHomeViewModel.b(maaEnableTransactionResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.a$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<Throwable> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaHomeViewModel maaHomeViewModel = MaaHomeViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaHomeViewModel.e(th);
        }
    }

    public final void b(MaaEnableTransactionResponseBody maaEnableTransactionResponseBody) {
        kotlin.jvm.internal.j.c(maaEnableTransactionResponseBody, "response");
        if (kotlin.jvm.internal.j.a((Object) maaEnableTransactionResponseBody.getInfo(), (Object) "OK")) {
            MaaEnableTransactionResp content = maaEnableTransactionResponseBody.getContent();
            this.A = content.getAddressBookEnabled();
            if (content.getPendingContractTermination()) {
                this.F.b("Anda Sudah Mengajukan Terminate Contract");
                this.E.b(false);
                this.z.b(false);
            } else {
                if (content.getDisableCreateOrderClosedTime()) {
                    if (content.getClosedTime()) {
                        this.F.b("Maaf Waktu Operasi Telah Berakhir");
                        this.E.b(false);
                        this.z.b(false);
                        return;
                    } else {
                        this.E.b(false);
                        this.z.b(true);
                        return;
                    }
                }
                this.F.b("request access create order failed");
                this.E.b(false);
                this.z.b(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.F;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
    }

    public final void Q() {
        String agentNik;
        Boolean boolA = this.E.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.E.b(true);
        MaaUser maaUserA = this.P.a();
        if (maaUserA == null || (agentNik = maaUserA.getAgentNik()) == null) {
            agentNik = BuildConfig.FLAVOR;
        }
        TodayAchievementReqBody todayAchievementReqBody = new TodayAchievementReqBody(agentNik);
        HashMap map = new HashMap();
        CommissionApi commissionApi = this.f16783d;
        if (commissionApi == null) {
            kotlin.jvm.internal.j.b("commissionApi");
        }
        this.g = commissionApi.a(todayAchievementReqBody, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new j(), new k());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.a$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/TodayAchievementResp;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements io.b.d.d<TodayAchievementResp> {
        j() {
        }

        @Override // io.b.d.d
        public final void a(TodayAchievementResp todayAchievementResp) {
            MaaHomeViewModel maaHomeViewModel = MaaHomeViewModel.this;
            kotlin.jvm.internal.j.a((Object) todayAchievementResp, "it");
            maaHomeViewModel.a(todayAchievementResp);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.a$k */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class k<T> implements io.b.d.d<Throwable> {
        k() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaHomeViewModel maaHomeViewModel = MaaHomeViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaHomeViewModel.f(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(TodayAchievementResp todayAchievementResp) {
        if (kotlin.jvm.internal.j.a((Object) todayAchievementResp.getInfo(), (Object) "OK")) {
            this.s.b(String.valueOf(((Achievement) kotlin.collections.j.d((List) todayAchievementResp.getContent().getValue())).getDropoffOutstanding()));
            this.t.b(String.valueOf(((Achievement) kotlin.collections.j.d((List) todayAchievementResp.getContent().getValue())).getDropoffCompleted()));
            this.u.b(String.valueOf(((Achievement) kotlin.collections.j.d((List) todayAchievementResp.getContent().getValue())).getTitipOutstanding()));
            this.v.b(String.valueOf(((Achievement) kotlin.collections.j.d((List) todayAchievementResp.getContent().getValue())).getTitipCompleted()));
            this.S.b(CommonLib.f16471b.a().getString(R.string.maa_label_price, StringUtils.f16651a.d(String.valueOf(((Achievement) kotlin.collections.j.d((List) todayAchievementResp.getContent().getValue())).getTotalCommission()))));
        } else {
            this.s.b("0");
            this.t.b("0");
            this.u.b("0");
            this.v.b("0");
            this.S.b(CommonLib.f16471b.a().getString(R.string.maa_label_price, StringUtils.f16651a.d("0")));
        }
        this.E.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(Throwable th) {
        this.s.b("0");
        this.t.b("0");
        this.u.b("0");
        this.v.b("0");
        boolean z = true;
        this.S.b(CommonLib.f16471b.a().getString(R.string.maa_label_price, StringUtils.f16651a.d("0")));
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.F;
        String str = strA;
        if (str != null && str.length() != 0) {
            z = false;
        }
        if (z) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.E.b(false);
    }

    public final void R() {
        Boolean boolA = this.D.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        HashMap map = new HashMap();
        MaaUser maaUserA = this.P.a();
        if (maaUserA == null) {
            kotlin.jvm.internal.j.a();
        }
        String agentStaffId = maaUserA.getAgentStaffId();
        MaaAgentApi maaAgentApi = this.f16781b;
        if (maaAgentApi == null) {
            kotlin.jvm.internal.j.b("agentApi");
        }
        io.b.b.b bVarA = maaAgentApi.c(agentStaffId, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new f(), new g());
        kotlin.jvm.internal.j.a((Object) bVarA, "commision\n              …gentSettingsFailed(it) })");
        io.b.b.a aVar = this.f;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.a$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/MaaSettingsResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements io.b.d.d<MaaSettingsResponseBody> {
        f() {
        }

        @Override // io.b.d.d
        public final void a(MaaSettingsResponseBody maaSettingsResponseBody) {
            MaaHomeViewModel maaHomeViewModel = MaaHomeViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaSettingsResponseBody, "it");
            maaHomeViewModel.a(maaSettingsResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.a$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements io.b.d.d<Throwable> {
        g() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaHomeViewModel maaHomeViewModel = MaaHomeViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaHomeViewModel.b(th);
        }
    }

    public final void a(MaaSettingsResponseBody maaSettingsResponseBody) {
        kotlin.jvm.internal.j.c(maaSettingsResponseBody, "response");
        if (kotlin.jvm.internal.j.a((Object) maaSettingsResponseBody.getInfo(), (Object) "OK")) {
            Integer numA = this.J.a();
            if (numA != null && numA.intValue() == 3) {
                this.D.b(true);
                if (!maaSettingsResponseBody.getContent().getPackingSize().isEmpty()) {
                    MaaPackagingsRepository.f16687a.a().a(maaSettingsResponseBody.getContent().getPackingSize());
                }
                if (!maaSettingsResponseBody.getContent().getInsuranceItemValue().isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = maaSettingsResponseBody.getContent().getInsuranceItemValue().iterator();
                    while (it.hasNext()) {
                        arrayList.add(new MaaItemValue(((Number) it.next()).intValue()));
                    }
                    MaaItemValueRepository.f16682a.a().a(arrayList);
                }
                if ((!maaSettingsResponseBody.getContent().getPackingSize().isEmpty()) && (!maaSettingsResponseBody.getContent().getInsuranceItemValue().isEmpty())) {
                    String strA = this.H.a();
                    if (strA == null) {
                        kotlin.jvm.internal.j.a();
                    }
                    kotlin.jvm.internal.j.a((Object) strA, "orderPrefVersion.value!!");
                    UserPreference userPreference = new UserPreference("orderSettingVersion", strA);
                    UserPreferenceRepository userPreferenceRepository = this.h;
                    if (userPreferenceRepository == null) {
                        kotlin.jvm.internal.j.b("mUserPreferenceRepository");
                    }
                    userPreferenceRepository.a(userPreference);
                }
                this.D.b(false);
                return;
            }
            if (numA != null && numA.intValue() == 1) {
                this.D.b(true);
                if (!maaSettingsResponseBody.getContent().getPackingSize().isEmpty()) {
                    MaaPackagingsRepository.f16687a.a().b();
                    MaaPackagingsRepository.f16687a.a().a(maaSettingsResponseBody.getContent().getPackingSize());
                }
                if (!maaSettingsResponseBody.getContent().getInsuranceItemValue().isEmpty()) {
                    MaaItemValueRepository.f16682a.a().b();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it2 = maaSettingsResponseBody.getContent().getInsuranceItemValue().iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(new MaaItemValue(((Number) it2.next()).intValue()));
                    }
                    MaaItemValueRepository.f16682a.a().a(arrayList2);
                }
                if ((!maaSettingsResponseBody.getContent().getPackingSize().isEmpty()) && (!maaSettingsResponseBody.getContent().getInsuranceItemValue().isEmpty())) {
                    String strA2 = this.H.a();
                    if (strA2 == null) {
                        kotlin.jvm.internal.j.a();
                    }
                    kotlin.jvm.internal.j.a((Object) strA2, "orderPrefVersion.value!!");
                    UserPreference userPreference2 = new UserPreference("orderSettingVersion", strA2);
                    UserPreferenceRepository userPreferenceRepository2 = this.h;
                    if (userPreferenceRepository2 == null) {
                        kotlin.jvm.internal.j.b("mUserPreferenceRepository");
                    }
                    userPreferenceRepository2.a(userPreference2);
                }
                this.D.b(false);
            }
        }
    }

    public final void b(Throwable th) {
        kotlin.jvm.internal.j.c(th, "e");
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.F;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.D.b(false);
        a.b bVarA = d.a.a.a("BLN-AgentSettingsFailed");
        String message = th.getMessage();
        if (message == null) {
            message = "unknown message";
        }
        bVarA.a(message, new Object[0]);
    }

    public final void S() {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        LiveData<MaaUser> liveDataD = MaaLoginUserUtil.f12718d.d();
        MaaUser maaUserA = liveDataD != null ? liveDataD.a() : null;
        if (maaUserA == null) {
            kotlin.jvm.internal.j.a();
        }
        map2.put("agent_staff_id", maaUserA.getAgentStaffId());
        MaaAgentApi maaAgentApi = this.f16781b;
        if (maaAgentApi == null) {
            kotlin.jvm.internal.j.b("agentApi");
        }
        io.b.b.b bVarA = maaAgentApi.b(map2, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new m(), new n());
        kotlin.jvm.internal.j.a((Object) bVarA, "logout\n            .obse…  { onLogoutFailed(it) })");
        io.b.b.a aVar = this.f;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.a$m */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/CommonResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class m<T> implements io.b.d.d<CommonResponse> {
        m() {
        }

        @Override // io.b.d.d
        public final void a(CommonResponse commonResponse) {
            MaaHomeViewModel maaHomeViewModel = MaaHomeViewModel.this;
            kotlin.jvm.internal.j.a((Object) commonResponse, "it");
            maaHomeViewModel.a(commonResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.f.a$n */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class n<T> implements io.b.d.d<Throwable> {
        n() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaHomeViewModel maaHomeViewModel = MaaHomeViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaHomeViewModel.g(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(CommonResponse commonResponse) {
        if (kotlin.jvm.internal.j.a((Object) commonResponse.getInfo(), (Object) "OK")) {
            this.N.b(new Pair<>(true, true));
        } else {
            this.N.b(new Pair<>(true, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(Throwable th) {
        this.N.b(new Pair<>(true, false));
    }

    @Override // androidx.lifecycle.ae
    protected void T_() {
        super.T_();
        io.b.b.a aVar = this.f;
        if (aVar != null) {
            aVar.c();
        }
    }

    public final void T() {
        this.I.b(BuildConfig.FLAVOR);
    }
}
