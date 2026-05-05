package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.AddressInfo;
import id.anteraja.maa.agent.model.BizaClientInfoReqBody;
import id.anteraja.maa.agent.model.BizaQrCode;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.MaaAddress;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.MaaTariff;
import id.anteraja.maa.agent.model.SenderRecipient;
import id.anteraja.maa.agent.model.request.ClientData;
import id.anteraja.maa.agent.model.request.MaaCreateBizaTaskReqBody;
import id.anteraja.maa.agent.model.request.MaaCreateTaskRequestBody;
import id.anteraja.maa.agent.model.response.BizaClientInfoResponseBody;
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
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.text.Regex;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.ag, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\bf\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0006\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b.\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b5\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0011\u0010Â\u0002\u001a\u00030Ã\u00022\u0007\u0010Ä\u0002\u001a\u00020\tJ\b\u0010Å\u0002\u001a\u00030Ã\u0002J\b\u0010Æ\u0002\u001a\u00030Ã\u0002J\b\u0010Ç\u0002\u001a\u00030Ã\u0002J\b\u0010È\u0002\u001a\u00030Ã\u0002J\b\u0010É\u0002\u001a\u00030Ã\u0002J\b\u0010Ê\u0002\u001a\u00030Ã\u0002J\b\u0010Ë\u0002\u001a\u00030Ã\u0002J\b\u0010Ì\u0002\u001a\u00030Ã\u0002J\b\u0010Í\u0002\u001a\u00030Ã\u0002J\b\u0010Î\u0002\u001a\u00030Ã\u0002J\b\u0010Ï\u0002\u001a\u00030Ã\u0002J\b\u0010Ð\u0002\u001a\u00030Ã\u0002J\b\u0010Ñ\u0002\u001a\u00030Ã\u0002J\u0011\u0010Ò\u0002\u001a\u00030Ã\u00022\u0007\u0010Ó\u0002\u001a\u00020\u000fJ\u0011\u0010Ô\u0002\u001a\u00030Ã\u00022\u0007\u0010Ó\u0002\u001a\u00020\u000fJ\b\u0010Õ\u0002\u001a\u00030Ã\u0002J\u001a\u0010Ö\u0002\u001a\u00030Ã\u00022\u0007\u0010×\u0002\u001a\u00020\u00122\u0007\u0010Ø\u0002\u001a\u00020\u0012J\b\u0010Ù\u0002\u001a\u00030Ã\u0002J\b\u0010Ú\u0002\u001a\u00030Ã\u0002J\t\u0010ì\u0001\u001a\u0004\u0018\u00010\u0012J\t\u0010 \u0002\u001a\u0004\u0018\u00010\u0012J\b\u0010Û\u0002\u001a\u00030Ã\u0002J\b\u0010Ü\u0002\u001a\u00030Ã\u0002J\b\u0010Ý\u0002\u001a\u00030Ã\u0002J\u0007\u0010Þ\u0002\u001a\u00020\tJ\u0007\u0010ß\u0002\u001a\u00020\tJ\u0007\u0010à\u0002\u001a\u00020\tJ\u0007\u0010á\u0002\u001a\u00020\tJ\u0007\u0010â\u0002\u001a\u00020\tJ\t\u0010ã\u0002\u001a\u00020\tH\u0002J\u0007\u0010ä\u0002\u001a\u00020\tJ\u0007\u0010å\u0002\u001a\u00020\tJ\t\u0010æ\u0002\u001a\u00020\tH\u0002J\"\u0010ç\u0002\u001a\u00020\t2\u0007\u0010è\u0002\u001a\u00020\u00122\u0007\u0010é\u0002\u001a\u00020\u00122\u0007\u0010ê\u0002\u001a\u00020\u0012J\u0007\u0010ë\u0002\u001a\u00020\tJ\u0007\u0010ì\u0002\u001a\u00020\tJ\u0007\u0010í\u0002\u001a\u00020\tJ\b\u0010î\u0002\u001a\u00030Ã\u0002J\n\u0010ï\u0002\u001a\u00030Ã\u0002H\u0014J\u0014\u0010ð\u0002\u001a\u00030Ã\u00022\b\u0010ñ\u0002\u001a\u00030ò\u0002H\u0002J\u0014\u0010ó\u0002\u001a\u00030Ã\u00022\b\u0010ô\u0002\u001a\u00030õ\u0002H\u0002J\u0014\u0010ö\u0002\u001a\u00030Ã\u00022\b\u0010ñ\u0002\u001a\u00030ò\u0002H\u0002J\u0014\u0010÷\u0002\u001a\u00030Ã\u00022\b\u0010ô\u0002\u001a\u00030ø\u0002H\u0002J\u0012\u0010ù\u0002\u001a\u00030Ã\u00022\b\u0010ñ\u0002\u001a\u00030ò\u0002J\u0012\u0010ú\u0002\u001a\u00030Ã\u00022\b\u0010ô\u0002\u001a\u00030û\u0002J\u0014\u0010ü\u0002\u001a\u00030Ã\u00022\b\u0010ñ\u0002\u001a\u00030ò\u0002H\u0002J\u001d\u0010ý\u0002\u001a\u00030Ã\u00022\b\u0010ô\u0002\u001a\u00030þ\u00022\u0007\u0010ÿ\u0002\u001a\u00020\u0012H\u0002J\u0014\u0010\u0080\u0003\u001a\u00030Ã\u00022\b\u0010ñ\u0002\u001a\u00030ò\u0002H\u0002J\u0014\u0010\u0081\u0003\u001a\u00030Ã\u00022\b\u0010ô\u0002\u001a\u00030\u0082\u0003H\u0002J\u0014\u0010\u0083\u0003\u001a\u00030Ã\u00022\b\u0010ñ\u0002\u001a\u00030ò\u0002H\u0002J\u0014\u0010\u0084\u0003\u001a\u00030Ã\u00022\b\u0010ô\u0002\u001a\u00030þ\u0002H\u0002J\u0012\u0010\u0085\u0003\u001a\u00030Ã\u00022\b\u0010ñ\u0002\u001a\u00030ò\u0002J\u0012\u0010\u0086\u0003\u001a\u00030Ã\u00022\b\u0010ô\u0002\u001a\u00030õ\u0002J\u0012\u0010\u0087\u0003\u001a\u00030Ã\u00022\b\u0010ñ\u0002\u001a\u00030ò\u0002J\u0012\u0010\u0088\u0003\u001a\u00030Ã\u00022\b\u0010ô\u0002\u001a\u00030û\u0002J\b\u0010\u0089\u0003\u001a\u00030Ã\u0002J\b\u0010\u008a\u0003\u001a\u00030Ã\u0002J\b\u0010\u008b\u0003\u001a\u00030Ã\u0002J\b\u0010\u008c\u0003\u001a\u00030Ã\u0002J\b\u0010\u008d\u0003\u001a\u00030Ã\u0002J\b\u0010\u008e\u0003\u001a\u00030Ã\u0002J\b\u0010\u008f\u0003\u001a\u00030Ã\u0002J\n\u0010\u0090\u0003\u001a\u00030Ã\u0002H\u0002J\b\u0010\u0091\u0003\u001a\u00030Ã\u0002J\b\u0010\u0092\u0003\u001a\u00030Ã\u0002J\u0012\u0010\u0093\u0003\u001a\u00030Ã\u00022\b\u0010\u0094\u0003\u001a\u00030\u0086\u0001J\u0012\u0010\u0095\u0003\u001a\u00030Ã\u00022\b\u0010\u0096\u0003\u001a\u00030È\u0001J\b\u0010\u0097\u0003\u001a\u00030Ã\u0002J\b\u0010\u0098\u0003\u001a\u00030Ã\u0002J\u0011\u0010\u0099\u0003\u001a\u00030Ã\u00022\u0007\u0010Ä\u0002\u001a\u00020\tJ\b\u0010\u009a\u0003\u001a\u00030Ã\u0002J\u0011\u0010³\u0001\u001a\u00030Ã\u00022\u0007\u0010Ó\u0002\u001a\u00020\u000fJ\b\u0010¹\u0001\u001a\u00030Ã\u0002J\u0011\u0010\u009b\u0003\u001a\u00030Ã\u00022\u0007\u0010\u009c\u0003\u001a\u00020\u0012J\b\u0010\u009d\u0003\u001a\u00030Ã\u0002J\u0011\u0010ê\u0001\u001a\u00030Ã\u00022\u0007\u0010\u009e\u0003\u001a\u00020\u0012J\b\u0010\u009f\u0003\u001a\u00030Ã\u0002J\u0011\u0010í\u0001\u001a\u00030Ã\u00022\u0007\u0010 \u0003\u001a\u00020\u0012J\u0010\u0010ð\u0001\u001a\u00030Ã\u00022\u0006\u0010\u0003\u001a\u00020\u0012J\u0012\u0010¡\u0003\u001a\u00030Ã\u00022\b\u0010¢\u0003\u001a\u00030õ\u0001J\u001a\u0010£\u0003\u001a\u00030Ã\u00022\u0010\u0010¤\u0003\u001a\u000b\u0012\u0004\u0012\u00020\u0012\u0018\u00010Þ\u0001J\b\u0010\u0082\u0002\u001a\u00030Ã\u0002J\u0011\u0010\u0082\u0002\u001a\u00030Ã\u00022\u0007\u0010¥\u0003\u001a\u00020\u0005J\u0012\u0010\u0082\u0002\u001a\u00030Ã\u00022\b\u0010¥\u0003\u001a\u00030\u0080\u0002J\u0011\u0010\u008c\u0002\u001a\u00030Ã\u00022\u0007\u0010¦\u0003\u001a\u00020\u001eJ!\u0010§\u0003\u001a\u00030Ã\u00022\u0017\u0010¨\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001fJ\b\u0010\u0095\u0002\u001a\u00030Ã\u0002J\u0011\u0010\u0095\u0002\u001a\u00030Ã\u00022\u0007\u0010©\u0003\u001a\u00020\u0005J\u0012\u0010\u0095\u0002\u001a\u00030Ã\u00022\b\u0010©\u0003\u001a\u00030\u0080\u0002J\u0011\u0010\u009b\u0002\u001a\u00030Ã\u00022\u0007\u0010\u009e\u0003\u001a\u00020\u0012J\u0011\u0010\u009e\u0002\u001a\u00030Ã\u00022\u0007\u0010 \u0003\u001a\u00020\u0012J\b\u0010ª\u0003\u001a\u00030Ã\u0002J\u0011\u0010¡\u0002\u001a\u00030Ã\u00022\u0007\u0010 \u0003\u001a\u00020\u0012J\u0010\u0010¤\u0002\u001a\u00030Ã\u00022\u0006\u0010\u0003\u001a\u00020\u0012J\u0012\u0010«\u0003\u001a\u00030Ã\u00022\b\u0010¢\u0003\u001a\u00030õ\u0001J\u001a\u0010¬\u0003\u001a\u00030Ã\u00022\u0010\u0010¤\u0003\u001a\u000b\u0012\u0004\u0012\u00020\u0012\u0018\u00010Þ\u0001J\u0010\u0010\u00ad\u0003\u001a\u00020\t2\u0007\u0010®\u0003\u001a\u00020\u0012J\b\u0010¯\u0003\u001a\u00030Ã\u0002J\u001b\u0010°\u0003\u001a\u00030Ã\u00022\u0007\u0010Ó\u0002\u001a\u00020\u000f2\b\u0010±\u0003\u001a\u00030¾\u0002J\u001b\u0010°\u0003\u001a\u00030Ã\u00022\u0007\u0010Ó\u0002\u001a\u00020\u000f2\b\u0010±\u0003\u001a\u00030»\u0002J\b\u0010²\u0003\u001a\u00030Ã\u0002J\b\u0010³\u0003\u001a\u00030Ã\u0002J\u001c\u0010´\u0003\u001a\u00030Ã\u00022\b\u0010µ\u0003\u001a\u00030\u009c\u00012\b\u0010¶\u0003\u001a\u00030\u009c\u0001R\u0019\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0007R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R0\u0010\u001c\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\"R \u0010#\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0007\"\u0004\b%\u0010\"R \u0010&\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0007\"\u0004\b(\u0010\"R \u0010)\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0007\"\u0004\b+\u0010\"R \u0010,\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0007\"\u0004\b.\u0010\"R \u0010/\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0007\"\u0004\b1\u0010\"R \u00102\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0007\"\u0004\b4\u0010\"R \u00105\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0007\"\u0004\b7\u0010\"R \u00108\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u0007\"\u0004\b:\u0010\"R \u0010;\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0007\"\u0004\b=\u0010\"R \u0010>\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u0007\"\u0004\b@\u0010\"R \u0010A\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u0007\"\u0004\bC\u0010\"R \u0010D\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010\u0007\"\u0004\bF\u0010\"R \u0010G\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u0007\"\u0004\bI\u0010\"R \u0010J\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010\u0007\"\u0004\bL\u0010\"R \u0010M\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010\u0007\"\u0004\bO\u0010\"R \u0010P\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010\u0007\"\u0004\bR\u0010\"R \u0010S\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010\u0007\"\u0004\bU\u0010\"R \u0010V\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010\u0007\"\u0004\bX\u0010\"R \u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010\u0007\"\u0004\b[\u0010\"R \u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010\u0007\"\u0004\b^\u0010\"R \u0010_\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010\u0007\"\u0004\ba\u0010\"R \u0010b\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010\u0007\"\u0004\bd\u0010\"R \u0010e\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010\u0007\"\u0004\bg\u0010\"R \u0010h\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010\u0007\"\u0004\bj\u0010\"R\u0017\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\bl\u0010\u0007R\u0017\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\bn\u0010\u0007R\u0014\u0010o\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010p\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010\u0007\"\u0004\br\u0010\"R \u0010s\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010\u0007\"\u0004\bu\u0010\"R\u000e\u0010v\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010w\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\bx\u0010\u0007R \u0010y\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010\u0007\"\u0004\b{\u0010\"R\u0017\u0010|\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b|\u0010\u0007R\u0017\u0010}\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b}\u0010\u0007R \u0010~\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u0010\u0007\"\u0004\b\u007f\u0010\"R\u000f\u0010\u0080\u0001\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0081\u0001\u001a\u00020\u0012¢\u0006\t\n\u0000\u001a\u0005\b\u0081\u0001\u0010\u0014R\u0019\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010\u0007R\u0019\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0083\u0001\u0010\u0007R\u0019\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0084\u0001\u0010\u0007R5\u0010\u0085\u0001\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0005\u0012\u00030\u0086\u00010\u001dj\t\u0012\u0005\u0012\u00030\u0086\u0001`\u001f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0087\u0001\u0010\u0007\"\u0005\b\u0088\u0001\u0010\"R#\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008a\u0001\u0010\u0007\"\u0005\b\u008b\u0001\u0010\"R#\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008d\u0001\u0010\u0007\"\u0005\b\u008e\u0001\u0010\"R#\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0090\u0001\u0010\u0007\"\u0005\b\u0091\u0001\u0010\"R#\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0093\u0001\u0010\u0007\"\u0005\b\u0094\u0001\u0010\"R#\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0096\u0001\u0010\u0007\"\u0005\b\u0097\u0001\u0010\"R#\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0099\u0001\u0010\u0007\"\u0005\b\u009a\u0001\u0010\"R$\u0010\u009b\u0001\u001a\t\u0012\u0005\u0012\u00030\u009c\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009d\u0001\u0010\u0007\"\u0005\b\u009e\u0001\u0010\"R#\u0010\u009f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b \u0001\u0010\u0007\"\u0005\b¡\u0001\u0010\"R#\u0010¢\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b£\u0001\u0010\u0007\"\u0005\b¤\u0001\u0010\"R#\u0010¥\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¦\u0001\u0010\u0007\"\u0005\b§\u0001\u0010\"R#\u0010¨\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b©\u0001\u0010\u0007\"\u0005\bª\u0001\u0010\"R$\u0010«\u0001\u001a\t\u0012\u0005\u0012\u00030\u009c\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¬\u0001\u0010\u0007\"\u0005\b\u00ad\u0001\u0010\"R#\u0010®\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¯\u0001\u0010\u0007\"\u0005\b°\u0001\u0010\"R#\u0010±\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b²\u0001\u0010\u0007\"\u0005\b³\u0001\u0010\"R$\u0010´\u0001\u001a\t\u0012\u0005\u0012\u00030\u009c\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bµ\u0001\u0010\u0007\"\u0005\b¶\u0001\u0010\"R5\u0010·\u0001\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0005\u0012\u00030\u009c\u00010\u001dj\t\u0012\u0005\u0012\u00030\u009c\u0001`\u001f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¸\u0001\u0010\u0007\"\u0005\b¹\u0001\u0010\"R3\u0010º\u0001\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00120\u001dj\b\u0012\u0004\u0012\u00020\u0012`\u001f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b»\u0001\u0010\u0007\"\u0005\b¼\u0001\u0010\"R#\u0010½\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¾\u0001\u0010\u0007\"\u0005\b¿\u0001\u0010\"R#\u0010À\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÁ\u0001\u0010\u0007\"\u0005\bÂ\u0001\u0010\"R5\u0010Ã\u0001\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0005\u0012\u00030Ä\u00010\u001dj\t\u0012\u0005\u0012\u00030Ä\u0001`\u001f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÅ\u0001\u0010\u0007\"\u0005\bÆ\u0001\u0010\"R\"\u0010Ç\u0001\u001a\u0005\u0018\u00010È\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÉ\u0001\u0010Ê\u0001\"\u0006\bË\u0001\u0010Ì\u0001R\u0019\u0010Í\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\t\n\u0000\u001a\u0005\bÎ\u0001\u0010\u0007R\u0019\u0010Ï\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\t\n\u0000\u001a\u0005\bÐ\u0001\u0010\u0007R\u0019\u0010Ñ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\t\n\u0000\u001a\u0005\bÒ\u0001\u0010\u0007R#\u0010Ó\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÔ\u0001\u0010\u0007\"\u0005\bÕ\u0001\u0010\"R$\u0010Ö\u0001\u001a\u00030×\u00018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0000\u001a\u0006\bØ\u0001\u0010Ù\u0001\"\u0006\bÚ\u0001\u0010Û\u0001R#\u0010Ü\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030ß\u00010Þ\u00010Ý\u0001¢\u0006\n\n\u0000\u001a\u0006\bà\u0001\u0010á\u0001R#\u0010â\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bã\u0001\u0010\u0007\"\u0005\bä\u0001\u0010\"R#\u0010å\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bæ\u0001\u0010\u0007\"\u0005\bç\u0001\u0010\"R#\u0010è\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bé\u0001\u0010\u0007\"\u0005\bê\u0001\u0010\"R#\u0010ë\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bì\u0001\u0010\u0007\"\u0005\bí\u0001\u0010\"R#\u0010î\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bï\u0001\u0010\u0007\"\u0005\bð\u0001\u0010\"R#\u0010ñ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bò\u0001\u0010\u0007\"\u0005\bó\u0001\u0010\"R\u001a\u0010ô\u0001\u001a\t\u0012\u0005\u0012\u00030õ\u00010\u0004¢\u0006\t\n\u0000\u001a\u0005\bö\u0001\u0010\u0007R#\u0010÷\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bø\u0001\u0010\u0007\"\u0005\bù\u0001\u0010\"R \u0010ú\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00120Þ\u00010\u0004¢\u0006\t\n\u0000\u001a\u0005\bû\u0001\u0010\u0007R#\u0010ü\u0001\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bý\u0001\u0010\u0007\"\u0005\bþ\u0001\u0010\"R$\u0010ÿ\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00020\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0081\u0002\u0010\u0007\"\u0005\b\u0082\u0002\u0010\"R\u0019\u0010\u0083\u0002\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0084\u0002\u0010\u0007R\u0019\u0010\u0085\u0002\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0086\u0002\u0010\u0007R\u001f\u0010\u0087\u0002\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0088\u0002\u0010\u0014\"\u0005\b\u0089\u0002\u0010\u0016R#\u0010\u008a\u0002\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008b\u0002\u0010\u0007\"\u0005\b\u008c\u0002\u0010\"R#\u0010\u008d\u0002\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008e\u0002\u0010\u0007\"\u0005\b\u008f\u0002\u0010\"R3\u0010\u0090\u0002\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0091\u0002\u0010\u0007\"\u0005\b\u0092\u0002\u0010\"R$\u0010\u0093\u0002\u001a\t\u0012\u0005\u0012\u00030\u0080\u00020\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0094\u0002\u0010\u0007\"\u0005\b\u0095\u0002\u0010\"R#\u0010\u0096\u0002\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0097\u0002\u0010\u0007\"\u0005\b\u0098\u0002\u0010\"R#\u0010\u0099\u0002\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009a\u0002\u0010\u0007\"\u0005\b\u009b\u0002\u0010\"R#\u0010\u009c\u0002\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009d\u0002\u0010\u0007\"\u0005\b\u009e\u0002\u0010\"R#\u0010\u009f\u0002\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b \u0002\u0010\u0007\"\u0005\b¡\u0002\u0010\"R#\u0010¢\u0002\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b£\u0002\u0010\u0007\"\u0005\b¤\u0002\u0010\"R#\u0010¥\u0002\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¦\u0002\u0010\u0007\"\u0005\b§\u0002\u0010\"R\u001a\u0010¨\u0002\u001a\t\u0012\u0005\u0012\u00030õ\u00010\u0004¢\u0006\t\n\u0000\u001a\u0005\b©\u0002\u0010\u0007R#\u0010ª\u0002\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b«\u0002\u0010\u0007\"\u0005\b¬\u0002\u0010\"R \u0010\u00ad\u0002\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00120Þ\u00010\u0004¢\u0006\t\n\u0000\u001a\u0005\b®\u0002\u0010\u0007R#\u0010¯\u0002\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b°\u0002\u0010\u0007\"\u0005\b±\u0002\u0010\"R\u0012\u0010²\u0002\u001a\u0005\u0018\u00010³\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010´\u0002\u001a\u00030µ\u00028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0000\u001a\u0006\b¶\u0002\u0010·\u0002\"\u0006\b¸\u0002\u0010¹\u0002R+\u0010º\u0002\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0005\u0012\u00030»\u00020\u001dj\t\u0012\u0005\u0012\u00030»\u0002`\u001f0\u0004¢\u0006\t\n\u0000\u001a\u0005\b¼\u0002\u0010\u0007R+\u0010½\u0002\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0005\u0012\u00030¾\u00020\u001dj\t\u0012\u0005\u0012\u00030¾\u0002`\u001f0\u0004¢\u0006\t\n\u0000\u001a\u0005\b¿\u0002\u0010\u0007R\u0017\u0010À\u0002\u001a\n\u0012\u0005\u0012\u00030Á\u00020Ý\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006·\u0003"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaCreateOrderViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "address", "Landroidx/lifecycle/MutableLiveData;", "Lid/anteraja/maa/agent/model/MaaAddress;", "getAddress", "()Landroidx/lifecycle/MutableLiveData;", "addressBookEnabled", BuildConfig.FLAVOR, "getAddressBookEnabled", "()Z", "setAddressBookEnabled", "(Z)V", "addressBookVisibility", BuildConfig.FLAVOR, "getAddressBookVisibility", "addressType", BuildConfig.FLAVOR, "getAddressType", "()Ljava/lang/String;", "setAddressType", "(Ljava/lang/String;)V", "agentStaffId", "clientGroup", "getClientGroup", "clientName", "getClientName", "dummyServiceList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTariff;", "Lkotlin/collections/ArrayList;", "getDummyServiceList", "setDummyServiceList", "(Landroidx/lifecycle/MutableLiveData;)V", "errClientGroup", "getErrClientGroup", "setErrClientGroup", "errClientName", "getErrClientName", "setErrClientName", "errDuration", "getErrDuration", "setErrDuration", "errItemCategory", "getErrItemCategory", "setErrItemCategory", "errItemHeight", "getErrItemHeight", "setErrItemHeight", "errItemLength", "getErrItemLength", "setErrItemLength", "errItemName", "getErrItemName", "setErrItemName", "errItemPackaging", "getErrItemPackaging", "setErrItemPackaging", "errItemValue", "getErrItemValue", "setErrItemValue", "errItemWeight", "getErrItemWeight", "setErrItemWeight", "errItemWidth", "getErrItemWidth", "setErrItemWidth", "errRecAddress", "getErrRecAddress", "setErrRecAddress", "errRecDistrict", "getErrRecDistrict", "setErrRecDistrict", "errRecName", "getErrRecName", "setErrRecName", "errRecPhone", "getErrRecPhone", "setErrRecPhone", "errRecPostal", "getErrRecPostal", "setErrRecPostal", "errShipperAddress", "getErrShipperAddress", "setErrShipperAddress", "errShipperDistrict", "getErrShipperDistrict", "setErrShipperDistrict", "errShipperFlightNum", "getErrShipperFlightNum", "setErrShipperFlightNum", "errShipperName", "getErrShipperName", "setErrShipperName", "errShipperPhone", "getErrShipperPhone", "setErrShipperPhone", "errShipperPostal", "getErrShipperPostal", "setErrShipperPostal", "errorClient", "getErrorClient", "setErrorClient", "errorGroup", "getErrorGroup", "setErrorGroup", "errorMessage", "getErrorMessage", "failedMsg", "getFailedMsg", "firstLaunch", "flightNumVisibility", "getFlightNumVisibility", "setFlightNumVisibility", "insuranceEnabled", "getInsuranceEnabled", "setInsuranceEnabled", "insuranceMode", "insuranceSuccess", "getInsuranceSuccess", "insuranceVisibility", "getInsuranceVisibility", "setInsuranceVisibility", "isCoverage", "isCoverageCekOngkir", "isFinishCreateOrder", "setFinishCreateOrder", "isFlightNumEnable", "isPackagingEnable", "isProgressRunning", "isSaveAddress", "isServiceExceedTime", "itemCategories", "Lid/anteraja/maa/agent/model/response/MaaItemCategory;", "getItemCategories", "setItemCategories", "itemCategory", "getItemCategory", "setItemCategory", "itemCategoryCode", "getItemCategoryCode", "setItemCategoryCode", "itemConfirmEnable", "getItemConfirmEnable", "setItemConfirmEnable", "itemFragile", "getItemFragile", "setItemFragile", "itemHeight", "getItemHeight", "setItemHeight", "itemInsuranceChecked", "getItemInsuranceChecked", "setItemInsuranceChecked", "itemInsuranceFee", BuildConfig.FLAVOR, "getItemInsuranceFee", "setItemInsuranceFee", "itemLength", "getItemLength", "setItemLength", "itemName", "getItemName", "setItemName", "itemNotes", "getItemNotes", "setItemNotes", "itemPackaging", "getItemPackaging", "setItemPackaging", "itemPackagingPrice", "getItemPackagingPrice", "setItemPackagingPrice", "itemPackagingSpinner", "getItemPackagingSpinner", "setItemPackagingSpinner", "itemValue", "getItemValue", "setItemValue", "itemValueClean", "getItemValueClean", "setItemValueClean", "itemValueList", "getItemValueList", "setItemValueList", "itemValueListUi", "getItemValueListUi", "setItemValueListUi", "itemWeight", "getItemWeight", "setItemWeight", "itemWidth", "getItemWidth", "setItemWidth", "items", "Lid/anteraja/maa/agent/model/MaaDropoffItem;", "getItems", "setItems", "mPlatformInfo", "Lid/anteraja/maa/agent/model/response/PlatformInfo;", "getMPlatformInfo", "()Lid/anteraja/maa/agent/model/response/PlatformInfo;", "setMPlatformInfo", "(Lid/anteraja/maa/agent/model/response/PlatformInfo;)V", "mTotalPrice", "getMTotalPrice", "mWeightCharge", "getMWeightCharge", "mWeightVol", "getMWeightVol", "noteVisibility", "getNoteVisibility", "setNoteVisibility", "orderApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "getOrderApi", "()Lid/anteraja/maa/agent/network/MaaDropoffApi;", "setOrderApi", "(Lid/anteraja/maa/agent/network/MaaDropoffApi;)V", "packagingRepo", "Landroidx/lifecycle/LiveData;", BuildConfig.FLAVOR, "Lid/anteraja/maa/db/service/model/MaaPackaging;", "getPackagingRepo", "()Landroidx/lifecycle/LiveData;", "packagingVisibility", "getPackagingVisibility", "setPackagingVisibility", "recAddress", "getRecAddress", "setRecAddress", "recDistrict", "getRecDistrict", "setRecDistrict", "recGeoloc", "getRecGeoloc", "setRecGeoloc", "recMapAddress", "getRecMapAddress", "setRecMapAddress", "recName", "getRecName", "setRecName", "recParamDistrict", "Lid/anteraja/maa/db/service/model/MaaDistrict;", "getRecParamDistrict", "recPhone", "getRecPhone", "setRecPhone", "recPostalCodeList", "getRecPostalCodeList", "recPostcode", "getRecPostcode", "setRecPostcode", "recipient", "Lid/anteraja/maa/agent/model/SenderRecipient;", "getRecipient", "setRecipient", "rejectedMessage", "getRejectedMessage", "saveAddressDone", "getSaveAddressDone", "scanVal", "getScanVal", "setScanVal", "service", "getService", "setService", "serviceTresholdTime", "getServiceTresholdTime", "setServiceTresholdTime", "servicesList", "getServicesList", "setServicesList", "shipper", "getShipper", "setShipper", "shipperAddress", "getShipperAddress", "setShipperAddress", "shipperDistrict", "getShipperDistrict", "setShipperDistrict", "shipperFlightNum", "getShipperFlightNum", "setShipperFlightNum", "shipperGeoloc", "getShipperGeoloc", "setShipperGeoloc", "shipperMapAddress", "getShipperMapAddress", "setShipperMapAddress", "shipperName", "getShipperName", "setShipperName", "shipperParamDistrict", "getShipperParamDistrict", "shipperPhone", "getShipperPhone", "setShipperPhone", "shipperPostalCodeList", "getShipperPostalCodeList", "shipperPostcode", "getShipperPostcode", "setShipperPostcode", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "taskApi", "Lid/anteraja/maa/agent/network/MaaTaskApi;", "getTaskApi", "()Lid/anteraja/maa/agent/network/MaaTaskApi;", "setTaskApi", "(Lid/anteraja/maa/agent/network/MaaTaskApi;)V", "unConfirmTask", "Lid/anteraja/maa/agent/model/request/MaaCreateTaskRequestBody;", "getUnConfirmTask", "unConfirmTaskBiza", "Lid/anteraja/maa/agent/model/request/MaaCreateBizaTaskReqBody;", "getUnConfirmTaskBiza", "userRepo", "Lid/anteraja/maa/db/service/model/MaaUser;", "activateAddressBook", BuildConfig.FLAVOR, "state", "addTask", "addTaskBiza", "checkCoverageRecipient", "checkCoverageShipper", "clearCbInSurance", "clearDimension", "clearErrorMsg", "clearForm", "clearLastRecipient", "clearPackaging", "clearServiceList", "createDropoffTask", "createDropoffTaskBiza", "deleteTask", "position", "deleteTaskBiza", "getCategoryList", "getClientInfo", "clientCode", "groupCode", "getDurationList", "getInsurancePrice", "getTotalPrice", "getTotalPriceBiza", "initUiBiza", "isCekOngkirValid", "isClientInfoNull", "isDimensionValid", "isDurationValid", "isFirstLaunch", "isFlightNumValid", "isInsuranceValid", "isItemValid", "isItemValueValid", "isNumberValid", "l", "w", "h", "isRecipientValid", "isSenderValid", "isWeightValid", "mandatoryInsurance", "onCleared", "onCreateTaskFailed", "e", BuildConfig.FLAVOR, "onCreateTaskSuccess", "response", "Lid/anteraja/maa/agent/model/CommonResponse;", "onGetCategoryFailed", "onGetCategorySuccess", "Lid/anteraja/maa/agent/model/response/MaaItemCategoriesResponseBody;", "onGetClientInfoFailed", "onGetClientInfoSuccess", "Lid/anteraja/maa/agent/model/response/BizaClientInfoResponseBody;", "onGetCoverageFailed", "onGetCoverageSuccess", "Lid/anteraja/maa/agent/model/response/MaaTariffResponseBody;", "type", "onGetInsuranceFeeFailed", "onGetInsuranceFeeSuccess", "Lid/anteraja/maa/agent/model/response/MaaInsuranceFeeResponseBody;", "onGetRatesFailed", "onGetRatesSuccess", "onSaveAddressFailed", "onSaveAddressSuccess", "onScanClientInfoFailed", "onScanClientInfoSuccess", "resetAddressBook", "resetErrorMessage", "resetFlag", "resetInsurance", "resetItemForm", "resetItemValue", "resetItemValueList", "saveAddress", "scanClientInfo", "setAddress", "setCategory", "category", "setClientInfo", "info", "setConfirmButtonEnability", "setDistrictCekOngkir", "setFirstLaunch", "setItem", "setPackaging", "packaging", "setPrevRecipient", "name", "setRecForm", "string", "setRecParamDistrict", "district", "setRecPostalCodeList", "list", "mRec", "mService", "setServiceInfo", "serviceList", "mShipper", "setShipperForm", "setShipperParamDistrict", "setShipperPostalCodeList", "setupInsuranceBiza", "categoryItem", "setupVisibility", "updateTask", "task", "updateTaskList", "updateTaskListBiza", "updateWeight", "weightCharge", "weightVol", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaCreateOrderViewModel extends MaaAgentViewModel {
    private String A;
    private w<String> B;
    private w<String> C;
    private w<String> D;
    private final w<District> E;
    private w<String> F;
    private final w<List<String>> G;
    private w<String> H;
    private w<String> I;
    private w<String> J;
    private PlatformInfo K;
    private w<String> L;
    private w<String> M;
    private w<String> N;
    private w<String> O;
    private w<Double> P;
    private w<ArrayList<Double>> Q;
    private w<ArrayList<String>> R;
    private w<String> S;
    private final w<String> T;
    private final w<String> U;
    private w<String> V;
    private w<String> W;
    private w<String> X;
    private w<Boolean> Y;
    private final w<Boolean> Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaDropoffApi f12110a;
    private boolean aA;
    private w<String> aB;
    private w<String> aC;
    private w<String> aD;
    private w<String> aE;
    private w<String> aF;
    private w<String> aG;
    private w<String> aH;
    private w<String> aI;
    private w<String> aJ;
    private w<String> aK;
    private w<String> aL;
    private w<String> aM;
    private w<String> aN;
    private w<String> aO;
    private w<String> aP;
    private w<String> aQ;
    private w<String> aR;
    private w<String> aS;
    private w<String> aT;
    private w<String> aU;
    private w<String> aV;
    private w<String> aW;
    private w<String> aX;
    private w<String> aY;
    private final LiveData<List<MaaPackaging>> aZ;
    private w<Boolean> aa;
    private w<Boolean> ab;
    private w<Double> ac;
    private w<String> ad;
    private w<Double> ae;
    private w<String> af;
    private w<String> ag;
    private w<ArrayList<MaaItemCategory>> ah;
    private w<Boolean> ai;
    private w<Integer> aj;
    private w<Integer> ak;
    private w<Integer> al;
    private w<Integer> am;
    private final w<Integer> an;
    private w<ArrayList<MaaTariff>> ao;
    private w<ArrayList<MaaTariff>> ap;
    private w<String> aq;
    private final w<String> ar;
    private final w<Boolean> as;
    private w<Boolean> at;
    private final w<Boolean> au;
    private final w<Boolean> av;
    private final w<Boolean> aw;
    private final w<Boolean> ax;
    private final w<Boolean> ay;
    private String az;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaTaskApi f12111b;
    private final LiveData<MaaUser> ba;
    private final String bb;
    private final String bc;
    private final String bd;
    private final String be;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.b.b.a f12112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<Boolean> f12113d = new w<>(true);
    private w<SenderRecipient> e = new w<>();
    private w<SenderRecipient> f = new w<>();
    private final w<MaaAddress> g = new w<>(null);
    private w<MaaTariff> h = new w<>();
    private w<ArrayList<MaaDropoffItem>> i = new w<>();
    private final w<ArrayList<MaaCreateTaskRequestBody>> j;
    private final w<ArrayList<MaaCreateBizaTaskReqBody>> k;
    private final w<String> l;
    private final w<String> m;
    private final w<String> n;
    private w<String> o;
    private w<String> p;
    private w<String> q;
    private final w<District> r;
    private w<String> s;
    private final w<List<String>> t;
    private w<String> u;
    private w<String> v;
    private w<String> w;
    private w<String> x;
    private final w<String> y;
    private final w<String> z;

    public MaaCreateOrderViewModel() {
        w<ArrayList<MaaCreateTaskRequestBody>> wVar = new w<>();
        this.j = wVar;
        w<ArrayList<MaaCreateBizaTaskReqBody>> wVar2 = new w<>();
        this.k = wVar2;
        this.l = new w<>();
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
        this.x = new w<>();
        this.y = new w<>();
        this.z = new w<>();
        this.B = new w<>();
        this.C = new w<>();
        this.D = new w<>();
        this.E = new w<>();
        this.F = new w<>();
        this.G = new w<>();
        this.H = new w<>();
        this.I = new w<>();
        this.J = new w<>();
        this.L = new w<>();
        this.M = new w<>();
        this.N = new w<>();
        this.O = new w<>();
        this.P = new w<>(Double.valueOf(0.0d));
        this.Q = new w<>(new ArrayList());
        this.R = new w<>(new ArrayList());
        this.S = new w<>();
        this.T = new w<>();
        this.U = new w<>();
        this.V = new w<>();
        this.W = new w<>();
        this.X = new w<>();
        this.Y = new w<>();
        this.Z = new w<>(false);
        this.aa = new w<>(true);
        this.ab = new w<>(false);
        this.ac = new w<>();
        this.ad = new w<>();
        this.ae = new w<>();
        this.af = new w<>();
        this.ag = new w<>();
        this.ah = new w<>(new ArrayList());
        this.ai = new w<>(true);
        this.aj = new w<>(8);
        this.ak = new w<>(8);
        this.al = new w<>(8);
        this.am = new w<>(8);
        this.an = new w<>(8);
        this.ao = new w<>();
        this.ap = new w<>();
        this.aq = new w<>();
        this.ar = new w<>();
        this.as = new w<>();
        this.at = new w<>();
        this.au = new w<>(false);
        this.av = new w<>();
        this.aw = new w<>(false);
        this.ax = new w<>(null);
        this.ay = new w<>(null);
        this.aB = new w<>();
        this.aC = new w<>();
        this.aD = new w<>();
        this.aE = new w<>();
        this.aF = new w<>();
        this.aG = new w<>();
        this.aH = new w<>();
        this.aI = new w<>();
        this.aJ = new w<>();
        this.aK = new w<>();
        this.aL = new w<>();
        this.aM = new w<>();
        this.aN = new w<>();
        this.aO = new w<>();
        this.aP = new w<>();
        this.aQ = new w<>();
        this.aR = new w<>();
        this.aS = new w<>();
        this.aT = new w<>();
        this.aU = new w<>();
        this.aV = new w<>();
        this.aW = new w<>();
        this.aX = new w<>();
        this.aY = new w<>();
        this.aZ = MaaPackagingsRepository.f16687a.a().a();
        LiveData<MaaUser> liveDataA = MaaUserRepository.f16690a.a().a();
        this.ba = liveDataA;
        MaaUser maaUserA = liveDataA.a();
        if (maaUserA == null) {
            kotlin.jvm.internal.j.a();
        }
        this.bb = maaUserA.getAgentStaffId();
        MaaUser maaUserA2 = liveDataA.a();
        if (maaUserA2 == null) {
            kotlin.jvm.internal.j.a();
        }
        this.bc = maaUserA2.getInsurance();
        MaaUser maaUserA3 = liveDataA.a();
        if (maaUserA3 == null) {
            kotlin.jvm.internal.j.a();
        }
        this.bd = maaUserA3.getPackingServiceEnabled();
        MaaUser maaUserA4 = liveDataA.a();
        if (maaUserA4 == null) {
            kotlin.jvm.internal.j.a();
        }
        this.be = maaUserA4.getFlightCodeEnabled();
        wVar.b(new ArrayList<>());
        wVar2.b(new ArrayList<>());
        this.i.b(new ArrayList<>());
        this.ao.b(new ArrayList<>());
        this.ap.b(new ArrayList<>());
    }

    public final w<SenderRecipient> b() {
        return this.e;
    }

    public final w<MaaTariff> c() {
        return this.h;
    }

    public final w<ArrayList<MaaCreateTaskRequestBody>> e() {
        return this.j;
    }

    public final w<ArrayList<MaaCreateBizaTaskReqBody>> f() {
        return this.k;
    }

    public final w<String> g() {
        return this.l;
    }

    public final w<String> h() {
        return this.m;
    }

    public final w<String> i() {
        return this.n;
    }

    public final w<String> j() {
        return this.o;
    }

    public final w<String> k() {
        return this.p;
    }

    public final w<String> l() {
        return this.q;
    }

    public final w<String> m() {
        return this.s;
    }

    public final w<List<String>> n() {
        return this.t;
    }

    public final w<String> o() {
        return this.u;
    }

    public final w<String> p() {
        return this.v;
    }

    public final w<String> q() {
        return this.x;
    }

    public final w<String> r() {
        return this.y;
    }

    public final w<String> s() {
        return this.z;
    }

    public final void a(String str) {
        this.A = str;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getA() {
        return this.A;
    }

    public final w<String> u() {
        return this.B;
    }

    public final w<String> v() {
        return this.C;
    }

    public final w<String> w() {
        return this.D;
    }

    public final w<District> x() {
        return this.E;
    }

    public final w<String> y() {
        return this.F;
    }

    public final w<List<String>> z() {
        return this.G;
    }

    public final w<String> A() {
        return this.H;
    }

    public final w<String> B() {
        return this.I;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final PlatformInfo getK() {
        return this.K;
    }

    public final w<String> D() {
        return this.L;
    }

    public final w<String> E() {
        return this.M;
    }

    public final w<String> F() {
        return this.N;
    }

    public final w<String> G() {
        return this.O;
    }

    public final w<Double> H() {
        return this.P;
    }

    public final w<ArrayList<String>> I() {
        return this.R;
    }

    public final w<String> J() {
        return this.S;
    }

    public final w<String> K() {
        return this.T;
    }

    public final w<String> L() {
        return this.U;
    }

    public final w<String> M() {
        return this.V;
    }

    public final w<String> N() {
        return this.W;
    }

    public final w<String> O() {
        return this.X;
    }

    public final w<Boolean> P() {
        return this.Y;
    }

    public final w<Boolean> Q() {
        return this.Z;
    }

    public final w<Boolean> R() {
        return this.aa;
    }

    public final w<Boolean> S() {
        return this.ab;
    }

    public final w<Double> T() {
        return this.ac;
    }

    public final w<String> U() {
        return this.ad;
    }

    public final w<Double> V() {
        return this.ae;
    }

    public final w<String> W() {
        return this.af;
    }

    public final w<String> X() {
        return this.ag;
    }

    public final w<ArrayList<MaaItemCategory>> Y() {
        return this.ah;
    }

    public final w<Boolean> Z() {
        return this.ai;
    }

    public final w<Integer> aa() {
        return this.aj;
    }

    public final w<Integer> ab() {
        return this.ak;
    }

    public final w<Integer> ac() {
        return this.al;
    }

    public final w<Integer> ad() {
        return this.am;
    }

    public final w<Integer> ae() {
        return this.an;
    }

    public final w<ArrayList<MaaTariff>> af() {
        return this.ao;
    }

    public final w<String> ag() {
        return this.aq;
    }

    public final w<String> ah() {
        return this.ar;
    }

    public final w<Boolean> ai() {
        return this.as;
    }

    public final w<Boolean> aj() {
        return this.at;
    }

    public final w<Boolean> ak() {
        return this.au;
    }

    public final w<Boolean> al() {
        return this.av;
    }

    public final w<Boolean> am() {
        return this.ax;
    }

    public final w<Boolean> an() {
        return this.ay;
    }

    public final void c(String str) {
        this.az = str;
    }

    /* JADX INFO: renamed from: ao, reason: from getter */
    public final boolean getAA() {
        return this.aA;
    }

    public final w<String> ap() {
        return this.aB;
    }

    public final w<String> aq() {
        return this.aC;
    }

    public final w<String> ar() {
        return this.aD;
    }

    public final w<String> as() {
        return this.aE;
    }

    public final w<String> at() {
        return this.aF;
    }

    public final w<String> au() {
        return this.aG;
    }

    public final w<String> av() {
        return this.aH;
    }

    public final w<String> aw() {
        return this.aI;
    }

    public final w<String> ax() {
        return this.aJ;
    }

    public final w<String> ay() {
        return this.aK;
    }

    public final w<String> az() {
        return this.aL;
    }

    public final w<String> aA() {
        return this.aM;
    }

    public final w<String> aB() {
        return this.aN;
    }

    public final w<String> aC() {
        return this.aO;
    }

    public final w<String> aD() {
        return this.aP;
    }

    public final w<String> aE() {
        return this.aQ;
    }

    public final w<String> aF() {
        return this.aR;
    }

    public final w<String> aG() {
        return this.aS;
    }

    public final w<String> aH() {
        return this.aT;
    }

    public final w<String> aI() {
        return this.aU;
    }

    public final w<String> aJ() {
        return this.aV;
    }

    public final w<String> aK() {
        return this.aW;
    }

    public final w<String> aL() {
        return this.aX;
    }

    public final w<String> aM() {
        return this.aY;
    }

    public final void a(boolean z) {
        this.f12113d.b(Boolean.valueOf(z));
    }

    public final boolean aN() {
        Boolean boolA = this.f12113d.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        return boolA.booleanValue();
    }

    public final void a(double d2, double d3) {
        this.U.b(String.valueOf(d2));
        this.T.b(String.valueOf(d3));
    }

    public final boolean aO() {
        String strA = this.y.a();
        if (!(strA == null || strA.length() == 0)) {
            return false;
        }
        String strA2 = this.z.a();
        return strA2 == null || strA2.length() == 0;
    }

    public final void aP() {
        Boolean boolA = this.au.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (boolA.booleanValue() || this.A == null) {
            return;
        }
        this.au.b(true);
        String str = this.A;
        if (str == null) {
            str = BuildConfig.FLAVOR;
        }
        BizaQrCode bizaQrCode = new BizaQrCode(str);
        MaaDropoffApi maaDropoffApi = this.f12110a;
        if (maaDropoffApi == null) {
            kotlin.jvm.internal.j.b("orderApi");
        }
        io.b.b.b bVarA = maaDropoffApi.a(bizaQrCode).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new s(), new t());
        io.b.b.a aVar = this.f12112c;
        if (aVar != null) {
            if (bVarA == null) {
                kotlin.jvm.internal.j.a();
            }
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ag$s */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/BizaClientInfoResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class s<T> implements io.b.d.d<BizaClientInfoResponseBody> {
        s() {
        }

        @Override // io.b.d.d
        public final void a(BizaClientInfoResponseBody bizaClientInfoResponseBody) {
            MaaCreateOrderViewModel maaCreateOrderViewModel = MaaCreateOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) bizaClientInfoResponseBody, "it");
            maaCreateOrderViewModel.a(bizaClientInfoResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ag$t */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class t<T> implements io.b.d.d<Throwable> {
        t() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaCreateOrderViewModel maaCreateOrderViewModel = MaaCreateOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaCreateOrderViewModel.a(th);
        }
    }

    public final void a(BizaClientInfoResponseBody bizaClientInfoResponseBody) {
        kotlin.jvm.internal.j.c(bizaClientInfoResponseBody, "response");
        if (kotlin.jvm.internal.j.a((Object) bizaClientInfoResponseBody.getInfo(), (Object) "200")) {
            this.K = bizaClientInfoResponseBody.getContent();
            this.y.b(bizaClientInfoResponseBody.getContent().getClientName());
            this.z.b(bizaClientInfoResponseBody.getContent().getGroupName());
        }
        this.au.b(false);
    }

    public final void a(Throwable th) {
        kotlin.jvm.internal.j.c(th, "e");
        String strA = id.anteraja.maa.common.utils.n.a(th);
        if (th instanceof c.h) {
            try {
                ResponseBody responseBodyF = ((c.h) th).c().f();
                if (responseBodyF == null) {
                    kotlin.jvm.internal.j.a();
                }
                Object objA = new com.google.gson.f().a(responseBodyF.f(), (Class<Object>) CommonResponse.class);
                if (objA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.CommonResponse");
                }
                CommonResponse commonResponse = (CommonResponse) objA;
                if (commonResponse.getStatus() == -1) {
                    this.m.b(commonResponse.getInfo());
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } else {
            w<String> wVar = this.l;
            if (strA == null) {
                strA = th.getMessage();
            }
            wVar.b(strA);
        }
        this.au.b(false);
    }

    public final void a(String str, String str2) {
        kotlin.jvm.internal.j.c(str, "clientCode");
        kotlin.jvm.internal.j.c(str2, "groupCode");
        if (kotlin.jvm.internal.j.a((Object) this.au.a(), (Object) false)) {
            this.au.b(true);
            BizaClientInfoReqBody bizaClientInfoReqBody = new BizaClientInfoReqBody(str, str2);
            MaaDropoffApi maaDropoffApi = this.f12110a;
            if (maaDropoffApi == null) {
                kotlin.jvm.internal.j.b("orderApi");
            }
            io.b.b.b bVarA = maaDropoffApi.a(bizaClientInfoReqBody).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new k(), new l());
            io.b.b.a aVar = this.f12112c;
            if (aVar != null) {
                if (bVarA == null) {
                    kotlin.jvm.internal.j.a();
                }
                aVar.a(bVarA);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ag$k */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/BizaClientInfoResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class k<T> implements io.b.d.d<BizaClientInfoResponseBody> {
        k() {
        }

        @Override // io.b.d.d
        public final void a(BizaClientInfoResponseBody bizaClientInfoResponseBody) {
            MaaCreateOrderViewModel maaCreateOrderViewModel = MaaCreateOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) bizaClientInfoResponseBody, "it");
            maaCreateOrderViewModel.b(bizaClientInfoResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ag$l */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class l<T> implements io.b.d.d<Throwable> {
        l() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaCreateOrderViewModel maaCreateOrderViewModel = MaaCreateOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaCreateOrderViewModel.b(th);
        }
    }

    public final void b(BizaClientInfoResponseBody bizaClientInfoResponseBody) {
        kotlin.jvm.internal.j.c(bizaClientInfoResponseBody, "response");
        if (kotlin.jvm.internal.j.a((Object) bizaClientInfoResponseBody.getInfo(), (Object) "200")) {
            this.K = bizaClientInfoResponseBody.getContent();
        }
        this.au.b(false);
    }

    public final void b(Throwable th) {
        kotlin.jvm.internal.j.c(th, "e");
        String strA = id.anteraja.maa.common.utils.n.a(th);
        if (th instanceof c.h) {
            try {
                ResponseBody responseBodyF = ((c.h) th).c().f();
                if (responseBodyF == null) {
                    kotlin.jvm.internal.j.a();
                }
                Object objA = new com.google.gson.f().a(responseBodyF.f(), (Class<Object>) CommonResponse.class);
                if (objA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.CommonResponse");
                }
                CommonResponse commonResponse = (CommonResponse) objA;
                if (commonResponse.getStatus() == -1) {
                    this.m.b(commonResponse.getInfo());
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } else {
            w<String> wVar = this.l;
            if (strA == null) {
                strA = th.getMessage();
            }
            wVar.b(strA);
        }
        this.au.b(false);
    }

    public final void aQ() {
        MaaCreateBizaTaskReqBody maaCreateBizaTaskReqBody;
        ClientData extInfo;
        Boolean boolA = this.au.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.au.b(true);
        HashMap map = new HashMap();
        if (this.k.a() != null) {
            ArrayList<MaaCreateBizaTaskReqBody> arrayListA = this.k.a();
            if (true ^ kotlin.jvm.internal.j.a((Object) ((arrayListA == null || (maaCreateBizaTaskReqBody = (MaaCreateBizaTaskReqBody) kotlin.collections.j.d((List) arrayListA)) == null || (extInfo = maaCreateBizaTaskReqBody.getExtInfo()) == null) ? null : extInfo.getGroupCode()), (Object) "unknown")) {
                MaaDropoffApi maaDropoffApi = this.f12110a;
                if (maaDropoffApi == null) {
                    kotlin.jvm.internal.j.b("orderApi");
                }
                ArrayList<MaaCreateBizaTaskReqBody> arrayListA2 = this.k.a();
                if (arrayListA2 == null) {
                    kotlin.jvm.internal.j.a();
                }
                kotlin.jvm.internal.j.a((Object) arrayListA2, "unConfirmTaskBiza.value!!");
                io.b.b.b bVarA = maaDropoffApi.c(arrayListA2, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new g(map), new h(map));
                kotlin.jvm.internal.j.a((Object) bVarA, "createTask\n             …onCreateTaskFailed(it) })");
                io.b.b.a aVar = this.f12112c;
                if (aVar != null) {
                    aVar.a(bVarA);
                }
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ag$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/CommonResponse;", "kotlin.jvm.PlatformType", "accept", "id/anteraja/maa/agent/viewmodel/MaaCreateOrderViewModel$createDropoffTaskBiza$1$addressDisposable$1"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements io.b.d.d<CommonResponse> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ HashMap f12121b;

        g(HashMap map) {
            this.f12121b = map;
        }

        @Override // io.b.d.d
        public final void a(CommonResponse commonResponse) {
            MaaCreateOrderViewModel maaCreateOrderViewModel = MaaCreateOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) commonResponse, "it");
            maaCreateOrderViewModel.b(commonResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ag$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept", "id/anteraja/maa/agent/viewmodel/MaaCreateOrderViewModel$createDropoffTaskBiza$1$addressDisposable$2"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements io.b.d.d<Throwable> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ HashMap f12123b;

        h(HashMap map) {
            this.f12123b = map;
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaCreateOrderViewModel maaCreateOrderViewModel = MaaCreateOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaCreateOrderViewModel.d(th);
        }
    }

    public final void aR() {
        Boolean boolA = this.au.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.au.b(true);
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12110a;
        if (maaDropoffApi == null) {
            kotlin.jvm.internal.j.b("orderApi");
        }
        ArrayList<MaaCreateTaskRequestBody> arrayListA = this.j.a();
        if (arrayListA == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) arrayListA, "unConfirmTask.value!!");
        io.b.b.b bVarA = maaDropoffApi.a(arrayListA, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new e(), new f());
        kotlin.jvm.internal.j.a((Object) bVarA, "createTask\n             …onCreateTaskFailed(it) })");
        io.b.b.a aVar = this.f12112c;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ag$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/CommonResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<CommonResponse> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(CommonResponse commonResponse) {
            MaaCreateOrderViewModel maaCreateOrderViewModel = MaaCreateOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) commonResponse, "it");
            maaCreateOrderViewModel.b(commonResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ag$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements io.b.d.d<Throwable> {
        f() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaCreateOrderViewModel maaCreateOrderViewModel = MaaCreateOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaCreateOrderViewModel.d(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(CommonResponse commonResponse) {
        if (kotlin.jvm.internal.j.a((Object) commonResponse.getInfo(), (Object) "OK")) {
            this.at.b(true);
        }
        this.au.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        if (th instanceof c.h) {
            try {
                ResponseBody responseBodyF = ((c.h) th).c().f();
                if (responseBodyF == null) {
                    kotlin.jvm.internal.j.a();
                }
                Object objA = new com.google.gson.f().a(responseBodyF.f(), (Class<Object>) CommonResponse.class);
                if (objA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.CommonResponse");
                }
                CommonResponse commonResponse = (CommonResponse) objA;
                if (commonResponse.getStatus() == -1) {
                    w<String> wVar = this.n;
                    StringBuilder sb = new StringBuilder();
                    sb.append(commonResponse.getInfo());
                    sb.append("\n");
                    sb.append(commonResponse.getContent() != null ? commonResponse.getContent().toString() : null);
                    wVar.b(sb.toString());
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } else {
            w<String> wVar2 = this.l;
            if (strA == null) {
                strA = th.getMessage();
            }
            wVar2.b(strA);
        }
        this.au.b(false);
    }

    public final void aS() {
        String geoloc;
        String districtCode;
        String postcode;
        String address;
        String name;
        String phone;
        String geoloc2;
        String districtCode2;
        String postcode2;
        String address2;
        String name2;
        String phone2;
        String str = this.az;
        if (str != null && str.hashCode() == -1515427519 && str.equals("SHIPPER")) {
            w<MaaAddress> wVar = this.g;
            SenderRecipient senderRecipientA = this.e.a();
            String str2 = (senderRecipientA == null || (phone2 = senderRecipientA.getPhone()) == null) ? BuildConfig.FLAVOR : phone2;
            SenderRecipient senderRecipientA2 = this.e.a();
            String str3 = (senderRecipientA2 == null || (name2 = senderRecipientA2.getName()) == null) ? "unknown" : name2;
            String str4 = this.az;
            String str5 = str4 != null ? str4 : "SHIPPER";
            SenderRecipient senderRecipientA3 = this.e.a();
            String str6 = (senderRecipientA3 == null || (address2 = senderRecipientA3.getAddress()) == null) ? BuildConfig.FLAVOR : address2;
            SenderRecipient senderRecipientA4 = this.e.a();
            String str7 = (senderRecipientA4 == null || (postcode2 = senderRecipientA4.getPostcode()) == null) ? BuildConfig.FLAVOR : postcode2;
            SenderRecipient senderRecipientA5 = this.e.a();
            String str8 = (senderRecipientA5 == null || (districtCode2 = senderRecipientA5.getDistrictCode()) == null) ? BuildConfig.FLAVOR : districtCode2;
            SenderRecipient senderRecipientA6 = this.e.a();
            wVar.b(new MaaAddress(-1, str2, str3, str5, new AddressInfo(str6, str7, str8, BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, (senderRecipientA6 == null || (geoloc2 = senderRecipientA6.getGeoloc()) == null) ? BuildConfig.FLAVOR : geoloc2)));
        } else {
            w<MaaAddress> wVar2 = this.g;
            SenderRecipient senderRecipientA7 = this.f.a();
            String str9 = (senderRecipientA7 == null || (phone = senderRecipientA7.getPhone()) == null) ? BuildConfig.FLAVOR : phone;
            SenderRecipient senderRecipientA8 = this.f.a();
            String str10 = (senderRecipientA8 == null || (name = senderRecipientA8.getName()) == null) ? "unknown" : name;
            String str11 = this.az;
            if (str11 == null) {
                str11 = "RECEIVER";
            }
            String str12 = str11;
            SenderRecipient senderRecipientA9 = this.f.a();
            String str13 = (senderRecipientA9 == null || (address = senderRecipientA9.getAddress()) == null) ? BuildConfig.FLAVOR : address;
            SenderRecipient senderRecipientA10 = this.f.a();
            String str14 = (senderRecipientA10 == null || (postcode = senderRecipientA10.getPostcode()) == null) ? BuildConfig.FLAVOR : postcode;
            SenderRecipient senderRecipientA11 = this.f.a();
            String str15 = (senderRecipientA11 == null || (districtCode = senderRecipientA11.getDistrictCode()) == null) ? BuildConfig.FLAVOR : districtCode;
            SenderRecipient senderRecipientA12 = this.f.a();
            wVar2.b(new MaaAddress(-1, str9, str10, str12, new AddressInfo(str13, str14, str15, BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, (senderRecipientA12 == null || (geoloc = senderRecipientA12.getGeoloc()) == null) ? BuildConfig.FLAVOR : geoloc)));
        }
        bN();
    }

    private final void bN() {
        Boolean boolA = this.au.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.au.b(true);
        new HashMap();
        MaaTaskApi maaTaskApi = this.f12111b;
        if (maaTaskApi == null) {
            kotlin.jvm.internal.j.b("taskApi");
        }
        MaaAddress maaAddressA = this.g.a();
        if (maaAddressA == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) maaAddressA, "address.value!!");
        io.b.b.b bVarA = maaTaskApi.a(maaAddressA).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new q(), new r());
        kotlin.jvm.internal.j.a((Object) bVarA, "checkCoverage\n          …d(it) }\n                )");
        io.b.b.a aVar = this.f12112c;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ag$q */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/CommonResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class q<T> implements io.b.d.d<CommonResponse> {
        q() {
        }

        @Override // io.b.d.d
        public final void a(CommonResponse commonResponse) {
            MaaCreateOrderViewModel maaCreateOrderViewModel = MaaCreateOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) commonResponse, "it");
            maaCreateOrderViewModel.a(commonResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ag$r */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class r<T> implements io.b.d.d<Throwable> {
        r() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaCreateOrderViewModel maaCreateOrderViewModel = MaaCreateOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaCreateOrderViewModel.c(th);
        }
    }

    public final void a(CommonResponse commonResponse) {
        kotlin.jvm.internal.j.c(commonResponse, "response");
        if (kotlin.jvm.internal.j.a((Object) commonResponse.getInfo(), (Object) "OK")) {
            this.ay.b(true);
        }
        this.au.b(false);
    }

    public final void c(Throwable th) {
        kotlin.jvm.internal.j.c(th, "e");
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.l;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.au.b(false);
    }

    public final void aT() {
        String agentShopDistrict;
        Boolean boolA = this.au.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.au.b(true);
        this.h.b((MaaTariff) null);
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12110a;
        if (maaDropoffApi == null) {
            kotlin.jvm.internal.j.b("orderApi");
        }
        MaaUser maaUserA = this.ba.a();
        if (maaUserA == null || (agentShopDistrict = maaUserA.getAgentShopDistrict()) == null) {
            agentShopDistrict = BuildConfig.FLAVOR;
        }
        District districtA = this.E.a();
        io.b.b.b bVarA = maaDropoffApi.a(agentShopDistrict, String.valueOf(districtA != null ? districtA.getCode() : null), "1", null, null, null, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
        kotlin.jvm.internal.j.a((Object) bVarA, "checkCoverage\n          …d(it) }\n                )");
        io.b.b.a aVar = this.f12112c;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ag$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaTariffResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements io.b.d.d<MaaTariffResponseBody> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(MaaTariffResponseBody maaTariffResponseBody) {
            MaaCreateOrderViewModel maaCreateOrderViewModel = MaaCreateOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaTariffResponseBody, "it");
            maaCreateOrderViewModel.a(maaTariffResponseBody, "RECEIVER");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ag$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaCreateOrderViewModel maaCreateOrderViewModel = MaaCreateOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaCreateOrderViewModel.e(th);
        }
    }

    public final void aU() {
        String agentShopDistrict;
        Boolean boolA = this.au.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.au.b(true);
        this.h.b((MaaTariff) null);
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12110a;
        if (maaDropoffApi == null) {
            kotlin.jvm.internal.j.b("orderApi");
        }
        MaaUser maaUserA = this.ba.a();
        if (maaUserA == null || (agentShopDistrict = maaUserA.getAgentShopDistrict()) == null) {
            agentShopDistrict = BuildConfig.FLAVOR;
        }
        District districtA = this.r.a();
        io.b.b.b bVarA = maaDropoffApi.a(agentShopDistrict, String.valueOf(districtA != null ? districtA.getCode() : null), "1", null, null, null, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new c(), new d());
        kotlin.jvm.internal.j.a((Object) bVarA, "checkCoverage\n          …d(it) }\n                )");
        io.b.b.a aVar = this.f12112c;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ag$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaTariffResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<MaaTariffResponseBody> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(MaaTariffResponseBody maaTariffResponseBody) {
            MaaCreateOrderViewModel maaCreateOrderViewModel = MaaCreateOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaTariffResponseBody, "it");
            maaCreateOrderViewModel.a(maaTariffResponseBody, "SHIPPER");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ag$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<Throwable> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaCreateOrderViewModel maaCreateOrderViewModel = MaaCreateOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaCreateOrderViewModel.e(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaTariffResponseBody maaTariffResponseBody, String str) {
        if (kotlin.jvm.internal.j.a((Object) maaTariffResponseBody.getInfo(), (Object) "OK") && maaTariffResponseBody.getContent().isEmpty()) {
            this.l.b("Maaf, Layanan tidak tersedia");
            if (str.hashCode() == -1515427519 && str.equals("SHIPPER")) {
                this.s.b((String) null);
                this.u.b((String) null);
            } else {
                this.F.b((String) null);
                this.H.b((String) null);
            }
            this.av.b(false);
        } else {
            this.av.b(true);
        }
        this.au.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.l;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.au.b(false);
    }

    public final void aV() {
        String strA;
        String strA2;
        String strA3;
        Boolean boolA = this.au.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.au.b(true);
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12110a;
        if (maaDropoffApi == null) {
            kotlin.jvm.internal.j.b("orderApi");
        }
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        if (maaUserA == null) {
            kotlin.jvm.internal.j.a();
        }
        String agentShopDistrict = maaUserA.getAgentShopDistrict();
        SenderRecipient senderRecipientA = this.f.a();
        Double dValueOf = null;
        String strValueOf = String.valueOf(senderRecipientA != null ? senderRecipientA.getDistrictCode() : null);
        String strValueOf2 = String.valueOf(this.S.a());
        Double dValueOf2 = (kotlin.jvm.internal.j.a((Object) this.V.a(), (Object) BuildConfig.FLAVOR) || (strA = this.V.a()) == null) ? null : Double.valueOf(Double.parseDouble(strA));
        Double dValueOf3 = (kotlin.jvm.internal.j.a((Object) this.W.a(), (Object) BuildConfig.FLAVOR) || (strA2 = this.W.a()) == null) ? null : Double.valueOf(Double.parseDouble(strA2));
        if (!kotlin.jvm.internal.j.a((Object) this.X.a(), (Object) BuildConfig.FLAVOR) && (strA3 = this.X.a()) != null) {
            dValueOf = Double.valueOf(Double.parseDouble(strA3));
        }
        io.b.b.b bVarA = maaDropoffApi.a(agentShopDistrict, strValueOf, strValueOf2, dValueOf2, dValueOf3, dValueOf, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new m(), new n());
        kotlin.jvm.internal.j.a((Object) bVarA, "getRates\n               …d(it) }\n                )");
        io.b.b.a aVar = this.f12112c;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ag$m */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaTariffResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class m<T> implements io.b.d.d<MaaTariffResponseBody> {
        m() {
        }

        @Override // io.b.d.d
        public final void a(MaaTariffResponseBody maaTariffResponseBody) {
            MaaCreateOrderViewModel maaCreateOrderViewModel = MaaCreateOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaTariffResponseBody, "it");
            maaCreateOrderViewModel.a(maaTariffResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ag$n */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class n<T> implements io.b.d.d<Throwable> {
        n() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaCreateOrderViewModel maaCreateOrderViewModel = MaaCreateOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaCreateOrderViewModel.f(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaTariffResponseBody maaTariffResponseBody) {
        if (kotlin.jvm.internal.j.a((Object) maaTariffResponseBody.getInfo(), (Object) "OK")) {
            if (!maaTariffResponseBody.getContent().isEmpty()) {
                this.ao.b(new ArrayList<>());
                ArrayList<MaaTariff> arrayListA = this.ao.a();
                if (arrayListA != null) {
                    arrayListA.addAll(maaTariffResponseBody.getContent());
                }
                w<ArrayList<MaaTariff>> wVar = this.ao;
                wVar.a(wVar.a());
                ArrayList<MaaTariff> arrayListA2 = this.ao.a();
                if (arrayListA2 == null) {
                    kotlin.jvm.internal.j.a();
                }
                kotlin.jvm.internal.j.a((Object) arrayListA2, "servicesList.value!!");
                a(arrayListA2);
                this.S.b(String.valueOf(maaTariffResponseBody.getContent().get(0).getWeight()));
            } else {
                this.l.b("Maaf, Layanan tidak tersedia");
                this.as.b(false);
                this.ao.b(new ArrayList<>());
            }
        }
        this.au.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.l;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.au.b(false);
    }

    public final void a(ArrayList<MaaTariff> arrayList) {
        kotlin.jvm.internal.j.c(arrayList, "serviceList");
        this.aq.b((String) null);
        for (MaaTariff maaTariff : arrayList) {
            if (maaTariff.getPickupEnd() != null && StringUtils.f16651a.b(maaTariff.getPickupEnd(), "HH:mm:ss")) {
                this.aq.b(maaTariff.getPickupEnd());
            }
        }
    }

    public final void aW() {
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12110a;
        if (maaDropoffApi == null) {
            kotlin.jvm.internal.j.b("orderApi");
        }
        io.b.b.b bVarA = maaDropoffApi.a(map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new i(), new j());
        kotlin.jvm.internal.j.a((Object) bVarA, "getCategories\n          …ailed(it) }\n            )");
        io.b.b.a aVar = this.f12112c;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ag$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaItemCategoriesResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements io.b.d.d<MaaItemCategoriesResponseBody> {
        i() {
        }

        @Override // io.b.d.d
        public final void a(MaaItemCategoriesResponseBody maaItemCategoriesResponseBody) {
            MaaCreateOrderViewModel maaCreateOrderViewModel = MaaCreateOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaItemCategoriesResponseBody, "it");
            maaCreateOrderViewModel.a(maaItemCategoriesResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ag$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements io.b.d.d<Throwable> {
        j() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaCreateOrderViewModel maaCreateOrderViewModel = MaaCreateOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaCreateOrderViewModel.g(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaItemCategoriesResponseBody maaItemCategoriesResponseBody) {
        if (kotlin.jvm.internal.j.a((Object) maaItemCategoriesResponseBody.getInfo(), (Object) "OK")) {
            MaaItemCategory maaItemCategory = new MaaItemCategory(BuildConfig.FLAVOR, "KATEGORI", BuildConfig.FLAVOR);
            ArrayList<MaaItemCategory> arrayListA = this.ah.a();
            if (arrayListA != null) {
                arrayListA.add(maaItemCategory);
            }
            ArrayList<MaaItemCategory> arrayListA2 = this.ah.a();
            if (arrayListA2 != null) {
                arrayListA2.addAll(maaItemCategoriesResponseBody.getContent());
            }
        }
        this.au.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.l;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.au.b(false);
    }

    public final void aX() {
        Boolean boolA = this.au.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.au.b(true);
        this.h.b((MaaTariff) null);
        new HashMap();
        this.aQ.b((String) null);
        MaaDropoffApi maaDropoffApi = this.f12110a;
        if (maaDropoffApi == null) {
            kotlin.jvm.internal.j.b("orderApi");
        }
        String strA = this.N.a();
        if (strA == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) strA, "itemCategoryCode.value!!");
        String str = strA;
        Double dA = this.P.a();
        if (dA == null) {
            dA = Double.valueOf(0.0d);
        }
        int iDoubleValue = (int) dA.doubleValue();
        PlatformInfo platformInfo = this.K;
        io.b.b.b bVarA = maaDropoffApi.a(str, iDoubleValue, platformInfo != null ? platformInfo.getCmdmCode() : null).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new o(), new p());
        kotlin.jvm.internal.j.a((Object) bVarA, "getRates\n               …d(it) }\n                )");
        io.b.b.a aVar = this.f12112c;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ag$o */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaInsuranceFeeResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class o<T> implements io.b.d.d<MaaInsuranceFeeResponseBody> {
        o() {
        }

        @Override // io.b.d.d
        public final void a(MaaInsuranceFeeResponseBody maaInsuranceFeeResponseBody) {
            MaaCreateOrderViewModel maaCreateOrderViewModel = MaaCreateOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaInsuranceFeeResponseBody, "it");
            maaCreateOrderViewModel.a(maaInsuranceFeeResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.ag$p */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class p<T> implements io.b.d.d<Throwable> {
        p() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaCreateOrderViewModel maaCreateOrderViewModel = MaaCreateOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaCreateOrderViewModel.h(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaInsuranceFeeResponseBody maaInsuranceFeeResponseBody) {
        if (kotlin.jvm.internal.j.a((Object) maaInsuranceFeeResponseBody.getInfo(), (Object) "OK")) {
            this.ac.b(Double.valueOf(maaInsuranceFeeResponseBody.getContent().getInsuranceFee()));
        }
        this.ai.b(true);
        this.au.b(false);
        this.Z.b(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.l;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.ai.b(false);
        this.au.b(false);
        this.Z.b(false);
    }

    public final void aY() {
        this.B.b(BuildConfig.FLAVOR);
        this.C.b(BuildConfig.FLAVOR);
        this.D.b(BuildConfig.FLAVOR);
        this.F.b(BuildConfig.FLAVOR);
        this.H.b(BuildConfig.FLAVOR);
        this.I.b(BuildConfig.FLAVOR);
        this.J.b(BuildConfig.FLAVOR);
        this.L.b(BuildConfig.FLAVOR);
        this.M.b(BuildConfig.FLAVOR);
        this.X.b(BuildConfig.FLAVOR);
        this.V.b(BuildConfig.FLAVOR);
        this.W.b(BuildConfig.FLAVOR);
        this.S.b(BuildConfig.FLAVOR);
        this.Y.b(false);
        this.af.b(BuildConfig.FLAVOR);
        this.ad.b(BuildConfig.FLAVOR);
        w<Double> wVar = this.ae;
        Double dValueOf = Double.valueOf(0.0d);
        wVar.b(dValueOf);
        this.ab.b(false);
        this.ac.b(dValueOf);
        this.O.b(BuildConfig.FLAVOR);
        this.ag.b(BuildConfig.FLAVOR);
        this.h.b((MaaTariff) null);
        this.i.b(new ArrayList<>());
        this.ao.b(new ArrayList<>());
    }

    public final void aZ() {
        this.ao.b(new ArrayList<>());
        w<ArrayList<MaaTariff>> wVar = this.ao;
        wVar.b(wVar.a());
    }

    public final boolean ba() {
        this.l.b((String) null);
        this.aM.b((String) null);
        this.aR.b((String) null);
        String strA = this.F.a();
        if (strA == null || kotlin.text.n.a((CharSequence) strA)) {
            this.aM.b(CommonLib.f16471b.a().getString(b.l.T));
        } else {
            String strA2 = this.S.a();
            if (strA2 == null || kotlin.text.n.a((CharSequence) strA2)) {
                this.aR.b(CommonLib.f16471b.a().getString(b.l.N));
            } else if (be()) {
                String strA3 = this.U.a();
                if ((strA3 != null ? Double.parseDouble(strA3) : 0.0d) <= 300) {
                    return true;
                }
                this.l.b(CommonLib.f16471b.a().getString(b.l.P));
            }
        }
        return false;
    }

    public final boolean bb() {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        this.aB.b((String) null);
        this.aC.b((String) null);
        this.aD.b((String) null);
        this.aE.b((String) null);
        this.aF.b((String) null);
        String strA = this.o.a();
        if (strA != null) {
            Objects.requireNonNull(strA, "null cannot be cast to non-null type kotlin.CharSequence");
            string = kotlin.text.n.b((CharSequence) strA).toString();
        } else {
            string = null;
        }
        String str = string;
        if (str == null || str.length() == 0) {
            this.aB.b(CommonLib.f16471b.a().getString(b.l.ai));
            return false;
        }
        String strA2 = this.p.a();
        if (strA2 != null) {
            Objects.requireNonNull(strA2, "null cannot be cast to non-null type kotlin.CharSequence");
            string2 = kotlin.text.n.b((CharSequence) strA2).toString();
        } else {
            string2 = null;
        }
        String str2 = string2;
        if (str2 == null || str2.length() == 0) {
            this.aC.b(CommonLib.f16471b.a().getString(b.l.aj));
            return false;
        }
        StringUtils stringUtils = StringUtils.f16651a;
        String strA3 = this.p.a();
        if (strA3 == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) strA3, "shipperPhone.value!!");
        if (!stringUtils.g(strA3)) {
            this.aC.b(CommonLib.f16471b.a().getString(b.l.X));
            return false;
        }
        String strA4 = this.q.a();
        if (strA4 != null) {
            Objects.requireNonNull(strA4, "null cannot be cast to non-null type kotlin.CharSequence");
            string3 = kotlin.text.n.b((CharSequence) strA4).toString();
        } else {
            string3 = null;
        }
        String str3 = string3;
        if (str3 == null || str3.length() == 0) {
            this.aD.b(CommonLib.f16471b.a().getString(b.l.af));
            return false;
        }
        String strA5 = this.s.a();
        if (strA5 != null) {
            Objects.requireNonNull(strA5, "null cannot be cast to non-null type kotlin.CharSequence");
            string4 = kotlin.text.n.b((CharSequence) strA5).toString();
        } else {
            string4 = null;
        }
        String str4 = string4;
        if (str4 == null || str4.length() == 0) {
            this.aE.b(CommonLib.f16471b.a().getString(b.l.ag));
            return false;
        }
        String strA6 = this.u.a();
        if (strA6 != null) {
            Objects.requireNonNull(strA6, "null cannot be cast to non-null type kotlin.CharSequence");
            string5 = kotlin.text.n.b((CharSequence) strA6).toString();
        } else {
            string5 = null;
        }
        String str5 = string5;
        if (str5 == null || str5.length() == 0) {
            this.aF.b(CommonLib.f16471b.a().getString(b.l.ak));
            return false;
        }
        MaaUser maaUserA = this.ba.a();
        if (kotlin.text.n.a(maaUserA != null ? maaUserA.getFlightCodeEnabled() : null, "true", false, 2, (Object) null)) {
            return bO();
        }
        return true;
    }

    private final boolean bO() {
        String string = null;
        this.aG.b((String) null);
        String strA = this.x.a();
        if (strA != null) {
            Objects.requireNonNull(strA, "null cannot be cast to non-null type kotlin.CharSequence");
            string = kotlin.text.n.b((CharSequence) strA).toString();
        }
        String str = string;
        if (!(str == null || str.length() == 0)) {
            return true;
        }
        this.aG.b(CommonLib.f16471b.a().getString(b.l.ah));
        return false;
    }

    public final boolean bc() {
        String string;
        String string2;
        String string3;
        String string4;
        String string5 = null;
        this.aJ.b((String) null);
        this.aK.b((String) null);
        this.aL.b((String) null);
        this.aM.b((String) null);
        this.aN.b((String) null);
        this.l.b((String) null);
        String strA = this.B.a();
        if (strA != null) {
            Objects.requireNonNull(strA, "null cannot be cast to non-null type kotlin.CharSequence");
            string = kotlin.text.n.b((CharSequence) strA).toString();
        } else {
            string = null;
        }
        String str = string;
        if (str == null || str.length() == 0) {
            this.aJ.b(CommonLib.f16471b.a().getString(b.l.ab));
            return false;
        }
        String strA2 = this.C.a();
        if (strA2 != null) {
            Objects.requireNonNull(strA2, "null cannot be cast to non-null type kotlin.CharSequence");
            string2 = kotlin.text.n.b((CharSequence) strA2).toString();
        } else {
            string2 = null;
        }
        String str2 = string2;
        if (str2 == null || str2.length() == 0) {
            this.aK.b(CommonLib.f16471b.a().getString(b.l.ac));
            return false;
        }
        StringUtils stringUtils = StringUtils.f16651a;
        String strA3 = this.C.a();
        if (strA3 == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) strA3, "recPhone.value!!");
        if (!stringUtils.g(strA3)) {
            this.aK.b(CommonLib.f16471b.a().getString(b.l.X));
            return false;
        }
        String strA4 = this.D.a();
        if (strA4 != null) {
            Objects.requireNonNull(strA4, "null cannot be cast to non-null type kotlin.CharSequence");
            string3 = kotlin.text.n.b((CharSequence) strA4).toString();
        } else {
            string3 = null;
        }
        String str3 = string3;
        if (str3 == null || str3.length() == 0) {
            this.aL.b(CommonLib.f16471b.a().getString(b.l.Z));
            return false;
        }
        String strA5 = this.F.a();
        if (strA5 != null) {
            Objects.requireNonNull(strA5, "null cannot be cast to non-null type kotlin.CharSequence");
            string4 = kotlin.text.n.b((CharSequence) strA5).toString();
        } else {
            string4 = null;
        }
        String str4 = string4;
        if (str4 == null || str4.length() == 0) {
            this.aM.b(CommonLib.f16471b.a().getString(b.l.aa));
            return false;
        }
        String strA6 = this.H.a();
        if (strA6 != null) {
            Objects.requireNonNull(strA6, "null cannot be cast to non-null type kotlin.CharSequence");
            string5 = kotlin.text.n.b((CharSequence) strA6).toString();
        }
        String str5 = string5;
        if (!(str5 == null || str5.length() == 0)) {
            return true;
        }
        this.aN.b(CommonLib.f16471b.a().getString(b.l.ad));
        return false;
    }

    public final boolean bd() {
        String string;
        String string2;
        String string3 = null;
        this.aO.b((String) null);
        this.aQ.b((String) null);
        this.aR.b((String) null);
        this.aS.b((String) null);
        this.aT.b((String) null);
        this.aU.b((String) null);
        this.l.b((String) null);
        String strA = this.L.a();
        if (strA != null) {
            Objects.requireNonNull(strA, "null cannot be cast to non-null type kotlin.CharSequence");
            string = kotlin.text.n.b((CharSequence) strA).toString();
        } else {
            string = null;
        }
        String str = string;
        if (str == null || str.length() == 0) {
            this.aO.b(CommonLib.f16471b.a().getString(b.l.L));
            return false;
        }
        String strA2 = this.M.a();
        if (strA2 != null) {
            Objects.requireNonNull(strA2, "null cannot be cast to non-null type kotlin.CharSequence");
            string2 = kotlin.text.n.b((CharSequence) strA2).toString();
        } else {
            string2 = null;
        }
        String str2 = string2;
        if (str2 == null || str2.length() == 0) {
            this.aQ.b(CommonLib.f16471b.a().getString(b.l.J));
            this.l.b(CommonLib.f16471b.a().getString(b.l.J));
            this.ab.b(false);
            return false;
        }
        String strA3 = this.S.a();
        if (strA3 != null) {
            Objects.requireNonNull(strA3, "null cannot be cast to non-null type kotlin.CharSequence");
            string3 = kotlin.text.n.b((CharSequence) strA3).toString();
        }
        String str3 = string3;
        if (str3 == null || str3.length() == 0) {
            this.aR.b(CommonLib.f16471b.a().getString(b.l.N));
            return false;
        }
        String strA4 = this.U.a();
        if ((strA4 != null ? Double.parseDouble(strA4) : 0.0d) > 300) {
            this.l.b(CommonLib.f16471b.a().getString(b.l.P));
            return false;
        }
        Double dA = this.P.a();
        if (dA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (((int) dA.doubleValue()) > 5000000) {
            this.aP.b("*Item Value melebihi batas");
            return false;
        }
        if (!be()) {
            return false;
        }
        Boolean boolA = this.ab.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) boolA, "itemInsuranceChecked.value!!");
        if (boolA.booleanValue()) {
            return bP();
        }
        return true;
    }

    private final boolean bP() {
        this.aP.b((String) null);
        String strA = this.O.a();
        if (!(strA == null || strA.length() == 0) && !kotlin.jvm.internal.j.a((Object) this.O.a(), (Object) "0")) {
            return true;
        }
        this.aP.b(CommonLib.f16471b.a().getString(b.l.M));
        return false;
    }

    public final boolean be() {
        this.aR.b((String) null);
        String strA = this.S.a();
        if (strA == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) strA, "itemWeight.value!!");
        if (!new Regex("-?\\d+(\\.\\d+)?").a(strA)) {
            this.aR.b(CommonLib.f16471b.a().getString(b.l.ao));
            return false;
        }
        String strA2 = this.U.a();
        if ((strA2 != null ? Double.parseDouble(strA2) : 0.0d) <= 300) {
            return true;
        }
        this.l.b(CommonLib.f16471b.a().getString(b.l.P));
        return false;
    }

    public final boolean a(String str, String str2, String str3) {
        kotlin.jvm.internal.j.c(str, "l");
        kotlin.jvm.internal.j.c(str2, "w");
        kotlin.jvm.internal.j.c(str3, "h");
        this.aS.b((String) null);
        this.aU.b((String) null);
        this.aT.b((String) null);
        if (!new Regex("-?\\d+(\\.\\d+)?").a(str)) {
            this.aS.b(CommonLib.f16471b.a().getString(b.l.ao));
            return false;
        }
        if (!new Regex("-?\\d+(\\.\\d+)?").a(str2)) {
            this.aT.b(CommonLib.f16471b.a().getString(b.l.ao));
            return false;
        }
        if (new Regex("-?\\d+(\\.\\d+)?").a(str3)) {
            return true;
        }
        this.aU.b(CommonLib.f16471b.a().getString(b.l.ao));
        return false;
    }

    public final boolean bf() {
        this.aS.b((String) null);
        this.aU.b((String) null);
        this.aT.b((String) null);
        String strA = this.X.a();
        if (!(strA == null || kotlin.text.n.a((CharSequence) strA))) {
            String strA2 = this.V.a();
            if (!(strA2 == null || kotlin.text.n.a((CharSequence) strA2))) {
                String strA3 = this.W.a();
                if (!(strA3 == null || kotlin.text.n.a((CharSequence) strA3))) {
                    String strA4 = this.X.a();
                    if (strA4 == null) {
                        kotlin.jvm.internal.j.a();
                    }
                    kotlin.jvm.internal.j.a((Object) strA4, "itemLength.value!!");
                    if (!new Regex("-?\\d+(\\.\\d+)?").a(strA4)) {
                        this.aS.b(CommonLib.f16471b.a().getString(b.l.ao));
                    } else {
                        String strA5 = this.V.a();
                        if (strA5 == null) {
                            kotlin.jvm.internal.j.a();
                        }
                        kotlin.jvm.internal.j.a((Object) strA5, "itemWidth.value!!");
                        if (!new Regex("-?\\d+(\\.\\d+)?").a(strA5)) {
                            this.aT.b(CommonLib.f16471b.a().getString(b.l.ao));
                        } else {
                            String strA6 = this.W.a();
                            if (strA6 == null) {
                                kotlin.jvm.internal.j.a();
                            }
                            kotlin.jvm.internal.j.a((Object) strA6, "itemHeight.value!!");
                            if (new Regex("-?\\d+(\\.\\d+)?").a(strA6)) {
                                return true;
                            }
                            this.aU.b(CommonLib.f16471b.a().getString(b.l.ao));
                        }
                    }
                    return false;
                }
            }
        }
        this.X.b(BuildConfig.FLAVOR);
        this.V.b(BuildConfig.FLAVOR);
        this.W.b(BuildConfig.FLAVOR);
        return true;
    }

    public final boolean bg() {
        this.aW.b((String) null);
        if (this.h.a() != null) {
            return true;
        }
        this.aW.b(CommonLib.f16471b.a().getString(b.l.H));
        return false;
    }

    public final boolean bh() {
        this.aQ.b((String) null);
        this.aP.b((String) null);
        this.l.b((String) null);
        String strA = this.M.a();
        if (strA == null || kotlin.text.n.a((CharSequence) strA)) {
            this.aQ.b(CommonLib.f16471b.a().getString(b.l.J));
            this.l.b(CommonLib.f16471b.a().getString(b.l.J));
            this.ab.b(false);
        } else {
            String strA2 = this.O.a();
            if ((strA2 == null || kotlin.text.n.a((CharSequence) strA2)) || kotlin.jvm.internal.j.a((Object) this.O.a(), (Object) "0")) {
                this.aP.b(CommonLib.f16471b.a().getString(b.l.M));
            } else {
                Double dA = this.P.a();
                if (dA == null) {
                    kotlin.jvm.internal.j.a();
                }
                if (((int) dA.doubleValue()) <= 5000000) {
                    return true;
                }
                this.aP.b("*Item Value melebihi batas");
            }
        }
        return false;
    }

    public final void bi() {
        Double dValueOf;
        Double dValueOf2;
        ArrayList<MaaCreateTaskRequestBody> arrayListA = this.j.a();
        Double dValueOf3 = null;
        if (arrayListA != null) {
            Iterator<T> it = arrayListA.iterator();
            double deliveryPrice = 0.0d;
            while (it.hasNext()) {
                deliveryPrice += ((MaaCreateTaskRequestBody) it.next()).getDeliveryPrice();
            }
            dValueOf = Double.valueOf(deliveryPrice);
        } else {
            dValueOf = null;
        }
        ArrayList<MaaCreateTaskRequestBody> arrayListA2 = this.j.a();
        if (arrayListA2 != null) {
            Iterator<T> it2 = arrayListA2.iterator();
            double dDoubleValue = 0.0d;
            while (it2.hasNext()) {
                Double packingPrice = ((MaaCreateTaskRequestBody) it2.next()).getPackingPrice();
                dDoubleValue += packingPrice != null ? packingPrice.doubleValue() : 0.0d;
            }
            dValueOf2 = Double.valueOf(dDoubleValue);
        } else {
            dValueOf2 = null;
        }
        ArrayList<MaaCreateTaskRequestBody> arrayListA3 = this.j.a();
        if (arrayListA3 != null) {
            Iterator<T> it3 = arrayListA3.iterator();
            double dDoubleValue2 = 0.0d;
            while (it3.hasNext()) {
                Double insurancePrice = ((MaaCreateTaskRequestBody) it3.next()).getInsurancePrice();
                dDoubleValue2 += insurancePrice != null ? insurancePrice.doubleValue() : 0.0d;
            }
            dValueOf3 = Double.valueOf(dDoubleValue2);
        }
        if (dValueOf == null) {
            kotlin.jvm.internal.j.a();
        }
        double dDoubleValue3 = dValueOf.doubleValue();
        if (dValueOf2 == null) {
            kotlin.jvm.internal.j.a();
        }
        double dDoubleValue4 = dDoubleValue3 + dValueOf2.doubleValue();
        if (dValueOf3 == null) {
            kotlin.jvm.internal.j.a();
        }
        this.ar.b(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(dDoubleValue4 + dValueOf3.doubleValue()))));
    }

    public final void bj() {
        Double dValueOf;
        Double dValueOf2;
        ArrayList<MaaCreateBizaTaskReqBody> arrayListA = this.k.a();
        Double dValueOf3 = null;
        if (arrayListA != null) {
            Iterator<T> it = arrayListA.iterator();
            double deliveryPrice = 0.0d;
            while (it.hasNext()) {
                deliveryPrice += ((MaaCreateBizaTaskReqBody) it.next()).getDeliveryPrice();
            }
            dValueOf = Double.valueOf(deliveryPrice);
        } else {
            dValueOf = null;
        }
        ArrayList<MaaCreateBizaTaskReqBody> arrayListA2 = this.k.a();
        if (arrayListA2 != null) {
            Iterator<T> it2 = arrayListA2.iterator();
            double dDoubleValue = 0.0d;
            while (it2.hasNext()) {
                Double packingPrice = ((MaaCreateBizaTaskReqBody) it2.next()).getPackingPrice();
                dDoubleValue += packingPrice != null ? packingPrice.doubleValue() : 0.0d;
            }
            dValueOf2 = Double.valueOf(dDoubleValue);
        } else {
            dValueOf2 = null;
        }
        ArrayList<MaaCreateBizaTaskReqBody> arrayListA3 = this.k.a();
        if (arrayListA3 != null) {
            Iterator<T> it3 = arrayListA3.iterator();
            double dDoubleValue2 = 0.0d;
            while (it3.hasNext()) {
                Double insurancePrice = ((MaaCreateBizaTaskReqBody) it3.next()).getInsurancePrice();
                dDoubleValue2 += insurancePrice != null ? insurancePrice.doubleValue() : 0.0d;
            }
            dValueOf3 = Double.valueOf(dDoubleValue2);
        }
        if (dValueOf == null) {
            kotlin.jvm.internal.j.a();
        }
        double dDoubleValue3 = dValueOf.doubleValue();
        if (dValueOf2 == null) {
            kotlin.jvm.internal.j.a();
        }
        double dDoubleValue4 = dDoubleValue3 + dValueOf2.doubleValue();
        if (dValueOf3 == null) {
            kotlin.jvm.internal.j.a();
        }
        this.ar.b(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(dDoubleValue4 + dValueOf3.doubleValue()))));
    }

    public final void bk() {
        this.af.b(BuildConfig.FLAVOR);
        this.ad.b(BuildConfig.FLAVOR);
        this.ae.b(Double.valueOf(0.0d));
    }

    @Override // androidx.lifecycle.ae
    protected void T_() {
        super.T_();
        io.b.b.a aVar = this.f12112c;
        if (aVar != null) {
            aVar.c();
        }
    }

    public final void bl() {
        w<SenderRecipient> wVar = this.e;
        String strValueOf = String.valueOf(this.o.a());
        Objects.requireNonNull(strValueOf, "null cannot be cast to non-null type kotlin.CharSequence");
        String string = kotlin.text.n.b((CharSequence) strValueOf).toString();
        String strF = StringUtils.f16651a.f(String.valueOf(this.p.a()));
        String strValueOf2 = String.valueOf(this.q.a());
        Objects.requireNonNull(strValueOf2, "null cannot be cast to non-null type kotlin.CharSequence");
        String string2 = kotlin.text.n.b((CharSequence) strValueOf2).toString();
        District districtA = this.r.a();
        if (districtA == null) {
            kotlin.jvm.internal.j.a();
        }
        String code = districtA.getCode();
        String strValueOf3 = String.valueOf(this.u.a());
        String strA = this.w.a();
        wVar.b(new SenderRecipient(string, strF, string2, code, strValueOf3, strA == null || strA.length() == 0 ? null : this.w.a()));
    }

    public final void a(SenderRecipient senderRecipient) {
        kotlin.jvm.internal.j.c(senderRecipient, "mShipper");
        this.e.b(senderRecipient);
        bm();
    }

    public final void a(MaaAddress maaAddress) {
        kotlin.jvm.internal.j.c(maaAddress, "mShipper");
        w<SenderRecipient> wVar = this.e;
        String name = maaAddress.getName();
        String phone = maaAddress.getPhone();
        String address = maaAddress.getAddressInfo().getAddress();
        String districtCode = maaAddress.getAddressInfo().getDistrictCode();
        String postcode = maaAddress.getAddressInfo().getPostcode();
        String geoloc = maaAddress.getAddressInfo().getGeoloc();
        if (geoloc == null) {
            geoloc = BuildConfig.FLAVOR;
        }
        wVar.b(new SenderRecipient(name, phone, address, districtCode, postcode, geoloc));
        bm();
    }

    public final void bm() {
        String districtCode;
        w<String> wVar = this.o;
        SenderRecipient senderRecipientA = this.e.a();
        wVar.b(senderRecipientA != null ? senderRecipientA.getName() : null);
        w<String> wVar2 = this.p;
        SenderRecipient senderRecipientA2 = this.e.a();
        wVar2.b(senderRecipientA2 != null ? senderRecipientA2.getPhone() : null);
        w<String> wVar3 = this.q;
        SenderRecipient senderRecipientA3 = this.e.a();
        wVar3.b(senderRecipientA3 != null ? senderRecipientA3.getAddress() : null);
        UiHelper uiHelper = UiHelper.f16652a;
        SenderRecipient senderRecipientA4 = this.e.a();
        if (senderRecipientA4 == null || (districtCode = senderRecipientA4.getDistrictCode()) == null) {
            districtCode = BuildConfig.FLAVOR;
        }
        District districtA = uiHelper.a(districtCode);
        this.s.b(districtA != null ? districtA.getFullName() : null);
        this.r.b(districtA);
        w<String> wVar4 = this.u;
        SenderRecipient senderRecipientA5 = this.e.a();
        wVar4.b(senderRecipientA5 != null ? senderRecipientA5.getPostcode() : null);
    }

    public final void a(District district) {
        kotlin.jvm.internal.j.c(district, "district");
        this.r.b(district);
    }

    public final void d(String str) {
        kotlin.jvm.internal.j.c(str, "name");
        this.s.b(str);
    }

    public final void a(List<String> list) {
        this.t.b(list);
    }

    public final void e(String str) {
        kotlin.jvm.internal.j.c(str, "address");
        this.v.b(str);
    }

    public final void f(String str) {
        kotlin.jvm.internal.j.c(str, "string");
        this.w.b(str);
    }

    public final void g(String str) {
        kotlin.jvm.internal.j.c(str, "string");
        this.x.b(str);
    }

    public final String bn() {
        return this.w.a();
    }

    public final void bo() {
        w<SenderRecipient> wVar = this.f;
        String strValueOf = String.valueOf(this.B.a());
        Objects.requireNonNull(strValueOf, "null cannot be cast to non-null type kotlin.CharSequence");
        String string = kotlin.text.n.b((CharSequence) strValueOf).toString();
        String strF = StringUtils.f16651a.f(String.valueOf(this.C.a()));
        String strValueOf2 = String.valueOf(this.D.a());
        Objects.requireNonNull(strValueOf2, "null cannot be cast to non-null type kotlin.CharSequence");
        String string2 = kotlin.text.n.b((CharSequence) strValueOf2).toString();
        District districtA = this.E.a();
        if (districtA == null) {
            kotlin.jvm.internal.j.a();
        }
        String code = districtA.getCode();
        String strValueOf3 = String.valueOf(this.H.a());
        String strA = this.J.a();
        wVar.b(new SenderRecipient(string, strF, string2, code, strValueOf3, strA == null || strA.length() == 0 ? null : this.J.a()));
    }

    public final void b(MaaAddress maaAddress) {
        kotlin.jvm.internal.j.c(maaAddress, "mRec");
        w<SenderRecipient> wVar = this.f;
        String name = maaAddress.getName();
        String phone = maaAddress.getPhone();
        String address = maaAddress.getAddressInfo().getAddress();
        String districtCode = maaAddress.getAddressInfo().getDistrictCode();
        String postcode = maaAddress.getAddressInfo().getPostcode();
        String geoloc = maaAddress.getAddressInfo().getGeoloc();
        if (geoloc == null) {
            geoloc = BuildConfig.FLAVOR;
        }
        wVar.b(new SenderRecipient(name, phone, address, districtCode, postcode, geoloc));
        bp();
    }

    public final void bp() {
        String districtCode;
        w<String> wVar = this.B;
        SenderRecipient senderRecipientA = this.f.a();
        wVar.b(senderRecipientA != null ? senderRecipientA.getName() : null);
        w<String> wVar2 = this.C;
        SenderRecipient senderRecipientA2 = this.f.a();
        wVar2.b(senderRecipientA2 != null ? senderRecipientA2.getPhone() : null);
        w<String> wVar3 = this.D;
        SenderRecipient senderRecipientA3 = this.f.a();
        wVar3.b(senderRecipientA3 != null ? senderRecipientA3.getAddress() : null);
        UiHelper uiHelper = UiHelper.f16652a;
        SenderRecipient senderRecipientA4 = this.f.a();
        if (senderRecipientA4 == null || (districtCode = senderRecipientA4.getDistrictCode()) == null) {
            districtCode = BuildConfig.FLAVOR;
        }
        District districtA = uiHelper.a(districtCode);
        this.F.b(districtA != null ? districtA.getFullName() : null);
        this.E.b(districtA);
        w<String> wVar4 = this.H;
        SenderRecipient senderRecipientA5 = this.f.a();
        wVar4.b(senderRecipientA5 != null ? senderRecipientA5.getPostcode() : null);
    }

    public final void b(District district) {
        kotlin.jvm.internal.j.c(district, "district");
        this.E.b(district);
    }

    public final void h(String str) {
        kotlin.jvm.internal.j.c(str, "name");
        this.F.b(str);
    }

    public final void b(List<String> list) {
        this.G.b(list);
    }

    public final void i(String str) {
        kotlin.jvm.internal.j.c(str, "address");
        this.I.b(str);
    }

    public final void j(String str) {
        kotlin.jvm.internal.j.c(str, "string");
        this.J.b(str);
    }

    public final String bq() {
        return this.J.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void br() {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.viewmodel.MaaCreateOrderViewModel.br():void");
    }

    public final void a(MaaItemCategory maaItemCategory) {
        kotlin.jvm.internal.j.c(maaItemCategory, "category");
        this.M.b(maaItemCategory.getDescriptionId());
        this.N.b(maaItemCategory.getCode());
    }

    public final void a(MaaTariff maaTariff) {
        kotlin.jvm.internal.j.c(maaTariff, "mService");
        this.h.b(maaTariff);
    }

    public final void bs() {
        w<SenderRecipient> wVar = this.f;
        District districtA = this.E.a();
        if (districtA == null) {
            kotlin.jvm.internal.j.a();
        }
        wVar.b(new SenderRecipient(BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, districtA.getCode(), BuildConfig.FLAVOR, null));
        aV();
    }

    public final void a(int i2, MaaCreateTaskRequestBody maaCreateTaskRequestBody) {
        kotlin.jvm.internal.j.c(maaCreateTaskRequestBody, "task");
        ArrayList<MaaCreateTaskRequestBody> arrayListA = this.j.a();
        if (arrayListA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (arrayListA.size() > i2) {
            ArrayList<MaaCreateTaskRequestBody> arrayListA2 = this.j.a();
            if (arrayListA2 == null) {
                kotlin.jvm.internal.j.a();
            }
            arrayListA2.set(i2, maaCreateTaskRequestBody);
            bv();
        }
    }

    public final void a(int i2, MaaCreateBizaTaskReqBody maaCreateBizaTaskReqBody) {
        kotlin.jvm.internal.j.c(maaCreateBizaTaskReqBody, "task");
        ArrayList<MaaCreateBizaTaskReqBody> arrayListA = this.k.a();
        if (arrayListA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (arrayListA.size() > i2) {
            ArrayList<MaaCreateBizaTaskReqBody> arrayListA2 = this.k.a();
            if (arrayListA2 == null) {
                kotlin.jvm.internal.j.a();
            }
            arrayListA2.set(i2, maaCreateBizaTaskReqBody);
            bw();
        }
    }

    public final void a(int i2) {
        ArrayList<MaaCreateTaskRequestBody> arrayListA = this.j.a();
        if (arrayListA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (arrayListA.size() > i2) {
            ArrayList<MaaCreateTaskRequestBody> arrayListA2 = this.j.a();
            if (arrayListA2 == null) {
                kotlin.jvm.internal.j.a();
            }
            arrayListA2.remove(i2);
            bv();
        }
    }

    public final void b(int i2) {
        ArrayList<MaaCreateBizaTaskReqBody> arrayListA = this.k.a();
        if (arrayListA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (arrayListA.size() > i2) {
            ArrayList<MaaCreateBizaTaskReqBody> arrayListA2 = this.k.a();
            if (arrayListA2 == null) {
                kotlin.jvm.internal.j.a();
            }
            arrayListA2.remove(i2);
            bw();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void bt() {
        /*
            Method dump skipped, instruction units count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.viewmodel.MaaCreateOrderViewModel.bt():void");
    }

    public final void bu() {
        String groupCode;
        String string;
        Double dValueOf;
        String string2;
        String clientCode;
        String clientName;
        ArrayList<MaaCreateBizaTaskReqBody> arrayListA = this.k.a();
        if (arrayListA != null) {
            PlatformInfo platformInfo = this.K;
            if (platformInfo == null || (groupCode = platformInfo.getGroupCode()) == null) {
                groupCode = "unknown";
            }
            ClientData clientData = new ClientData(groupCode);
            PlatformInfo platformInfo2 = this.K;
            String str = (platformInfo2 == null || (clientName = platformInfo2.getClientName()) == null) ? "unknown" : clientName;
            PlatformInfo platformInfo3 = this.K;
            String str2 = (platformInfo3 == null || (clientCode = platformInfo3.getClientCode()) == null) ? "unknown" : clientCode;
            MaaTariff maaTariffA = this.h.a();
            if (maaTariffA == null) {
                kotlin.jvm.internal.j.a();
            }
            String productCode = maaTariffA.getProductCode();
            MaaTariff maaTariffA2 = this.h.a();
            if (maaTariffA2 == null) {
                kotlin.jvm.internal.j.a();
            }
            double deliveryPrice = maaTariffA2.getDeliveryPrice();
            double d2 = Double.parseDouble(String.valueOf(this.S.a()));
            String str3 = this.bb;
            SenderRecipient senderRecipientA = this.e.a();
            if (senderRecipientA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) senderRecipientA, "shipper.value!!");
            SenderRecipient senderRecipient = senderRecipientA;
            SenderRecipient senderRecipientA2 = this.f.a();
            if (senderRecipientA2 == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) senderRecipientA2, "recipient.value!!");
            SenderRecipient senderRecipient2 = senderRecipientA2;
            ArrayList<MaaDropoffItem> arrayListA2 = this.i.a();
            if (arrayListA2 == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) arrayListA2, "items.value!!");
            ArrayList<MaaDropoffItem> arrayList = arrayListA2;
            String strA = this.ag.a();
            if (strA != null) {
                Objects.requireNonNull(strA, "null cannot be cast to non-null type kotlin.CharSequence");
                string = kotlin.text.n.b((CharSequence) strA).toString();
            } else {
                string = null;
            }
            Boolean boolA = this.ab.a();
            String strA2 = this.N.a();
            if (strA2 == null) {
                kotlin.jvm.internal.j.a();
            }
            String str4 = strA2;
            Double dA = this.P.a();
            Boolean boolA2 = this.ab.a();
            if (boolA2 == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) boolA2, "itemInsuranceChecked.value!!");
            if (boolA2.booleanValue()) {
                Double dA2 = this.ac.a();
                if (dA2 == null) {
                    kotlin.jvm.internal.j.a();
                }
                dValueOf = dA2;
            } else {
                dValueOf = Double.valueOf(0.0d);
            }
            String strA3 = this.ad.a();
            Double dA3 = this.ae.a();
            String strA4 = this.x.a();
            if (strA4 != null) {
                Objects.requireNonNull(strA4, "null cannot be cast to non-null type kotlin.CharSequence");
                string2 = kotlin.text.n.b((CharSequence) strA4).toString();
            } else {
                string2 = null;
            }
            arrayListA.add(new MaaCreateBizaTaskReqBody(clientData, str, str2, productCode, deliveryPrice, d2, str3, senderRecipient, senderRecipient2, arrayList, string, boolA, str4, dA, dValueOf, strA3, dA3, string2));
        }
        bw();
        by();
    }

    public final void bv() {
        w<ArrayList<MaaCreateTaskRequestBody>> wVar = this.j;
        wVar.b(wVar.a());
    }

    public final void bw() {
        w<ArrayList<MaaCreateBizaTaskReqBody>> wVar = this.k;
        wVar.b(wVar.a());
    }

    public final void bx() {
        this.l.b((String) null);
    }

    public final void by() {
        this.B.b((String) null);
        this.C.b((String) null);
        this.D.b((String) null);
        this.F.b((String) null);
        this.H.b((String) null);
        this.J.b((String) null);
    }

    public final void bz() {
        if (this.j.a() != null && this.E.a() != null) {
            ArrayList<MaaCreateTaskRequestBody> arrayListA = this.j.a();
            if (arrayListA == null) {
                kotlin.jvm.internal.j.a();
            }
            int size = arrayListA.size() - 1;
            ArrayList<MaaCreateTaskRequestBody> arrayListA2 = this.j.a();
            if (arrayListA2 == null) {
                kotlin.jvm.internal.j.a();
            }
            SenderRecipient recipientInfo = arrayListA2.get(size).getRecipientInfo();
            this.B.b(recipientInfo.getName());
            this.C.b(recipientInfo.getPhone());
            this.D.b(recipientInfo.getAddress());
            w<String> wVar = this.F;
            District districtA = this.E.a();
            if (districtA == null) {
                kotlin.jvm.internal.j.a();
            }
            wVar.b(districtA.getFullName());
            this.H.b(recipientInfo.getPostcode());
            this.J.b(recipientInfo.getGeoloc());
            return;
        }
        by();
    }

    public final void bA() {
        if (kotlin.jvm.internal.j.a((Object) this.bc, (Object) "DISABLED")) {
            this.aj.b(8);
        } else {
            this.aj.b(0);
        }
        if (!kotlin.jvm.internal.j.a((Object) this.bd, (Object) "true")) {
            this.al.b(8);
        } else {
            this.al.b(0);
        }
        if (!kotlin.jvm.internal.j.a((Object) this.be, (Object) "true")) {
            this.am.b(8);
        } else {
            this.am.b(0);
        }
        if (!this.aA) {
            this.an.b(8);
        } else {
            this.an.b(0);
        }
    }

    public final void bB() {
        if (this.aA) {
            this.an.b(0);
        } else {
            this.an.b(8);
        }
        if (kotlin.jvm.internal.j.a((Object) this.be, (Object) "true")) {
            this.am.b(0);
        } else {
            this.am.b(8);
        }
        if (kotlin.jvm.internal.j.a((Object) this.bd, (Object) "true")) {
            this.al.b(0);
        } else {
            this.al.b(8);
        }
    }

    public final boolean k(String str) {
        kotlin.jvm.internal.j.c(str, "categoryItem");
        try {
            com.google.gson.f fVar = new com.google.gson.f();
            PlatformInfo platformInfo = this.K;
            JSONObject jSONObject = new JSONObject(fVar.a(platformInfo != null ? platformInfo.getInsuranceFlag() : null));
            if (jSONObject.has(str)) {
                if (jSONObject.getBoolean(str)) {
                    bD();
                } else if (!jSONObject.getBoolean(str)) {
                    bC();
                    this.aj.b(0);
                }
            } else if (jSONObject.has("Insurance Default")) {
                if (jSONObject.getBoolean("Insurance Default")) {
                    bD();
                } else if (!jSONObject.getBoolean("Insurance Default")) {
                    bC();
                    this.aj.b(0);
                }
            } else {
                bC();
                this.aj.b(8);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return false;
    }

    public final void bC() {
        this.ak.b(8);
        this.ab.b(false);
        this.aa.b(true);
    }

    public final void bD() {
        this.aj.b(0);
        this.ak.b(0);
        this.ab.b(true);
        this.aa.b(false);
    }

    public final void b(boolean z) {
        this.aA = z;
    }

    public final void bE() {
        w<Boolean> wVar = this.ai;
        if (this.ab.a() == null) {
            kotlin.jvm.internal.j.a();
        }
        wVar.b(Boolean.valueOf(!r1.booleanValue()));
    }

    public final void bF() {
        this.ab.b(false);
    }

    public final void bG() {
        LiveData<List<MaaItemValue>> liveDataA = MaaItemValueRepository.f16682a.a().a();
        bH();
        ArrayList<String> arrayListA = this.R.a();
        if (arrayListA == null) {
            kotlin.jvm.internal.j.a();
        }
        arrayListA.add("Pilih Item Value");
        ArrayList<Double> arrayListA2 = this.Q.a();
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
            ArrayList<String> arrayListA3 = this.R.a();
            if (arrayListA3 == null) {
                kotlin.jvm.internal.j.a();
            }
            arrayListA3.add(StringUtils.f16651a.d(String.valueOf(listA.get(i2).getItemPrice())));
            ArrayList<Double> arrayListA4 = this.Q.a();
            if (arrayListA4 == null) {
                kotlin.jvm.internal.j.a();
            }
            arrayListA4.add(Double.valueOf(listA.get(i2).getItemPrice()));
        }
    }

    public final void bH() {
        ArrayList<String> arrayListA = this.R.a();
        if (arrayListA == null) {
            kotlin.jvm.internal.j.a();
        }
        arrayListA.clear();
        ArrayList<Double> arrayListA2 = this.Q.a();
        if (arrayListA2 == null) {
            kotlin.jvm.internal.j.a();
        }
        arrayListA2.clear();
    }

    public final void bI() {
        this.O.b(BuildConfig.FLAVOR);
        this.P.b(Double.valueOf(0.0d));
    }

    public final void bJ() {
        this.ay.b((Boolean) null);
        this.ax.b((Boolean) null);
    }

    public final void bK() {
        this.Z.b(false);
    }

    public final void bL() {
        this.l.b((String) null);
    }

    public final void bM() {
        this.N.b((String) null);
        this.aj.b(8);
        this.ab.b(false);
        this.aa.b(false);
        this.ak.b(8);
        this.U.b("0");
        this.T.b("0");
    }
}
