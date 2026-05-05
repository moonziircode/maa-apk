package id.anteraja.maa.agent.viewmodel;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.AddressInfo;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.MaaAddress;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.MaaTariff;
import id.anteraja.maa.agent.model.SenderRecipient;
import id.anteraja.maa.agent.model.request.ClientData;
import id.anteraja.maa.agent.model.request.MaaCreateBizaTaskReqBody;
import id.anteraja.maa.agent.model.request.MaaCreateTaskRequestBody;
import id.anteraja.maa.agent.model.response.MaaInsuranceFeeResponseBody;
import id.anteraja.maa.agent.model.response.MaaItemCategoriesResponseBody;
import id.anteraja.maa.agent.model.response.MaaItemCategory;
import id.anteraja.maa.agent.model.response.MaaTariffResponseBody;
import id.anteraja.maa.agent.model.response.PlatformInfo;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.agent.network.MaaTaskApi;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.db.service.model.District;
import id.anteraja.maa.db.service.model.MaaItemValue;
import id.anteraja.maa.db.service.model.MaaPackaging;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaItemValueRepository;
import id.anteraja.maa.db.service.repository.MaaPackagingsRepository;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.n;
import org.json.JSONObject;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.aw, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0006\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001b\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b$\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0011\u0010Ü\u0001\u001a\u00030Ý\u00012\u0007\u0010Þ\u0001\u001a\u00020\tJ\b\u0010ß\u0001\u001a\u00030Ý\u0001J\b\u0010à\u0001\u001a\u00030Ý\u0001J\b\u0010á\u0001\u001a\u00030Ý\u0001J\b\u0010â\u0001\u001a\u00030Ý\u0001J\b\u0010ã\u0001\u001a\u00030Ý\u0001J\b\u0010ä\u0001\u001a\u00030Ý\u0001J\b\u0010å\u0001\u001a\u00030Ý\u0001J\b\u0010æ\u0001\u001a\u00030Ý\u0001J\b\u0010ç\u0001\u001a\u00030Ý\u0001J\t\u0010³\u0001\u001a\u0004\u0018\u00010\u0012J\u0012\u0010è\u0001\u001a\u00030Ý\u00012\b\u0010é\u0001\u001a\u00030\u008c\u0001J\u0007\u0010ê\u0001\u001a\u00020\tJ\u0007\u0010ë\u0001\u001a\u00020\tJ\u0007\u0010ì\u0001\u001a\u00020\tJ\u0007\u0010í\u0001\u001a\u00020\tJ\t\u0010î\u0001\u001a\u00020\tH\u0002J\"\u0010ï\u0001\u001a\u00020\t2\u0007\u0010ð\u0001\u001a\u00020\u00122\u0007\u0010ñ\u0001\u001a\u00020\u00122\u0007\u0010ò\u0001\u001a\u00020\u0012J\u0007\u0010ó\u0001\u001a\u00020\tJ\u0007\u0010ô\u0001\u001a\u00020\tJ\b\u0010õ\u0001\u001a\u00030Ý\u0001J\n\u0010ö\u0001\u001a\u00030Ý\u0001H\u0014J\u0014\u0010÷\u0001\u001a\u00030Ý\u00012\b\u0010ø\u0001\u001a\u00030ù\u0001H\u0002J\u0014\u0010ú\u0001\u001a\u00030Ý\u00012\b\u0010û\u0001\u001a\u00030ü\u0001H\u0002J\u0014\u0010ý\u0001\u001a\u00030Ý\u00012\b\u0010ø\u0001\u001a\u00030ù\u0001H\u0002J\u0014\u0010þ\u0001\u001a\u00030Ý\u00012\b\u0010û\u0001\u001a\u00030ÿ\u0001H\u0002J\u0014\u0010\u0080\u0002\u001a\u00030Ý\u00012\b\u0010ø\u0001\u001a\u00030ù\u0001H\u0002J\u0014\u0010\u0081\u0002\u001a\u00030Ý\u00012\b\u0010û\u0001\u001a\u00030\u0082\u0002H\u0002J\u0014\u0010\u0083\u0002\u001a\u00030Ý\u00012\b\u0010ø\u0001\u001a\u00030ù\u0001H\u0002J\u0014\u0010\u0084\u0002\u001a\u00030Ý\u00012\b\u0010û\u0001\u001a\u00030ÿ\u0001H\u0002J\u0012\u0010\u0085\u0002\u001a\u00030Ý\u00012\b\u0010ø\u0001\u001a\u00030ù\u0001J\u0012\u0010\u0086\u0002\u001a\u00030Ý\u00012\b\u0010û\u0001\u001a\u00030\u0087\u0002J\b\u0010\u0088\u0002\u001a\u00030Ý\u0001J\b\u0010\u0089\u0002\u001a\u00030Ý\u0001J\b\u0010\u008a\u0002\u001a\u00030Ý\u0001J\b\u0010\u008b\u0002\u001a\u00030Ý\u0001J\b\u0010\u008c\u0002\u001a\u00030Ý\u0001J\b\u0010\u008d\u0002\u001a\u00030Ý\u0001J\b\u0010\u008e\u0002\u001a\u00030Ý\u0001J\n\u0010\u008f\u0002\u001a\u00030Ý\u0001H\u0002J\u0014\u0010\u0090\u0002\u001a\u00030Ý\u00012\b\u0010\u0091\u0002\u001a\u00030\u0092\u0002H\u0002J\u0014\u0010\u0090\u0002\u001a\u00030Ý\u00012\b\u0010\u0091\u0002\u001a\u00030\u0093\u0002H\u0002J\b\u0010\u0094\u0002\u001a\u00030Ý\u0001J\u0011\u0010\u0095\u0002\u001a\u00030Ý\u00012\u0007\u0010\u0096\u0002\u001a\u00020RJ\u0013\u0010\u0097\u0002\u001a\u00030Ý\u00012\u0007\u0010\u0098\u0002\u001a\u00020\u0012H\u0002J\b\u0010\u0099\u0002\u001a\u00030Ý\u0001J\b\u0010\u009a\u0002\u001a\u00030Ý\u0001J\u0014\u0010\u009a\u0002\u001a\u00030Ý\u00012\b\u0010\u009b\u0002\u001a\u00030\u0089\u0001H\u0002J\u0010\u0010z\u001a\u00030Ý\u00012\u0007\u0010©\u0001\u001a\u00020\u000fJ\b\u0010\u0080\u0001\u001a\u00030Ý\u0001J\u0013\u0010\u009c\u0002\u001a\u00030Ý\u00012\t\u0010\u009d\u0002\u001a\u0004\u0018\u00010\u0012J\b\u0010\u009e\u0002\u001a\u00030Ý\u0001J\u0013\u0010\u009f\u0002\u001a\u00030Ý\u00012\t\u0010 \u0002\u001a\u0004\u0018\u00010\u0012J\u0014\u0010¡\u0002\u001a\u00030Ý\u00012\b\u0010¢\u0002\u001a\u00030Â\u0001H\u0002J\u0012\u0010¡\u0002\u001a\u00030Ý\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0012J\u0014\u0010£\u0002\u001a\u00030Ý\u00012\n\u0010¤\u0002\u001a\u0005\u0018\u00010¹\u0001J\u001a\u0010¥\u0002\u001a\u00030Ý\u00012\u0010\u0010¦\u0002\u001a\u000b\u0012\u0004\u0012\u00020\u0012\u0018\u00010¢\u0001J\b\u0010§\u0002\u001a\u00030Ý\u0001J\u0011\u0010§\u0002\u001a\u00030Ý\u00012\u0007\u0010¢\u0002\u001a\u00020\u0005J\u0012\u0010§\u0002\u001a\u00030Ý\u00012\b\u0010¢\u0002\u001a\u00030Â\u0001J\u0012\u0010¨\u0002\u001a\u00030Ý\u00012\b\u0010©\u0002\u001a\u00030Ç\u0001J\u0018\u0010ª\u0002\u001a\u00030Ý\u00012\u000e\u0010«\u0002\u001a\t\u0012\u0005\u0012\u00030Ç\u00010QJ\u0014\u0010¬\u0002\u001a\u00030Ý\u00012\b\u0010\u00ad\u0002\u001a\u00030Â\u0001H\u0002J\u001b\u0010®\u0002\u001a\u00030Ý\u00012\b\u0010\u0091\u0002\u001a\u00030\u0092\u00022\u0007\u0010\u0098\u0002\u001a\u00020\u0012J\u0012\u0010®\u0002\u001a\u00030Ý\u00012\b\u0010\u0091\u0002\u001a\u00030\u0093\u0002J\u0010\u0010¯\u0002\u001a\u00020\t2\u0007\u0010°\u0002\u001a\u00020\u0012J\b\u0010±\u0002\u001a\u00030Ý\u0001J\b\u0010²\u0002\u001a\u00030\u0093\u0002J\b\u0010³\u0002\u001a\u00030\u0092\u0002J\u001a\u0010´\u0002\u001a\u00030Ý\u00012\u0007\u0010µ\u0002\u001a\u00020e2\u0007\u0010¶\u0002\u001a\u00020eR\u0019\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0007R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R \u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010%R \u0010&\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0007\"\u0004\b(\u0010%R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0007R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0007R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0007R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u0007R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0007R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0007R\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u0007R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u0007R \u00109\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0007\"\u0004\b;\u0010%R\u001c\u0010<\u001a\u0004\u0018\u00010=X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR \u0010B\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u0007\"\u0004\bD\u0010%R\u000e\u0010E\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010F\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\u0007R \u0010H\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010\u0007\"\u0004\bJ\u0010%R\u0017\u0010K\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010\u0007R\u000e\u0010L\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010M\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\u0014R\u0017\u0010N\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\bN\u0010\u0007R\u0017\u0010O\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\u0007R&\u0010P\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020R0Q0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\u0007\"\u0004\bT\u0010%R\u0017\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\bV\u0010\u0007R \u0010W\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010\u0007\"\u0004\bY\u0010%R \u0010Z\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\u0007\"\u0004\b\\\u0010%R\u0017\u0010]\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b^\u0010\u0007R\u0017\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b`\u0010\u0007R \u0010a\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u0007\"\u0004\bc\u0010%R \u0010d\u001a\b\u0012\u0004\u0012\u00020e0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010\u0007\"\u0004\bg\u0010%R\u0017\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\bi\u0010\u0007R\u0017\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\bk\u0010\u0007R \u0010l\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010\u0007\"\u0004\bn\u0010%R \u0010o\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010\u0007\"\u0004\bq\u0010%R \u0010r\u001a\b\u0012\u0004\u0012\u00020e0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bs\u0010\u0007\"\u0004\bt\u0010%R \u0010u\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010\u0007\"\u0004\bw\u0010%R \u0010x\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010\u0007\"\u0004\bz\u0010%R \u0010{\u001a\b\u0012\u0004\u0012\u00020e0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010\u0007\"\u0004\b}\u0010%R'\u0010~\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020e0Q0\u0004X\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b\u007f\u0010\u0007\"\u0005\b\u0080\u0001\u0010%R)\u0010\u0081\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120Q0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0082\u0001\u0010\u0007\"\u0005\b\u0083\u0001\u0010%R\u0019\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0085\u0001\u0010\u0007R\u0019\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0087\u0001\u0010\u0007R \u0010\u0088\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0089\u00010Q0\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u008a\u0001\u0010\u0007R\u0010\u0010\u008b\u0001\u001a\u00030\u008c\u0001X\u0082.¢\u0006\u0002\n\u0000R\"\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008e\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0019\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0094\u0001\u0010\u0007R\u0019\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0096\u0001\u0010\u0007R#\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0098\u0001\u0010\u0007\"\u0005\b\u0099\u0001\u0010%R$\u0010\u009a\u0001\u001a\u00030\u009b\u00018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0000\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R#\u0010 \u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030£\u00010¢\u00010¡\u0001¢\u0006\n\n\u0000\u001a\u0006\b¤\u0001\u0010¥\u0001R#\u0010¦\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b§\u0001\u0010\u0007\"\u0005\b¨\u0001\u0010%R\u001f\u0010©\u0001\u001a\u00020\u000fX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R\u0019\u0010®\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\t\n\u0000\u001a\u0005\b¯\u0001\u0010\u0007R\u0019\u0010°\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\t\n\u0000\u001a\u0005\b±\u0001\u0010\u0007R\u0019\u0010²\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\t\n\u0000\u001a\u0005\b³\u0001\u0010\u0007R\u0019\u0010´\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\t\n\u0000\u001a\u0005\bµ\u0001\u0010\u0007R\u0019\u0010¶\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\t\n\u0000\u001a\u0005\b·\u0001\u0010\u0007R\u001a\u0010¸\u0001\u001a\t\u0012\u0005\u0012\u00030¹\u00010\u0004¢\u0006\t\n\u0000\u001a\u0005\bº\u0001\u0010\u0007R\u0019\u0010»\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\t\n\u0000\u001a\u0005\b¼\u0001\u0010\u0007R \u0010½\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00120¢\u00010\u0004¢\u0006\t\n\u0000\u001a\u0005\b¾\u0001\u0010\u0007R\u0019\u0010¿\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\t\n\u0000\u001a\u0005\bÀ\u0001\u0010\u0007R\u001a\u0010Á\u0001\u001a\t\u0012\u0005\u0012\u00030Â\u00010\u0004¢\u0006\t\n\u0000\u001a\u0005\bÃ\u0001\u0010\u0007R\u0019\u0010Ä\u0001\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\t\n\u0000\u001a\u0005\bÅ\u0001\u0010\u0007R\u001a\u0010Æ\u0001\u001a\t\u0012\u0005\u0012\u00030Ç\u00010\u0004¢\u0006\t\n\u0000\u001a\u0005\bÈ\u0001\u0010\u0007R#\u0010É\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÊ\u0001\u0010\u0007\"\u0005\bË\u0001\u0010%R \u0010Ì\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030Ç\u00010Q0\u0004¢\u0006\t\n\u0000\u001a\u0005\bÍ\u0001\u0010\u0007R\u001a\u0010Î\u0001\u001a\t\u0012\u0005\u0012\u00030Â\u00010\u0004¢\u0006\t\n\u0000\u001a\u0005\bÏ\u0001\u0010\u0007R\u0019\u0010Ð\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\t\n\u0000\u001a\u0005\bÑ\u0001\u0010\u0007R\u0012\u0010Ò\u0001\u001a\u0005\u0018\u00010Ó\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010Ô\u0001\u001a\u00030Õ\u00018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0000\u001a\u0006\bÖ\u0001\u0010×\u0001\"\u0006\bØ\u0001\u0010Ù\u0001R\u0017\u0010Ú\u0001\u001a\n\u0012\u0005\u0012\u00030Û\u00010¡\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006·\u0002"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaEditOrderViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "address", "Landroidx/lifecycle/MutableLiveData;", "Lid/anteraja/maa/agent/model/MaaAddress;", "getAddress", "()Landroidx/lifecycle/MutableLiveData;", "addressBookEnabled", BuildConfig.FLAVOR, "getAddressBookEnabled", "()Z", "setAddressBookEnabled", "(Z)V", "addressBookVisibility", BuildConfig.FLAVOR, "getAddressBookVisibility", "addressType", BuildConfig.FLAVOR, "getAddressType", "()Ljava/lang/String;", "setAddressType", "(Ljava/lang/String;)V", "agentStaffId", "errDuration", "getErrDuration", "errItemCategory", "getErrItemCategory", "errItemHeight", "getErrItemHeight", "errItemLength", "getErrItemLength", "errItemName", "getErrItemName", "errItemPackaging", "getErrItemPackaging", "setErrItemPackaging", "(Landroidx/lifecycle/MutableLiveData;)V", "errItemValue", "getErrItemValue", "setErrItemValue", "errItemWeight", "getErrItemWeight", "errItemWidth", "getErrItemWidth", "errRecAddress", "getErrRecAddress", "errRecDistrict", "getErrRecDistrict", "errRecName", "getErrRecName", "errRecPhone", "getErrRecPhone", "errRecPostal", "getErrRecPostal", "errorMessage", "getErrorMessage", "flightNumVisibility", "getFlightNumVisibility", "setFlightNumVisibility", "geocoder", "Landroid/location/Geocoder;", "getGeocoder", "()Landroid/location/Geocoder;", "setGeocoder", "(Landroid/location/Geocoder;)V", "insuranceEnabled", "getInsuranceEnabled", "setInsuranceEnabled", "insuranceMode", "insuranceSuccess", "getInsuranceSuccess", "insuranceVisibility", "getInsuranceVisibility", "setInsuranceVisibility", "isCoverage", "isFlightNumEnable", "isPackagingEnable", "isProgressRunning", "isSaveAddress", "itemCategories", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/MaaItemCategory;", "getItemCategories", "setItemCategories", "itemCategory", "getItemCategory", "itemCategoryCode", "getItemCategoryCode", "setItemCategoryCode", "itemConfirmEnable", "getItemConfirmEnable", "setItemConfirmEnable", "itemFragile", "getItemFragile", "itemHeight", "getItemHeight", "itemInsuranceChecked", "getItemInsuranceChecked", "setItemInsuranceChecked", "itemInsuranceFee", BuildConfig.FLAVOR, "getItemInsuranceFee", "setItemInsuranceFee", "itemLength", "getItemLength", "itemName", "getItemName", "itemNote", "getItemNote", "setItemNote", "itemPackaging", "getItemPackaging", "setItemPackaging", "itemPackagingPrice", "getItemPackagingPrice", "setItemPackagingPrice", "itemPackagingSpinner", "getItemPackagingSpinner", "setItemPackagingSpinner", "itemValue", "getItemValue", "setItemValue", "itemValueClean", "getItemValueClean", "setItemValueClean", "itemValueList", "getItemValueList", "setItemValueList", "itemValueListUi", "getItemValueListUi", "setItemValueListUi", "itemWeight", "getItemWeight", "itemWidth", "getItemWidth", "items", "Lid/anteraja/maa/agent/model/MaaDropoffItem;", "getItems", "mContext", "Landroid/content/Context;", "mPlatformInfo", "Lid/anteraja/maa/agent/model/response/PlatformInfo;", "getMPlatformInfo", "()Lid/anteraja/maa/agent/model/response/PlatformInfo;", "setMPlatformInfo", "(Lid/anteraja/maa/agent/model/response/PlatformInfo;)V", "mWeightCharge", "getMWeightCharge", "mWeightVol", "getMWeightVol", "noteVisibility", "getNoteVisibility", "setNoteVisibility", "orderApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "getOrderApi", "()Lid/anteraja/maa/agent/network/MaaDropoffApi;", "setOrderApi", "(Lid/anteraja/maa/agent/network/MaaDropoffApi;)V", "packagingRepo", "Landroidx/lifecycle/LiveData;", BuildConfig.FLAVOR, "Lid/anteraja/maa/db/service/model/MaaPackaging;", "getPackagingRepo", "()Landroidx/lifecycle/LiveData;", "packagingVisibility", "getPackagingVisibility", "setPackagingVisibility", "position", "getPosition", "()I", "setPosition", "(I)V", "recAddress", "getRecAddress", "recDistrict", "getRecDistrict", "recGeoloc", "getRecGeoloc", "recMapAddress", "getRecMapAddress", "recName", "getRecName", "recParamDistrict", "Lid/anteraja/maa/db/service/model/MaaDistrict;", "getRecParamDistrict", "recPhone", "getRecPhone", "recPostalCodeList", "getRecPostalCodeList", "recPostcode", "getRecPostcode", "recipient", "Lid/anteraja/maa/agent/model/SenderRecipient;", "getRecipient", "saveAddressDone", "getSaveAddressDone", "service", "Lid/anteraja/maa/agent/model/MaaTariff;", "getService", "serviceTresholdTime", "getServiceTresholdTime", "setServiceTresholdTime", "servicesList", "getServicesList", "shipper", "getShipper", "shipperFlightNum", "getShipperFlightNum", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "taskApi", "Lid/anteraja/maa/agent/network/MaaTaskApi;", "getTaskApi", "()Lid/anteraja/maa/agent/network/MaaTaskApi;", "setTaskApi", "(Lid/anteraja/maa/agent/network/MaaTaskApi;)V", "userRepo", "Lid/anteraja/maa/db/service/model/MaaUser;", "activateAddressBook", BuildConfig.FLAVOR, "state", "checkCoverageRecipient", "clearCbInSurance", "clearDimension", "clearErrorMsg", "clearItemValue", "clearPackaging", "getCategoryList", "getDurationList", "getInsurancePrice", "initGeocoder", "context", "isDimensionValid", "isDurationValid", "isInsuranceValid", "isItemValid", "isItemValueValid", "isNumberValid", "l", "w", "h", "isRecipientValid", "isWeightValid", "mandatoryInsurance", "onCleared", "onGetCategoryFailed", "e", BuildConfig.FLAVOR, "onGetCategorySuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaItemCategoriesResponseBody;", "onGetCoverageFailed", "onGetCoverageSuccess", "Lid/anteraja/maa/agent/model/response/MaaTariffResponseBody;", "onGetInsuranceFeeFailed", "onGetInsuranceFeeSuccess", "Lid/anteraja/maa/agent/model/response/MaaInsuranceFeeResponseBody;", "onGetRatesFailed", "onGetRatesSuccess", "onSaveAddressFailed", "onSaveAddressSuccess", "Lid/anteraja/maa/agent/model/CommonResponse;", "resetAddressBook", "resetErrorMessage", "resetFlag", "resetInsurance", "resetItemForm", "resetItemList", "resetItemValue", "saveAddress", "setAdditionalInfo", "task", "Lid/anteraja/maa/agent/model/request/MaaCreateBizaTaskReqBody;", "Lid/anteraja/maa/agent/model/request/MaaCreateTaskRequestBody;", "setAddress", "setCategory", "category", "setClient", "client", "setConfirmButtonEnability", "setItem", "mItem", "setRecDistrict", "name", "setRecForm", "setRecGeoloc", "string", "setRecMapAddress", "mRecipient", "setRecParamDistrict", "district", "setRecPostalCodeList", "list", "setRecipient", "setService", "mService", "setServiceInfo", "serviceList", "setShipper", "mShipper", "setTask", "setupInsuranceBiza", "categoryItem", "setupVisibility", "updateTask", "updateTaskBiza", "updateWeight", "weightCharge", "weightVol", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaEditOrderViewModel extends MaaAgentViewModel {
    private final w<String> A;
    private final w<String> B;
    private w<String> C;
    private final w<String> D;
    private final w<String> E;
    private final w<String> F;
    private final w<String> G;
    private final w<String> H;
    private final w<String> I;
    private final w<Boolean> J;
    private w<Boolean> K;
    private w<Double> L;
    private w<Integer> M;
    private w<Boolean> N;
    private w<String> O;
    private w<Double> P;
    private w<String> Q;
    private w<ArrayList<MaaItemCategory>> R;
    private w<Boolean> S;
    private w<String> T;
    private final w<ArrayList<MaaTariff>> U;
    private w<String> V;
    private final w<String> W;
    private final w<String> X;
    private final w<String> Y;
    private final w<String> Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaDropoffApi f12198a;
    private String aA;
    private boolean aB;
    private final w<String> aa;
    private final w<String> ab;
    private final w<String> ac;
    private final w<String> ad;
    private final w<String> ae;
    private final w<String> af;
    private final w<String> ag;
    private final w<String> ah;
    private w<String> ai;
    private w<String> aj;
    private final w<Boolean> ak;
    private final w<Boolean> al;
    private final w<String> am;
    private w<Integer> an;
    private w<Integer> ao;
    private w<Integer> ap;
    private final w<Integer> aq;
    private final LiveData<List<MaaPackaging>> ar;
    private final LiveData<MaaUser> as;
    private final String at;
    private final String au;
    private final String av;
    private final String aw;
    private final w<Boolean> ax;
    private final w<Boolean> ay;
    private final w<Boolean> az;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaTaskApi f12199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f12200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final io.b.b.a f12201d;
    private Geocoder f;
    private PlatformInfo g;
    private final w<ArrayList<MaaDropoffItem>> l;
    private final w<String> m;
    private final w<String> n;
    private final w<String> o;
    private final w<String> p;
    private final w<District> q;
    private final w<String> r;
    private final w<List<String>> s;
    private final w<String> t;
    private final w<String> u;
    private final w<String> v;
    private w<String> w;
    private w<Double> x;
    private w<ArrayList<Double>> y;
    private w<ArrayList<String>> z;
    private int e = -1;
    private final w<SenderRecipient> h = new w<>();
    private final w<SenderRecipient> i = new w<>();
    private final w<MaaAddress> j = new w<>(null);
    private final w<MaaTariff> k = new w<>();

    public MaaEditOrderViewModel() {
        w<ArrayList<MaaDropoffItem>> wVar = new w<>();
        this.l = wVar;
        this.m = new w<>();
        this.n = new w<>();
        this.o = new w<>();
        this.p = new w<>();
        this.q = new w<>();
        this.r = new w<>();
        this.s = new w<>();
        this.t = new w<>();
        this.u = new w<>();
        this.v = new w<>();
        this.w = new w<>();
        Double dValueOf = Double.valueOf(0.0d);
        this.x = new w<>(dValueOf);
        this.y = new w<>(new ArrayList());
        this.z = new w<>(new ArrayList());
        this.A = new w<>();
        this.B = new w<>();
        this.C = new w<>();
        this.D = new w<>();
        this.E = new w<>();
        this.F = new w<>();
        this.G = new w<>();
        this.H = new w<>();
        this.I = new w<>();
        this.J = new w<>();
        this.K = new w<>(false);
        this.L = new w<>(dValueOf);
        this.M = new w<>(8);
        this.N = new w<>(true);
        this.O = new w<>();
        this.P = new w<>();
        this.Q = new w<>();
        this.R = new w<>(new ArrayList());
        this.S = new w<>(true);
        this.T = new w<>();
        w<ArrayList<MaaTariff>> wVar2 = new w<>();
        this.U = wVar2;
        this.V = new w<>();
        this.W = new w<>();
        this.X = new w<>();
        this.Y = new w<>();
        this.Z = new w<>();
        this.aa = new w<>();
        this.ab = new w<>();
        this.ac = new w<>();
        this.ad = new w<>();
        this.ae = new w<>();
        this.af = new w<>();
        this.ag = new w<>();
        this.ah = new w<>();
        this.ai = new w<>();
        this.aj = new w<>();
        w<Boolean> wVar3 = new w<>();
        this.ak = wVar3;
        this.al = new w<>();
        this.am = new w<>();
        this.an = new w<>(8);
        this.ao = new w<>(8);
        this.ap = new w<>(8);
        this.aq = new w<>(8);
        this.ar = MaaPackagingsRepository.f16687a.a().a();
        LiveData<MaaUser> liveDataA = MaaUserRepository.f16690a.a().a();
        this.as = liveDataA;
        MaaUser maaUserA = liveDataA.a();
        if (maaUserA == null) {
            kotlin.jvm.internal.j.a();
        }
        this.at = maaUserA.getAgentStaffId();
        MaaUser maaUserA2 = liveDataA.a();
        if (maaUserA2 == null) {
            kotlin.jvm.internal.j.a();
        }
        this.au = maaUserA2.getInsurance();
        MaaUser maaUserA3 = liveDataA.a();
        if (maaUserA3 == null) {
            kotlin.jvm.internal.j.a();
        }
        this.av = maaUserA3.getPackingServiceEnabled();
        MaaUser maaUserA4 = liveDataA.a();
        if (maaUserA4 == null) {
            kotlin.jvm.internal.j.a();
        }
        this.aw = maaUserA4.getFlightCodeEnabled();
        this.ax = new w<>(false);
        this.ay = new w<>(null);
        this.az = new w<>(null);
        wVar3.b(false);
        wVar.b(new ArrayList<>());
        wVar2.b(new ArrayList<>());
    }

    public final void a(int i2) {
        this.e = i2;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getE() {
        return this.e;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final PlatformInfo getG() {
        return this.g;
    }

    public final w<String> e() {
        return this.n;
    }

    public final w<String> f() {
        return this.o;
    }

    public final w<String> g() {
        return this.p;
    }

    public final w<String> h() {
        return this.r;
    }

    public final w<List<String>> i() {
        return this.s;
    }

    public final w<String> j() {
        return this.t;
    }

    public final w<String> k() {
        return this.u;
    }

    public final w<String> l() {
        return this.w;
    }

    public final w<Double> m() {
        return this.x;
    }

    public final w<ArrayList<String>> n() {
        return this.z;
    }

    public final w<String> o() {
        return this.A;
    }

    public final w<String> p() {
        return this.B;
    }

    public final w<String> q() {
        return this.C;
    }

    public final w<String> r() {
        return this.D;
    }

    public final w<String> s() {
        return this.E;
    }

    public final w<String> t() {
        return this.F;
    }

    public final w<String> u() {
        return this.G;
    }

    public final w<String> v() {
        return this.H;
    }

    public final w<String> w() {
        return this.I;
    }

    public final w<Boolean> x() {
        return this.J;
    }

    public final w<Boolean> y() {
        return this.K;
    }

    public final w<Double> z() {
        return this.L;
    }

    public final w<Integer> A() {
        return this.M;
    }

    public final w<Boolean> B() {
        return this.N;
    }

    public final w<String> C() {
        return this.O;
    }

    public final w<Double> D() {
        return this.P;
    }

    public final w<String> E() {
        return this.Q;
    }

    public final w<ArrayList<MaaItemCategory>> F() {
        return this.R;
    }

    public final w<Boolean> G() {
        return this.S;
    }

    public final w<String> H() {
        return this.T;
    }

    public final w<ArrayList<MaaTariff>> I() {
        return this.U;
    }

    public final w<String> J() {
        return this.V;
    }

    public final w<String> K() {
        return this.W;
    }

    public final w<String> L() {
        return this.X;
    }

    public final w<String> M() {
        return this.Y;
    }

    public final w<String> N() {
        return this.Z;
    }

    public final w<String> O() {
        return this.aa;
    }

    public final w<String> P() {
        return this.ab;
    }

    public final w<String> Q() {
        return this.ac;
    }

    public final w<String> R() {
        return this.ad;
    }

    public final w<String> S() {
        return this.ae;
    }

    public final w<String> T() {
        return this.af;
    }

    public final w<String> U() {
        return this.ag;
    }

    public final w<String> V() {
        return this.ah;
    }

    public final w<String> W() {
        return this.ai;
    }

    public final w<String> X() {
        return this.aj;
    }

    public final w<Boolean> Y() {
        return this.ak;
    }

    public final w<Boolean> Z() {
        return this.al;
    }

    public final w<String> aa() {
        return this.am;
    }

    public final w<Integer> ab() {
        return this.an;
    }

    public final w<Integer> ac() {
        return this.ao;
    }

    public final w<Integer> ad() {
        return this.aq;
    }

    public final w<Boolean> ae() {
        return this.ax;
    }

    public final w<Boolean> af() {
        return this.ay;
    }

    public final w<Boolean> ag() {
        return this.az;
    }

    public final void a(String str) {
        this.aA = str;
    }

    /* JADX INFO: renamed from: ah, reason: from getter */
    public final boolean getAB() {
        return this.aB;
    }

    public final void a(boolean z) {
        this.aB = z;
        if (!z) {
            this.aq.b(8);
        } else {
            this.aq.b(0);
        }
    }

    public final void ai() {
        String name;
        String geoloc;
        String districtCode;
        String postcode;
        String address;
        String phone;
        w<MaaAddress> wVar = this.j;
        SenderRecipient senderRecipientA = this.i.a();
        String str = (senderRecipientA == null || (phone = senderRecipientA.getPhone()) == null) ? BuildConfig.FLAVOR : phone;
        SenderRecipient senderRecipientA2 = this.i.a();
        if (senderRecipientA2 == null || (name = senderRecipientA2.getName()) == null) {
            name = "unknown";
        }
        String str2 = name;
        String str3 = this.aA;
        if (str3 == null) {
            str3 = "RECEIVER";
        }
        String str4 = str3;
        SenderRecipient senderRecipientA3 = this.i.a();
        String str5 = (senderRecipientA3 == null || (address = senderRecipientA3.getAddress()) == null) ? BuildConfig.FLAVOR : address;
        SenderRecipient senderRecipientA4 = this.i.a();
        String str6 = (senderRecipientA4 == null || (postcode = senderRecipientA4.getPostcode()) == null) ? BuildConfig.FLAVOR : postcode;
        SenderRecipient senderRecipientA5 = this.i.a();
        String str7 = (senderRecipientA5 == null || (districtCode = senderRecipientA5.getDistrictCode()) == null) ? BuildConfig.FLAVOR : districtCode;
        SenderRecipient senderRecipientA6 = this.i.a();
        wVar.b(new MaaAddress(-1, str, str2, str4, new AddressInfo(str5, str6, str7, BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, (senderRecipientA6 == null || (geoloc = senderRecipientA6.getGeoloc()) == null) ? BuildConfig.FLAVOR : geoloc)));
        aM();
    }

    public final void a(Context context) {
        kotlin.jvm.internal.j.c(context, "context");
        if (Geocoder.isPresent()) {
            this.f = new Geocoder(context);
        }
        this.f12200c = context;
    }

    public final void a(MaaCreateTaskRequestBody maaCreateTaskRequestBody) {
        kotlin.jvm.internal.j.c(maaCreateTaskRequestBody, "task");
        b(maaCreateTaskRequestBody.getShipperInfo());
        a(maaCreateTaskRequestBody.getRecipientInfo());
        MaaDropoffItem maaDropoffItem = maaCreateTaskRequestBody.getItems().get(0);
        kotlin.jvm.internal.j.a((Object) maaDropoffItem, "task.items[0]");
        a(maaDropoffItem);
        b(maaCreateTaskRequestBody);
    }

    public final void a(MaaCreateBizaTaskReqBody maaCreateBizaTaskReqBody, String str) {
        kotlin.jvm.internal.j.c(maaCreateBizaTaskReqBody, "task");
        kotlin.jvm.internal.j.c(str, "client");
        b(maaCreateBizaTaskReqBody.getShipperInfo());
        a(maaCreateBizaTaskReqBody.getRecipientInfo());
        MaaDropoffItem maaDropoffItem = maaCreateBizaTaskReqBody.getItems().get(0);
        kotlin.jvm.internal.j.a((Object) maaDropoffItem, "task.items[0]");
        a(maaDropoffItem);
        g(str);
        String insuranceItemCategory = maaCreateBizaTaskReqBody.getInsuranceItemCategory();
        if (insuranceItemCategory == null) {
            insuranceItemCategory = BuildConfig.FLAVOR;
        }
        String itemCategory = maaCreateBizaTaskReqBody.getItems().get(0).getItemCategory();
        if (itemCategory == null) {
            itemCategory = BuildConfig.FLAVOR;
        }
        a(new MaaItemCategory(insuranceItemCategory, itemCategory, BuildConfig.FLAVOR));
        a(maaCreateBizaTaskReqBody);
    }

    private final void g(String str) {
        this.g = (PlatformInfo) new com.google.gson.f().a(str, PlatformInfo.class);
    }

    private final void b(MaaCreateTaskRequestBody maaCreateTaskRequestBody) {
        String strValueOf;
        w<String> wVar = this.w;
        StringUtils stringUtils = StringUtils.f16651a;
        Double itemValue = maaCreateTaskRequestBody.getItemValue();
        if (itemValue == null || (strValueOf = String.valueOf(itemValue.doubleValue())) == null) {
            strValueOf = "0";
        }
        wVar.b(stringUtils.d(strValueOf));
        w<Double> wVar2 = this.x;
        Double itemValue2 = maaCreateTaskRequestBody.getItemValue();
        String strE = null;
        wVar2.b(itemValue2 != null ? Double.valueOf(itemValue2.doubleValue()) : null);
        this.C.b(maaCreateTaskRequestBody.getInsuranceItemCategory());
        w<Double> wVar3 = this.x;
        Double itemValue3 = maaCreateTaskRequestBody.getItemValue();
        wVar3.b(itemValue3 != null ? Double.valueOf(itemValue3.doubleValue()) : Double.valueOf(0.0d));
        this.K.b(maaCreateTaskRequestBody.getUseInsurance());
        w<Double> wVar4 = this.L;
        Double insurancePrice = maaCreateTaskRequestBody.getInsurancePrice();
        wVar4.b(Double.valueOf(insurancePrice != null ? insurancePrice.doubleValue() : 0.0d));
        String packing = maaCreateTaskRequestBody.getPacking();
        if (!(packing == null || packing.length() == 0)) {
            this.O.b(maaCreateTaskRequestBody.getPacking());
            this.P.b(maaCreateTaskRequestBody.getPackingPrice());
            w<String> wVar5 = this.Q;
            Context contextA = CommonLib.f16471b.a();
            int i2 = b.l.bb;
            Object[] objArr = new Object[2];
            String packing2 = maaCreateTaskRequestBody.getPacking();
            if (packing2 != null) {
                Objects.requireNonNull(packing2, "null cannot be cast to non-null type java.lang.String");
                String lowerCase = packing2.toLowerCase();
                kotlin.jvm.internal.j.b(lowerCase, "(this as java.lang.String).toLowerCase()");
                if (lowerCase != null) {
                    strE = n.e(lowerCase);
                }
            }
            objArr[0] = strE;
            objArr[1] = StringUtils.f16651a.d(String.valueOf(maaCreateTaskRequestBody.getPackingPrice()));
            wVar5.b(contextA.getString(i2, objArr));
        }
        this.T.b(maaCreateTaskRequestBody.getNote());
        this.m.b(maaCreateTaskRequestBody.getFlightNumber());
    }

    private final void a(MaaCreateBizaTaskReqBody maaCreateBizaTaskReqBody) {
        String strValueOf;
        w<String> wVar = this.w;
        StringUtils stringUtils = StringUtils.f16651a;
        Double itemValue = maaCreateBizaTaskReqBody.getItemValue();
        if (itemValue == null || (strValueOf = String.valueOf(itemValue.doubleValue())) == null) {
            strValueOf = "0";
        }
        wVar.b(stringUtils.d(strValueOf));
        w<Double> wVar2 = this.x;
        Double itemValue2 = maaCreateBizaTaskReqBody.getItemValue();
        String strE = null;
        wVar2.b(itemValue2 != null ? Double.valueOf(itemValue2.doubleValue()) : null);
        w<Double> wVar3 = this.x;
        Double itemValue3 = maaCreateBizaTaskReqBody.getItemValue();
        wVar3.b(itemValue3 != null ? Double.valueOf(itemValue3.doubleValue()) : Double.valueOf(0.0d));
        this.K.b(maaCreateBizaTaskReqBody.getUseInsurance());
        w<Double> wVar4 = this.L;
        Double insurancePrice = maaCreateBizaTaskReqBody.getInsurancePrice();
        wVar4.b(Double.valueOf(insurancePrice != null ? insurancePrice.doubleValue() : 0.0d));
        String packing = maaCreateBizaTaskReqBody.getPacking();
        if (!(packing == null || packing.length() == 0)) {
            this.O.b(maaCreateBizaTaskReqBody.getPacking());
            this.P.b(maaCreateBizaTaskReqBody.getPackingPrice());
            w<String> wVar5 = this.Q;
            Context contextA = CommonLib.f16471b.a();
            int i2 = b.l.bb;
            Object[] objArr = new Object[2];
            String packing2 = maaCreateBizaTaskReqBody.getPacking();
            if (packing2 != null) {
                Objects.requireNonNull(packing2, "null cannot be cast to non-null type java.lang.String");
                String lowerCase = packing2.toLowerCase();
                kotlin.jvm.internal.j.b(lowerCase, "(this as java.lang.String).toLowerCase()");
                if (lowerCase != null) {
                    strE = n.e(lowerCase);
                }
            }
            objArr[0] = strE;
            objArr[1] = StringUtils.f16651a.d(String.valueOf(maaCreateBizaTaskReqBody.getPackingPrice()));
            wVar5.b(contextA.getString(i2, objArr));
        }
        this.T.b(maaCreateBizaTaskReqBody.getNote());
        this.m.b(maaCreateBizaTaskReqBody.getFlightNumber());
    }

    private final void b(SenderRecipient senderRecipient) {
        this.h.b(senderRecipient);
    }

    public final void a(SenderRecipient senderRecipient) {
        kotlin.jvm.internal.j.c(senderRecipient, "mRecipient");
        this.i.b(senderRecipient);
        aj();
        e(senderRecipient.getGeoloc());
        c(senderRecipient);
    }

    public final void a(MaaAddress maaAddress) {
        kotlin.jvm.internal.j.c(maaAddress, "mRecipient");
        String name = maaAddress.getName();
        String phone = maaAddress.getPhone();
        String address = maaAddress.getAddressInfo().getAddress();
        String districtCode = maaAddress.getAddressInfo().getDistrictCode();
        String postcode = maaAddress.getAddressInfo().getPostcode();
        String geoloc = maaAddress.getAddressInfo().getGeoloc();
        String str = BuildConfig.FLAVOR;
        SenderRecipient senderRecipient = new SenderRecipient(name, phone, address, districtCode, postcode, geoloc != null ? geoloc : BuildConfig.FLAVOR);
        this.i.b(senderRecipient);
        aj();
        String geoloc2 = maaAddress.getAddressInfo().getGeoloc();
        if (geoloc2 != null) {
            str = geoloc2;
        }
        e(str);
        SenderRecipient senderRecipientA = this.i.a();
        if (senderRecipientA != null) {
            senderRecipient = senderRecipientA;
        }
        c(senderRecipient);
    }

    public final void aj() {
        String districtCode;
        String postalCode;
        w<String> wVar = this.n;
        SenderRecipient senderRecipientA = this.i.a();
        List<String> listA = null;
        wVar.b(senderRecipientA != null ? senderRecipientA.getName() : null);
        w<String> wVar2 = this.o;
        SenderRecipient senderRecipientA2 = this.i.a();
        wVar2.b(senderRecipientA2 != null ? senderRecipientA2.getPhone() : null);
        w<String> wVar3 = this.p;
        SenderRecipient senderRecipientA3 = this.i.a();
        wVar3.b(senderRecipientA3 != null ? senderRecipientA3.getAddress() : null);
        UiHelper uiHelper = UiHelper.f16652a;
        SenderRecipient senderRecipientA4 = this.i.a();
        if (senderRecipientA4 == null || (districtCode = senderRecipientA4.getDistrictCode()) == null) {
            districtCode = BuildConfig.FLAVOR;
        }
        District districtA = uiHelper.a(districtCode);
        this.r.b(districtA != null ? districtA.getFullName() : null);
        this.q.b(districtA);
        w<String> wVar4 = this.t;
        SenderRecipient senderRecipientA5 = this.i.a();
        wVar4.b(senderRecipientA5 != null ? senderRecipientA5.getPostcode() : null);
        if (districtA != null && (postalCode = districtA.getPostalCode()) != null) {
            listA = n.a((CharSequence) postalCode, new char[]{','}, false, 0, 6, (Object) null);
        }
        a(listA);
    }

    public final void a(double d2, double d3) {
        this.F.b(String.valueOf(d2));
        this.E.b(String.valueOf(d3));
    }

    private final void a(MaaDropoffItem maaDropoffItem) {
        this.A.b(maaDropoffItem.getItemName());
        this.B.b(maaDropoffItem.getItemCategory());
        w<String> wVar = this.D;
        StringCompanionObject stringCompanionObject = StringCompanionObject.f17404a;
        Locale locale = Locale.US;
        kotlin.jvm.internal.j.a((Object) locale, "Locale.US");
        String str = String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(maaDropoffItem.getWeight())}, 1));
        kotlin.jvm.internal.j.b(str, "java.lang.String.format(locale, format, *args)");
        wVar.b(str);
        this.G.b(maaDropoffItem.getWidth() == null ? null : String.valueOf(maaDropoffItem.getWidth()));
        this.H.b(maaDropoffItem.getHeight() == null ? null : String.valueOf(maaDropoffItem.getHeight()));
        this.I.b(maaDropoffItem.getLength() != null ? String.valueOf(maaDropoffItem.getLength()) : null);
        this.J.b(Boolean.valueOf(maaDropoffItem.getFragile()));
    }

    private final void c(SenderRecipient senderRecipient) {
        double d2;
        String geoloc = senderRecipient.getGeoloc();
        if (geoloc == null || geoloc.length() == 0) {
            return;
        }
        if (this.f == null && Geocoder.isPresent()) {
            Context context = this.f12200c;
            if (context == null) {
                kotlin.jvm.internal.j.b("mContext");
            }
            this.f = new Geocoder(context);
        }
        Geocoder geocoder = this.f;
        if (geocoder != null) {
            String geoloc2 = senderRecipient.getGeoloc();
            if (geoloc2 == null) {
                kotlin.jvm.internal.j.a();
            }
            List listA = n.a((CharSequence) geoloc2, new char[]{','}, false, 0, 6, (Object) null);
            List<Address> listA2 = kotlin.collections.j.a();
            double d3 = 0.0d;
            try {
                try {
                    double d4 = Double.parseDouble((String) listA.get(0));
                    try {
                        d3 = Double.parseDouble((String) listA.get(1));
                        List<Address> fromLocation = geocoder.getFromLocation(d4, d3, 1);
                        kotlin.jvm.internal.j.a((Object) fromLocation, "geo.getFromLocation(latitude, longitude, 1)");
                        listA2 = fromLocation;
                    } catch (IllegalArgumentException e2) {
                        e = e2;
                        d2 = d3;
                        d3 = d4;
                        d.a.a.a(">>>Geoloc").c("Latitude = " + d3 + " , Longitude =  " + d2 + ", " + e, new Object[0]);
                    }
                } catch (IOException e3) {
                    d.a.a.a(">>>Geoloc").c(String.valueOf(e3.getMessage()), new Object[0]);
                } catch (Exception e4) {
                    d.a.a.a(">>>Geoloc").c(String.valueOf(e4.getMessage()), new Object[0]);
                }
            } catch (IllegalArgumentException e5) {
                e = e5;
                d2 = 0.0d;
            }
            if (!listA2.isEmpty()) {
                d(listA2.get(0).getAddressLine(0));
            }
        }
    }

    private final void aM() {
        Boolean boolA = this.ak.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.ak.b(true);
        new HashMap();
        MaaTaskApi maaTaskApi = this.f12199b;
        if (maaTaskApi == null) {
            kotlin.jvm.internal.j.b("taskApi");
        }
        MaaAddress maaAddressA = this.j.a();
        if (maaAddressA == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) maaAddressA, "address.value!!");
        io.b.b.b bVarA = maaTaskApi.a(maaAddressA).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new i(), new j());
        kotlin.jvm.internal.j.a((Object) bVarA, "checkCoverage\n          …d(it) }\n                )");
        io.b.b.a aVar = this.f12201d;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.aw$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/CommonResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements io.b.d.d<CommonResponse> {
        i() {
        }

        @Override // io.b.d.d
        public final void a(CommonResponse commonResponse) {
            MaaEditOrderViewModel maaEditOrderViewModel = MaaEditOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) commonResponse, "it");
            maaEditOrderViewModel.a(commonResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.aw$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements io.b.d.d<Throwable> {
        j() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaEditOrderViewModel maaEditOrderViewModel = MaaEditOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaEditOrderViewModel.a(th);
        }
    }

    public final void a(CommonResponse commonResponse) {
        kotlin.jvm.internal.j.c(commonResponse, "response");
        if (kotlin.jvm.internal.j.a((Object) commonResponse.getInfo(), (Object) "OK")) {
            this.az.b(true);
        }
        this.ak.b(false);
    }

    public final void a(Throwable th) {
        kotlin.jvm.internal.j.c(th, "e");
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.am;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.ak.b(false);
    }

    public final void ak() {
        String strA;
        String strA2;
        String strA3;
        Boolean boolA = this.ak.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.ak.b(true);
        Double dValueOf = null;
        this.k.b((MaaTariff) null);
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12198a;
        if (maaDropoffApi == null) {
            kotlin.jvm.internal.j.b("orderApi");
        }
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        if (maaUserA == null) {
            kotlin.jvm.internal.j.a();
        }
        String agentShopDistrict = maaUserA.getAgentShopDistrict();
        SenderRecipient senderRecipientA = this.i.a();
        String strValueOf = String.valueOf(senderRecipientA != null ? senderRecipientA.getDistrictCode() : null);
        String strValueOf2 = String.valueOf(this.D.a());
        Double dValueOf2 = (kotlin.jvm.internal.j.a((Object) this.G.a(), (Object) BuildConfig.FLAVOR) || (strA = this.G.a()) == null) ? null : Double.valueOf(Double.parseDouble(strA));
        Double dValueOf3 = (kotlin.jvm.internal.j.a((Object) this.H.a(), (Object) BuildConfig.FLAVOR) || (strA2 = this.H.a()) == null) ? null : Double.valueOf(Double.parseDouble(strA2));
        if (!kotlin.jvm.internal.j.a((Object) this.I.a(), (Object) BuildConfig.FLAVOR) && (strA3 = this.I.a()) != null) {
            dValueOf = Double.valueOf(Double.parseDouble(strA3));
        }
        io.b.b.b bVarA = maaDropoffApi.a(agentShopDistrict, strValueOf, strValueOf2, dValueOf2, dValueOf3, dValueOf, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new e(), new f());
        kotlin.jvm.internal.j.a((Object) bVarA, "getRates\n               …d(it) }\n                )");
        io.b.b.a aVar = this.f12201d;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.aw$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaTariffResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<MaaTariffResponseBody> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(MaaTariffResponseBody maaTariffResponseBody) {
            MaaEditOrderViewModel maaEditOrderViewModel = MaaEditOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaTariffResponseBody, "it");
            maaEditOrderViewModel.a(maaTariffResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.aw$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements io.b.d.d<Throwable> {
        f() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaEditOrderViewModel maaEditOrderViewModel = MaaEditOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaEditOrderViewModel.b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaTariffResponseBody maaTariffResponseBody) {
        if (kotlin.jvm.internal.j.a((Object) maaTariffResponseBody.getInfo(), (Object) "OK")) {
            if (!maaTariffResponseBody.getContent().isEmpty()) {
                this.U.b(maaTariffResponseBody.getContent());
                ArrayList<MaaTariff> arrayListA = this.U.a();
                if (arrayListA == null) {
                    kotlin.jvm.internal.j.a();
                }
                kotlin.jvm.internal.j.a((Object) arrayListA, "servicesList.value!!");
                a(arrayListA);
            } else {
                this.am.b("Zona diluar jangkauan Anteraja");
            }
        }
        this.ak.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.am;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.ak.b(false);
    }

    public final void a(ArrayList<MaaTariff> arrayList) {
        kotlin.jvm.internal.j.c(arrayList, "serviceList");
        this.V.b((String) null);
        for (MaaTariff maaTariff : arrayList) {
            if (maaTariff.getPickupEnd() != null && StringUtils.f16651a.b(maaTariff.getPickupEnd(), "HH:mm:ss")) {
                this.V.b(maaTariff.getPickupEnd());
            }
        }
    }

    public final void al() {
        String agentShopDistrict;
        Boolean boolA = this.ak.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.ak.b(true);
        this.k.b((MaaTariff) null);
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12198a;
        if (maaDropoffApi == null) {
            kotlin.jvm.internal.j.b("orderApi");
        }
        MaaUser maaUserA = this.as.a();
        if (maaUserA == null || (agentShopDistrict = maaUserA.getAgentShopDistrict()) == null) {
            agentShopDistrict = BuildConfig.FLAVOR;
        }
        District districtA = this.q.a();
        io.b.b.b bVarA = maaDropoffApi.a(agentShopDistrict, String.valueOf(districtA != null ? districtA.getCode() : null), "1", null, null, null, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
        kotlin.jvm.internal.j.a((Object) bVarA, "checkCoverage\n          …d(it) }\n                )");
        io.b.b.a aVar = this.f12201d;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.aw$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaTariffResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements io.b.d.d<MaaTariffResponseBody> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(MaaTariffResponseBody maaTariffResponseBody) {
            MaaEditOrderViewModel maaEditOrderViewModel = MaaEditOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaTariffResponseBody, "it");
            maaEditOrderViewModel.b(maaTariffResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.aw$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaEditOrderViewModel maaEditOrderViewModel = MaaEditOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaEditOrderViewModel.c(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(MaaTariffResponseBody maaTariffResponseBody) {
        if (kotlin.jvm.internal.j.a((Object) maaTariffResponseBody.getInfo(), (Object) "OK") && maaTariffResponseBody.getContent().isEmpty()) {
            this.am.b("Zona diluar jangkauan Anteraja");
            this.r.b((String) null);
            this.t.b((String) null);
            this.al.b(false);
        } else {
            this.al.b(true);
        }
        this.ak.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.am;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.ak.b(false);
    }

    public final void am() {
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12198a;
        if (maaDropoffApi == null) {
            kotlin.jvm.internal.j.b("orderApi");
        }
        io.b.b.b bVarA = maaDropoffApi.a(map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new c(), new d());
        kotlin.jvm.internal.j.a((Object) bVarA, "getCategories\n          …ailed(it) }\n            )");
        io.b.b.a aVar = this.f12201d;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.aw$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaItemCategoriesResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<MaaItemCategoriesResponseBody> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(MaaItemCategoriesResponseBody maaItemCategoriesResponseBody) {
            MaaEditOrderViewModel maaEditOrderViewModel = MaaEditOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaItemCategoriesResponseBody, "it");
            maaEditOrderViewModel.a(maaItemCategoriesResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.aw$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<Throwable> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaEditOrderViewModel maaEditOrderViewModel = MaaEditOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaEditOrderViewModel.d(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaItemCategoriesResponseBody maaItemCategoriesResponseBody) {
        if (kotlin.jvm.internal.j.a((Object) maaItemCategoriesResponseBody.getInfo(), (Object) "OK")) {
            MaaItemCategory maaItemCategory = new MaaItemCategory(BuildConfig.FLAVOR, "KATEGORI", BuildConfig.FLAVOR);
            ArrayList<MaaItemCategory> arrayListA = this.R.a();
            if (arrayListA != null) {
                arrayListA.add(maaItemCategory);
            }
            ArrayList<MaaItemCategory> arrayListA2 = this.R.a();
            if (arrayListA2 != null) {
                arrayListA2.addAll(maaItemCategoriesResponseBody.getContent());
            }
        }
        this.ak.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.am;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.ak.b(false);
    }

    public final boolean an() {
        String string;
        String string2;
        String string3 = null;
        this.W.b((String) null);
        this.X.b((String) null);
        this.Y.b((String) null);
        this.Z.b((String) null);
        this.aa.b((String) null);
        this.am.b((String) null);
        String strA = this.n.a();
        if (strA != null) {
            Objects.requireNonNull(strA, "null cannot be cast to non-null type kotlin.CharSequence");
            string = n.b((CharSequence) strA).toString();
        } else {
            string = null;
        }
        String str = string;
        if (str == null || str.length() == 0) {
            this.W.b(CommonLib.f16471b.a().getString(b.l.ab));
            return false;
        }
        String strA2 = this.o.a();
        if (strA2 != null) {
            Objects.requireNonNull(strA2, "null cannot be cast to non-null type kotlin.CharSequence");
            string2 = n.b((CharSequence) strA2).toString();
        } else {
            string2 = null;
        }
        String str2 = string2;
        if (str2 == null || str2.length() == 0) {
            this.X.b(CommonLib.f16471b.a().getString(b.l.ac));
            return false;
        }
        StringUtils stringUtils = StringUtils.f16651a;
        String strA3 = this.o.a();
        if (strA3 == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) strA3, "recPhone.value!!");
        if (!stringUtils.g(strA3)) {
            this.X.b(CommonLib.f16471b.a().getString(b.l.X));
            return false;
        }
        String strA4 = this.p.a();
        if (strA4 != null) {
            Objects.requireNonNull(strA4, "null cannot be cast to non-null type kotlin.CharSequence");
            string3 = n.b((CharSequence) strA4).toString();
        }
        String str3 = string3;
        if (str3 == null || str3.length() == 0) {
            this.Y.b(CommonLib.f16471b.a().getString(b.l.Z));
            return false;
        }
        String strA5 = this.r.a();
        if (strA5 == null || strA5.length() == 0) {
            this.Z.b(CommonLib.f16471b.a().getString(b.l.aa));
            return false;
        }
        String strA6 = this.t.a();
        if (!(strA6 == null || strA6.length() == 0)) {
            return true;
        }
        this.aa.b(CommonLib.f16471b.a().getString(b.l.ad));
        return false;
    }

    public final boolean ao() {
        String string = null;
        this.ab.b((String) null);
        this.ac.b((String) null);
        this.ad.b((String) null);
        this.ae.b((String) null);
        this.af.b((String) null);
        this.ag.b((String) null);
        this.aj.b((String) null);
        this.am.b((String) null);
        String strA = this.A.a();
        if (strA != null) {
            Objects.requireNonNull(strA, "null cannot be cast to non-null type kotlin.CharSequence");
            string = n.b((CharSequence) strA).toString();
        }
        String str = string;
        if (str == null || str.length() == 0) {
            this.ab.b(CommonLib.f16471b.a().getString(b.l.L));
            return false;
        }
        String strA2 = this.B.a();
        if (strA2 == null || strA2.length() == 0) {
            this.ac.b(CommonLib.f16471b.a().getString(b.l.J));
            this.am.b(CommonLib.f16471b.a().getString(b.l.J));
            this.K.b(false);
            return false;
        }
        String strA3 = this.D.a();
        if (strA3 == null || strA3.length() == 0) {
            this.ad.b(CommonLib.f16471b.a().getString(b.l.N));
            return false;
        }
        String strA4 = this.F.a();
        if ((strA4 != null ? Double.parseDouble(strA4) : 0.0d) > 300) {
            this.am.b(CommonLib.f16471b.a().getString(b.l.P));
            return false;
        }
        Double dA = this.x.a();
        if (dA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (((int) dA.doubleValue()) > 5000000) {
            this.aj.b("*Item Value melebihi batas");
            return false;
        }
        if (!ap()) {
            return false;
        }
        Boolean boolA = this.K.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) boolA, "itemInsuranceChecked.value!!");
        if (boolA.booleanValue()) {
            return aN();
        }
        return true;
    }

    private final boolean aN() {
        this.aj.b((String) null);
        String strA = this.w.a();
        if (!(strA == null || strA.length() == 0) && !kotlin.jvm.internal.j.a((Object) this.w.a(), (Object) "0")) {
            return true;
        }
        this.aj.b(CommonLib.f16471b.a().getString(b.l.M));
        return false;
    }

    public final boolean ap() {
        this.ad.b((String) null);
        String strA = this.D.a();
        if (strA == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) strA, "itemWeight.value!!");
        if (new Regex("-?\\d+(\\.\\d+)?").a(strA)) {
            return true;
        }
        this.ad.b(CommonLib.f16471b.a().getString(b.l.ao));
        return false;
    }

    public final boolean a(String str, String str2, String str3) {
        kotlin.jvm.internal.j.c(str, "l");
        kotlin.jvm.internal.j.c(str2, "w");
        kotlin.jvm.internal.j.c(str3, "h");
        this.ae.b((String) null);
        this.ag.b((String) null);
        this.af.b((String) null);
        if (!new Regex("-?\\d+(\\.\\d+)?").a(str)) {
            this.ae.b(CommonLib.f16471b.a().getString(b.l.ao));
            return false;
        }
        if (!new Regex("-?\\d+(\\.\\d+)?").a(str2)) {
            this.af.b(CommonLib.f16471b.a().getString(b.l.ao));
            return false;
        }
        if (new Regex("-?\\d+(\\.\\d+)?").a(str3)) {
            return true;
        }
        this.ag.b(CommonLib.f16471b.a().getString(b.l.ao));
        return false;
    }

    public final boolean aq() {
        this.ae.b((String) null);
        this.ag.b((String) null);
        this.af.b((String) null);
        String strA = this.I.a();
        if (!(strA == null || n.a((CharSequence) strA))) {
            String strA2 = this.G.a();
            if (!(strA2 == null || n.a((CharSequence) strA2))) {
                String strA3 = this.H.a();
                if (!(strA3 == null || n.a((CharSequence) strA3))) {
                    String strA4 = this.I.a();
                    if (strA4 == null) {
                        kotlin.jvm.internal.j.a();
                    }
                    kotlin.jvm.internal.j.a((Object) strA4, "itemLength.value!!");
                    if (!new Regex("-?\\d+(\\.\\d+)?").a(strA4)) {
                        this.ae.b(CommonLib.f16471b.a().getString(b.l.ao));
                    } else {
                        String strA5 = this.G.a();
                        if (strA5 == null) {
                            kotlin.jvm.internal.j.a();
                        }
                        kotlin.jvm.internal.j.a((Object) strA5, "itemWidth.value!!");
                        if (!new Regex("-?\\d+(\\.\\d+)?").a(strA5)) {
                            this.af.b(CommonLib.f16471b.a().getString(b.l.ao));
                        } else {
                            String strA6 = this.H.a();
                            if (strA6 == null) {
                                kotlin.jvm.internal.j.a();
                            }
                            kotlin.jvm.internal.j.a((Object) strA6, "itemHeight.value!!");
                            if (new Regex("-?\\d+(\\.\\d+)?").a(strA6)) {
                                return true;
                            }
                            this.ag.b(CommonLib.f16471b.a().getString(b.l.ao));
                        }
                    }
                    return false;
                }
            }
        }
        this.I.b(BuildConfig.FLAVOR);
        this.G.b(BuildConfig.FLAVOR);
        this.H.b(BuildConfig.FLAVOR);
        return true;
    }

    public final boolean ar() {
        this.ah.b((String) null);
        if (this.k.a() != null) {
            return true;
        }
        this.ah.b(CommonLib.f16471b.a().getString(b.l.H));
        return false;
    }

    public final void a(District district) {
        this.q.b(district);
    }

    public final void c(String str) {
        this.r.b(str);
    }

    public final void a(List<String> list) {
        this.s.b(list);
    }

    public final void d(String str) {
        this.u.b(str);
    }

    public final void e(String str) {
        this.v.b(str);
    }

    public final String as() {
        return this.v.a();
    }

    public final void at() {
        w<SenderRecipient> wVar = this.i;
        String strValueOf = String.valueOf(this.n.a());
        Objects.requireNonNull(strValueOf, "null cannot be cast to non-null type kotlin.CharSequence");
        String string = n.b((CharSequence) strValueOf).toString();
        String strF = StringUtils.f16651a.f(String.valueOf(this.o.a()));
        String strValueOf2 = String.valueOf(this.p.a());
        Objects.requireNonNull(strValueOf2, "null cannot be cast to non-null type kotlin.CharSequence");
        String string2 = n.b((CharSequence) strValueOf2).toString();
        District districtA = this.q.a();
        if (districtA == null) {
            kotlin.jvm.internal.j.a();
        }
        String code = districtA.getCode();
        String strValueOf3 = String.valueOf(this.t.a());
        String strA = this.v.a();
        wVar.b(new SenderRecipient(string, strF, string2, code, strValueOf3, strA == null || strA.length() == 0 ? null : this.v.a()));
    }

    public final void a(MaaItemCategory maaItemCategory) {
        kotlin.jvm.internal.j.c(maaItemCategory, "category");
        this.B.b(maaItemCategory.getDescriptionId());
        this.C.b(maaItemCategory.getCode());
    }

    public final void au() {
        ArrayList<MaaDropoffItem> arrayListA = this.l.a();
        if (arrayListA != null) {
            String strValueOf = String.valueOf(this.A.a());
            String strValueOf2 = String.valueOf(this.B.a());
            double d2 = Double.parseDouble(String.valueOf(this.D.a()));
            String strA = this.G.a();
            boolean z = true;
            Double dValueOf = strA == null || strA.length() == 0 ? null : Double.valueOf(Double.parseDouble(String.valueOf(this.G.a())));
            String strA2 = this.H.a();
            Double dValueOf2 = strA2 == null || strA2.length() == 0 ? null : Double.valueOf(Double.parseDouble(String.valueOf(this.H.a())));
            String strA3 = this.I.a();
            if (strA3 != null && strA3.length() != 0) {
                z = false;
            }
            Double dValueOf3 = z ? null : Double.valueOf(Double.parseDouble(String.valueOf(this.I.a())));
            Boolean boolA = this.J.a();
            if (boolA == null) {
                boolA = false;
            }
            arrayListA.add(new MaaDropoffItem(strValueOf, null, strValueOf2, null, d2, dValueOf, dValueOf2, dValueOf3, boolA.booleanValue(), 8, null));
        }
    }

    public final void a(MaaTariff maaTariff) {
        kotlin.jvm.internal.j.c(maaTariff, "mService");
        this.k.b(maaTariff);
    }

    public final MaaCreateTaskRequestBody av() {
        String string;
        String string2;
        MaaTariff maaTariffA = this.k.a();
        if (maaTariffA == null) {
            kotlin.jvm.internal.j.a();
        }
        String productCode = maaTariffA.getProductCode();
        MaaTariff maaTariffA2 = this.k.a();
        if (maaTariffA2 == null) {
            kotlin.jvm.internal.j.a();
        }
        double deliveryPrice = maaTariffA2.getDeliveryPrice();
        double d2 = Double.parseDouble(String.valueOf(this.D.a()));
        String str = this.at;
        SenderRecipient senderRecipientA = this.h.a();
        if (senderRecipientA == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) senderRecipientA, "shipper.value!!");
        SenderRecipient senderRecipient = senderRecipientA;
        SenderRecipient senderRecipientA2 = this.i.a();
        if (senderRecipientA2 == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) senderRecipientA2, "recipient.value!!");
        SenderRecipient senderRecipient2 = senderRecipientA2;
        ArrayList<MaaDropoffItem> arrayListA = this.l.a();
        if (arrayListA == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) arrayListA, "items.value!!");
        ArrayList<MaaDropoffItem> arrayList = arrayListA;
        String strA = this.T.a();
        if (strA != null) {
            Objects.requireNonNull(strA, "null cannot be cast to non-null type kotlin.CharSequence");
            string = n.b((CharSequence) strA).toString();
        } else {
            string = null;
        }
        Boolean boolA = this.K.a();
        String strA2 = this.C.a();
        if (strA2 == null) {
            kotlin.jvm.internal.j.a();
        }
        String str2 = strA2;
        Double dA = this.x.a();
        Boolean boolA2 = this.K.a();
        if (boolA2 == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) boolA2, "itemInsuranceChecked.value!!");
        Double dA2 = boolA2.booleanValue() ? this.L.a() : Double.valueOf(0.0d);
        String strA3 = this.O.a();
        Double dA3 = this.P.a();
        String strA4 = this.m.a();
        if (strA4 != null) {
            Objects.requireNonNull(strA4, "null cannot be cast to non-null type kotlin.CharSequence");
            string2 = n.b((CharSequence) strA4).toString();
        } else {
            string2 = null;
        }
        return new MaaCreateTaskRequestBody(productCode, deliveryPrice, d2, str, senderRecipient, senderRecipient2, arrayList, string, boolA, str2, dA, dA2, strA3, dA3, string2);
    }

    public final MaaCreateBizaTaskReqBody aw() {
        String groupCode;
        String string;
        String string2;
        String clientCode;
        String clientName;
        PlatformInfo platformInfo = this.g;
        if (platformInfo == null || (groupCode = platformInfo.getGroupCode()) == null) {
            groupCode = BuildConfig.FLAVOR;
        }
        ClientData clientData = new ClientData(groupCode);
        PlatformInfo platformInfo2 = this.g;
        String str = (platformInfo2 == null || (clientName = platformInfo2.getClientName()) == null) ? BuildConfig.FLAVOR : clientName;
        PlatformInfo platformInfo3 = this.g;
        String str2 = (platformInfo3 == null || (clientCode = platformInfo3.getClientCode()) == null) ? BuildConfig.FLAVOR : clientCode;
        MaaTariff maaTariffA = this.k.a();
        if (maaTariffA == null) {
            kotlin.jvm.internal.j.a();
        }
        String productCode = maaTariffA.getProductCode();
        MaaTariff maaTariffA2 = this.k.a();
        if (maaTariffA2 == null) {
            kotlin.jvm.internal.j.a();
        }
        double deliveryPrice = maaTariffA2.getDeliveryPrice();
        double d2 = Double.parseDouble(String.valueOf(this.D.a()));
        String str3 = this.at;
        SenderRecipient senderRecipientA = this.h.a();
        if (senderRecipientA == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) senderRecipientA, "shipper.value!!");
        SenderRecipient senderRecipient = senderRecipientA;
        SenderRecipient senderRecipientA2 = this.i.a();
        if (senderRecipientA2 == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) senderRecipientA2, "recipient.value!!");
        SenderRecipient senderRecipient2 = senderRecipientA2;
        ArrayList<MaaDropoffItem> arrayListA = this.l.a();
        if (arrayListA == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) arrayListA, "items.value!!");
        ArrayList<MaaDropoffItem> arrayList = arrayListA;
        String strA = this.T.a();
        if (strA != null) {
            Objects.requireNonNull(strA, "null cannot be cast to non-null type kotlin.CharSequence");
            string = n.b((CharSequence) strA).toString();
        } else {
            string = null;
        }
        Boolean boolA = this.K.a();
        String strA2 = this.C.a();
        if (strA2 == null) {
            kotlin.jvm.internal.j.a();
        }
        String str4 = strA2;
        Double dA = this.x.a();
        Boolean boolA2 = this.K.a();
        if (boolA2 == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) boolA2, "itemInsuranceChecked.value!!");
        Double dA2 = boolA2.booleanValue() ? this.L.a() : Double.valueOf(0.0d);
        String strA3 = this.O.a();
        Double dA3 = this.P.a();
        String strA4 = this.m.a();
        if (strA4 != null) {
            Objects.requireNonNull(strA4, "null cannot be cast to non-null type kotlin.CharSequence");
            string2 = n.b((CharSequence) strA4).toString();
        } else {
            string2 = null;
        }
        return new MaaCreateBizaTaskReqBody(clientData, str, str2, productCode, deliveryPrice, d2, str3, senderRecipient, senderRecipient2, arrayList, string, boolA, str4, dA, dA2, strA3, dA3, string2);
    }

    @Override // androidx.lifecycle.ae
    protected void T_() {
        super.T_();
        io.b.b.a aVar = this.f12201d;
        if (aVar != null) {
            aVar.c();
        }
    }

    public final void ax() {
        this.am.b((String) null);
    }

    public final void ay() {
        if (kotlin.jvm.internal.j.a((Object) this.au, (Object) "DISABLED")) {
            this.an.b(8);
        } else {
            this.an.b(0);
        }
        if (!kotlin.jvm.internal.j.a((Object) this.av, (Object) "true")) {
            this.ao.b(8);
        } else {
            this.ao.b(0);
        }
        if (!kotlin.jvm.internal.j.a((Object) this.aw, (Object) "true")) {
            this.ap.b(8);
        } else {
            this.ap.b(0);
        }
    }

    public final boolean az() {
        this.ac.b((String) null);
        this.aj.b((String) null);
        this.am.b((String) null);
        String strA = this.B.a();
        if (strA == null || strA.length() == 0) {
            this.ac.b(CommonLib.f16471b.a().getString(b.l.J));
            this.am.b(CommonLib.f16471b.a().getString(b.l.J));
            this.K.b(false);
        } else {
            String strA2 = this.w.a();
            if ((strA2 == null || strA2.length() == 0) || kotlin.jvm.internal.j.a((Object) this.w.a(), (Object) "0")) {
                this.aj.b(CommonLib.f16471b.a().getString(b.l.M));
            } else {
                Double dA = this.x.a();
                if (dA == null) {
                    kotlin.jvm.internal.j.a();
                }
                if (((int) dA.doubleValue()) <= 5000000) {
                    return true;
                }
                this.aj.b("* Item Value melebihi batas");
                return false;
            }
        }
        return false;
    }

    public final void aA() {
        Boolean boolA = this.ak.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.ak.b(true);
        this.k.b((MaaTariff) null);
        new HashMap();
        this.ac.b((String) null);
        MaaDropoffApi maaDropoffApi = this.f12198a;
        if (maaDropoffApi == null) {
            kotlin.jvm.internal.j.b("orderApi");
        }
        String strA = this.C.a();
        if (strA == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) strA, "itemCategoryCode.value!!");
        String str = strA;
        Double dA = this.x.a();
        if (dA == null) {
            kotlin.jvm.internal.j.a();
        }
        int iDoubleValue = (int) dA.doubleValue();
        PlatformInfo platformInfo = this.g;
        io.b.b.b bVarA = maaDropoffApi.a(str, iDoubleValue, platformInfo != null ? platformInfo.getCmdmCode() : null).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new g(), new h());
        kotlin.jvm.internal.j.a((Object) bVarA, "getRates\n               …d(it) }\n                )");
        io.b.b.a aVar = this.f12201d;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.aw$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaInsuranceFeeResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements io.b.d.d<MaaInsuranceFeeResponseBody> {
        g() {
        }

        @Override // io.b.d.d
        public final void a(MaaInsuranceFeeResponseBody maaInsuranceFeeResponseBody) {
            MaaEditOrderViewModel maaEditOrderViewModel = MaaEditOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaInsuranceFeeResponseBody, "it");
            maaEditOrderViewModel.a(maaInsuranceFeeResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.aw$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements io.b.d.d<Throwable> {
        h() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaEditOrderViewModel maaEditOrderViewModel = MaaEditOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaEditOrderViewModel.e(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaInsuranceFeeResponseBody maaInsuranceFeeResponseBody) {
        if (kotlin.jvm.internal.j.a((Object) maaInsuranceFeeResponseBody.getInfo(), (Object) "OK")) {
            this.L.b(Double.valueOf(maaInsuranceFeeResponseBody.getContent().getInsuranceFee()));
        }
        this.S.b(true);
        this.ak.b(false);
        this.ax.b(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.am;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.S.b(false);
        this.ak.b(false);
        this.ax.b(false);
    }

    public final void aB() {
        w<Boolean> wVar = this.S;
        if (this.K.a() == null) {
            kotlin.jvm.internal.j.a();
        }
        wVar.b(Boolean.valueOf(!r1.booleanValue()));
    }

    public final void aC() {
        this.K.b(false);
    }

    public final void aD() {
        LiveData<List<MaaItemValue>> liveDataA = MaaItemValueRepository.f16682a.a().a();
        aE();
        ArrayList<String> arrayListA = this.z.a();
        if (arrayListA == null) {
            kotlin.jvm.internal.j.a();
        }
        arrayListA.add("Pilih Item Value");
        ArrayList<Double> arrayListA2 = this.y.a();
        if (arrayListA2 == null) {
            kotlin.jvm.internal.j.a();
        }
        arrayListA2.add(Double.valueOf(0.0d));
        List<MaaItemValue> listA = liveDataA.a();
        if (listA == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) listA, "it!!");
        int size = listA.size();
        for (int i2 = 0; i2 < size; i2++) {
            ArrayList<String> arrayListA3 = this.z.a();
            if (arrayListA3 == null) {
                kotlin.jvm.internal.j.a();
            }
            arrayListA3.add(StringUtils.f16651a.d(String.valueOf(listA.get(i2).getItemPrice())));
            ArrayList<Double> arrayListA4 = this.y.a();
            if (arrayListA4 == null) {
                kotlin.jvm.internal.j.a();
            }
            arrayListA4.add(Double.valueOf(listA.get(i2).getItemPrice()));
        }
    }

    public final void aE() {
        ArrayList<String> arrayListA = this.z.a();
        if (arrayListA == null) {
            kotlin.jvm.internal.j.a();
        }
        arrayListA.clear();
        ArrayList<Double> arrayListA2 = this.y.a();
        if (arrayListA2 == null) {
            kotlin.jvm.internal.j.a();
        }
        arrayListA2.clear();
    }

    public final void aF() {
        this.w.b(BuildConfig.FLAVOR);
        this.x.b(Double.valueOf(0.0d));
    }

    public final void aG() {
        this.ay.b((Boolean) null);
        this.az.b((Boolean) null);
    }

    public final void aH() {
        this.am.b((String) null);
    }

    public final boolean f(String str) {
        kotlin.jvm.internal.j.c(str, "categoryItem");
        try {
            com.google.gson.f fVar = new com.google.gson.f();
            PlatformInfo platformInfo = this.g;
            JSONObject jSONObject = new JSONObject(fVar.a(platformInfo != null ? platformInfo.getInsuranceFlag() : null));
            if (jSONObject.has(str)) {
                if (jSONObject.getBoolean(str)) {
                    aJ();
                } else if (!jSONObject.getBoolean(str)) {
                    aI();
                    this.an.b(0);
                }
            } else if (jSONObject.has("Insurance Default")) {
                if (jSONObject.getBoolean("Insurance Default")) {
                    aJ();
                } else if (!jSONObject.getBoolean("Insurance Default")) {
                    aI();
                    this.an.b(0);
                }
            } else {
                aI();
                this.an.b(8);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return false;
    }

    public final void aI() {
        this.M.b(8);
        this.K.b(false);
        this.N.b(true);
    }

    public final void aJ() {
        this.an.b(0);
        this.M.b(0);
        this.K.b(true);
        this.N.b(false);
    }

    public final void aK() {
        this.ax.b(false);
    }

    public final void aL() {
        this.C.b((String) null);
        this.an.b(8);
        this.K.b(false);
        this.N.b(false);
        this.M.b(8);
        this.F.b("0");
        this.E.b("0");
    }
}
