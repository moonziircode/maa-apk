package id.anteraja.maa.agent.viewmodel;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.LabelResponse;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.MaaPayment;
import id.anteraja.maa.agent.model.MaaTariff;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.model.SenderRecipient;
import id.anteraja.maa.agent.model.request.MaaCreateTaskRequestBody;
import id.anteraja.maa.agent.model.request.MaaSendEmailRequestBody;
import id.anteraja.maa.agent.model.response.MaaCreateTaskResponseBody;
import id.anteraja.maa.agent.model.response.MaaGetLabelResponseBody;
import id.anteraja.maa.agent.model.response.MaaSendEmailResponseBody;
import id.anteraja.maa.agent.model.response.MaaTariffResponseBody;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.agent.printer.utils.MaaTemplateManager;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.db.service.model.District;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaDistrictRepository;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import id.anteraja.printer.MaaPrinterManager;
import id.anteraja.printer.OnPrintingListener;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.au, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010µ\u0001\u001a\u00030¶\u00012\b\u0010·\u0001\u001a\u00030¸\u0001J\b\u0010¹\u0001\u001a\u00030¶\u0001J\u0013\u0010º\u0001\u001a\u00030¶\u00012\u0007\u0010»\u0001\u001a\u00020^H\u0002J\u0013\u0010¼\u0001\u001a\u00030¶\u00012\u0007\u0010»\u0001\u001a\u00020^H\u0002J\u0013\u0010½\u0001\u001a\u00030¶\u00012\u0007\u0010»\u0001\u001a\u00020^H\u0002J\b\u0010¾\u0001\u001a\u00030¶\u0001J\b\u0010¿\u0001\u001a\u00030¶\u0001J\b\u0010À\u0001\u001a\u00030¶\u0001J\u0006\u0010T\u001a\u00020SJ\u0007\u0010Á\u0001\u001a\u00020^J\u0007\u0010¥\u0001\u001a\u00020^J\u0007\u0010Â\u0001\u001a\u00020\nJ\u0007\u0010Ã\u0001\u001a\u00020\nJ\u0007\u0010Ä\u0001\u001a\u00020\nJ\u000f\u0010Å\u0001\u001a\u00020\n2\u0006\u0010M\u001a\u00020NJ\u0007\u0010Æ\u0001\u001a\u00020\nJ\"\u0010Ç\u0001\u001a\u00020\n2\u0007\u0010È\u0001\u001a\u00020\u00052\u0007\u0010É\u0001\u001a\u00020\u00052\u0007\u0010Ê\u0001\u001a\u00020\u0005J\u0007\u0010Ë\u0001\u001a\u00020\nJ\u0013\u0010Ì\u0001\u001a\u00020\n2\n\u0010Í\u0001\u001a\u0005\u0018\u00010Î\u0001J\u0007\u0010Ï\u0001\u001a\u00020\nJ\n\u0010Ð\u0001\u001a\u00030¶\u0001H\u0014J\u0012\u0010Ñ\u0001\u001a\u00030¶\u00012\b\u0010Ò\u0001\u001a\u00030Ó\u0001J\u0012\u0010Ô\u0001\u001a\u00030¶\u00012\b\u0010Õ\u0001\u001a\u00030Ö\u0001J\u0014\u0010×\u0001\u001a\u00030¶\u00012\b\u0010Ò\u0001\u001a\u00030Ó\u0001H\u0002J\u0014\u0010Ø\u0001\u001a\u00030¶\u00012\b\u0010Õ\u0001\u001a\u00030Ù\u0001H\u0002J\u0014\u0010Ú\u0001\u001a\u00030¶\u00012\b\u0010Ò\u0001\u001a\u00030Ó\u0001H\u0002J\u0014\u0010Û\u0001\u001a\u00030¶\u00012\b\u0010Õ\u0001\u001a\u00030Ü\u0001H\u0002J\u0014\u0010Ý\u0001\u001a\u00030¶\u00012\b\u0010Þ\u0001\u001a\u00030Ó\u0001H\u0002J\u0014\u0010ß\u0001\u001a\u00030¶\u00012\b\u0010Õ\u0001\u001a\u00030à\u0001H\u0002J\u0014\u0010á\u0001\u001a\u00030¶\u00012\b\u0010Ò\u0001\u001a\u00030Ó\u0001H\u0002J\u0014\u0010â\u0001\u001a\u00030¶\u00012\b\u0010Õ\u0001\u001a\u00030Ü\u0001H\u0002J\u0014\u0010ã\u0001\u001a\u00030¶\u00012\b\u0010Ò\u0001\u001a\u00030Ó\u0001H\u0002J\u0014\u0010ä\u0001\u001a\u00030¶\u00012\b\u0010Õ\u0001\u001a\u00030å\u0001H\u0002J\u0014\u0010æ\u0001\u001a\u00030¶\u00012\b\u0010Ò\u0001\u001a\u00030Ó\u0001H\u0002J\u0014\u0010ç\u0001\u001a\u00030¶\u00012\b\u0010Õ\u0001\u001a\u00030å\u0001H\u0002J\n\u0010è\u0001\u001a\u00030¶\u0001H\u0002J\b\u0010é\u0001\u001a\u00030¶\u0001J\u001a\u0010é\u0001\u001a\u00030¶\u00012\u0007\u0010ê\u0001\u001a\u00020\n2\u0007\u0010ë\u0001\u001a\u00020\nJ\b\u0010ì\u0001\u001a\u00030¶\u0001J\b\u0010í\u0001\u001a\u00030¶\u0001J\u0011\u0010î\u0001\u001a\u00030¶\u00012\u0007\u0010ï\u0001\u001a\u00020\u0005J\u0010\u0010ð\u0001\u001a\u00030¶\u00012\u0006\u0010]\u001a\u00020^J\u0012\u0010ñ\u0001\u001a\u00030¶\u00012\b\u0010ò\u0001\u001a\u00030ó\u0001J\u0017\u0010ô\u0001\u001a\u00030¶\u00012\r\u0010õ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050sJ\u001a\u0010ö\u0001\u001a\u00030¶\u00012\u0007\u0010÷\u0001\u001a\u00020\n2\u0007\u0010ø\u0001\u001a\u00020\nJ\n\u0010ù\u0001\u001a\u00030¶\u0001H\u0002J\u0013\u0010ù\u0001\u001a\u00030¶\u00012\u0007\u0010ú\u0001\u001a\u00020\"H\u0002J\u0011\u0010û\u0001\u001a\u00030¶\u00012\u0007\u0010ú\u0001\u001a\u00020\"J\u0010\u0010ü\u0001\u001a\u00030¶\u00012\u0006\u0010]\u001a\u00020^J\u0010\u0010ý\u0001\u001a\u00030¶\u00012\u0006\u0010]\u001a\u00020^J\u0010\u0010þ\u0001\u001a\u00030¶\u00012\u0006\u0010]\u001a\u00020^J\b\u0010ÿ\u0001\u001a\u00030¶\u0001J\b\u0010\u0080\u0002\u001a\u00030¶\u0001J\n\u0010\u0081\u0002\u001a\u00030¶\u0001H\u0002J\b\u0010\u0082\u0002\u001a\u00030¶\u0001J\b\u0010\u0083\u0002\u001a\u00030¶\u0001J\b\u0010\u0084\u0002\u001a\u00030¶\u0001J\b\u0010\u0085\u0002\u001a\u00030¶\u0001J\u001a\u0010\u0086\u0002\u001a\u00030¶\u00012\u0007\u0010\u0087\u0002\u001a\u00020x2\u0007\u0010\u0088\u0002\u001a\u00020xR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R'\u0010\u001c\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0007R\u001a\u0010!\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0019\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0007R\u0019\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0007R\u0019\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0007R\u0019\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0007R\u0019\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u0007R\u0019\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0007R\u0019\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0007R\u0019\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u0007R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u0007R\u0017\u00109\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\u0007R\u0017\u0010;\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\u0007R\u0019\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\u0007R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010\u0007R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010\u0007R\u000e\u0010C\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u0007R\u0017\u0010F\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\u0007R\u000e\u0010H\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010I\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0017\u0010K\u001a\b\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010\u0007R\u0017\u0010L\u001a\b\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u0010\u0007R\u0017\u0010M\u001a\b\u0012\u0004\u0012\u00020N0\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\u0007R\u0017\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010\u0007R\u0017\u0010R\u001a\b\u0012\u0004\u0012\u00020S0\u0004¢\u0006\b\n\u0000\u001a\u0004\bT\u0010\u0007R\u0017\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\bV\u0010\u0007R\u001c\u0010W\u001a\u0004\u0018\u00010XX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u0017\u0010]\u001a\b\u0012\u0004\u0012\u00020^0\u0004¢\u0006\b\n\u0000\u001a\u0004\b_\u0010\u0007R\u0017\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\ba\u0010\u0007R\u0017\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\bc\u0010\u0007R\u0017\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\be\u0010\u0007R\u001e\u0010f\u001a\u00020g8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u0017\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\bm\u0010\u0007R\u0017\u0010n\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\b\n\u0000\u001a\u0004\bo\u0010\u0007R\u0017\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\bq\u0010\u0007R\u001d\u0010r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050s0\u0004¢\u0006\b\n\u0000\u001a\u0004\bt\u0010\u0007R\u0017\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\bv\u0010\u0007R\u0017\u0010w\u001a\b\u0012\u0004\u0012\u00020x0\u0004¢\u0006\b\n\u0000\u001a\u0004\by\u0010\u0007R\u0017\u0010z\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b{\u0010\u0007R \u0010|\u001a\u00020}8\u0006@\u0006X\u0087.¢\u0006\u0010\n\u0000\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0019\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0083\u0001\u0010\u0007R\u0019\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0085\u0001\u0010\u0007R\u0019\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0087\u0001\u0010\u0007R\u001a\u0010\u0088\u0001\u001a\t\u0012\u0005\u0012\u00030\u0089\u00010\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u008a\u0001\u0010\u0007R\u0019\u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u008c\u0001\u0010\u0007R\u0010\u0010\u008d\u0001\u001a\u00030\u008e\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u008f\u0001\u001a\u00030\u0090\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0091\u0001\u001a\u00030\u008e\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0019\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0093\u0001\u0010\u0007R\u0019\u0010\u0094\u0001\u001a\b\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0095\u0001\u0010\u0007R\u0019\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0097\u0001\u0010\u0007R\u0019\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0099\u0001\u0010\u0007R\u0019\u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u009b\u0001\u0010\u0007R\u0019\u0010\u009c\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u009d\u0001\u0010\u0007R\u0019\u0010\u009e\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u009f\u0001\u0010\u0007R\u0019\u0010 \u0001\u001a\b\u0012\u0004\u0012\u00020\"0\u0004¢\u0006\t\n\u0000\u001a\u0005\b¡\u0001\u0010\u0007R\u0012\u0010¢\u0001\u001a\u0005\u0018\u00010£\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u0010¤\u0001\u001a\b\u0012\u0004\u0012\u00020^0\u0004¢\u0006\t\n\u0000\u001a\u0005\b¥\u0001\u0010\u0007R\u0019\u0010¦\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n\u0000\u001a\u0005\b§\u0001\u0010\u0007R\u0019\u0010¨\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n\u0000\u001a\u0005\b©\u0001\u0010\u0007R\u0019\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\t\n\u0000\u001a\u0005\b«\u0001\u0010\u0007R\u0017\u0010¬\u0001\u001a\n\u0012\u0005\u0012\u00030®\u00010\u00ad\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n\u0000\u001a\u0005\b°\u0001\u0010\u0007R\u0019\u0010±\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n\u0000\u001a\u0005\b²\u0001\u0010\u0007R\u0019\u0010³\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\t\n\u0000\u001a\u0005\b´\u0001\u0010\u0007¨\u0006\u0089\u0002"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaDropoffViewAndEditViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "address", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getAddress", "()Landroidx/lifecycle/MutableLiveData;", "agentStaffId", "awbSelected", BuildConfig.FLAVOR, "getAwbSelected", "basePrice", "getBasePrice", "bookingId", "getBookingId", "canUpdate", "getCanUpdate", "createdDate", "getCreatedDate", "dimension", "getDimension", "disposable", "Lio/reactivex/disposables/Disposable;", "districtCode", "getDistrictCode", "districtName", "getDistrictName", "durationList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTariff;", "Lkotlin/collections/ArrayList;", "getDurationList", "emailView", BuildConfig.FLAVOR, "getEmailView", "()I", "setEmailView", "(I)V", "errAddress", "getErrAddress", "errDistrictName", "getErrDistrictName", "errHeight", "getErrHeight", "errLength", "getErrLength", "errPostcode", "getErrPostcode", "errProductDesc", "getErrProductDesc", "errWeight", "getErrWeight", "errWidth", "getErrWidth", "errorMessage", "getErrorMessage", "failedMsg", "getFailedMsg", "flightNumVisibility", "getFlightNumVisibility", "flightNumber", "getFlightNumber", "fragile", "getFragile", "height", "getHeight", "insuranceMode", "insuranceUi", "getInsuranceUi", "insuranceVisibility", "getInsuranceVisibility", "isFlightNumEnable", "isPackagingEnable", "()Ljava/lang/String;", "isProgressRunning", "isSuccess", "item", "Lid/anteraja/maa/agent/model/MaaDropoffItem;", "getItem", "itemValue", "getItemValue", "labelResponse", "Lid/anteraja/maa/agent/model/LabelResponse;", "getLabelResponse", "length", "getLength", "mPlatformInfo", "Lid/anteraja/maa/agent/model/response/PlatformInfo;", "getMPlatformInfo", "()Lid/anteraja/maa/agent/model/response/PlatformInfo;", "setMPlatformInfo", "(Lid/anteraja/maa/agent/model/response/PlatformInfo;)V", "mTask", "Lid/anteraja/maa/agent/model/MaaTask;", "getMTask", "mWeightCharge", "getMWeightCharge", "mWeightVol", "getMWeightVol", "notes", "getNotes", "orderApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "getOrderApi", "()Lid/anteraja/maa/agent/network/MaaDropoffApi;", "setOrderApi", "(Lid/anteraja/maa/agent/network/MaaDropoffApi;)V", "packagingUi", "getPackagingUi", "packagingVisibility", "getPackagingVisibility", "phone", "getPhone", "postCodeList", BuildConfig.FLAVOR, "getPostCodeList", "postcode", "getPostcode", "price", BuildConfig.FLAVOR, "getPrice", "priceText", "getPriceText", "printerManager", "Lid/anteraja/printer/MaaPrinterManager;", "getPrinterManager", "()Lid/anteraja/printer/MaaPrinterManager;", "setPrinterManager", "(Lid/anteraja/printer/MaaPrinterManager;)V", "productCode", "getProductCode", "productDesc", "getProductDesc", "promo", "getPromo", "recipient", "Lid/anteraja/maa/agent/model/SenderRecipient;", "getRecipient", "recipientVisibility", "getRecipientVisibility", "requestBodyEdit", "Lid/anteraja/maa/agent/model/request/MaaCreateTaskRequestBody;", "requestBodyEditBiza", "Lid/anteraja/maa/agent/model/request/MaaCreateBizaTaskReqBody;", "requestBodyToped", "resiSelected", "getResiSelected", "sendEmailSuccess", "getSendEmailSuccess", "service", "getService", "shipperAddress", "getShipperAddress", "shipperEmail", "getShipperEmail", "shipperName", "getShipperName", "shipperPhone", "getShipperPhone", "shipperVisibility", "getShipperVisibility", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "taskToped", "getTaskToped", "tempWeight", "getTempWeight", "totalPrice", "getTotalPrice", "useInsurance", "getUseInsurance", "userRepo", "Landroidx/lifecycle/LiveData;", "Lid/anteraja/maa/db/service/model/MaaUser;", "weight", "getWeight", "weightWithUnit", "getWeightWithUnit", "width", "getWidth", "addOnPrintingListener", BuildConfig.FLAVOR, "listener", "Lid/anteraja/printer/OnPrintingListener;", "clearDimension", "convertTaskToRequestEdit", "task", "convertTaskToRequestEditBiza", "convertTaskToRequestToped", "disableUpdate", "getClientInfo", "getLabel", "getTask", "isDataValid", "isDataValidEdit", "isDataValidToped", "isDimensiNull", "isDimensionValid", "isNumberValid", "l", "w", "h", "isPrinterConnected", "isValidEmail", "target", BuildConfig.FLAVOR, "isWeightValid", "onCleared", "onGetClientInfoFailed", "e", BuildConfig.FLAVOR, "onGetClientInfoSuccess", "response", "Lid/anteraja/maa/agent/model/response/BizaClientInfoResponseBody;", "onGetLabelFailed", "onGetLabelSuccess", "Lid/anteraja/maa/agent/model/response/MaaGetLabelResponseBody;", "onPopulateTariffFailed", "onPopulateTariffSuccess", "Lid/anteraja/maa/agent/model/response/MaaTariffResponseBody;", "onSendEmailFailed", "t", "onSendEmailSuccess", "Lid/anteraja/maa/agent/model/response/MaaSendEmailResponseBody;", "onUpdateRatesFailed", "onUpdateRatesSuccess", "onUpdateTaskEditFailed", "onUpdateTaskEditSuccess", "Lid/anteraja/maa/agent/model/response/MaaCreateTaskResponseBody;", "onUpdateTopedFailed", "onUpdateTopedSuccess", "populateTariff", "print", "printAwb", "printResi", "removeOnPrintingListener", "resetPrintSelection", "sendEmail", "email", "setAdditionalInfo", "setDistrict", "district", "Lid/anteraja/maa/db/service/model/MaaDistrict;", "setPostCodeList", "list", "setPrintSelection", "awbChecked", "resiChecked", "setProductDesc", "index", "setProductDescWithIndex", "setTask", "setTaskEdit", "setTaskToped", "setupVisibility", "setupVisibilityBiza", "showServiceUnavailable", "updateRates", "updateRatesToped", "updateTaskBiza", "updateTaskEdit", "updateWeight", "weightCharge", "weightVol", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDropoffViewAndEditViewModel extends MaaAgentViewModel {
    private final w<Integer> C;
    private final w<String> D;
    private final w<String> E;
    private final w<String> F;
    private final w<String> G;
    private final w<String> H;
    private final w<String> I;
    private final w<String> J;
    private final w<String> K;
    private final w<String> L;
    private final w<String> M;
    private final w<Boolean> N;
    private final w<String> O;
    private final w<ArrayList<MaaTariff>> P;
    private final w<String> Q;
    private final w<String> R;
    private final w<String> S;
    private final w<String> T;
    private final w<String> U;
    private final w<String> V;
    private final w<Boolean> W;
    private final w<String> X;
    private final w<Integer> Y;
    private final w<Integer> Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaDropoffApi f12179a;
    private final w<Integer> aa;
    private int ab;
    private final w<String> ac;
    private final w<String> ad;
    private final w<String> ae;
    private final w<String> af;
    private final w<String> ag;
    private final w<String> ah;
    private final w<Double> ai;
    private final w<MaaTask> aj;
    private final w<LabelResponse> ak;
    private final w<Boolean> al;
    private final w<Boolean> am;
    private final w<String> an;
    private final w<String> ao;
    private final w<Boolean> ap;
    private MaaCreateTaskRequestBody aq;
    private MaaCreateTaskRequestBody ar;
    private final LiveData<MaaUser> as;
    private final String at;
    private final String au;
    private final String av;
    private String aw;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaPrinterManager f12180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.b.b.a f12181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.b.b.b f12182d;
    private final w<MaaTask> e = new w<>();
    private final w<MaaDropoffItem> f = new w<>();
    private final w<SenderRecipient> g = new w<>();
    private final w<String> h = new w<>();
    private final w<String> i = new w<>();
    private final w<String> j = new w<>();
    private final w<String> k = new w<>();
    private final w<String> l = new w<>();
    private final w<Boolean> m = new w<>();
    private final w<String> n = new w<>();
    private final w<Boolean> o = new w<>();
    private final w<Boolean> p = new w<>();
    private final w<String> q = new w<>();
    private final w<String> r = new w<>();
    private final w<String> s = new w<>();
    private final w<String> t = new w<>();
    private final w<Integer> u = new w<>();
    private final w<String> v = new w<>();
    private final w<String> w = new w<>();
    private final w<String> x = new w<>();
    private final w<String> y = new w<>();
    private final w<String> z = new w<>();
    private final w<List<String>> A = new w<>();
    private final w<String> B = new w<>();

    public MaaDropoffViewAndEditViewModel() {
        w<Integer> wVar = new w<>();
        this.C = wVar;
        this.D = new w<>();
        this.E = new w<>();
        this.F = new w<>();
        this.G = new w<>();
        this.H = new w<>();
        this.I = new w<>();
        this.J = new w<>();
        this.K = new w<>();
        this.L = new w<>();
        this.M = new w<>();
        this.N = new w<>();
        this.O = new w<>();
        this.P = new w<>();
        this.Q = new w<>();
        this.R = new w<>("-");
        this.S = new w<>();
        this.T = new w<>();
        this.U = new w<>();
        this.V = new w<>("-");
        this.W = new w<>(false);
        this.X = new w<>();
        this.Y = new w<>();
        this.Z = new w<>();
        this.aa = new w<>();
        this.ac = new w<>();
        this.ad = new w<>();
        this.ae = new w<>();
        this.af = new w<>();
        this.ag = new w<>();
        this.ah = new w<>();
        this.ai = new w<>();
        this.aj = new w<>();
        this.ak = new w<>();
        this.al = new w<>(false);
        this.am = new w<>(false);
        this.an = new w<>();
        this.ao = new w<>();
        this.ap = new w<>(true);
        LiveData<MaaUser> liveDataA = MaaUserRepository.f16690a.a().a();
        this.as = liveDataA;
        MaaUser maaUserA = liveDataA.a();
        if (maaUserA == null) {
            kotlin.jvm.internal.j.a();
        }
        this.at = maaUserA.getInsurance();
        MaaUser maaUserA2 = liveDataA.a();
        if (maaUserA2 == null) {
            kotlin.jvm.internal.j.a();
        }
        this.au = maaUserA2.getPackingServiceEnabled();
        MaaUser maaUserA3 = liveDataA.a();
        if (maaUserA3 == null) {
            kotlin.jvm.internal.j.a();
        }
        this.av = maaUserA3.getFlightCodeEnabled();
        MaaUser maaUserA4 = MaaUserRepository.f16690a.a().a().a();
        if (maaUserA4 == null) {
            kotlin.jvm.internal.j.a();
        }
        this.aw = maaUserA4.getAgentStaffId();
        this.u.b(0);
        wVar.b(8);
    }

    public final w<MaaTask> b() {
        return this.e;
    }

    public final w<MaaDropoffItem> c() {
        return this.f;
    }

    public final w<SenderRecipient> e() {
        return this.g;
    }

    public final w<String> f() {
        return this.h;
    }

    public final w<String> g() {
        return this.i;
    }

    public final w<String> h() {
        return this.j;
    }

    public final w<String> i() {
        return this.k;
    }

    public final w<String> j() {
        return this.l;
    }

    public final w<Boolean> k() {
        return this.m;
    }

    public final w<String> l() {
        return this.n;
    }

    public final w<Boolean> m() {
        return this.o;
    }

    public final w<Boolean> n() {
        return this.p;
    }

    public final w<String> o() {
        return this.q;
    }

    public final w<String> p() {
        return this.r;
    }

    public final w<String> q() {
        return this.s;
    }

    public final w<String> r() {
        return this.t;
    }

    public final w<Integer> s() {
        return this.u;
    }

    public final w<String> t() {
        return this.v;
    }

    public final w<String> u() {
        return this.w;
    }

    public final w<String> v() {
        return this.y;
    }

    public final w<String> w() {
        return this.z;
    }

    public final w<List<String>> x() {
        return this.A;
    }

    public final w<String> y() {
        return this.B;
    }

    public final w<Integer> z() {
        return this.C;
    }

    public final w<String> A() {
        return this.D;
    }

    public final w<String> B() {
        return this.E;
    }

    public final w<String> C() {
        return this.F;
    }

    public final w<String> D() {
        return this.G;
    }

    public final w<String> E() {
        return this.H;
    }

    public final w<String> F() {
        return this.I;
    }

    public final w<String> G() {
        return this.J;
    }

    public final w<String> H() {
        return this.K;
    }

    public final w<String> I() {
        return this.L;
    }

    public final w<String> J() {
        return this.M;
    }

    public final w<Boolean> K() {
        return this.N;
    }

    public final w<ArrayList<MaaTariff>> L() {
        return this.P;
    }

    public final w<String> M() {
        return this.Q;
    }

    public final w<String> N() {
        return this.R;
    }

    public final w<String> O() {
        return this.S;
    }

    public final w<String> P() {
        return this.T;
    }

    public final w<String> Q() {
        return this.U;
    }

    public final w<String> R() {
        return this.V;
    }

    public final w<String> S() {
        return this.X;
    }

    public final w<Integer> T() {
        return this.Y;
    }

    public final w<Integer> U() {
        return this.Z;
    }

    public final w<Integer> V() {
        return this.aa;
    }

    /* JADX INFO: renamed from: W, reason: from getter */
    public final int getAb() {
        return this.ab;
    }

    public final w<String> X() {
        return this.ac;
    }

    public final w<String> Y() {
        return this.ad;
    }

    public final w<String> Z() {
        return this.ae;
    }

    public final w<String> aa() {
        return this.af;
    }

    public final w<String> ab() {
        return this.ag;
    }

    public final w<String> ac() {
        return this.ah;
    }

    public final w<Double> ad() {
        return this.ai;
    }

    public final w<Boolean> ae() {
        return this.al;
    }

    public final w<Boolean> af() {
        return this.am;
    }

    public final w<String> ag() {
        return this.an;
    }

    public final w<String> ah() {
        return this.ao;
    }

    public final w<Boolean> ai() {
        return this.ap;
    }

    public final void aj() throws UnsupportedEncodingException {
        String orderSource;
        Double packingPrice;
        Double insurancePrice;
        String taskCode;
        String taskCode2;
        if (id.anteraja.printer.b.a.b().length() == 0) {
            this.an.b("Anda belum memilih default printer");
            return;
        }
        MaaPrinterManager maaPrinterManager = this.f12180b;
        if (maaPrinterManager == null) {
            kotlin.jvm.internal.j.b("printerManager");
        }
        maaPrinterManager.a(id.anteraja.printer.b.a.b());
        MaaTask maaTaskA = this.e.a();
        if (maaTaskA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (kotlin.jvm.internal.j.a((Object) maaTaskA.getOrderSource(), (Object) "CORE")) {
            MaaTask maaTaskA2 = this.e.a();
            if (maaTaskA2 == null) {
                kotlin.jvm.internal.j.a();
            }
            orderSource = maaTaskA2.getClientName();
        } else {
            MaaTask maaTaskA3 = this.e.a();
            if (maaTaskA3 == null) {
                kotlin.jvm.internal.j.a();
            }
            orderSource = maaTaskA3.getOrderSource();
        }
        ArrayList<String> arrayList = new ArrayList<>();
        LabelResponse labelResponseA = this.ak.a();
        if (labelResponseA == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) labelResponseA, "labelResponse.value!!");
        LabelResponse labelResponse = labelResponseA;
        MaaTask maaTaskA4 = this.e.a();
        String str = BuildConfig.FLAVOR;
        arrayList.addAll(new MaaTemplateManager(labelResponse, (maaTaskA4 == null || (taskCode2 = maaTaskA4.getTaskCode()) == null) ? BuildConfig.FLAVOR : taskCode2, orderSource, null, 8, null).a());
        MaaTask maaTaskA5 = this.e.a();
        if ((maaTaskA5 != null ? maaTaskA5.getPackingPrice() : null) == null) {
            packingPrice = Double.valueOf(0.0d);
        } else {
            MaaTask maaTaskA6 = this.e.a();
            packingPrice = maaTaskA6 != null ? maaTaskA6.getPackingPrice() : null;
        }
        MaaTask maaTaskA7 = this.e.a();
        if ((maaTaskA7 != null ? maaTaskA7.getInsurancePrice() : null) == null) {
            insurancePrice = Double.valueOf(0.0d);
        } else {
            MaaTask maaTaskA8 = this.e.a();
            insurancePrice = maaTaskA8 != null ? maaTaskA8.getInsurancePrice() : null;
        }
        MaaTask maaTaskA9 = this.e.a();
        Double dValueOf = maaTaskA9 != null ? Double.valueOf(maaTaskA9.getDeliveryPrice()) : null;
        if (dValueOf == null) {
            kotlin.jvm.internal.j.a();
        }
        double dDoubleValue = dValueOf.doubleValue();
        if (packingPrice == null) {
            kotlin.jvm.internal.j.a();
        }
        double dDoubleValue2 = dDoubleValue + packingPrice.doubleValue();
        if (insurancePrice == null) {
            kotlin.jvm.internal.j.a();
        }
        double dDoubleValue3 = dDoubleValue2 + insurancePrice.doubleValue();
        LabelResponse labelResponseA2 = this.ak.a();
        if (labelResponseA2 == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) labelResponseA2, "labelResponse.value!!");
        LabelResponse labelResponse2 = labelResponseA2;
        MaaTask maaTaskA10 = this.e.a();
        if (maaTaskA10 != null && (taskCode = maaTaskA10.getTaskCode()) != null) {
            str = taskCode;
        }
        arrayList.addAll(new MaaTemplateManager(labelResponse2, str, orderSource, Integer.valueOf((int) dDoubleValue3)).b());
        MaaPrinterManager maaPrinterManager2 = this.f12180b;
        if (maaPrinterManager2 == null) {
            kotlin.jvm.internal.j.b("printerManager");
        }
        maaPrinterManager2.a(arrayList);
    }

    public final void a(boolean z, boolean z2) throws UnsupportedEncodingException {
        String orderSource;
        Double packingPrice;
        Double insurancePrice;
        String taskCode;
        String taskCode2;
        if (id.anteraja.printer.b.a.b().length() == 0) {
            this.an.b("Anda belum memilih default printer");
            return;
        }
        MaaPrinterManager maaPrinterManager = this.f12180b;
        if (maaPrinterManager == null) {
            kotlin.jvm.internal.j.b("printerManager");
        }
        maaPrinterManager.a(id.anteraja.printer.b.a.b());
        MaaTask maaTaskA = this.e.a();
        if (maaTaskA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (kotlin.jvm.internal.j.a((Object) maaTaskA.getOrderSource(), (Object) "CORE")) {
            MaaTask maaTaskA2 = this.e.a();
            if (maaTaskA2 == null) {
                kotlin.jvm.internal.j.a();
            }
            orderSource = maaTaskA2.getClientName();
        } else {
            MaaTask maaTaskA3 = this.e.a();
            if (maaTaskA3 == null) {
                kotlin.jvm.internal.j.a();
            }
            orderSource = maaTaskA3.getOrderSource();
        }
        ArrayList<String> arrayList = new ArrayList<>();
        LabelResponse labelResponseA = this.ak.a();
        if (labelResponseA != null) {
            String str = BuildConfig.FLAVOR;
            if (z) {
                kotlin.jvm.internal.j.a((Object) labelResponseA, "dataLabel");
                MaaTask maaTaskA4 = this.e.a();
                arrayList.addAll(new MaaTemplateManager(labelResponseA, (maaTaskA4 == null || (taskCode2 = maaTaskA4.getTaskCode()) == null) ? BuildConfig.FLAVOR : taskCode2, orderSource, null, 8, null).a());
            }
            if (z2) {
                MaaTask maaTaskA5 = this.e.a();
                if ((maaTaskA5 != null ? maaTaskA5.getPackingPrice() : null) == null) {
                    packingPrice = Double.valueOf(0.0d);
                } else {
                    MaaTask maaTaskA6 = this.e.a();
                    packingPrice = maaTaskA6 != null ? maaTaskA6.getPackingPrice() : null;
                }
                MaaTask maaTaskA7 = this.e.a();
                if ((maaTaskA7 != null ? maaTaskA7.getInsurancePrice() : null) == null) {
                    insurancePrice = Double.valueOf(0.0d);
                } else {
                    MaaTask maaTaskA8 = this.e.a();
                    insurancePrice = maaTaskA8 != null ? maaTaskA8.getInsurancePrice() : null;
                }
                MaaTask maaTaskA9 = this.e.a();
                Double dValueOf = maaTaskA9 != null ? Double.valueOf(maaTaskA9.getDeliveryPrice()) : null;
                if (dValueOf == null) {
                    kotlin.jvm.internal.j.a();
                }
                double dDoubleValue = dValueOf.doubleValue();
                if (packingPrice == null) {
                    kotlin.jvm.internal.j.a();
                }
                double dDoubleValue2 = dDoubleValue + packingPrice.doubleValue();
                if (insurancePrice == null) {
                    kotlin.jvm.internal.j.a();
                }
                double dDoubleValue3 = dDoubleValue2 + insurancePrice.doubleValue();
                kotlin.jvm.internal.j.a((Object) labelResponseA, "dataLabel");
                MaaTask maaTaskA10 = this.e.a();
                if (maaTaskA10 != null && (taskCode = maaTaskA10.getTaskCode()) != null) {
                    str = taskCode;
                }
                arrayList.addAll(new MaaTemplateManager(labelResponseA, str, orderSource, Integer.valueOf((int) dDoubleValue3)).b());
            }
        }
        MaaPrinterManager maaPrinterManager2 = this.f12180b;
        if (maaPrinterManager2 == null) {
            kotlin.jvm.internal.j.b("printerManager");
        }
        maaPrinterManager2.a(arrayList);
    }

    public final boolean ak() {
        if (!(id.anteraja.printer.b.a.b().length() == 0)) {
            return true;
        }
        this.an.b("Anda belum memilih default printer");
        return false;
    }

    public final void a(MaaTask maaTask) {
        kotlin.jvm.internal.j.c(maaTask, "mTask");
        this.e.b(maaTask);
        this.f.b(maaTask.getItems().get(0));
        w<String> wVar = this.h;
        String sourceOrderNo = maaTask.getSourceOrderNo();
        wVar.b(!(sourceOrderNo == null || sourceOrderNo.length() == 0) ? maaTask.getSourceOrderNo() : maaTask.getTaskCode());
        this.g.b(maaTask.getRecipientInfo());
        this.B.b(StringUtils.f16651a.e(maaTask.getRecipientInfo().getPhone()));
        this.ah.b(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(maaTask.getDeliveryPrice()))));
        w<String> wVar2 = this.q;
        Context contextA = CommonLib.f16471b.a();
        int i2 = b.l.bd;
        Object[] objArr = new Object[1];
        StringUtils stringUtils = StringUtils.f16651a;
        MaaPayment payment = maaTask.getPayment();
        objArr[0] = stringUtils.d(String.valueOf(payment != null ? Double.valueOf(payment.getTotalPrice()) : null));
        wVar2.b(contextA.getString(i2, objArr));
        this.ai.b(Double.valueOf(maaTask.getDeliveryPrice()));
        this.I.b(CommonLib.f16471b.a().getString(b.l.bu, String.valueOf(maaTask.getParcelTotalWeight())));
        w<String> wVar3 = this.M;
        MaaDropoffItem maaDropoffItem = maaTask.getItems().get(0);
        kotlin.jvm.internal.j.a((Object) maaDropoffItem, "mTask.items[0]");
        wVar3.b(a(maaDropoffItem) ? "-" : CommonLib.f16471b.a().getString(b.l.aG, String.valueOf(maaTask.getItems().get(0).getLength()), String.valueOf(maaTask.getItems().get(0).getWidth()), String.valueOf(maaTask.getItems().get(0).getHeight())));
        this.r.b(maaTask.getShipperInfo().getName());
        this.s.b(maaTask.getShipperInfo().getAddress());
        this.t.b(StringUtils.f16651a.e(maaTask.getShipperInfo().getPhone()));
        if (maaTask.getPayment() != null) {
            this.i.b(StringUtils.f16651a.a(maaTask.getCreatedAt(), "dd MMM yyyy H:mm"));
            this.j.b(StringUtils.f16651a.b(maaTask.getProductCode()));
            w<String> wVar4 = this.k;
            Context contextA2 = CommonLib.f16471b.a();
            int i3 = b.l.bd;
            Object[] objArr2 = new Object[1];
            StringUtils stringUtils2 = StringUtils.f16651a;
            MaaPayment payment2 = maaTask.getPayment();
            objArr2[0] = stringUtils2.d(String.valueOf(payment2 != null ? Double.valueOf(payment2.getBasePrice()) : null));
            wVar4.b(contextA2.getString(i3, objArr2));
            w<String> wVar5 = this.l;
            Context contextA3 = CommonLib.f16471b.a();
            int i4 = b.l.bd;
            Object[] objArr3 = new Object[1];
            StringUtils stringUtils3 = StringUtils.f16651a;
            MaaPayment payment3 = maaTask.getPayment();
            objArr3[0] = stringUtils3.d(String.valueOf(payment3 != null ? Double.valueOf(payment3.getPromoAmount()) : null));
            wVar5.b(contextA3.getString(i4, objArr3));
        }
        d(maaTask);
    }

    public final void b(MaaTask maaTask) {
        kotlin.jvm.internal.j.c(maaTask, "mTask");
        a(maaTask);
        this.G.b(String.valueOf(maaTask.getParcelTotalWeight()));
        w<String> wVar = this.J;
        Double width = maaTask.getItems().get(0).getWidth();
        String strValueOf = BuildConfig.FLAVOR;
        wVar.b((width == null || kotlin.jvm.internal.j.a(maaTask.getItems().get(0).getWidth(), 0.0d)) ? BuildConfig.FLAVOR : String.valueOf(maaTask.getItems().get(0).getWidth()));
        this.K.b((maaTask.getItems().get(0).getHeight() == null || kotlin.jvm.internal.j.a(maaTask.getItems().get(0).getWidth(), 0.0d)) ? BuildConfig.FLAVOR : String.valueOf(maaTask.getItems().get(0).getHeight()));
        w<String> wVar2 = this.L;
        if (maaTask.getItems().get(0).getLength() != null && !kotlin.jvm.internal.j.a(maaTask.getItems().get(0).getWidth(), 0.0d)) {
            strValueOf = String.valueOf(maaTask.getItems().get(0).getLength());
        }
        wVar2.b(strValueOf);
        this.O.b(maaTask.getProductCode());
    }

    public final void c(MaaTask maaTask) {
        String postalCode;
        kotlin.jvm.internal.j.c(maaTask, "mTask");
        b(maaTask);
        District districtA = MaaDistrictRepository.f16679a.a(CommonLib.f16471b.a()).b(maaTask.getRecipientInfo().getDistrictCode()).a();
        List<String> listA = null;
        this.y.b(districtA != null ? districtA.getFullName() : null);
        w<List<String>> wVar = this.A;
        if (districtA != null && (postalCode = districtA.getPostalCode()) != null) {
            listA = kotlin.text.n.a((CharSequence) postalCode, new char[]{','}, false, 0, 6, (Object) null);
        }
        wVar.b(listA);
        this.x.b(maaTask.getRecipientInfo().getDistrictCode());
        this.w.b(maaTask.getRecipientInfo().getAddress());
        this.z.b(maaTask.getRecipientInfo().getPostcode());
        this.N.b(Boolean.valueOf(maaTask.getItems().get(0).getFragile()));
        aC();
        d(maaTask);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(id.anteraja.maa.agent.model.MaaTask r10) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.viewmodel.MaaDropoffViewAndEditViewModel.d(id.anteraja.maa.agent.model.MaaTask):void");
    }

    public final void a(District district) {
        kotlin.jvm.internal.j.c(district, "district");
        this.y.b(district.getFullName());
        this.x.b(district.getCode());
        this.O.b(BuildConfig.FLAVOR);
        this.Q.b(BuildConfig.FLAVOR);
        aC();
    }

    public final void a(List<String> list) {
        kotlin.jvm.internal.j.c(list, "list");
        this.A.b(list);
    }

    public final void a(int i2) {
        b(i2);
    }

    public final void al() {
        this.ap.b(false);
    }

    public final LabelResponse am() {
        LabelResponse labelResponseA = this.ak.a();
        if (labelResponseA == null) {
            kotlin.jvm.internal.j.a();
        }
        return labelResponseA;
    }

    public final MaaTask an() {
        MaaTask maaTaskA = this.e.a();
        if (maaTaskA == null) {
            kotlin.jvm.internal.j.a();
        }
        return maaTaskA;
    }

    public final MaaTask ao() {
        if (this.aj.a() == null) {
            MaaTask maaTaskA = this.e.a();
            if (maaTaskA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) maaTaskA, "mTask.value!!");
            return maaTaskA;
        }
        MaaTask maaTaskA2 = this.aj.a();
        if (maaTaskA2 == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) maaTaskA2, "taskToped.value!!");
        return maaTaskA2;
    }

    public final boolean a(MaaDropoffItem maaDropoffItem) {
        kotlin.jvm.internal.j.c(maaDropoffItem, "item");
        return maaDropoffItem.getLength() == null || maaDropoffItem.getWidth() == null || maaDropoffItem.getHeight() == null;
    }

    public final boolean ap() {
        this.ac.b((String) null);
        this.ad.b((String) null);
        this.ae.b((String) null);
        this.af.b((String) null);
        String strA = this.G.a();
        if (strA == null || strA.length() == 0) {
            this.ac.b(CommonLib.f16471b.a().getString(b.l.N));
        } else if (as()) {
            return true;
        }
        return false;
    }

    public final boolean aq() {
        String string = null;
        this.D.b((String) null);
        this.E.b((String) null);
        this.F.b((String) null);
        this.ac.b((String) null);
        this.ag.b((String) null);
        this.ad.b((String) null);
        this.ae.b((String) null);
        this.af.b((String) null);
        String strA = this.w.a();
        if (strA != null) {
            Objects.requireNonNull(strA, "null cannot be cast to non-null type kotlin.CharSequence");
            string = kotlin.text.n.b((CharSequence) strA).toString();
        }
        String str = string;
        if (str == null || str.length() == 0) {
            this.D.b(CommonLib.f16471b.a().getString(b.l.Z));
            return false;
        }
        String strA2 = this.y.a();
        if (strA2 == null || strA2.length() == 0) {
            this.E.b(CommonLib.f16471b.a().getString(b.l.aa));
            return false;
        }
        String strA3 = this.z.a();
        if (strA3 == null || strA3.length() == 0) {
            this.F.b(CommonLib.f16471b.a().getString(b.l.ad));
            return false;
        }
        String strA4 = this.G.a();
        if (strA4 == null || strA4.length() == 0) {
            this.ac.b(CommonLib.f16471b.a().getString(b.l.N));
            return false;
        }
        String strA5 = this.Q.a();
        if (!(strA5 == null || strA5.length() == 0)) {
            return as();
        }
        this.ag.b(CommonLib.f16471b.a().getString(b.l.K));
        return false;
    }

    public final boolean ar() {
        this.E.b((String) null);
        this.F.b((String) null);
        this.ac.b((String) null);
        this.ag.b((String) null);
        String strA = this.y.a();
        if (strA == null || strA.length() == 0) {
            this.E.b(CommonLib.f16471b.a().getString(b.l.aa));
            this.an.b(CommonLib.f16471b.a().getString(b.l.aa));
            return false;
        }
        String strA2 = this.z.a();
        if (strA2 == null || strA2.length() == 0) {
            this.F.b(CommonLib.f16471b.a().getString(b.l.ad));
            this.an.b(CommonLib.f16471b.a().getString(b.l.ad));
            return false;
        }
        String strA3 = this.G.a();
        if (strA3 == null || strA3.length() == 0) {
            this.ac.b(CommonLib.f16471b.a().getString(b.l.N));
            this.an.b(CommonLib.f16471b.a().getString(b.l.N));
            return false;
        }
        String strA4 = this.Q.a();
        if (!(strA4 == null || strA4.length() == 0)) {
            return as();
        }
        this.ag.b(CommonLib.f16471b.a().getString(b.l.K));
        this.an.b(CommonLib.f16471b.a().getString(b.l.K));
        return false;
    }

    public final boolean as() {
        this.ac.b((String) null);
        String strA = this.G.a();
        if (strA == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) strA, "weight.value!!");
        if (new Regex("-?\\d+(\\.\\d+)?").a(strA)) {
            return true;
        }
        this.ac.b(CommonLib.f16471b.a().getString(b.l.ao));
        return false;
    }

    public final boolean a(String str, String str2, String str3) {
        kotlin.jvm.internal.j.c(str, "l");
        kotlin.jvm.internal.j.c(str2, "w");
        kotlin.jvm.internal.j.c(str3, "h");
        this.af.b((String) null);
        this.ae.b((String) null);
        this.ad.b((String) null);
        if (!new Regex("-?\\d+(\\.\\d+)?").a(str)) {
            this.af.b(CommonLib.f16471b.a().getString(b.l.ao));
            return false;
        }
        if (!new Regex("-?\\d+(\\.\\d+)?").a(str2)) {
            this.ad.b(CommonLib.f16471b.a().getString(b.l.ao));
            return false;
        }
        if (new Regex("-?\\d+(\\.\\d+)?").a(str3)) {
            return true;
        }
        this.ae.b(CommonLib.f16471b.a().getString(b.l.ao));
        return false;
    }

    public final boolean at() {
        this.af.b((String) null);
        this.ae.b((String) null);
        this.ad.b((String) null);
        String strA = this.L.a();
        if (!(strA == null || kotlin.text.n.a((CharSequence) strA))) {
            String strA2 = this.J.a();
            if (!(strA2 == null || kotlin.text.n.a((CharSequence) strA2))) {
                String strA3 = this.K.a();
                if (!(strA3 == null || kotlin.text.n.a((CharSequence) strA3))) {
                    String strA4 = this.L.a();
                    if (strA4 == null) {
                        kotlin.jvm.internal.j.a();
                    }
                    kotlin.jvm.internal.j.a((Object) strA4, "length.value!!");
                    if (!new Regex("-?\\d+(\\.\\d+)?").a(strA4)) {
                        this.af.b(CommonLib.f16471b.a().getString(b.l.ao));
                    } else {
                        String strA5 = this.J.a();
                        if (strA5 == null) {
                            kotlin.jvm.internal.j.a();
                        }
                        kotlin.jvm.internal.j.a((Object) strA5, "width.value!!");
                        if (!new Regex("-?\\d+(\\.\\d+)?").a(strA5)) {
                            this.ad.b(CommonLib.f16471b.a().getString(b.l.ao));
                        } else {
                            String strA6 = this.K.a();
                            if (strA6 == null) {
                                kotlin.jvm.internal.j.a();
                            }
                            kotlin.jvm.internal.j.a((Object) strA6, "height.value!!");
                            if (new Regex("-?\\d+(\\.\\d+)?").a(strA6)) {
                                return true;
                            }
                            this.ae.b(CommonLib.f16471b.a().getString(b.l.ao));
                        }
                    }
                    return false;
                }
            }
        }
        this.L.b(BuildConfig.FLAVOR);
        this.J.b(BuildConfig.FLAVOR);
        this.K.b(BuildConfig.FLAVOR);
        return true;
    }

    public final void au() {
        Boolean boolA = this.am.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.am.b(true);
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12179a;
        if (maaDropoffApi == null) {
            kotlin.jvm.internal.j.b("orderApi");
        }
        MaaTask maaTaskA = this.e.a();
        if (maaTaskA == null) {
            kotlin.jvm.internal.j.a();
        }
        String taskCode = maaTaskA.getTaskCode();
        if (taskCode == null) {
            kotlin.jvm.internal.j.a();
        }
        this.f12182d = maaDropoffApi.b(taskCode, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(), new b());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.au$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaGetLabelResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements io.b.d.d<MaaGetLabelResponseBody> {
        a() {
        }

        @Override // io.b.d.d
        public final void a(MaaGetLabelResponseBody maaGetLabelResponseBody) {
            MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = MaaDropoffViewAndEditViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaGetLabelResponseBody, "it");
            maaDropoffViewAndEditViewModel.a(maaGetLabelResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.au$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<Throwable> {
        b() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = MaaDropoffViewAndEditViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaDropoffViewAndEditViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaGetLabelResponseBody maaGetLabelResponseBody) {
        if (kotlin.jvm.internal.j.a((Object) maaGetLabelResponseBody.getInfo(), (Object) "OK")) {
            this.ak.b(maaGetLabelResponseBody.getContent());
            this.am.b(false);
            this.al.b(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.an;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.am.b(false);
    }

    public final void av() {
        Boolean boolA = this.am.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.am.b(true);
        HashMap map = new HashMap();
        MaaTask maaTaskA = this.e.a();
        if (maaTaskA == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) maaTaskA, "mTask.value!!");
        f(maaTaskA);
        MaaDropoffApi maaDropoffApi = this.f12179a;
        if (maaDropoffApi == null) {
            kotlin.jvm.internal.j.b("orderApi");
        }
        MaaTask maaTaskA2 = this.e.a();
        if (maaTaskA2 == null) {
            kotlin.jvm.internal.j.a();
        }
        String taskCode = maaTaskA2.getTaskCode();
        if (taskCode == null) {
            kotlin.jvm.internal.j.a();
        }
        MaaCreateTaskRequestBody maaCreateTaskRequestBody = this.ar;
        if (maaCreateTaskRequestBody == null) {
            kotlin.jvm.internal.j.b("requestBodyEdit");
        }
        io.b.b.b bVarA = maaDropoffApi.b(taskCode, maaCreateTaskRequestBody, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new n(), new o());
        this.f12182d = bVarA;
        io.b.b.a aVar = this.f12181c;
        if (aVar != null) {
            if (bVarA == null) {
                kotlin.jvm.internal.j.a();
            }
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.au$n */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaCreateTaskResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class n<T> implements io.b.d.d<MaaCreateTaskResponseBody> {
        n() {
        }

        @Override // io.b.d.d
        public final void a(MaaCreateTaskResponseBody maaCreateTaskResponseBody) {
            MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = MaaDropoffViewAndEditViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaCreateTaskResponseBody, "it");
            maaDropoffViewAndEditViewModel.a(maaCreateTaskResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.au$o */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class o<T> implements io.b.d.d<Throwable> {
        o() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = MaaDropoffViewAndEditViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaDropoffViewAndEditViewModel.b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaCreateTaskResponseBody maaCreateTaskResponseBody) {
        if (kotlin.jvm.internal.j.a((Object) maaCreateTaskResponseBody.getInfo(), (Object) "OK")) {
            this.am.b(false);
            this.al.b(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.an;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.am.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(id.anteraja.maa.agent.model.MaaTask r39) {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.viewmodel.MaaDropoffViewAndEditViewModel.e(id.anteraja.maa.agent.model.MaaTask):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void f(id.anteraja.maa.agent.model.MaaTask r23) {
        /*
            Method dump skipped, instruction units count: 604
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.viewmodel.MaaDropoffViewAndEditViewModel.f(id.anteraja.maa.agent.model.MaaTask):void");
    }

    private final void aC() {
        Boolean boolA = this.am.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.am.b(true);
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12179a;
        if (maaDropoffApi == null) {
            kotlin.jvm.internal.j.b("orderApi");
        }
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        if (maaUserA == null) {
            kotlin.jvm.internal.j.a();
        }
        String agentShopDistrict = maaUserA.getAgentShopDistrict();
        String strA = this.x.a();
        if (strA == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) strA, "districtCode.value!!");
        io.b.b.b bVarA = maaDropoffApi.a(agentShopDistrict, strA, "1", null, null, null, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new c(), new d());
        kotlin.jvm.internal.j.a((Object) bVarA, "populateTariff\n         …d(it) }\n                )");
        io.b.b.a aVar = this.f12181c;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.au$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaTariffResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<MaaTariffResponseBody> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(MaaTariffResponseBody maaTariffResponseBody) {
            MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = MaaDropoffViewAndEditViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaTariffResponseBody, "it");
            maaDropoffViewAndEditViewModel.a(maaTariffResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.au$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<Throwable> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = MaaDropoffViewAndEditViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaDropoffViewAndEditViewModel.c(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaTariffResponseBody maaTariffResponseBody) {
        if (kotlin.jvm.internal.j.a((Object) maaTariffResponseBody.getInfo(), (Object) "OK")) {
            this.P.b(maaTariffResponseBody.getContent());
        } else {
            this.P.b(new ArrayList<>());
        }
        this.am.b(false);
        aD();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(Throwable th) {
        this.P.b(new ArrayList<>());
        this.am.b(false);
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.an;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        aD();
    }

    public final void b(boolean z, boolean z2) {
        this.o.b(Boolean.valueOf(z));
        this.p.b(Boolean.valueOf(z2));
    }

    public final void aw() {
        this.o.b(false);
        this.p.b(false);
    }

    private final void aD() {
        ArrayList<MaaTariff> arrayListA = this.P.a();
        MaaTariff maaTariff = null;
        Object obj = null;
        if (arrayListA != null) {
            Iterator<T> it = arrayListA.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (kotlin.jvm.internal.j.a((Object) ((MaaTariff) next).getProductCode(), (Object) this.O.a())) {
                    obj = next;
                    break;
                }
            }
            maaTariff = (MaaTariff) obj;
        }
        if (maaTariff != null) {
            this.Q.b(maaTariff.getProductName() + " (" + maaTariff.getDuration() + ')');
            return;
        }
        this.Q.b(BuildConfig.FLAVOR);
    }

    private final void b(int i2) {
        ArrayList<MaaTariff> arrayListA = this.P.a();
        MaaTariff maaTariff = arrayListA != null ? arrayListA.get(i2) : null;
        if (maaTariff != null) {
            this.Q.b(maaTariff.getProductName() + " (" + maaTariff.getDuration() + ')');
            this.O.b(maaTariff.getProductCode());
            return;
        }
        this.Q.b(BuildConfig.FLAVOR);
        this.O.b(BuildConfig.FLAVOR);
    }

    public final void ax() {
        String strA;
        String strA2;
        String strA3;
        Boolean boolA = this.am.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.am.b(true);
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12179a;
        if (maaDropoffApi == null) {
            kotlin.jvm.internal.j.b("orderApi");
        }
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        if (maaUserA == null) {
            kotlin.jvm.internal.j.a();
        }
        String agentShopDistrict = maaUserA.getAgentShopDistrict();
        String strA4 = this.x.a();
        if (strA4 == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) strA4, "districtCode.value!!");
        String str = strA4;
        String strValueOf = String.valueOf(this.G.a());
        String strValueOf2 = String.valueOf(this.O.a());
        MaaTask maaTaskA = this.e.a();
        Double dValueOf = null;
        String strValueOf3 = String.valueOf(maaTaskA != null ? maaTaskA.getTaskCode() : null);
        String strA5 = this.J.a();
        if (strA5 == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) strA5, "width.value!!");
        Double dValueOf2 = (new Regex("-?\\d+(\\.\\d+)?").a(strA5) && (strA = this.J.a()) != null) ? Double.valueOf(Double.parseDouble(strA)) : null;
        String strA6 = this.K.a();
        if (strA6 == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) strA6, "height.value!!");
        Double dValueOf3 = (new Regex("-?\\d+(\\.\\d+)?").a(strA6) && (strA2 = this.K.a()) != null) ? Double.valueOf(Double.parseDouble(strA2)) : null;
        String strA7 = this.L.a();
        if (strA7 == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) strA7, "length.value!!");
        if (new Regex("-?\\d+(\\.\\d+)?").a(strA7) && (strA3 = this.L.a()) != null) {
            dValueOf = Double.valueOf(Double.parseDouble(strA3));
        }
        io.b.b.b bVarA = maaDropoffApi.a(agentShopDistrict, str, strValueOf, strValueOf2, strValueOf3, dValueOf2, dValueOf3, dValueOf, null, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new g(), new h());
        kotlin.jvm.internal.j.a((Object) bVarA, "updateRate\n             …d(it) }\n                )");
        io.b.b.a aVar = this.f12181c;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.au$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaTariffResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements io.b.d.d<MaaTariffResponseBody> {
        g() {
        }

        @Override // io.b.d.d
        public final void a(MaaTariffResponseBody maaTariffResponseBody) {
            MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = MaaDropoffViewAndEditViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaTariffResponseBody, "it");
            maaDropoffViewAndEditViewModel.b(maaTariffResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.au$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements io.b.d.d<Throwable> {
        h() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = MaaDropoffViewAndEditViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaDropoffViewAndEditViewModel.d(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(MaaTariffResponseBody maaTariffResponseBody) {
        Double packingPrice;
        Double insurancePrice;
        if (kotlin.jvm.internal.j.a((Object) maaTariffResponseBody.getInfo(), (Object) "OK") && (!maaTariffResponseBody.getContent().isEmpty())) {
            this.ai.b(Double.valueOf(maaTariffResponseBody.getContent().get(0).getDeliveryPrice()));
            MaaTask maaTaskA = this.e.a();
            double dDoubleValue = 0.0d;
            double dDoubleValue2 = (maaTaskA == null || (insurancePrice = maaTaskA.getInsurancePrice()) == null) ? 0.0d : insurancePrice.doubleValue();
            MaaTask maaTaskA2 = this.e.a();
            if (maaTaskA2 != null && (packingPrice = maaTaskA2.getPackingPrice()) != null) {
                dDoubleValue = packingPrice.doubleValue();
            }
            this.ah.b(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(maaTariffResponseBody.getContent().get(0).getDeliveryPrice() + dDoubleValue2 + dDoubleValue))));
            w<String> wVar = this.H;
            StringCompanionObject stringCompanionObject = StringCompanionObject.f17404a;
            Locale locale = Locale.US;
            kotlin.jvm.internal.j.a((Object) locale, "Locale.US");
            String str = String.format(locale, "%.3f", Arrays.copyOf(new Object[]{Double.valueOf(maaTariffResponseBody.getContent().get(0).getWeight())}, 1));
            kotlin.jvm.internal.j.b(str, "java.lang.String.format(locale, format, *args)");
            wVar.b(str);
            this.ap.b(true);
        } else if (maaTariffResponseBody.getContent().isEmpty()) {
            aE();
        }
        this.am.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.an;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.am.b(false);
    }

    public final void ay() {
        SenderRecipient recipientInfo;
        SenderRecipient shipperInfo;
        Boolean boolA = this.am.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.am.b(true);
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12179a;
        if (maaDropoffApi == null) {
            kotlin.jvm.internal.j.b("orderApi");
        }
        MaaTask maaTaskA = this.e.a();
        String strValueOf = String.valueOf((maaTaskA == null || (shipperInfo = maaTaskA.getShipperInfo()) == null) ? null : shipperInfo.getDistrictCode());
        MaaTask maaTaskA2 = this.e.a();
        String strValueOf2 = String.valueOf((maaTaskA2 == null || (recipientInfo = maaTaskA2.getRecipientInfo()) == null) ? null : recipientInfo.getDistrictCode());
        String strA = this.G.a();
        if (strA == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) strA, "weight.value!!");
        String str = strA;
        String strValueOf3 = String.valueOf(this.O.a());
        MaaTask maaTaskA3 = this.e.a();
        String strValueOf4 = String.valueOf(maaTaskA3 != null ? maaTaskA3.getTaskCode() : null);
        String strA2 = this.J.a();
        Double dB = strA2 != null ? kotlin.text.n.b(strA2) : null;
        String strA3 = this.K.a();
        Double dB2 = strA3 != null ? kotlin.text.n.b(strA3) : null;
        String strA4 = this.L.a();
        HashMap map2 = map;
        io.b.g<MaaTariffResponseBody> gVarA = maaDropoffApi.a(strValueOf, strValueOf2, str, strValueOf3, strValueOf4, dB, dB2, strA4 != null ? kotlin.text.n.b(strA4) : null, null, map2);
        MaaTask maaTaskA4 = this.e.a();
        if (maaTaskA4 == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) maaTaskA4, "mTask.value!!");
        e(maaTaskA4);
        MaaDropoffApi maaDropoffApi2 = this.f12179a;
        if (maaDropoffApi2 == null) {
            kotlin.jvm.internal.j.b("orderApi");
        }
        MaaTask maaTaskA5 = this.e.a();
        if (maaTaskA5 == null) {
            kotlin.jvm.internal.j.a();
        }
        String taskCode = maaTaskA5.getTaskCode();
        if (taskCode == null) {
            kotlin.jvm.internal.j.a();
        }
        MaaCreateTaskRequestBody maaCreateTaskRequestBody = this.aq;
        if (maaCreateTaskRequestBody == null) {
            kotlin.jvm.internal.j.b("requestBodyToped");
        }
        io.b.b.b bVarA = gVarA.b(new i()).a(new j()).a(new k(maaDropoffApi2.a(taskCode, maaCreateTaskRequestBody, map2))).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new l(), new m());
        kotlin.jvm.internal.j.a((Object) bVarA, "updateRate\n             …d(it) }\n                )");
        io.b.b.a aVar = this.f12181c;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.au$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "response", "Lid/anteraja/maa/agent/model/response/MaaTariffResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements io.b.d.d<MaaTariffResponseBody> {
        i() {
        }

        @Override // io.b.d.d
        public final void a(MaaTariffResponseBody maaTariffResponseBody) {
            Double packingPrice;
            Double insurancePrice;
            if (kotlin.jvm.internal.j.a((Object) maaTariffResponseBody.getInfo(), (Object) "OK") && (!maaTariffResponseBody.getContent().isEmpty())) {
                MaaDropoffViewAndEditViewModel.this.ad().a(Double.valueOf(maaTariffResponseBody.getContent().get(0).getDeliveryPrice()));
                MaaTask maaTaskA = MaaDropoffViewAndEditViewModel.this.b().a();
                double dDoubleValue = 0.0d;
                double dDoubleValue2 = (maaTaskA == null || (insurancePrice = maaTaskA.getInsurancePrice()) == null) ? 0.0d : insurancePrice.doubleValue();
                MaaTask maaTaskA2 = MaaDropoffViewAndEditViewModel.this.b().a();
                if (maaTaskA2 != null && (packingPrice = maaTaskA2.getPackingPrice()) != null) {
                    dDoubleValue = packingPrice.doubleValue();
                }
                MaaDropoffViewAndEditViewModel.this.ac().a(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(maaTariffResponseBody.getContent().get(0).getDeliveryPrice() + dDoubleValue2 + dDoubleValue))));
                w<String> wVarE = MaaDropoffViewAndEditViewModel.this.E();
                StringCompanionObject stringCompanionObject = StringCompanionObject.f17404a;
                Locale locale = Locale.US;
                kotlin.jvm.internal.j.a((Object) locale, "Locale.US");
                String str = String.format(locale, "%.3f", Arrays.copyOf(new Object[]{Double.valueOf(maaTariffResponseBody.getContent().get(0).getWeight())}, 1));
                kotlin.jvm.internal.j.b(str, "java.lang.String.format(locale, format, *args)");
                wVarE.a(str);
                MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = MaaDropoffViewAndEditViewModel.this;
                MaaTask maaTaskA3 = maaDropoffViewAndEditViewModel.b().a();
                if (maaTaskA3 == null) {
                    kotlin.jvm.internal.j.a();
                }
                kotlin.jvm.internal.j.a((Object) maaTaskA3, "mTask.value!!");
                maaDropoffViewAndEditViewModel.e(maaTaskA3);
                return;
            }
            if (maaTariffResponseBody.getContent().isEmpty()) {
                MaaDropoffViewAndEditViewModel.this.ag().a(CommonLib.f16471b.a().getString(b.l.ae));
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.au$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements io.b.d.d<Throwable> {
        j() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaDropoffViewAndEditViewModel.this.ag().a(th.getMessage());
            MaaDropoffViewAndEditViewModel.this.af().a(false);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.au$k */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lio/reactivex/Observable;", "Lid/anteraja/maa/agent/model/response/MaaCreateTaskResponseBody;", "it", "Lid/anteraja/maa/agent/model/response/MaaTariffResponseBody;", "apply"}, k = 3, mv = {1, 1, 15})
    static final class k<T, R> implements io.b.d.e<T, io.b.h<? extends R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ io.b.g f12193a;

        k(io.b.g gVar) {
            this.f12193a = gVar;
        }

        @Override // io.b.d.e
        public final io.b.g<MaaCreateTaskResponseBody> a(MaaTariffResponseBody maaTariffResponseBody) {
            kotlin.jvm.internal.j.c(maaTariffResponseBody, "it");
            return this.f12193a;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.au$l */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaCreateTaskResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class l<T> implements io.b.d.d<MaaCreateTaskResponseBody> {
        l() {
        }

        @Override // io.b.d.d
        public final void a(MaaCreateTaskResponseBody maaCreateTaskResponseBody) {
            MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = MaaDropoffViewAndEditViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaCreateTaskResponseBody, "it");
            maaDropoffViewAndEditViewModel.b(maaCreateTaskResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.au$m */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class m<T> implements io.b.d.d<Throwable> {
        m() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = MaaDropoffViewAndEditViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaDropoffViewAndEditViewModel.e(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(MaaCreateTaskResponseBody maaCreateTaskResponseBody) {
        if (kotlin.jvm.internal.j.a((Object) maaCreateTaskResponseBody.getInfo(), (Object) "OK")) {
            this.e.b(maaCreateTaskResponseBody.getContent());
            this.ap.b(true);
        }
        this.am.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.an;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.am.b(false);
    }

    public final void a(double d2, double d3) {
        this.T.b(String.valueOf(d2));
        this.S.b(String.valueOf(d3));
    }

    public final void a(String str) {
        kotlin.jvm.internal.j.c(str, "email");
        Boolean boolA = this.am.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.am.b(true);
        MaaSendEmailRequestBody maaSendEmailRequestBody = new MaaSendEmailRequestBody(str);
        new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12179a;
        if (maaDropoffApi == null) {
            kotlin.jvm.internal.j.b("orderApi");
        }
        MaaTask maaTaskA = this.e.a();
        String taskCode = maaTaskA != null ? maaTaskA.getTaskCode() : null;
        if (taskCode == null) {
            kotlin.jvm.internal.j.a();
        }
        io.b.b.b bVarA = maaDropoffApi.a(taskCode, maaSendEmailRequestBody).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new e(), new f());
        kotlin.jvm.internal.j.a((Object) bVarA, "reqSendEmail\n           …d(it) }\n                )");
        io.b.b.a aVar = this.f12181c;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.au$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaSendEmailResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<MaaSendEmailResponseBody> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(MaaSendEmailResponseBody maaSendEmailResponseBody) {
            MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = MaaDropoffViewAndEditViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaSendEmailResponseBody, "it");
            maaDropoffViewAndEditViewModel.a(maaSendEmailResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.au$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements io.b.d.d<Throwable> {
        f() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = MaaDropoffViewAndEditViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            maaDropoffViewAndEditViewModel.f(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaSendEmailResponseBody maaSendEmailResponseBody) {
        this.am.b(false);
        if (kotlin.jvm.internal.j.a((Object) maaSendEmailResponseBody.getInfo(), (Object) "OK")) {
            this.m.b(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.an;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.am.b(false);
        this.m.b(false);
    }

    private final void aE() {
        this.an.b(CommonLib.f16471b.a().getString(b.l.ae));
    }

    @Override // androidx.lifecycle.ae
    protected void T_() {
        super.T_();
        io.b.b.a aVar = this.f12181c;
        if (aVar != null) {
            aVar.c();
        }
    }

    public final void a(OnPrintingListener onPrintingListener) {
        kotlin.jvm.internal.j.c(onPrintingListener, "listener");
        MaaPrinterManager maaPrinterManager = this.f12180b;
        if (maaPrinterManager == null) {
            kotlin.jvm.internal.j.b("printerManager");
        }
        maaPrinterManager.a(onPrintingListener);
    }

    public final void az() {
        MaaPrinterManager maaPrinterManager = this.f12180b;
        if (maaPrinterManager == null) {
            kotlin.jvm.internal.j.b("printerManager");
        }
        maaPrinterManager.a();
    }

    public final void aA() {
        if (kotlin.jvm.internal.j.a((Object) this.at, (Object) "DISABLED")) {
            this.Z.b(8);
        } else {
            this.Z.b(0);
        }
        if (!kotlin.jvm.internal.j.a((Object) this.au, (Object) "true")) {
            this.Y.b(8);
        } else {
            this.Y.b(0);
        }
        if (!kotlin.jvm.internal.j.a((Object) this.av, (Object) "true")) {
            this.aa.b(8);
        } else {
            this.aa.b(0);
        }
        if (kotlin.jvm.internal.j.a((Object) an().getOrderSource(), (Object) "MAA_MAA")) {
            this.ab = 8;
        } else {
            this.ab = 0;
        }
    }

    public final void aB() {
        if (kotlin.jvm.internal.j.a((Object) this.av, (Object) "true")) {
            this.aa.b(0);
        } else {
            this.aa.b(8);
        }
        if (kotlin.jvm.internal.j.a((Object) this.au, (Object) "true")) {
            this.Y.b(0);
        } else {
            this.Y.b(8);
        }
        MaaTask maaTaskA = this.e.a();
        if (kotlin.jvm.internal.j.a((Object) (maaTaskA != null ? maaTaskA.getUseInsurance() : null), (Object) true)) {
            this.Z.b(0);
        } else {
            this.Z.b(8);
        }
    }
}
