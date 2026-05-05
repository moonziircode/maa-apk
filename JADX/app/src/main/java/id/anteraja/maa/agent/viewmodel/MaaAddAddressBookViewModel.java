package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.AddressInfo;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.MaaAddress;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.MaaRecipient;
import id.anteraja.maa.agent.model.MaaShipper;
import id.anteraja.maa.agent.model.MaaTariff;
import id.anteraja.maa.agent.model.request.MaaCreateTaskRequestBody;
import id.anteraja.maa.agent.model.response.MaaItemCategory;
import id.anteraja.maa.agent.model.response.MaaTariffResponseBody;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.agent.network.MaaTaskApi;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.District;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaDistrictRepository;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.w, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\bC\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0006\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010¥\u0002\u001a\u00030¦\u0002J\b\u0010§\u0002\u001a\u00030¦\u0002J\b\u0010¨\u0002\u001a\u00030¦\u0002J\b\u0010©\u0002\u001a\u00030¦\u0002J\b\u0010ª\u0002\u001a\u00030¦\u0002J\b\u0010«\u0002\u001a\u00030¦\u0002J\u0010\u0010¬\u0002\u001a\u00020\t2\u0007\u0010\u00ad\u0002\u001a\u00020\u000fJ\b\u0010®\u0002\u001a\u00030¦\u0002J\t\u0010Ê\u0001\u001a\u0004\u0018\u00010\u000fJ\t\u0010\u0081\u0002\u001a\u0004\u0018\u00010\u000fJ\t\u0010¯\u0002\u001a\u00020\tH\u0002J\u0007\u0010°\u0002\u001a\u00020\tJ\t\u0010±\u0002\u001a\u00020\tH\u0002J\u0007\u0010²\u0002\u001a\u00020\tJ\u0007\u0010³\u0002\u001a\u00020\tJ\n\u0010´\u0002\u001a\u00030¦\u0002H\u0014J\u0014\u0010µ\u0002\u001a\u00030¦\u00022\b\u0010¶\u0002\u001a\u00030·\u0002H\u0002J\u001d\u0010¸\u0002\u001a\u00030¦\u00022\b\u0010¹\u0002\u001a\u00030º\u00022\u0007\u0010»\u0002\u001a\u00020\u000fH\u0002J\u0014\u0010¼\u0002\u001a\u00030¦\u00022\b\u0010¶\u0002\u001a\u00030·\u0002H\u0002J\u0014\u0010½\u0002\u001a\u00030¦\u00022\b\u0010¹\u0002\u001a\u00030¾\u0002H\u0002J\u0012\u0010¿\u0002\u001a\u00030¦\u00022\b\u0010¶\u0002\u001a\u00030·\u0002J\u0012\u0010À\u0002\u001a\u00030¦\u00022\b\u0010¹\u0002\u001a\u00030Á\u0002J\u0014\u0010Â\u0002\u001a\u00030¦\u00022\b\u0010Ã\u0002\u001a\u00030·\u0002H\u0002J\u0014\u0010Ä\u0002\u001a\u00030¦\u00022\b\u0010¹\u0002\u001a\u00030Á\u0002H\u0002J\b\u0010Å\u0002\u001a\u00030¦\u0002J\n\u0010Æ\u0002\u001a\u00030¦\u0002H\u0002J\b\u0010Ç\u0002\u001a\u00030¦\u0002J\b\u0010È\u0002\u001a\u00030¦\u0002J\b\u0010É\u0002\u001a\u00030¦\u0002J\u0011\u0010\u009d\u0001\u001a\u00030¦\u00022\u0007\u0010Ê\u0002\u001a\u00020^J\b\u0010£\u0001\u001a\u00030¦\u0002J\b\u0010Ë\u0002\u001a\u00030¦\u0002J\u0011\u0010Ì\u0002\u001a\u00030¦\u00022\u0007\u0010Í\u0002\u001a\u00020\u000fJ\b\u0010Î\u0002\u001a\u00030¦\u0002J\u0011\u0010È\u0001\u001a\u00030¦\u00022\u0007\u0010Ï\u0002\u001a\u00020\u000fJ\u0011\u0010Ë\u0001\u001a\u00030¦\u00022\u0007\u0010Ð\u0002\u001a\u00020\u000fJ\u0010\u0010Ò\u0001\u001a\u00030¦\u00022\u0006\u0010\u0003\u001a\u00020\u000fJ\u0012\u0010Ñ\u0002\u001a\u00030¦\u00022\b\u0010Ò\u0002\u001a\u00030×\u0001J\u001a\u0010Ó\u0002\u001a\u00030¦\u00022\u0010\u0010Ô\u0002\u001a\u000b\u0012\u0004\u0012\u00020\u000f\u0018\u00010Ý\u0001J\b\u0010å\u0001\u001a\u00030¦\u0002J\u0011\u0010å\u0001\u001a\u00030¦\u00022\u0007\u0010Õ\u0002\u001a\u00020\u0005J\u0012\u0010å\u0001\u001a\u00030¦\u00022\b\u0010Õ\u0002\u001a\u00030ã\u0001J\b\u0010Ö\u0002\u001a\u00030¦\u0002J\u0011\u0010ì\u0001\u001a\u00030¦\u00022\u0007\u0010×\u0002\u001a\u00020\u0019J\b\u0010ö\u0001\u001a\u00030¦\u0002J\u0011\u0010ö\u0001\u001a\u00030¦\u00022\u0007\u0010Ø\u0002\u001a\u00020\u0005J\u0012\u0010ö\u0001\u001a\u00030¦\u00022\b\u0010Ø\u0002\u001a\u00030ô\u0001J\u0011\u0010ü\u0001\u001a\u00030¦\u00022\u0007\u0010Ï\u0002\u001a\u00020\u000fJ\u0011\u0010ÿ\u0001\u001a\u00030¦\u00022\u0007\u0010Ð\u0002\u001a\u00020\u000fJ\b\u0010Ù\u0002\u001a\u00030¦\u0002J\u0011\u0010\u0082\u0002\u001a\u00030¦\u00022\u0007\u0010Ð\u0002\u001a\u00020\u000fJ\u0010\u0010\u0089\u0002\u001a\u00030¦\u00022\u0006\u0010\u0003\u001a\u00020\u000fJ\u0012\u0010Ú\u0002\u001a\u00030¦\u00022\b\u0010Ò\u0002\u001a\u00030×\u0001J\u001a\u0010Û\u0002\u001a\u00030¦\u00022\u0010\u0010Ô\u0002\u001a\u000b\u0012\u0004\u0012\u00020\u000f\u0018\u00010Ý\u0001J\b\u0010Ü\u0002\u001a\u00030¦\u0002J\b\u0010Ý\u0002\u001a\u00030¦\u0002J\u001b\u0010Þ\u0002\u001a\u00030¦\u00022\u0007\u0010Ê\u0002\u001a\u00020^2\b\u0010ß\u0002\u001a\u00030 \u0002J\b\u0010à\u0002\u001a\u00030¦\u0002J\u001c\u0010á\u0002\u001a\u00030¦\u00022\b\u0010â\u0002\u001a\u00030\u0086\u00012\b\u0010ã\u0002\u001a\u00030\u0086\u0001R\u0019\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0007R0\u0010\u0017\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001a0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0007\"\u0004\b\u001c\u0010\u001dR \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0007\"\u0004\b \u0010\u001dR \u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0007\"\u0004\b#\u0010\u001dR \u0010$\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0007\"\u0004\b&\u0010\u001dR \u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0007\"\u0004\b)\u0010\u001dR \u0010*\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0007\"\u0004\b,\u0010\u001dR \u0010-\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0007\"\u0004\b/\u0010\u001dR \u00100\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0007\"\u0004\b2\u0010\u001dR \u00103\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0007\"\u0004\b5\u0010\u001dR \u00106\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0007\"\u0004\b8\u0010\u001dR \u00109\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0007\"\u0004\b;\u0010\u001dR \u0010<\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u0007\"\u0004\b>\u0010\u001dR \u0010?\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u0007\"\u0004\bA\u0010\u001dR \u0010B\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u0007\"\u0004\bD\u0010\u001dR \u0010E\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u0007\"\u0004\bG\u0010\u001dR \u0010H\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010\u0007\"\u0004\bJ\u0010\u001dR \u0010K\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010\u0007\"\u0004\bM\u0010\u001dR \u0010N\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010\u0007\"\u0004\bP\u0010\u001dR \u0010Q\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010\u0007\"\u0004\bS\u0010\u001dR \u0010T\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010\u0007\"\u0004\bV\u0010\u001dR \u0010W\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010\u0007\"\u0004\bY\u0010\u001dR\u0017\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b[\u0010\u0007R\u0014\u0010\\\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010]\u001a\b\u0012\u0004\u0012\u00020^0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\u0007\"\u0004\b`\u0010\u001dR\u000e\u0010a\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010b\u001a\b\u0012\u0004\u0012\u00020^0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010\u0007\"\u0004\bd\u0010\u001dR\u0017\u0010e\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\be\u0010\u0007R\u0017\u0010f\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\bf\u0010\u0007R\u0017\u0010g\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\bg\u0010\u0007R \u0010h\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010\u0007\"\u0004\bi\u0010\u001dR\u000e\u0010j\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010k\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\bk\u0010\u0011R\u0017\u0010l\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\bl\u0010\u0007R\u0017\u0010m\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\bm\u0010\u0007R\u0017\u0010n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\bn\u0010\u0007R0\u0010o\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020p0\u0018j\b\u0012\u0004\u0012\u00020p`\u001a0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010\u0007\"\u0004\br\u0010\u001dR \u0010s\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010\u0007\"\u0004\bu\u0010\u001dR \u0010v\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010\u0007\"\u0004\bx\u0010\u001dR \u0010y\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010\u0007\"\u0004\b{\u0010\u001dR \u0010|\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b}\u0010\u0007\"\u0004\b~\u0010\u001dR\"\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0001\u0010\u0007\"\u0005\b\u0081\u0001\u0010\u001dR#\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0083\u0001\u0010\u0007\"\u0005\b\u0084\u0001\u0010\u001dR$\u0010\u0085\u0001\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0087\u0001\u0010\u0007\"\u0005\b\u0088\u0001\u0010\u001dR#\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008a\u0001\u0010\u0007\"\u0005\b\u008b\u0001\u0010\u001dR#\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008d\u0001\u0010\u0007\"\u0005\b\u008e\u0001\u0010\u001dR#\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0090\u0001\u0010\u0007\"\u0005\b\u0091\u0001\u0010\u001dR#\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0093\u0001\u0010\u0007\"\u0005\b\u0094\u0001\u0010\u001dR#\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020^0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0096\u0001\u0010\u0007\"\u0005\b\u0097\u0001\u0010\u001dR#\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0099\u0001\u0010\u0007\"\u0005\b\u009a\u0001\u0010\u001dR#\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009c\u0001\u0010\u0007\"\u0005\b\u009d\u0001\u0010\u001dR$\u0010\u009e\u0001\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009f\u0001\u0010\u0007\"\u0005\b \u0001\u0010\u001dR5\u0010¡\u0001\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0005\u0012\u00030\u0086\u00010\u0018j\t\u0012\u0005\u0012\u00030\u0086\u0001`\u001a0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¢\u0001\u0010\u0007\"\u0005\b£\u0001\u0010\u001dR3\u0010¤\u0001\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000f0\u0018j\b\u0012\u0004\u0012\u00020\u000f`\u001a0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¥\u0001\u0010\u0007\"\u0005\b¦\u0001\u0010\u001dR#\u0010§\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¨\u0001\u0010\u0007\"\u0005\b©\u0001\u0010\u001dR#\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b«\u0001\u0010\u0007\"\u0005\b¬\u0001\u0010\u001dR5\u0010\u00ad\u0001\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0005\u0012\u00030®\u00010\u0018j\t\u0012\u0005\u0012\u00030®\u0001`\u001a0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¯\u0001\u0010\u0007\"\u0005\b°\u0001\u0010\u001dR\u001d\u0010±\u0001\u001a\u00020\u000fX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b²\u0001\u0010\u0011\"\u0005\b³\u0001\u0010\u0013R\u0019\u0010´\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\t\n\u0000\u001a\u0005\bµ\u0001\u0010\u0007R\u0019\u0010¶\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\t\n\u0000\u001a\u0005\b·\u0001\u0010\u0007R\u0019\u0010¸\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\t\n\u0000\u001a\u0005\b¹\u0001\u0010\u0007R$\u0010º\u0001\u001a\u00030»\u00018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0000\u001a\u0006\b¼\u0001\u0010½\u0001\"\u0006\b¾\u0001\u0010¿\u0001R#\u0010À\u0001\u001a\b\u0012\u0004\u0012\u00020^0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÁ\u0001\u0010\u0007\"\u0005\bÂ\u0001\u0010\u001dR#\u0010Ã\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÄ\u0001\u0010\u0007\"\u0005\bÅ\u0001\u0010\u001dR#\u0010Æ\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÇ\u0001\u0010\u0007\"\u0005\bÈ\u0001\u0010\u001dR#\u0010É\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÊ\u0001\u0010\u0007\"\u0005\bË\u0001\u0010\u001dR\u0019\u0010Ì\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\t\n\u0000\u001a\u0005\bÍ\u0001\u0010\u0007R\u0019\u0010Î\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\t\n\u0000\u001a\u0005\bÏ\u0001\u0010\u0007R#\u0010Ð\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÑ\u0001\u0010\u0007\"\u0005\bÒ\u0001\u0010\u001dR#\u0010Ó\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÔ\u0001\u0010\u0007\"\u0005\bÕ\u0001\u0010\u001dR\u001a\u0010Ö\u0001\u001a\t\u0012\u0005\u0012\u00030×\u00010\u0004¢\u0006\t\n\u0000\u001a\u0005\bØ\u0001\u0010\u0007R#\u0010Ù\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÚ\u0001\u0010\u0007\"\u0005\bÛ\u0001\u0010\u001dR \u0010Ü\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u000f0Ý\u00010\u0004¢\u0006\t\n\u0000\u001a\u0005\bÞ\u0001\u0010\u0007R#\u0010ß\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bà\u0001\u0010\u0007\"\u0005\bá\u0001\u0010\u001dR$\u0010â\u0001\u001a\t\u0012\u0005\u0012\u00030ã\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bä\u0001\u0010\u0007\"\u0005\bå\u0001\u0010\u001dR\u0019\u0010æ\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\t\n\u0000\u001a\u0005\bç\u0001\u0010\u0007R\u0019\u0010è\u0001\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\t\n\u0000\u001a\u0005\bé\u0001\u0010\u0007R#\u0010ê\u0001\u001a\b\u0012\u0004\u0012\u00020\u00190\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bë\u0001\u0010\u0007\"\u0005\bì\u0001\u0010\u001dR#\u0010í\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bî\u0001\u0010\u0007\"\u0005\bï\u0001\u0010\u001dR3\u0010ð\u0001\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00190\u0018j\b\u0012\u0004\u0012\u00020\u0019`\u001a0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bñ\u0001\u0010\u0007\"\u0005\bò\u0001\u0010\u001dR$\u0010ó\u0001\u001a\t\u0012\u0005\u0012\u00030ô\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bõ\u0001\u0010\u0007\"\u0005\bö\u0001\u0010\u001dR#\u0010÷\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bø\u0001\u0010\u0007\"\u0005\bù\u0001\u0010\u001dR#\u0010ú\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bû\u0001\u0010\u0007\"\u0005\bü\u0001\u0010\u001dR#\u0010ý\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bþ\u0001\u0010\u0007\"\u0005\bÿ\u0001\u0010\u001dR#\u0010\u0080\u0002\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0081\u0002\u0010\u0007\"\u0005\b\u0082\u0002\u0010\u001dR\u0019\u0010\u0083\u0002\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0084\u0002\u0010\u0007R\u0019\u0010\u0085\u0002\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0086\u0002\u0010\u0007R#\u0010\u0087\u0002\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0088\u0002\u0010\u0007\"\u0005\b\u0089\u0002\u0010\u001dR#\u0010\u008a\u0002\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008b\u0002\u0010\u0007\"\u0005\b\u008c\u0002\u0010\u001dR\u001a\u0010\u008d\u0002\u001a\t\u0012\u0005\u0012\u00030×\u00010\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u008e\u0002\u0010\u0007R#\u0010\u008f\u0002\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0090\u0002\u0010\u0007\"\u0005\b\u0091\u0002\u0010\u001dR \u0010\u0092\u0002\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u000f0Ý\u00010\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0093\u0002\u0010\u0007R#\u0010\u0094\u0002\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0095\u0002\u0010\u0007\"\u0005\b\u0096\u0002\u0010\u001dR\u0012\u0010\u0097\u0002\u001a\u0005\u0018\u00010\u0098\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0099\u0002\u001a\u00030\u009a\u00028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0000\u001a\u0006\b\u009b\u0002\u0010\u009c\u0002\"\u0006\b\u009d\u0002\u0010\u009e\u0002R+\u0010\u009f\u0002\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0005\u0012\u00030 \u00020\u0018j\t\u0012\u0005\u0012\u00030 \u0002`\u001a0\u0004¢\u0006\t\n\u0000\u001a\u0005\b¡\u0002\u0010\u0007R\u0017\u0010¢\u0002\u001a\n\u0012\u0005\u0012\u00030¤\u00020£\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006ä\u0002"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaAddAddressBookViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "address", "Landroidx/lifecycle/MutableLiveData;", "Lid/anteraja/maa/agent/model/MaaAddress;", "getAddress", "()Landroidx/lifecycle/MutableLiveData;", "addressBookEnabled", BuildConfig.FLAVOR, "getAddressBookEnabled", "()Z", "setAddressBookEnabled", "(Z)V", "addressType", BuildConfig.FLAVOR, "getAddressType", "()Ljava/lang/String;", "setAddressType", "(Ljava/lang/String;)V", "agentStaffId", "doneRequest", "getDoneRequest", "dummyServiceList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTariff;", "Lkotlin/collections/ArrayList;", "getDummyServiceList", "setDummyServiceList", "(Landroidx/lifecycle/MutableLiveData;)V", "errDuration", "getErrDuration", "setErrDuration", "errItemCategory", "getErrItemCategory", "setErrItemCategory", "errItemHeight", "getErrItemHeight", "setErrItemHeight", "errItemLength", "getErrItemLength", "setErrItemLength", "errItemName", "getErrItemName", "setErrItemName", "errItemPackaging", "getErrItemPackaging", "setErrItemPackaging", "errItemValue", "getErrItemValue", "setErrItemValue", "errItemWeight", "getErrItemWeight", "setErrItemWeight", "errItemWidth", "getErrItemWidth", "setErrItemWidth", "errRecAddress", "getErrRecAddress", "setErrRecAddress", "errRecDistrict", "getErrRecDistrict", "setErrRecDistrict", "errRecName", "getErrRecName", "setErrRecName", "errRecPhone", "getErrRecPhone", "setErrRecPhone", "errRecPostal", "getErrRecPostal", "setErrRecPostal", "errShipperAddress", "getErrShipperAddress", "setErrShipperAddress", "errShipperDistrict", "getErrShipperDistrict", "setErrShipperDistrict", "errShipperFlightNum", "getErrShipperFlightNum", "setErrShipperFlightNum", "errShipperName", "getErrShipperName", "setErrShipperName", "errShipperPhone", "getErrShipperPhone", "setErrShipperPhone", "errShipperPostal", "getErrShipperPostal", "setErrShipperPostal", "errorMessage", "getErrorMessage", "firstLaunch", "flightNumVisibility", BuildConfig.FLAVOR, "getFlightNumVisibility", "setFlightNumVisibility", "insuranceMode", "insuranceVisibility", "getInsuranceVisibility", "setInsuranceVisibility", "isCekOngkirSuccess", "isCoverage", "isCoverageCekOngkir", "isFinishCreateOrder", "setFinishCreateOrder", "isFlightNumEnable", "isPackagingEnable", "isProgressRunning", "isSaveAddress", "isServiceExceedTime", "itemCategories", "Lid/anteraja/maa/agent/model/response/MaaItemCategory;", "getItemCategories", "setItemCategories", "itemCategory", "getItemCategory", "setItemCategory", "itemCategoryCode", "getItemCategoryCode", "setItemCategoryCode", "itemConfirmEnable", "getItemConfirmEnable", "setItemConfirmEnable", "itemFragile", "getItemFragile", "setItemFragile", "itemHeight", "getItemHeight", "setItemHeight", "itemInsuranceChecked", "getItemInsuranceChecked", "setItemInsuranceChecked", "itemInsuranceFee", BuildConfig.FLAVOR, "getItemInsuranceFee", "setItemInsuranceFee", "itemLength", "getItemLength", "setItemLength", "itemName", "getItemName", "setItemName", "itemNotes", "getItemNotes", "setItemNotes", "itemPackaging", "getItemPackaging", "setItemPackaging", "itemPackagingPrice", "getItemPackagingPrice", "setItemPackagingPrice", "itemPackagingSpinner", "getItemPackagingSpinner", "setItemPackagingSpinner", "itemValue", "getItemValue", "setItemValue", "itemValueClean", "getItemValueClean", "setItemValueClean", "itemValueList", "getItemValueList", "setItemValueList", "itemValueListUi", "getItemValueListUi", "setItemValueListUi", "itemWeight", "getItemWeight", "setItemWeight", "itemWidth", "getItemWidth", "setItemWidth", "items", "Lid/anteraja/maa/agent/model/MaaDropoffItem;", "getItems", "setItems", "labelTitle", "getLabelTitle", "setLabelTitle", "mTotalPrice", "getMTotalPrice", "mWeightCharge", "getMWeightCharge", "mWeightVol", "getMWeightVol", "orderApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "getOrderApi", "()Lid/anteraja/maa/agent/network/MaaDropoffApi;", "setOrderApi", "(Lid/anteraja/maa/agent/network/MaaDropoffApi;)V", "packagingVisibility", "getPackagingVisibility", "setPackagingVisibility", "recAddress", "getRecAddress", "setRecAddress", "recDistrict", "getRecDistrict", "setRecDistrict", "recGeoloc", "getRecGeoloc", "setRecGeoloc", "recLat", "getRecLat", "recLong", "getRecLong", "recMapAddress", "getRecMapAddress", "setRecMapAddress", "recName", "getRecName", "setRecName", "recParamDistrict", "Lid/anteraja/maa/db/service/model/MaaDistrict;", "getRecParamDistrict", "recPhone", "getRecPhone", "setRecPhone", "recPostalCodeList", BuildConfig.FLAVOR, "getRecPostalCodeList", "recPostcode", "getRecPostcode", "setRecPostcode", "recipient", "Lid/anteraja/maa/agent/model/MaaRecipient;", "getRecipient", "setRecipient", "rejectedMessage", "getRejectedMessage", "saveAddressDone", "getSaveAddressDone", "service", "getService", "setService", "serviceTresholdTime", "getServiceTresholdTime", "setServiceTresholdTime", "servicesList", "getServicesList", "setServicesList", "shipper", "Lid/anteraja/maa/agent/model/MaaShipper;", "getShipper", "setShipper", "shipperAddress", "getShipperAddress", "setShipperAddress", "shipperDistrict", "getShipperDistrict", "setShipperDistrict", "shipperFlightNum", "getShipperFlightNum", "setShipperFlightNum", "shipperGeoloc", "getShipperGeoloc", "setShipperGeoloc", "shipperLat", "getShipperLat", "shipperLong", "getShipperLong", "shipperMapAddress", "getShipperMapAddress", "setShipperMapAddress", "shipperName", "getShipperName", "setShipperName", "shipperParamDistrict", "getShipperParamDistrict", "shipperPhone", "getShipperPhone", "setShipperPhone", "shipperPostalCodeList", "getShipperPostalCodeList", "shipperPostcode", "getShipperPostcode", "setShipperPostcode", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "taskApi", "Lid/anteraja/maa/agent/network/MaaTaskApi;", "getTaskApi", "()Lid/anteraja/maa/agent/network/MaaTaskApi;", "setTaskApi", "(Lid/anteraja/maa/agent/network/MaaTaskApi;)V", "unConfirmTask", "Lid/anteraja/maa/agent/model/request/MaaCreateTaskRequestBody;", "getUnConfirmTask", "userRepo", "Landroidx/lifecycle/LiveData;", "Lid/anteraja/maa/db/service/model/MaaUser;", "checkCoverageRecipient", BuildConfig.FLAVOR, "checkCoverageShipper", "clearDimension", "clearErrorMsg", "clearItemValue", "clearLastRecipient", "dimensionValidation", "key", "getInsurancePrice", "isFlightNumValid", "isItemValid", "isItemValueValid", "isRecipientValid", "isSenderValid", "onCleared", "onGetCoverageFailed", "e", BuildConfig.FLAVOR, "onGetCoverageSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaTariffResponseBody;", "type", "onGetInsuranceFeeFailed", "onGetInsuranceFeeSuccess", "Lid/anteraja/maa/agent/model/response/MaaInsuranceFeeResponseBody;", "onSaveAddressFailed", "onSaveAddressSuccess", "Lid/anteraja/maa/agent/model/CommonResponse;", "onUpdateAddressFailed", "it", "onUpdateAddressSuccess", "resetItemValue", "saveAddress", "setAddress", "setConfirmButtonEnability", "setItem", "position", "setNewAddress", "setPackaging", "packaging", "setPrevRecipient", "name", "string", "setRecParamDistrict", "district", "setRecPostalCodeList", "list", "mRec", "setRecipientForm", "mService", "mShipper", "setShipperForm", "setShipperParamDistrict", "setShipperPostalCodeList", "setupVisibility", "updateAddress", "updateTask", "task", "updateTaskList", "updateWeight", "weightCharge", "weightVol", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaAddAddressBookViewModel extends MaaAgentViewModel {
    private w<String> A;
    private final w<District> B;
    private w<String> C;
    private final w<List<String>> D;
    private w<String> E;
    private w<String> F;
    private w<String> G;
    private final w<String> H;
    private final w<String> I;
    private w<String> J;
    private w<String> K;
    private w<String> L;
    private w<String> M;
    private w<Double> N;
    private w<ArrayList<Double>> O;
    private w<ArrayList<String>> P;
    private w<String> Q;
    private final w<String> R;
    private final w<String> S;
    private w<String> T;
    private w<String> U;
    private w<String> V;
    private w<Boolean> W;
    private w<Boolean> X;
    private w<Double> Y;
    private w<String> Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaDropoffApi f12670a;
    private w<String> aA;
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
    private final LiveData<MaaUser> aR;
    private final String aS;
    private final String aT;
    private final String aU;
    private final String aV;
    private w<Integer> aa;
    private w<String> ab;
    private w<String> ac;
    private w<ArrayList<MaaItemCategory>> ad;
    private w<Boolean> ae;
    private w<ArrayList<MaaTariff>> af;
    private w<ArrayList<MaaTariff>> ag;
    private w<String> ah;
    private final w<String> ai;
    private final w<Boolean> aj;
    private final w<Boolean> ak;
    private w<Boolean> al;
    private final w<Boolean> am;
    private final w<Boolean> an;
    private final w<Boolean> ao;
    private String ap;
    private final w<Boolean> aq;
    private final w<Boolean> ar;
    private String as;
    private final w<Boolean> at;
    private w<Integer> au;
    private w<Integer> av;
    private w<Integer> aw;
    private w<String> ax;
    private w<String> ay;
    private w<String> az;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaTaskApi f12671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.b.b.a f12672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<Boolean> f12673d = new w<>(true);
    private w<MaaShipper> e = new w<>();
    private w<MaaRecipient> f = new w<>();
    private final w<MaaAddress> g = new w<>(null);
    private w<MaaTariff> h = new w<>();
    private w<ArrayList<MaaDropoffItem>> i = new w<>();
    private final w<ArrayList<MaaCreateTaskRequestBody>> j;
    private final w<String> k;
    private final w<String> l;
    private w<String> m;
    private w<String> n;
    private w<String> o;
    private final w<District> p;
    private w<String> q;
    private final w<List<String>> r;
    private w<String> s;
    private w<String> t;
    private w<String> u;
    private final w<String> v;
    private final w<String> w;
    private w<String> x;
    private w<String> y;
    private w<String> z;

    public MaaAddAddressBookViewModel() {
        w<ArrayList<MaaCreateTaskRequestBody>> wVar = new w<>();
        this.j = wVar;
        this.k = new w<>();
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
        this.K = new w<>();
        this.L = new w<>();
        this.M = new w<>("0");
        Double dValueOf = Double.valueOf(0.0d);
        this.N = new w<>(dValueOf);
        this.O = new w<>(new ArrayList());
        this.P = new w<>(new ArrayList());
        this.Q = new w<>();
        this.R = new w<>();
        this.S = new w<>();
        this.T = new w<>();
        this.U = new w<>();
        this.V = new w<>();
        this.W = new w<>();
        this.X = new w<>(false);
        this.Y = new w<>(dValueOf);
        this.Z = new w<>();
        this.aa = new w<>();
        this.ab = new w<>();
        this.ac = new w<>();
        this.ad = new w<>(new ArrayList());
        this.ae = new w<>(true);
        this.af = new w<>();
        this.ag = new w<>();
        this.ah = new w<>();
        this.ai = new w<>();
        this.aj = new w<>();
        this.ak = new w<>(false);
        this.al = new w<>();
        this.am = new w<>(false);
        this.an = new w<>();
        this.ao = new w<>(false);
        this.ap = "Detail Pengirim";
        this.aq = new w<>(false);
        this.ar = new w<>(null);
        this.at = new w<>(null);
        this.au = new w<>(8);
        this.av = new w<>(8);
        this.aw = new w<>(8);
        this.ax = new w<>();
        this.ay = new w<>();
        this.az = new w<>();
        this.aA = new w<>();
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
        LiveData<MaaUser> liveDataA = MaaUserRepository.f16690a.a().a();
        this.aR = liveDataA;
        MaaUser maaUserA = liveDataA.a();
        if (maaUserA == null) {
            j.a();
        }
        this.aS = maaUserA.getAgentStaffId();
        MaaUser maaUserA2 = liveDataA.a();
        if (maaUserA2 == null) {
            j.a();
        }
        this.aT = maaUserA2.getInsurance();
        MaaUser maaUserA3 = liveDataA.a();
        if (maaUserA3 == null) {
            j.a();
        }
        this.aU = maaUserA3.getPackingServiceEnabled();
        MaaUser maaUserA4 = liveDataA.a();
        if (maaUserA4 == null) {
            j.a();
        }
        this.aV = maaUserA4.getFlightCodeEnabled();
        wVar.b(new ArrayList<>());
        this.i.b(new ArrayList<>());
        this.af.b(new ArrayList<>());
        this.ag.b(new ArrayList<>());
    }

    public final w<MaaShipper> b() {
        return this.e;
    }

    public final w<MaaRecipient> c() {
        return this.f;
    }

    public final w<MaaAddress> e() {
        return this.g;
    }

    public final w<String> f() {
        return this.k;
    }

    public final w<String> g() {
        return this.m;
    }

    public final w<String> h() {
        return this.n;
    }

    public final w<String> i() {
        return this.o;
    }

    public final w<String> j() {
        return this.q;
    }

    public final w<List<String>> k() {
        return this.r;
    }

    public final w<String> l() {
        return this.s;
    }

    public final w<String> m() {
        return this.t;
    }

    public final w<String> n() {
        return this.u;
    }

    public final w<String> o() {
        return this.v;
    }

    public final w<String> p() {
        return this.w;
    }

    public final w<String> q() {
        return this.y;
    }

    public final w<String> r() {
        return this.z;
    }

    public final w<String> s() {
        return this.A;
    }

    public final w<String> t() {
        return this.C;
    }

    public final w<List<String>> u() {
        return this.D;
    }

    public final w<String> v() {
        return this.E;
    }

    public final w<String> w() {
        return this.F;
    }

    public final w<String> x() {
        return this.G;
    }

    public final w<String> y() {
        return this.H;
    }

    public final w<String> z() {
        return this.I;
    }

    public final w<Boolean> A() {
        return this.an;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final String getAp() {
        return this.ap;
    }

    public final void a(String str) {
        j.c(str, "<set-?>");
        this.ap = str;
    }

    public final w<Boolean> C() {
        return this.ar;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final String getAs() {
        return this.as;
    }

    public final void c(String str) {
        this.as = str;
    }

    public final w<Boolean> E() {
        return this.at;
    }

    public final w<String> F() {
        return this.ax;
    }

    public final w<String> G() {
        return this.ay;
    }

    public final w<String> H() {
        return this.az;
    }

    public final w<String> I() {
        return this.aA;
    }

    public final w<String> J() {
        return this.aB;
    }

    public final w<String> K() {
        return this.aD;
    }

    public final w<String> L() {
        return this.aE;
    }

    public final w<String> M() {
        return this.aF;
    }

    public final w<String> N() {
        return this.aG;
    }

    public final w<String> O() {
        return this.aH;
    }

    public final void P() {
        String provinceName;
        String cityName;
        String fullName;
        String code;
        String provinceName2;
        String cityName2;
        String fullName2;
        String code2;
        String str = this.as;
        if (str != null && str.hashCode() == -1515427519 && str.equals("SHIPPER")) {
            w<MaaAddress> wVar = this.g;
            MaaAddress maaAddressA = wVar.a();
            int id2 = maaAddressA != null ? maaAddressA.getId() : -1;
            String strA = this.n.a();
            String str2 = strA != null ? strA : BuildConfig.FLAVOR;
            String strA2 = this.m.a();
            String str3 = strA2 != null ? strA2 : "unknown";
            String str4 = this.as;
            String str5 = str4 != null ? str4 : "SHIPPER";
            String strA3 = this.o.a();
            String str6 = strA3 != null ? strA3 : BuildConfig.FLAVOR;
            String strA4 = this.s.a();
            String str7 = strA4 != null ? strA4 : BuildConfig.FLAVOR;
            District districtA = this.p.a();
            String str8 = (districtA == null || (code2 = districtA.getCode()) == null) ? BuildConfig.FLAVOR : code2;
            District districtA2 = this.p.a();
            String str9 = (districtA2 == null || (fullName2 = districtA2.getFullName()) == null) ? BuildConfig.FLAVOR : fullName2;
            District districtA3 = this.p.a();
            String str10 = (districtA3 == null || (cityName2 = districtA3.getCityName()) == null) ? BuildConfig.FLAVOR : cityName2;
            District districtA4 = this.p.a();
            String str11 = (districtA4 == null || (provinceName2 = districtA4.getProvinceName()) == null) ? BuildConfig.FLAVOR : provinceName2;
            String strA5 = this.u.a();
            wVar.b(new MaaAddress(id2, str2, str3, str5, new AddressInfo(str6, str7, str8, str9, str10, str11, strA5 != null ? strA5 : BuildConfig.FLAVOR)));
        } else {
            w<MaaAddress> wVar2 = this.g;
            MaaAddress maaAddressA2 = wVar2.a();
            int id3 = maaAddressA2 != null ? maaAddressA2.getId() : -1;
            String strA6 = this.z.a();
            String str12 = strA6 != null ? strA6 : BuildConfig.FLAVOR;
            String strA7 = this.y.a();
            String str13 = strA7 != null ? strA7 : "unknown";
            String str14 = this.as;
            if (str14 == null) {
                str14 = "RECEIVER";
            }
            String str15 = str14;
            String strA8 = this.A.a();
            String str16 = strA8 != null ? strA8 : BuildConfig.FLAVOR;
            String strA9 = this.E.a();
            String str17 = strA9 != null ? strA9 : BuildConfig.FLAVOR;
            District districtA5 = this.B.a();
            String str18 = (districtA5 == null || (code = districtA5.getCode()) == null) ? BuildConfig.FLAVOR : code;
            District districtA6 = this.B.a();
            String str19 = (districtA6 == null || (fullName = districtA6.getFullName()) == null) ? BuildConfig.FLAVOR : fullName;
            District districtA7 = this.B.a();
            String str20 = (districtA7 == null || (cityName = districtA7.getCityName()) == null) ? BuildConfig.FLAVOR : cityName;
            District districtA8 = this.B.a();
            String str21 = (districtA8 == null || (provinceName = districtA8.getProvinceName()) == null) ? BuildConfig.FLAVOR : provinceName;
            String strA10 = this.G.a();
            wVar2.b(new MaaAddress(id3, str12, str13, str15, new AddressInfo(str16, str17, str18, str19, str20, str21, strA10 != null ? strA10 : BuildConfig.FLAVOR)));
        }
        R();
    }

    public final void Q() {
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
        String str = this.as;
        if (str != null && str.hashCode() == -1515427519 && str.equals("SHIPPER")) {
            w<MaaAddress> wVar = this.g;
            MaaShipper maaShipperA = this.e.a();
            String str2 = (maaShipperA == null || (phone2 = maaShipperA.getPhone()) == null) ? BuildConfig.FLAVOR : phone2;
            MaaShipper maaShipperA2 = this.e.a();
            String str3 = (maaShipperA2 == null || (name2 = maaShipperA2.getName()) == null) ? "unknown" : name2;
            String str4 = this.as;
            String str5 = str4 != null ? str4 : "SHIPPER";
            MaaShipper maaShipperA3 = this.e.a();
            String str6 = (maaShipperA3 == null || (address2 = maaShipperA3.getAddress()) == null) ? BuildConfig.FLAVOR : address2;
            MaaShipper maaShipperA4 = this.e.a();
            String str7 = (maaShipperA4 == null || (postcode2 = maaShipperA4.getPostcode()) == null) ? BuildConfig.FLAVOR : postcode2;
            MaaShipper maaShipperA5 = this.e.a();
            String str8 = (maaShipperA5 == null || (districtCode2 = maaShipperA5.getDistrictCode()) == null) ? BuildConfig.FLAVOR : districtCode2;
            MaaShipper maaShipperA6 = this.e.a();
            wVar.b(new MaaAddress(-1, str2, str3, str5, new AddressInfo(str6, str7, str8, BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, (maaShipperA6 == null || (geoloc2 = maaShipperA6.getGeoloc()) == null) ? BuildConfig.FLAVOR : geoloc2)));
        } else {
            w<MaaAddress> wVar2 = this.g;
            MaaRecipient maaRecipientA = this.f.a();
            String str9 = (maaRecipientA == null || (phone = maaRecipientA.getPhone()) == null) ? BuildConfig.FLAVOR : phone;
            MaaRecipient maaRecipientA2 = this.f.a();
            String str10 = (maaRecipientA2 == null || (name = maaRecipientA2.getName()) == null) ? "unknown" : name;
            String str11 = this.as;
            if (str11 == null) {
                str11 = "RECEIVER";
            }
            String str12 = str11;
            MaaRecipient maaRecipientA3 = this.f.a();
            String str13 = (maaRecipientA3 == null || (address = maaRecipientA3.getAddress()) == null) ? BuildConfig.FLAVOR : address;
            MaaRecipient maaRecipientA4 = this.f.a();
            String str14 = (maaRecipientA4 == null || (postcode = maaRecipientA4.getPostcode()) == null) ? BuildConfig.FLAVOR : postcode;
            MaaRecipient maaRecipientA5 = this.f.a();
            String str15 = (maaRecipientA5 == null || (districtCode = maaRecipientA5.getDistrictCode()) == null) ? BuildConfig.FLAVOR : districtCode;
            MaaRecipient maaRecipientA6 = this.f.a();
            wVar2.b(new MaaAddress(-1, str9, str10, str12, new AddressInfo(str13, str14, str15, BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, (maaRecipientA6 == null || (geoloc = maaRecipientA6.getGeoloc()) == null) ? BuildConfig.FLAVOR : geoloc)));
        }
        ad();
    }

    private final void ad() {
        Boolean boolA = this.am.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.am.b(true);
        new HashMap();
        MaaTaskApi maaTaskApi = this.f12671b;
        if (maaTaskApi == null) {
            j.b("taskApi");
        }
        MaaAddress maaAddressA = this.g.a();
        if (maaAddressA == null) {
            j.a();
        }
        j.a((Object) maaAddressA, "address.value!!");
        io.b.b.b bVarA = maaTaskApi.a(maaAddressA).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new e(), new f());
        j.a((Object) bVarA, "checkCoverage\n          …d(it) }\n                )");
        io.b.b.a aVar = this.f12672c;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.w$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/CommonResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<CommonResponse> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(CommonResponse commonResponse) {
            MaaAddAddressBookViewModel maaAddAddressBookViewModel = MaaAddAddressBookViewModel.this;
            j.a((Object) commonResponse, "it");
            maaAddAddressBookViewModel.a(commonResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.w$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements io.b.d.d<Throwable> {
        f() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaAddAddressBookViewModel maaAddAddressBookViewModel = MaaAddAddressBookViewModel.this;
            j.a((Object) th, "it");
            maaAddAddressBookViewModel.a(th);
        }
    }

    public final void a(CommonResponse commonResponse) {
        j.c(commonResponse, "response");
        if (j.a((Object) commonResponse.getInfo(), (Object) "OK")) {
            this.ar.b(true);
        }
        this.am.b(false);
    }

    public final void a(Throwable th) {
        j.c(th, "e");
        String strA = n.a(th);
        w<String> wVar = this.k;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.am.b(false);
    }

    public final void R() {
        Boolean boolA = this.am.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.am.b(true);
        HashMap map = new HashMap();
        MaaTaskApi maaTaskApi = this.f12671b;
        if (maaTaskApi == null) {
            j.b("taskApi");
        }
        MaaAddress maaAddressA = this.g.a();
        if (maaAddressA == null) {
            j.a();
        }
        j.a((Object) maaAddressA, "address.value!!");
        io.b.b.b bVarA = maaTaskApi.a(maaAddressA, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new g(), new h());
        j.a((Object) bVarA, "order\n                .o…pdateAddressFailed(it) })");
        io.b.b.a aVar = this.f12672c;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.w$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/CommonResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements io.b.d.d<CommonResponse> {
        g() {
        }

        @Override // io.b.d.d
        public final void a(CommonResponse commonResponse) {
            MaaAddAddressBookViewModel maaAddAddressBookViewModel = MaaAddAddressBookViewModel.this;
            j.a((Object) commonResponse, "it");
            maaAddAddressBookViewModel.b(commonResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.w$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements io.b.d.d<Throwable> {
        h() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaAddAddressBookViewModel maaAddAddressBookViewModel = MaaAddAddressBookViewModel.this;
            j.a((Object) th, "it");
            maaAddAddressBookViewModel.b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(CommonResponse commonResponse) {
        this.at.b(true);
        this.am.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Throwable th) {
        this.at.b(true);
        this.am.b(false);
    }

    public final void S() {
        String agentShopDistrict;
        Boolean boolA = this.am.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.am.b(true);
        this.h.b((MaaTariff) null);
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12670a;
        if (maaDropoffApi == null) {
            j.b("orderApi");
        }
        MaaUser maaUserA = this.aR.a();
        if (maaUserA == null || (agentShopDistrict = maaUserA.getAgentShopDistrict()) == null) {
            agentShopDistrict = BuildConfig.FLAVOR;
        }
        District districtA = this.B.a();
        io.b.b.b bVarA = maaDropoffApi.a(agentShopDistrict, String.valueOf(districtA != null ? districtA.getCode() : null), "1", null, null, null, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
        j.a((Object) bVarA, "checkCoverage\n          …d(it) }\n                )");
        io.b.b.a aVar = this.f12672c;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.w$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaTariffResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements io.b.d.d<MaaTariffResponseBody> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(MaaTariffResponseBody maaTariffResponseBody) {
            MaaAddAddressBookViewModel maaAddAddressBookViewModel = MaaAddAddressBookViewModel.this;
            j.a((Object) maaTariffResponseBody, "it");
            maaAddAddressBookViewModel.a(maaTariffResponseBody, "RECEIVER");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.w$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaAddAddressBookViewModel maaAddAddressBookViewModel = MaaAddAddressBookViewModel.this;
            j.a((Object) th, "it");
            maaAddAddressBookViewModel.c(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaTariffResponseBody maaTariffResponseBody, String str) {
        if (j.a((Object) maaTariffResponseBody.getInfo(), (Object) "OK") && maaTariffResponseBody.getContent().isEmpty()) {
            this.k.b("Zona diluar jangkauan Anteraja");
            if (str.hashCode() == -1515427519 && str.equals("SHIPPER")) {
                this.q.b((String) null);
                this.s.b((String) null);
            } else {
                this.C.b((String) null);
                this.E.b((String) null);
            }
            this.an.b(false);
        } else {
            this.an.b(true);
        }
        this.am.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.k;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.am.b(false);
    }

    public final void T() {
        String agentShopDistrict;
        Boolean boolA = this.am.a();
        if (boolA == null) {
            j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.am.b(true);
        this.h.b((MaaTariff) null);
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12670a;
        if (maaDropoffApi == null) {
            j.b("orderApi");
        }
        MaaUser maaUserA = this.aR.a();
        if (maaUserA == null || (agentShopDistrict = maaUserA.getAgentShopDistrict()) == null) {
            agentShopDistrict = BuildConfig.FLAVOR;
        }
        District districtA = this.p.a();
        io.b.b.b bVarA = maaDropoffApi.a(agentShopDistrict, String.valueOf(districtA != null ? districtA.getCode() : null), "1", null, null, null, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new c(), new d());
        j.a((Object) bVarA, "checkCoverage\n          …d(it) }\n                )");
        io.b.b.a aVar = this.f12672c;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.w$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaTariffResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<MaaTariffResponseBody> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(MaaTariffResponseBody maaTariffResponseBody) {
            MaaAddAddressBookViewModel maaAddAddressBookViewModel = MaaAddAddressBookViewModel.this;
            j.a((Object) maaTariffResponseBody, "it");
            maaAddAddressBookViewModel.a(maaTariffResponseBody, "SHIPPER");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.w$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<Throwable> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaAddAddressBookViewModel maaAddAddressBookViewModel = MaaAddAddressBookViewModel.this;
            j.a((Object) th, "it");
            maaAddAddressBookViewModel.c(th);
        }
    }

    public final boolean U() {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        this.ax.b((String) null);
        this.ay.b((String) null);
        this.az.b((String) null);
        this.aA.b((String) null);
        this.aB.b((String) null);
        String strA = this.m.a();
        if (strA != null) {
            Objects.requireNonNull(strA, "null cannot be cast to non-null type kotlin.CharSequence");
            string = kotlin.text.n.b((CharSequence) strA).toString();
        } else {
            string = null;
        }
        String str = string;
        if (str == null || str.length() == 0) {
            this.ax.b(CommonLib.f16471b.a().getString(b.l.ai));
            return false;
        }
        String strA2 = this.n.a();
        if (strA2 != null) {
            Objects.requireNonNull(strA2, "null cannot be cast to non-null type kotlin.CharSequence");
            string2 = kotlin.text.n.b((CharSequence) strA2).toString();
        } else {
            string2 = null;
        }
        String str2 = string2;
        if (str2 == null || str2.length() == 0) {
            this.ay.b(CommonLib.f16471b.a().getString(b.l.aj));
            return false;
        }
        StringUtils stringUtils = StringUtils.f16651a;
        String strA3 = this.n.a();
        if (strA3 == null) {
            j.a();
        }
        j.a((Object) strA3, "shipperPhone.value!!");
        if (!stringUtils.g(strA3)) {
            this.ay.b(CommonLib.f16471b.a().getString(b.l.X));
            return false;
        }
        String strA4 = this.o.a();
        if (strA4 != null) {
            Objects.requireNonNull(strA4, "null cannot be cast to non-null type kotlin.CharSequence");
            string3 = kotlin.text.n.b((CharSequence) strA4).toString();
        } else {
            string3 = null;
        }
        String str3 = string3;
        if (str3 == null || str3.length() == 0) {
            this.az.b(CommonLib.f16471b.a().getString(b.l.af));
            return false;
        }
        String strA5 = this.q.a();
        if (strA5 != null) {
            Objects.requireNonNull(strA5, "null cannot be cast to non-null type kotlin.CharSequence");
            string4 = kotlin.text.n.b((CharSequence) strA5).toString();
        } else {
            string4 = null;
        }
        String str4 = string4;
        if (str4 == null || str4.length() == 0) {
            this.aA.b(CommonLib.f16471b.a().getString(b.l.ag));
            return false;
        }
        String strA6 = this.s.a();
        if (strA6 != null) {
            Objects.requireNonNull(strA6, "null cannot be cast to non-null type kotlin.CharSequence");
            string5 = kotlin.text.n.b((CharSequence) strA6).toString();
        } else {
            string5 = null;
        }
        String str5 = string5;
        if (str5 == null || str5.length() == 0) {
            this.aB.b(CommonLib.f16471b.a().getString(b.l.ak));
            return false;
        }
        MaaUser maaUserA = this.aR.a();
        if (kotlin.text.n.a(maaUserA != null ? maaUserA.getFlightCodeEnabled() : null, "true", false, 2, (Object) null)) {
            return ae();
        }
        return true;
    }

    private final boolean ae() {
        String string = null;
        this.aC.b((String) null);
        String strA = this.x.a();
        if (strA != null) {
            Objects.requireNonNull(strA, "null cannot be cast to non-null type kotlin.CharSequence");
            string = kotlin.text.n.b((CharSequence) strA).toString();
        }
        String str = string;
        if (!(str == null || str.length() == 0)) {
            return true;
        }
        this.aC.b(CommonLib.f16471b.a().getString(b.l.ah));
        return false;
    }

    public final boolean V() {
        String string;
        String string2;
        String string3;
        String string4;
        String string5 = null;
        this.aD.b((String) null);
        this.aE.b((String) null);
        this.aF.b((String) null);
        this.aG.b((String) null);
        this.aH.b((String) null);
        this.k.b((String) null);
        String strA = this.y.a();
        if (strA != null) {
            Objects.requireNonNull(strA, "null cannot be cast to non-null type kotlin.CharSequence");
            string = kotlin.text.n.b((CharSequence) strA).toString();
        } else {
            string = null;
        }
        String str = string;
        if (str == null || str.length() == 0) {
            this.aD.b(CommonLib.f16471b.a().getString(b.l.ab));
            return false;
        }
        String strA2 = this.z.a();
        if (strA2 != null) {
            Objects.requireNonNull(strA2, "null cannot be cast to non-null type kotlin.CharSequence");
            string2 = kotlin.text.n.b((CharSequence) strA2).toString();
        } else {
            string2 = null;
        }
        String str2 = string2;
        if (str2 == null || str2.length() == 0) {
            this.aE.b(CommonLib.f16471b.a().getString(b.l.ac));
            return false;
        }
        StringUtils stringUtils = StringUtils.f16651a;
        String strA3 = this.z.a();
        if (strA3 == null) {
            j.a();
        }
        j.a((Object) strA3, "recPhone.value!!");
        if (!stringUtils.g(strA3)) {
            this.aE.b(CommonLib.f16471b.a().getString(b.l.X));
            return false;
        }
        String strA4 = this.A.a();
        if (strA4 != null) {
            Objects.requireNonNull(strA4, "null cannot be cast to non-null type kotlin.CharSequence");
            string3 = kotlin.text.n.b((CharSequence) strA4).toString();
        } else {
            string3 = null;
        }
        String str3 = string3;
        if (str3 == null || str3.length() == 0) {
            this.aF.b(CommonLib.f16471b.a().getString(b.l.Z));
            return false;
        }
        String strA5 = this.C.a();
        if (strA5 != null) {
            Objects.requireNonNull(strA5, "null cannot be cast to non-null type kotlin.CharSequence");
            string4 = kotlin.text.n.b((CharSequence) strA5).toString();
        } else {
            string4 = null;
        }
        String str4 = string4;
        if (str4 == null || str4.length() == 0) {
            this.aG.b(CommonLib.f16471b.a().getString(b.l.aa));
            return false;
        }
        String strA6 = this.E.a();
        if (strA6 != null) {
            Objects.requireNonNull(strA6, "null cannot be cast to non-null type kotlin.CharSequence");
            string5 = kotlin.text.n.b((CharSequence) strA6).toString();
        }
        String str5 = string5;
        if (!(str5 == null || str5.length() == 0)) {
            return true;
        }
        this.aH.b(CommonLib.f16471b.a().getString(b.l.ad));
        return false;
    }

    @Override // androidx.lifecycle.ae
    protected void T_() {
        super.T_();
        io.b.b.a aVar = this.f12672c;
        if (aVar != null) {
            aVar.c();
        }
    }

    public final void W() {
        w<MaaShipper> wVar = this.e;
        String strValueOf = String.valueOf(this.m.a());
        Objects.requireNonNull(strValueOf, "null cannot be cast to non-null type kotlin.CharSequence");
        String string = kotlin.text.n.b((CharSequence) strValueOf).toString();
        String strF = StringUtils.f16651a.f(String.valueOf(this.n.a()));
        String strValueOf2 = String.valueOf(this.o.a());
        Objects.requireNonNull(strValueOf2, "null cannot be cast to non-null type kotlin.CharSequence");
        String string2 = kotlin.text.n.b((CharSequence) strValueOf2).toString();
        District districtA = this.p.a();
        if (districtA == null) {
            j.a();
        }
        String code = districtA.getCode();
        String strValueOf3 = String.valueOf(this.s.a());
        String strA = this.u.a();
        wVar.b(new MaaShipper(string, strF, string2, code, strValueOf3, strA == null || strA.length() == 0 ? null : this.u.a()));
    }

    public final void a(MaaAddress maaAddress) {
        j.c(maaAddress, "mShipper");
        w<MaaShipper> wVar = this.e;
        String name = maaAddress.getName();
        String phone = maaAddress.getPhone();
        String address = maaAddress.getAddressInfo().getAddress();
        String districtCode = maaAddress.getAddressInfo().getDistrictCode();
        String postcode = maaAddress.getAddressInfo().getPostcode();
        String geoloc = maaAddress.getAddressInfo().getGeoloc();
        if (geoloc == null) {
            geoloc = BuildConfig.FLAVOR;
        }
        wVar.b(new MaaShipper(name, phone, address, districtCode, postcode, geoloc));
        X();
    }

    public final void X() {
        String postalCode;
        w<String> wVar = this.m;
        MaaShipper maaShipperA = this.e.a();
        List<String> listA = null;
        wVar.b(maaShipperA != null ? maaShipperA.getName() : null);
        w<String> wVar2 = this.n;
        MaaShipper maaShipperA2 = this.e.a();
        wVar2.b(maaShipperA2 != null ? maaShipperA2.getPhone() : null);
        w<String> wVar3 = this.o;
        MaaShipper maaShipperA3 = this.e.a();
        wVar3.b(maaShipperA3 != null ? maaShipperA3.getAddress() : null);
        MaaShipper maaShipperA4 = this.e.a();
        if (maaShipperA4 != null) {
            District districtA = MaaDistrictRepository.f16679a.a(CommonLib.f16471b.a()).b(maaShipperA4.getDistrictCode()).a();
            this.p.b(districtA);
            this.q.b(districtA != null ? districtA.getFullName() : null);
            w<List<String>> wVar4 = this.r;
            if (districtA != null && (postalCode = districtA.getPostalCode()) != null) {
                listA = kotlin.text.n.a((CharSequence) postalCode, new char[]{','}, false, 0, 6, (Object) null);
            }
            wVar4.b(listA);
            this.s.b(maaShipperA4.getPostcode());
            w<String> wVar5 = this.u;
            String geoloc = maaShipperA4.getGeoloc();
            if (geoloc == null) {
                geoloc = "-";
            }
            wVar5.b(geoloc);
        }
    }

    public final void b(MaaAddress maaAddress) {
        j.c(maaAddress, "mRec");
        w<MaaRecipient> wVar = this.f;
        String name = maaAddress.getName();
        String phone = maaAddress.getPhone();
        String address = maaAddress.getAddressInfo().getAddress();
        String districtCode = maaAddress.getAddressInfo().getDistrictCode();
        String postcode = maaAddress.getAddressInfo().getPostcode();
        String geoloc = maaAddress.getAddressInfo().getGeoloc();
        if (geoloc == null) {
            geoloc = BuildConfig.FLAVOR;
        }
        wVar.b(new MaaRecipient(name, phone, address, districtCode, postcode, geoloc));
        Y();
    }

    public final void Y() {
        String postalCode;
        w<String> wVar = this.y;
        MaaRecipient maaRecipientA = this.f.a();
        List<String> listA = null;
        wVar.b(maaRecipientA != null ? maaRecipientA.getName() : null);
        w<String> wVar2 = this.z;
        MaaRecipient maaRecipientA2 = this.f.a();
        wVar2.b(maaRecipientA2 != null ? maaRecipientA2.getPhone() : null);
        w<String> wVar3 = this.A;
        MaaRecipient maaRecipientA3 = this.f.a();
        wVar3.b(maaRecipientA3 != null ? maaRecipientA3.getAddress() : null);
        MaaRecipient maaRecipientA4 = this.f.a();
        if (maaRecipientA4 != null) {
            District districtA = MaaDistrictRepository.f16679a.a(CommonLib.f16471b.a()).b(maaRecipientA4.getDistrictCode()).a();
            this.B.b(districtA);
            this.C.b(districtA != null ? districtA.getFullName() : null);
            w<List<String>> wVar4 = this.D;
            if (districtA != null && (postalCode = districtA.getPostalCode()) != null) {
                listA = kotlin.text.n.a((CharSequence) postalCode, new char[]{','}, false, 0, 6, (Object) null);
            }
            wVar4.b(listA);
            this.E.b(maaRecipientA4.getPostcode());
            w<String> wVar5 = this.G;
            String geoloc = maaRecipientA4.getGeoloc();
            if (geoloc == null) {
                geoloc = "-";
            }
            wVar5.b(geoloc);
        }
    }

    public final void a(District district) {
        j.c(district, "district");
        this.p.b(district);
    }

    public final void d(String str) {
        j.c(str, "name");
        this.q.b(str);
    }

    public final void a(List<String> list) {
        this.r.b(list);
    }

    public final void e(String str) {
        j.c(str, "address");
        this.t.b(str);
    }

    public final void f(String str) {
        j.c(str, "string");
        this.u.b(str);
        Object[] array = kotlin.text.n.b((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null).toArray(new String[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        String[] strArr = (String[]) array;
        this.v.b(strArr[0]);
        this.w.b(strArr[1]);
    }

    public final String Z() {
        return this.u.a();
    }

    public final void aa() {
        w<MaaRecipient> wVar = this.f;
        String strValueOf = String.valueOf(this.y.a());
        Objects.requireNonNull(strValueOf, "null cannot be cast to non-null type kotlin.CharSequence");
        String string = kotlin.text.n.b((CharSequence) strValueOf).toString();
        String strF = StringUtils.f16651a.f(String.valueOf(this.z.a()));
        String strValueOf2 = String.valueOf(this.A.a());
        Objects.requireNonNull(strValueOf2, "null cannot be cast to non-null type kotlin.CharSequence");
        String string2 = kotlin.text.n.b((CharSequence) strValueOf2).toString();
        District districtA = this.B.a();
        if (districtA == null) {
            j.a();
        }
        String code = districtA.getCode();
        String strValueOf3 = String.valueOf(this.E.a());
        String strA = this.G.a();
        wVar.b(new MaaRecipient(string, strF, string2, code, strValueOf3, strA == null || strA.length() == 0 ? null : this.G.a()));
    }

    public final void b(District district) {
        j.c(district, "district");
        this.B.b(district);
    }

    public final void g(String str) {
        j.c(str, "name");
        this.C.b(str);
    }

    public final void b(List<String> list) {
        this.D.b(list);
    }

    public final void h(String str) {
        j.c(str, "address");
        this.F.b(str);
    }

    public final void i(String str) {
        j.c(str, "string");
        this.G.b(str);
    }

    public final String ab() {
        return this.G.a();
    }

    public final void ac() {
        if (j.a((Object) this.aT, (Object) "DISABLED")) {
            this.au.b(8);
        } else {
            this.au.b(0);
        }
        if (!j.a((Object) this.aU, (Object) "true")) {
            this.av.b(8);
        } else {
            this.av.b(0);
        }
        if (!j.a((Object) this.aV, (Object) "true")) {
            this.aw.b(8);
        } else {
            this.aw.b(0);
        }
    }
}
