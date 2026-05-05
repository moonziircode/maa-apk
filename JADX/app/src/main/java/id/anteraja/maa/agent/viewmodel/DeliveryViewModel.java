package id.anteraja.maa.agent.viewmodel;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.af;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import id.anteraja.maa.agent.app.MaaAgentLib;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.PodFile;
import id.anteraja.maa.agent.model.request.ConfirmDeliveryReqBody;
import id.anteraja.maa.agent.model.request.ConfirmExceptionReqBody;
import id.anteraja.maa.agent.model.request.GetDataOrderReq;
import id.anteraja.maa.agent.model.request.PodDelivery;
import id.anteraja.maa.agent.model.request.UmaxDlvInfoReqBody;
import id.anteraja.maa.agent.model.response.DlvExcpRemark;
import id.anteraja.maa.agent.model.response.DlvExcpRemarkCodeResp;
import id.anteraja.maa.agent.model.response.GeolocInfo;
import id.anteraja.maa.agent.model.response.GetDataOrderResp;
import id.anteraja.maa.agent.model.response.UmaxDlvDetails;
import id.anteraja.maa.agent.model.response.UmaxDlvResp;
import id.anteraja.maa.agent.network.BusinessApi;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.agent.network.MaaFileGwApi;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.model.Partner;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import id.anteraja.maa.db.service.repository.PartnerRepository;
import id.zelory.compressor.Compressor;
import id.zelory.compressor.constraint.Compression;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.b.internal.DebugMetadata;
import kotlin.coroutines.b.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.v;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.p, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 À\u00012\u00020\u0001:\u0002À\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010x\u001a\u00020yJ\u0006\u0010z\u001a\u00020yJ\u0006\u0010{\u001a\u00020yJ\u0006\u0010|\u001a\u00020yJ#\u0010}\u001a\u00020y2\u0006\u0010~\u001a\u00020,2\u0007\u0010\u007f\u001a\u00030\u0080\u00012\b\u0010\u0081\u0001\u001a\u00030\u0082\u0001H\u0002J\u001b\u0010\u0083\u0001\u001a\u0004\u0018\u00010\r2\u0007\u0010\u0084\u0001\u001a\u00020\r2\u0007\u0010\u0085\u0001\u001a\u00020\rJ\u0007\u0010\u0086\u0001\u001a\u00020\u0005J\u0010\u0010\u0087\u0001\u001a\u00020\r2\u0007\u0010\u0088\u0001\u001a\u00020\rJ\u0013\u0010\u0089\u0001\u001a\u00020\r2\b\u0010\u008a\u0001\u001a\u00030\u008b\u0001H\u0002J\u0007\u0010\u008c\u0001\u001a\u00020yJ\u0007\u0010\u008d\u0001\u001a\u00020yJ\u0007\u0010\u008e\u0001\u001a\u00020\u0005J\u0019\u0010\u008f\u0001\u001a\u00020\u00052\u0007\u0010\u0085\u0001\u001a\u00020\r2\u0007\u0010\u0090\u0001\u001a\u00020\u0005J\u0007\u0010\u0091\u0001\u001a\u00020yJ\t\u0010\u0092\u0001\u001a\u00020yH\u0014J\u0013\u0010\u0093\u0001\u001a\u00020y2\b\u0010\u0094\u0001\u001a\u00030\u008b\u0001H\u0002J\u0013\u0010\u0095\u0001\u001a\u00020y2\b\u0010\u0096\u0001\u001a\u00030\u0097\u0001H\u0002J\u0013\u0010\u0098\u0001\u001a\u00020y2\b\u0010\u0094\u0001\u001a\u00030\u008b\u0001H\u0002J\u0013\u0010\u0099\u0001\u001a\u00020y2\b\u0010\u0096\u0001\u001a\u00030\u0097\u0001H\u0002J\u0013\u0010\u009a\u0001\u001a\u00020y2\b\u0010\u0094\u0001\u001a\u00030\u008b\u0001H\u0002J\u0013\u0010\u009b\u0001\u001a\u00020y2\b\u0010\u0096\u0001\u001a\u00030\u009c\u0001H\u0002J\u0013\u0010\u009d\u0001\u001a\u00020y2\b\u0010\u0094\u0001\u001a\u00030\u008b\u0001H\u0002J\u0013\u0010\u009e\u0001\u001a\u00020y2\b\u0010\u0096\u0001\u001a\u00030\u009f\u0001H\u0002J\u0013\u0010 \u0001\u001a\u00020y2\b\u0010\u0094\u0001\u001a\u00030\u008b\u0001H\u0002J\u0013\u0010¡\u0001\u001a\u00020y2\b\u0010\u0096\u0001\u001a\u00030¢\u0001H\u0002J\u0012\u0010£\u0001\u001a\u00020y2\u0007\u0010¤\u0001\u001a\u00020\rH\u0002J\u0012\u0010¥\u0001\u001a\u00020y2\u0007\u0010¤\u0001\u001a\u00020\rH\u0002J\u0007\u0010¦\u0001\u001a\u00020yJ\u0014\u0010§\u0001\u001a\u0004\u0018\u00010,2\u0007\u0010¤\u0001\u001a\u00020\rH\u0002J\u0007\u0010¨\u0001\u001a\u00020yJ\u0007\u0010©\u0001\u001a\u00020yJ$\u0010ª\u0001\u001a\u00020y2\b\u0010\u0081\u0001\u001a\u00030\u0082\u00012\b\u0010«\u0001\u001a\u00030¬\u00012\u0007\u0010\u0088\u0001\u001a\u00020\rJ\u001b\u0010\u00ad\u0001\u001a\u00020y2\u0007\u0010¤\u0001\u001a\u00020\r2\u0007\u0010®\u0001\u001a\u00020\rH\u0002J\u001d\u0010¯\u0001\u001a\u00020y2\u0007\u0010¤\u0001\u001a\u00020\r2\t\u0010°\u0001\u001a\u0004\u0018\u00010\rH\u0002J\u0007\u0010±\u0001\u001a\u00020yJ$\u0010²\u0001\u001a\u00020y2\u0007\u0010³\u0001\u001a\u00020,2\b\u0010´\u0001\u001a\u00030\u0080\u00012\b\u0010\u0081\u0001\u001a\u00030\u0082\u0001J\u0010\u0010µ\u0001\u001a\u00020y2\u0007\u0010¶\u0001\u001a\u00020\rJ\u0010\u0010·\u0001\u001a\u00020y2\u0007\u0010¸\u0001\u001a\u00020`J\u0019\u0010¹\u0001\u001a\u00020y2\u0007\u0010º\u0001\u001a\u00020\r2\u0007\u0010»\u0001\u001a\u00020\rJ\u0010\u0010¼\u0001\u001a\u00020y2\u0007\u0010½\u0001\u001a\u00020\rJ\u0010\u0010¾\u0001\u001a\u00020y2\u0007\u0010½\u0001\u001a\u00020\rJ\u0010\u0010¿\u0001\u001a\u00020y2\u0007\u0010½\u0001\u001a\u00020\rR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u001c\u0010&\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0019R\u001a\u0010.\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010(\"\u0004\b0\u0010*R\u001c\u00101\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010(\"\u0004\b3\u0010*R\u001c\u00104\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010(\"\u0004\b6\u0010*R!\u00107\u001a\u0012\u0012\u0004\u0012\u00020908j\b\u0012\u0004\u0012\u000209`:¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u001e\u0010=\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0019\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010\u0019R\u0019\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u0019R\u0019\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010\u0019R\u0019\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\u0019R\u0017\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u0010\u0019R\u0017\u0010I\u001a\b\u0012\u0004\u0012\u00020,0\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010\u0019R\u001a\u0010K\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010(\"\u0004\bM\u0010*R\u0017\u0010N\u001a\b\u0012\u0004\u0012\u00020,0\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\u0019R\u001a\u0010P\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010(\"\u0004\bR\u0010*R\u001c\u0010S\u001a\u0004\u0018\u00010TX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u001a\u0010Y\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010(\"\u0004\b[\u0010*R\"\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010\u0019\"\u0004\b^\u0010\u001bR'\u0010_\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020`08j\b\u0012\u0004\u0012\u00020``:0\u0004¢\u0006\b\n\u0000\u001a\u0004\ba\u0010\u0019R\u0019\u0010b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0004¢\u0006\b\n\u0000\u001a\u0004\bc\u0010\u0019R\u001c\u0010d\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010(\"\u0004\bf\u0010*R\u001c\u0010g\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010(\"\u0004\bi\u0010*R\"\u0010j\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010`0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010\u0019\"\u0004\bl\u0010\u001bR\u0017\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\bn\u0010\u0019R\u0010\u0010o\u001a\u0004\u0018\u00010pX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00050r8F¢\u0006\u0006\u001a\u0004\bs\u0010tR\u0010\u0010u\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010v\u001a\b\u0012\u0004\u0012\u00020w0rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Á\u0001"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/DeliveryViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "_timerFinished", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "agentStaffId", BuildConfig.FLAVOR, "businessApi", "Lid/anteraja/maa/agent/network/BusinessApi;", "getBusinessApi", "()Lid/anteraja/maa/agent/network/BusinessApi;", "setBusinessApi", "(Lid/anteraja/maa/agent/network/BusinessApi;)V", "disposable", "Lio/reactivex/disposables/Disposable;", "dlvPersonalInfo", "Lid/anteraja/maa/agent/model/response/UmaxDlvDetails;", "getDlvPersonalInfo", "()Landroidx/lifecycle/MutableLiveData;", "setDlvPersonalInfo", "(Landroidx/lifecycle/MutableLiveData;)V", "dropoffApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "getDropoffApi", "()Lid/anteraja/maa/agent/network/MaaDropoffApi;", "setDropoffApi", "(Lid/anteraja/maa/agent/network/MaaDropoffApi;)V", "errUpload", "getErrUpload", "errorMessage", "getErrorMessage", "excNotes", "getExcNotes", "()Ljava/lang/String;", "setExcNotes", "(Ljava/lang/String;)V", "excPic", "Ljava/io/File;", "getExcPic", "excPicName", "getExcPicName", "setExcPicName", "exceptionCode", "getExceptionCode", "setExceptionCode", "exceptionRemark", "getExceptionRemark", "setExceptionRemark", "failedFiles", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/PodFile;", "Lkotlin/collections/ArrayList;", "getFailedFiles", "()Ljava/util/ArrayList;", "fileGwApi", "Lid/anteraja/maa/agent/network/MaaFileGwApi;", "getFileGwApi", "()Lid/anteraja/maa/agent/network/MaaFileGwApi;", "setFileGwApi", "(Lid/anteraja/maa/agent/network/MaaFileGwApi;)V", "initWaybill", "getInitWaybill", "isCompressDone", "isDeliveryConfirmed", "isExceptionConfirmed", "isProgressRunning", "podPic", "getPodPic", "podPicName", "getPodPicName", "setPodPicName", "podSign", "getPodSign", "podSignName", "getPodSignName", "setPodSignName", "receiverGeoloc", "Lid/anteraja/maa/agent/model/response/GeolocInfo;", "getReceiverGeoloc", "()Lid/anteraja/maa/agent/model/response/GeolocInfo;", "setReceiverGeoloc", "(Lid/anteraja/maa/agent/model/response/GeolocInfo;)V", "receiverName", "getReceiverName", "setReceiverName", "receiverType", "getReceiverType", "setReceiverType", "remarkCodes", "Lid/anteraja/maa/agent/model/response/DlvExcpRemark;", "getRemarkCodes", "rschDateUi", "getRschDateUi", "rschEnd", "getRschEnd", "setRschEnd", "rschStart", "getRschStart", "setRschStart", "selectedRemark", "getSelectedRemark", "setSelectedRemark", "setExcForm", "getSetExcForm", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "timerFinished", "Landroidx/lifecycle/LiveData;", "getTimerFinished", "()Landroidx/lifecycle/LiveData;", "token", "userRepo", "Lid/anteraja/maa/db/service/model/MaaUser;", "clearAllImagePaths", BuildConfig.FLAVOR, "clearPodExcPic", "clearPodPic", "clearPodSign", "compressedImageFile", "inputFile", "imgType", BuildConfig.FLAVOR, "context", "Landroid/content/Context;", "convertToIso8601", "datePart", "timePart", "ensureDataAvailable", "generateFileName", "picType", "getComprehensiveErrorMessage", "error", BuildConfig.FLAVOR, "getDataOrder", "getDataOrderMock", "isExcFormValid", "isRescheduleValid", "isFutureDay", "logValue", "onCleared", "onConfirmDeliveryFailed", "t", "onConfirmDeliverySuccess", "response", "Lid/anteraja/maa/agent/model/CommonResponse;", "onConfirmExceptionFailed", "onConfirmExceptionSuccess", "onGetDetailOrderFailed", "onGetDetailOrderSuccess", "Lid/anteraja/maa/agent/model/response/GetDataOrderResp;", "onSearchRemarkFailed", "onSearchRemarkSuccess", "Lid/anteraja/maa/agent/model/response/DlvExcpRemarkCodeResp;", "onUmaxFailed", "onUmaxSuccess", "Lid/anteraja/maa/agent/model/response/UmaxDlvResp;", "removeImagePathFromPrefs", "key", "removeStringFromPrefs", "resetExcpForm", "restoreImage", "restoreSavedImages", "restoreSavedSchedule", "saveBitmapAsJpg", "bitmap", "Landroid/graphics/Bitmap;", "saveImagePathToPrefs", "path", "saveStringToPrefs", "value", "searchRemark", "setPodPic", "file", "imgtype", "setRecType", "type", "setRemark", "remark", "setScheduleExcp", "timeRange", "date", "unMaskDlvInfo", "waybillNo", "uploadImagesThenConfirmDelivery", "uploadImagesThenConfirmException", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class DeliveryViewModel extends MaaAgentViewModel {
    public static final a e = new a(null);
    private final w<Boolean> A;
    private final w<Boolean> B;
    private String C;
    private String D;
    private final w<String> E;
    private final w<ArrayList<DlvExcpRemark>> F;
    private w<DlvExcpRemark> G;
    private String H;
    private final w<File> I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaAgentApi f12611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BusinessApi f12612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MaaFileGwApi f12613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MaaDropoffApi f12614d;
    private io.b.b.b f;
    private io.b.b.a g;
    private w<UmaxDlvDetails> h = new w<>();
    private final w<String> i = new w<>();
    private final w<Boolean> j = new w<>(false);
    private final LiveData<MaaUser> k = MaaUserRepository.f16690a.a().a();
    private final String l;
    private String m;
    private final w<Boolean> n;
    private final w<String> o;
    private final w<String> p;
    private String q;
    private w<String> r;
    private String s;
    private String t;
    private final w<File> u;
    private final w<File> v;
    private GeolocInfo w;
    private final w<Boolean> x;
    private final w<Boolean> y;
    private final ArrayList<PodFile> z;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.p$m */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/CommonResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class m<T> implements io.b.d.d<CommonResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m f12632a = new m();

        m() {
        }

        @Override // io.b.d.d
        public final void a(CommonResponse commonResponse) {
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.p$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(b = "DeliveryViewModel.kt", c = {847}, d = "invokeSuspend", e = "id.anteraja.maa.agent.viewmodel.DeliveryViewModel$compressedImageFile$1")
    static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super v>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f12615a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f12616b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Context f12618d;
        final /* synthetic */ File e;
        final /* synthetic */ int f;
        private CoroutineScope g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, File file, int i, Continuation continuation) {
            super(2, continuation);
            this.f12618d = context;
            this.e = file;
            this.f = i;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object a(CoroutineScope coroutineScope, Continuation<? super v> continuation) {
            return ((b) a((Object) coroutineScope, (Continuation<?>) continuation)).a(v.f17480a);
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Continuation<v> a(Object obj, Continuation<?> continuation) {
            kotlin.jvm.internal.j.c(continuation, "completion");
            b bVar = DeliveryViewModel.this.new b(this.f12618d, this.e, this.f, continuation);
            bVar.g = (CoroutineScope) obj;
            return bVar;
        }

        /* JADX INFO: renamed from: id.anteraja.maa.agent.f.p$b$a */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lid/zelory/compressor/constraint/Compression;", "invoke"}, k = 3, mv = {1, 1, 15})
        static final class a extends Lambda implements Function1<Compression, v> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f12619a = new a();

            a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ v a(Compression compression) {
                a2(compression);
                return v.f17480a;
            }

            /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
            public final void a2(Compression compression) {
                kotlin.jvm.internal.j.c(compression, "$receiver");
                id.zelory.compressor.constraint.d.a(compression, 640, 0, Bitmap.CompressFormat.JPEG, 0, 10, null);
                id.zelory.compressor.constraint.f.a(compression, 102400L, 0, 0, 6, null);
            }
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Object a(Object obj) {
            Object objA = kotlin.coroutines.intrinsics.b.a();
            int i = this.f12616b;
            try {
                if (i == 0) {
                    kotlin.p.a(obj);
                    CoroutineScope coroutineScope = this.g;
                    Compressor compressor = Compressor.f11095a;
                    Context context = this.f12618d;
                    File file = this.e;
                    a aVar = a.f12619a;
                    this.f12615a = coroutineScope;
                    this.f12616b = 1;
                    obj = Compressor.a(compressor, context, file, null, aVar, this, 4, null);
                    if (obj == objA) {
                        return objA;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.p.a(obj);
                }
                File file2 = (File) obj;
                if (file2.exists()) {
                    Log.d("Compressor", "Compressed file size: " + file2.length() + " bytes");
                    switch (this.f) {
                        case R.styleable.AppCompatTheme_textAppearanceListItem /* 101 */:
                            DeliveryViewModel.this.t().a(file2);
                            DeliveryViewModel deliveryViewModel = DeliveryViewModel.this;
                            String absolutePath = file2.getAbsolutePath();
                            kotlin.jvm.internal.j.a((Object) absolutePath, "compressedFile.absolutePath");
                            deliveryViewModel.c("exc_pic_path", absolutePath);
                            break;
                        case R.styleable.AppCompatTheme_textAppearanceListItemSecondary /* 102 */:
                            DeliveryViewModel.this.i().a(file2);
                            DeliveryViewModel deliveryViewModel2 = DeliveryViewModel.this;
                            String absolutePath2 = file2.getAbsolutePath();
                            kotlin.jvm.internal.j.a((Object) absolutePath2, "compressedFile.absolutePath");
                            deliveryViewModel2.c("pod_sign_path", absolutePath2);
                            break;
                        case R.styleable.AppCompatTheme_textAppearanceListItemSmall /* 103 */:
                            DeliveryViewModel.this.j().a(file2);
                            DeliveryViewModel deliveryViewModel3 = DeliveryViewModel.this;
                            String absolutePath3 = file2.getAbsolutePath();
                            kotlin.jvm.internal.j.a((Object) absolutePath3, "compressedFile.absolutePath");
                            deliveryViewModel3.c("pod_pic_path", absolutePath3);
                            break;
                    }
                    DeliveryViewModel.this.l().a(kotlin.coroutines.b.internal.b.a(true));
                } else {
                    Log.e("Compressor", "Compression failed");
                    DeliveryViewModel.this.l().a(kotlin.coroutines.b.internal.b.a(false));
                }
            } catch (Exception e) {
                Log.e("Compressor", "Compression error: " + e.getMessage());
                DeliveryViewModel.this.l().a(kotlin.coroutines.b.internal.b.a(false));
            }
            return v.f17480a;
        }
    }

    public DeliveryViewModel() {
        String agentStaffId;
        Partner partnerA = PartnerRepository.f16694a.a().a().a();
        this.l = partnerA != null ? partnerA.getAuthToken() : null;
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        this.m = (maaUserA == null || (agentStaffId = maaUserA.getAgentStaffId()) == null) ? BuildConfig.FLAVOR : agentStaffId;
        this.n = new w<>();
        this.o = new w<>();
        this.p = new w<>();
        this.q = BuildConfig.FLAVOR;
        this.r = new w<>();
        this.s = BuildConfig.FLAVOR;
        this.t = BuildConfig.FLAVOR;
        this.u = new w<>();
        this.v = new w<>();
        this.x = new w<>(null);
        this.y = new w<>(null);
        this.z = new ArrayList<>();
        this.A = new w<>(false);
        this.B = new w<>(null);
        this.E = new w<>(null);
        this.F = new w<>();
        this.G = new w<>(null);
        this.H = BuildConfig.FLAVOR;
        this.I = new w<>();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.p$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/DeliveryViewModel$Companion;", BuildConfig.FLAVOR, "()V", "KEY_EXC_NOTES", BuildConfig.FLAVOR, "KEY_EXC_PIC_PATH", "KEY_POD_PIC_PATH", "KEY_POD_SIGN_PATH", "KEY_REMARK_CODE", "KEY_RSCH_DATE_UI", "KEY_RSCH_END", "KEY_RSCH_START", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public final w<UmaxDlvDetails> b() {
        return this.h;
    }

    public final w<String> c() {
        return this.i;
    }

    public final w<Boolean> e() {
        return this.j;
    }

    public final w<String> f() {
        return this.o;
    }

    public final w<String> g() {
        return this.p;
    }

    public final void a(String str) {
        kotlin.jvm.internal.j.c(str, "<set-?>");
        this.q = str;
    }

    public final w<String> h() {
        return this.r;
    }

    public final w<File> i() {
        return this.u;
    }

    public final w<File> j() {
        return this.v;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final GeolocInfo getW() {
        return this.w;
    }

    public final w<Boolean> l() {
        return this.x;
    }

    public final w<Boolean> m() {
        return this.y;
    }

    public final ArrayList<PodFile> n() {
        return this.z;
    }

    public final w<Boolean> o() {
        return this.A;
    }

    public final w<Boolean> p() {
        return this.B;
    }

    public final w<String> q() {
        return this.E;
    }

    public final w<ArrayList<DlvExcpRemark>> r() {
        return this.F;
    }

    public final w<DlvExcpRemark> s() {
        return this.G;
    }

    public final w<File> t() {
        return this.I;
    }

    public final boolean a(String str, boolean z) {
        String string;
        kotlin.jvm.internal.j.c(str, "timePart");
        if (z) {
            return true;
        }
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("H:mm", Locale.getDefault());
        String str2 = (String) kotlin.collections.j.e(kotlin.text.n.b((CharSequence) str, new String[]{"-"}, false, 0, 6, (Object) null));
        if (str2 != null) {
            Objects.requireNonNull(str2, "null cannot be cast to non-null type kotlin.CharSequence");
            string = kotlin.text.n.b((CharSequence) str2).toString();
        } else {
            string = null;
        }
        if (string == null) {
            return true;
        }
        try {
            Date date = simpleDateFormat.parse(string);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(date);
            calendar2.set(1, calendar.get(1));
            calendar2.set(2, calendar.get(2));
            calendar2.set(5, calendar.get(5));
            return calendar2.after(calendar);
        } catch (Exception unused) {
            return false;
        }
    }

    public final void a(String str, String str2) {
        kotlin.jvm.internal.j.c(str, "timeRange");
        kotlin.jvm.internal.j.c(str2, "date");
        List<String> listB = kotlin.text.n.b((CharSequence) str, new String[]{"-"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(kotlin.collections.j.a((Iterable) listB, 10));
        for (String str3 : listB) {
            Objects.requireNonNull(str3, "null cannot be cast to non-null type kotlin.CharSequence");
            arrayList.add(kotlin.text.n.b((CharSequence) str3).toString());
        }
        ArrayList arrayList2 = arrayList;
        String str4 = (String) arrayList2.get(0);
        String str5 = (String) arrayList2.get(1);
        this.C = b(str2, str4);
        this.D = b(str2, str5);
        this.E.b(str2 + " (" + str + ')');
        d("rsch_date_ui", this.E.a());
        d("rsch_start", this.C);
        d("rsch_end", this.D);
    }

    public final String b(String str, String str2) {
        kotlin.jvm.internal.j.c(str, "datePart");
        kotlin.jvm.internal.j.c(str2, "timePart");
        String str3 = str + " , " + str2;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEEE, dd MMM yyyy , HH:mm", new Locale("id", "ID"));
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Jakarta"));
        try {
            Date date = simpleDateFormat.parse(str3);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
            simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
            Log.d("Iso8601-UTC", simpleDateFormat2.format(date));
            return simpleDateFormat2.format(date);
        } catch (Exception e2) {
            e2.printStackTrace();
            e2.printStackTrace();
            Log.d("convertToIso8601-catch", v.f17480a.toString());
            return null;
        }
    }

    public final void a(DlvExcpRemark dlvExcpRemark) {
        kotlin.jvm.internal.j.c(dlvExcpRemark, "remark");
        this.G.b(dlvExcpRemark);
    }

    public final void c(String str) {
        kotlin.jvm.internal.j.c(str, "type");
        this.r.b(str);
    }

    public final void u() {
        this.v.b((File) null);
        this.t = BuildConfig.FLAVOR;
        i("pod_pic_path");
    }

    public final void v() {
        this.u.b((File) null);
        i("pod_sign_path");
    }

    public final void w() {
        this.I.b((File) null);
        this.H = BuildConfig.FLAVOR;
        i("exc_pic_path");
    }

    public final void x() {
        this.I.b((File) null);
        this.H = BuildConfig.FLAVOR;
        this.E.b((String) null);
        String str = (String) null;
        this.D = str;
        this.C = str;
        this.G.b((DlvExcpRemark) null);
        i("exc_pic_path");
        j("rsch_date_ui");
        j("rsch_start");
        j("rsch_end");
    }

    public final boolean y() {
        if (this.h.a() != null) {
            return true;
        }
        String strA = this.i.a();
        String str = strA;
        if (str == null || kotlin.text.n.a((CharSequence) str)) {
            return false;
        }
        d.a.a.a("dlvPersonalInfo is null but waybill available - auto-fetching: " + strA, new Object[0]);
        A();
        return true;
    }

    public final void d(String str) {
        String waybillNo;
        String waybillNo2;
        kotlin.jvm.internal.j.c(str, "waybillNo");
        if (kotlin.jvm.internal.j.a((Object) this.j.a(), (Object) false)) {
            this.j.b(true);
            try {
                PodFile[] podFileArr = new PodFile[2];
                String str2 = this.t;
                File fileA = this.v.a();
                if (fileA == null) {
                    kotlin.jvm.internal.j.a();
                }
                kotlin.jvm.internal.j.a((Object) fileA, "podPic.value!!");
                podFileArr[0] = new PodFile(str2, fileA, R.styleable.AppCompatTheme_textAppearanceListItemSmall);
                String str3 = this.s;
                File fileA2 = this.u.a();
                if (fileA2 == null) {
                    kotlin.jvm.internal.j.a();
                }
                kotlin.jvm.internal.j.a((Object) fileA2, "podSign.value!!");
                podFileArr[1] = new PodFile(str3, fileA2, R.styleable.AppCompatTheme_textAppearanceListItemSecondary);
                ArrayList<PodFile> arrayListD = kotlin.collections.j.d(podFileArr);
                ArrayList arrayList = new ArrayList(kotlin.collections.j.a((Iterable) arrayListD, 10));
                for (PodFile podFile : arrayListD) {
                    HashMap map = new HashMap();
                    com.google.gson.f fVar = new com.google.gson.f();
                    UmaxDlvDetails umaxDlvDetailsA = this.h.a();
                    if (umaxDlvDetailsA == null || (waybillNo2 = umaxDlvDetailsA.getWaybillNo()) == null) {
                        waybillNo2 = str;
                    }
                    map.put("ehead", fVar.a(new PodDelivery(waybillNo2, podFile.getFileName(), String.valueOf(podFile.getPicType()), BuildConfig.FLAVOR)));
                    File file = new File(podFile.getPicture().getPath());
                    if (!file.exists() || file.length() == 0) {
                        throw new IllegalStateException("Invalid file: " + file.getPath());
                    }
                    MultipartBody.c cVarA = MultipartBody.c.f18193a.a("file", podFile.getFileName(), RequestBody.g.a(file, MediaType.f18182a.a("image/*")));
                    MaaFileGwApi maaFileGwApi = this.f12613c;
                    if (maaFileGwApi == null) {
                        kotlin.jvm.internal.j.b("fileGwApi");
                    }
                    arrayList.add(maaFileGwApi.a(map, cVarA).b(m.f12632a).a(new i(podFile, this, str)));
                }
                io.b.b bVarC = io.b.g.a(arrayList).b(io.b.h.a.a()).a(new l()).c();
                BusinessApi businessApi = this.f12612b;
                if (businessApi == null) {
                    kotlin.jvm.internal.j.b("businessApi");
                }
                String str4 = this.m;
                UmaxDlvDetails umaxDlvDetailsA2 = this.h.a();
                String str5 = (umaxDlvDetailsA2 == null || (waybillNo = umaxDlvDetailsA2.getWaybillNo()) == null) ? str : waybillNo;
                String str6 = this.q;
                String strA = this.r.a();
                io.b.b.b bVarA = bVarC.a(businessApi.a(new ConfirmDeliveryReqBody(str4, str5, str6, strA != null ? strA : BuildConfig.FLAVOR, kotlin.collections.j.d(this.s, this.t)))).b(io.b.h.a.a()).a(io.b.a.b.a.a()).a(new j(), new k());
                this.f = bVarA;
                io.b.b.a aVar = this.g;
                if (aVar != null) {
                    if (bVarA == null) {
                        kotlin.jvm.internal.j.a();
                    }
                    aVar.a(bVarA);
                }
            } catch (Exception e2) {
                this.o.b(b(e2));
                this.j.b(false);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.p$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept", "id/anteraja/maa/agent/viewmodel/DeliveryViewModel$uploadImagesThenConfirmDelivery$uploadObservables$1$2"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements io.b.d.d<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ PodFile f12626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DeliveryViewModel f12627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f12628c;

        i(PodFile podFile, DeliveryViewModel deliveryViewModel, String str) {
            this.f12626a = podFile;
            this.f12627b = deliveryViewModel;
            this.f12628c = str;
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            this.f12627b.n().add(this.f12626a);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.p$l */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class l<T> implements io.b.d.d<Throwable> {
        l() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            w<String> wVarG = DeliveryViewModel.this.g();
            DeliveryViewModel deliveryViewModel = DeliveryViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "error");
            wVarG.b(deliveryViewModel.b(th));
            DeliveryViewModel.this.e().b(false);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.p$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "response", "Lid/anteraja/maa/agent/model/CommonResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements io.b.d.d<CommonResponse> {
        j() {
        }

        @Override // io.b.d.d
        public final void a(CommonResponse commonResponse) {
            DeliveryViewModel deliveryViewModel = DeliveryViewModel.this;
            kotlin.jvm.internal.j.a((Object) commonResponse, "response");
            deliveryViewModel.a(commonResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.p$k */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class k<T> implements io.b.d.d<Throwable> {
        k() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            DeliveryViewModel deliveryViewModel = DeliveryViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "error");
            deliveryViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(CommonResponse commonResponse) {
        if (commonResponse.getStatus() == 200) {
            this.y.b(true);
            z();
        } else {
            this.y.b(false);
            this.o.b(commonResponse.getInfo());
        }
        this.j.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(CommonResponse commonResponse) {
        if (commonResponse.getStatus() == 200) {
            this.B.b(true);
            i("exc_pic_path");
            j("rsch_date_ui");
            j("rsch_start");
            j("rsch_end");
        } else {
            this.B.b(false);
        }
        this.j.b(false);
    }

    public final void z() {
        i("pod_pic_path");
        i("pod_sign_path");
        i("exc_pic_path");
        j("rsch_date_ui");
        j("rsch_start");
        j("rsch_end");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        Log.e("onConfirmDeliveryFailed", "Error occurred in confirm delivery");
        this.p.b(b(th));
        this.j.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String b(Throwable th) {
        List list;
        th.printStackTrace();
        String strA = id.anteraja.maa.common.utils.n.a(th);
        if (strA != null) {
            return strA;
        }
        if (kotlin.jvm.internal.j.a((Object) th.getClass().getSimpleName(), (Object) "CompositeException")) {
            Log.e("CompositeException", "Handling composite exception");
            try {
                Field declaredField = th.getClass().getDeclaredField("exceptions");
                kotlin.jvm.internal.j.a((Object) declaredField, "error.javaClass.getDeclaredField(\"exceptions\")");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(th);
                if (!(obj instanceof List)) {
                    obj = null;
                }
                list = (List) obj;
            } catch (Exception unused) {
                list = null;
            }
            if (list != null && (!list.isEmpty())) {
                StringBuilder sb = new StringBuilder();
                sb.append("Multiple errors occurred:\n");
                for (Object obj2 : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        kotlin.collections.j.b();
                    }
                    Throwable th2 = (Throwable) obj2;
                    sb.append(i2 + ". " + th2.getClass().getSimpleName() + ": " + th2.getMessage() + '\n');
                    th2.printStackTrace();
                    i = i2;
                }
                String string = sb.toString();
                kotlin.jvm.internal.j.a((Object) string, "errorDetails.toString()");
                return string;
            }
        }
        if (th instanceof c.h) {
            try {
                c.m<?> mVarC = ((c.h) th).c();
                ResponseBody responseBodyF = mVarC != null ? mVarC.f() : null;
                if (responseBodyF != null) {
                    String strA2 = kotlin.io.l.a(responseBodyF.f());
                    Log.e("HttpException", "Error body: " + strA2);
                    CommonResponse commonResponse = (CommonResponse) new com.google.gson.f().a(strA2, CommonResponse.class);
                    String info = commonResponse.getInfo();
                    if (((info == null || kotlin.text.n.a((CharSequence) info)) ? 1 : 0) == 0) {
                        return commonResponse.getInfo();
                    }
                }
                return "HTTP Error " + ((c.h) th).a() + ": " + ((c.h) th).b();
            } catch (Exception e2) {
                Log.e("HttpException", "Failed to parse error body", e2);
                return "HTTP Error: " + th.getMessage();
            }
        }
        if (th instanceof IOException) {
            return "Network error: " + th.getMessage();
        }
        Throwable cause = th.getCause();
        String message = cause != null ? cause.getMessage() : null;
        String str = message;
        if (((str == null || kotlin.text.n.a((CharSequence) str)) ? 1 : 0) == 0) {
            Log.e("ErrorCause", "Cause message: " + message);
            return message + " (" + th.getClass().getSimpleName() + ')';
        }
        Log.e("ErrorFallback", "Using fallback error message");
        return "Error: " + th.getClass().getSimpleName() + " - " + th.getMessage();
    }

    public final void A() {
        if (kotlin.jvm.internal.j.a((Object) this.j.a(), (Object) false)) {
            this.j.b(true);
            try {
                String strA = this.i.a();
                if (strA == null) {
                    strA = BuildConfig.FLAVOR;
                }
                GetDataOrderReq getDataOrderReq = new GetDataOrderReq(strA);
                BusinessApi businessApi = this.f12612b;
                if (businessApi == null) {
                    kotlin.jvm.internal.j.b("businessApi");
                }
                io.b.b.b bVarA = businessApi.a(getDataOrderReq).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new c(), new d());
                this.f = bVarA;
                io.b.b.a aVar = this.g;
                if (aVar != null) {
                    if (bVarA == null) {
                        kotlin.jvm.internal.j.a();
                    }
                    aVar.a(bVarA);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.p$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/GetDataOrderResp;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<GetDataOrderResp> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(GetDataOrderResp getDataOrderResp) {
            DeliveryViewModel deliveryViewModel = DeliveryViewModel.this;
            kotlin.jvm.internal.j.a((Object) getDataOrderResp, "it");
            deliveryViewModel.a(getDataOrderResp);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.p$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<Throwable> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            DeliveryViewModel deliveryViewModel = DeliveryViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            deliveryViewModel.c(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(GetDataOrderResp getDataOrderResp) {
        if (getDataOrderResp.getStatus() == 200) {
            String waybillNo = getDataOrderResp.getContent().getWaybillNo();
            if (!(waybillNo == null || kotlin.text.n.a((CharSequence) waybillNo))) {
                String waybillNo2 = getDataOrderResp.getContent().getWaybillNo();
                String bookingId = getDataOrderResp.getContent().getBookingId();
                StringCompanionObject stringCompanionObject = StringCompanionObject.f17404a;
                Locale locale = Locale.US;
                kotlin.jvm.internal.j.a((Object) locale, "Locale.US");
                String str = String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(getDataOrderResp.getContent().getTotalWeight())}, 1));
                kotlin.jvm.internal.j.b(str, "java.lang.String.format(locale, format, *args)");
                this.h.b(new UmaxDlvDetails(BuildConfig.FLAVOR, waybillNo2, bookingId, BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, Double.parseDouble(str), getDataOrderResp.getContent().getShipperName(), getDataOrderResp.getContent().getShipperPhone(), BuildConfig.FLAVOR, getDataOrderResp.getContent().getReceiverName(), getDataOrderResp.getContent().getReceiverPhone(), BuildConfig.FLAVOR, getDataOrderResp.getContent().getReceiverAddress(), getDataOrderResp.getContent().getServiceCode(), false));
                this.w = getDataOrderResp.getContent().getReceiverGeoloc();
            } else {
                this.o.b("Data tidak ditemukan");
            }
        } else {
            this.o.b(getDataOrderResp.getInfo());
        }
        this.j.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.o;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.j.b(false);
    }

    public final void e(String str) {
        kotlin.jvm.internal.j.c(str, "waybillNo");
        if (kotlin.jvm.internal.j.a((Object) this.j.a(), (Object) false)) {
            this.j.b(true);
            try {
                MaaUser maaUserA = this.k.a();
                if (maaUserA == null) {
                    kotlin.jvm.internal.j.a();
                }
                UmaxDlvInfoReqBody umaxDlvInfoReqBody = new UmaxDlvInfoReqBody(maaUserA.getAgentStaffId(), kotlin.collections.j.d(str));
                BusinessApi businessApi = this.f12612b;
                if (businessApi == null) {
                    kotlin.jvm.internal.j.b("businessApi");
                }
                io.b.b.b bVarA = businessApi.a(umaxDlvInfoReqBody).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new g(), new h());
                this.f = bVarA;
                io.b.b.a aVar = this.g;
                if (aVar != null) {
                    if (bVarA == null) {
                        kotlin.jvm.internal.j.a();
                    }
                    aVar.a(bVarA);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.p$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/UmaxDlvResp;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements io.b.d.d<UmaxDlvResp> {
        g() {
        }

        @Override // io.b.d.d
        public final void a(UmaxDlvResp umaxDlvResp) {
            DeliveryViewModel deliveryViewModel = DeliveryViewModel.this;
            kotlin.jvm.internal.j.a((Object) umaxDlvResp, "it");
            deliveryViewModel.a(umaxDlvResp);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.p$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements io.b.d.d<Throwable> {
        h() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            DeliveryViewModel deliveryViewModel = DeliveryViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            deliveryViewModel.d(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(UmaxDlvResp umaxDlvResp) {
        if (umaxDlvResp.getStatus() == 200) {
            if (!umaxDlvResp.getContent().getListWaybillNo().isEmpty()) {
                String reasonUnmaskFailed = ((UmaxDlvDetails) kotlin.collections.j.d((List) umaxDlvResp.getContent().getListWaybillNo())).getReasonUnmaskFailed();
                String waybillNo = ((UmaxDlvDetails) kotlin.collections.j.d((List) umaxDlvResp.getContent().getListWaybillNo())).getWaybillNo();
                String bookingid = ((UmaxDlvDetails) kotlin.collections.j.d((List) umaxDlvResp.getContent().getListWaybillNo())).getBookingid();
                String clientCode = ((UmaxDlvDetails) kotlin.collections.j.d((List) umaxDlvResp.getContent().getListWaybillNo())).getClientCode();
                String cmdmCode = ((UmaxDlvDetails) kotlin.collections.j.d((List) umaxDlvResp.getContent().getListWaybillNo())).getCmdmCode();
                String str = cmdmCode != null ? cmdmCode : BuildConfig.FLAVOR;
                String hub = ((UmaxDlvDetails) kotlin.collections.j.d((List) umaxDlvResp.getContent().getListWaybillNo())).getHub();
                String str2 = hub != null ? hub : BuildConfig.FLAVOR;
                StringCompanionObject stringCompanionObject = StringCompanionObject.f17404a;
                Locale locale = Locale.US;
                kotlin.jvm.internal.j.a((Object) locale, "Locale.US");
                String str3 = String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(((UmaxDlvDetails) kotlin.collections.j.d((List) umaxDlvResp.getContent().getListWaybillNo())).getWeight())}, 1));
                kotlin.jvm.internal.j.b(str3, "java.lang.String.format(locale, format, *args)");
                double d2 = Double.parseDouble(str3);
                String shipperName = ((UmaxDlvDetails) kotlin.collections.j.d((List) umaxDlvResp.getContent().getListWaybillNo())).getShipperName();
                String shipperPhone = ((UmaxDlvDetails) kotlin.collections.j.d((List) umaxDlvResp.getContent().getListWaybillNo())).getShipperPhone();
                String shipperEmail = ((UmaxDlvDetails) kotlin.collections.j.d((List) umaxDlvResp.getContent().getListWaybillNo())).getShipperEmail();
                String str4 = shipperEmail != null ? shipperEmail : BuildConfig.FLAVOR;
                String receiverName = ((UmaxDlvDetails) kotlin.collections.j.d((List) umaxDlvResp.getContent().getListWaybillNo())).getReceiverName();
                String receiverPhone = ((UmaxDlvDetails) kotlin.collections.j.d((List) umaxDlvResp.getContent().getListWaybillNo())).getReceiverPhone();
                String receiverEmail = ((UmaxDlvDetails) kotlin.collections.j.d((List) umaxDlvResp.getContent().getListWaybillNo())).getReceiverEmail();
                this.h.b(new UmaxDlvDetails(reasonUnmaskFailed, waybillNo, bookingid, clientCode, str, str2, d2, shipperName, shipperPhone, str4, receiverName, receiverPhone, receiverEmail != null ? receiverEmail : BuildConfig.FLAVOR, ((UmaxDlvDetails) kotlin.collections.j.d((List) umaxDlvResp.getContent().getListWaybillNo())).getAddress(), ((UmaxDlvDetails) kotlin.collections.j.d((List) umaxDlvResp.getContent().getListWaybillNo())).getServiceCode(), ((UmaxDlvDetails) kotlin.collections.j.d((List) umaxDlvResp.getContent().getListWaybillNo())).getUnmaskFailed()));
            } else {
                this.o.b("Data tidak ditemukan");
            }
        } else {
            this.o.b(umaxDlvResp.getInfo());
        }
        this.j.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(Throwable th) {
        String strA = id.anteraja.maa.common.utils.n.a(th);
        w<String> wVar = this.o;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.j.b(false);
    }

    public final void f(String str) {
        String waybillNo;
        String waybillNo2;
        String handler;
        kotlin.jvm.internal.j.c(str, "waybillNo");
        if (kotlin.jvm.internal.j.a((Object) this.j.a(), (Object) false)) {
            this.j.b(true);
            try {
                String str2 = this.H;
                File fileA = this.I.a();
                if (fileA == null) {
                    kotlin.jvm.internal.j.a();
                }
                kotlin.jvm.internal.j.a((Object) fileA, "excPic.value!!");
                PodFile podFile = new PodFile(str2, fileA, R.styleable.AppCompatTheme_textAppearanceListItem);
                HashMap map = new HashMap();
                com.google.gson.f fVar = new com.google.gson.f();
                UmaxDlvDetails umaxDlvDetailsA = this.h.a();
                if (umaxDlvDetailsA == null || (waybillNo = umaxDlvDetailsA.getWaybillNo()) == null) {
                    waybillNo = str;
                }
                map.put("ehead", fVar.a(new PodDelivery(waybillNo, podFile.getFileName(), String.valueOf(podFile.getPicType()), BuildConfig.FLAVOR)));
                File file = new File(podFile.getPicture().getPath());
                if (!file.exists() || file.length() == 0) {
                    throw new IllegalStateException("Invalid file: " + file.getPath());
                }
                MultipartBody.c cVarA = MultipartBody.c.f18193a.a("file", podFile.getFileName(), RequestBody.g.a(file, MediaType.f18182a.a("image/*")));
                MaaFileGwApi maaFileGwApi = this.f12613c;
                if (maaFileGwApi == null) {
                    kotlin.jvm.internal.j.b("fileGwApi");
                }
                io.b.b bVarC = maaFileGwApi.a(map, cVarA).a(new q(podFile)).b(io.b.h.a.a()).a(new p()).c();
                BusinessApi businessApi = this.f12612b;
                if (businessApi == null) {
                    kotlin.jvm.internal.j.b("businessApi");
                }
                DlvExcpRemark dlvExcpRemarkA = this.G.a();
                String str3 = (dlvExcpRemarkA == null || (handler = dlvExcpRemarkA.getHandler()) == null) ? BuildConfig.FLAVOR : handler;
                String str4 = this.m;
                UmaxDlvDetails umaxDlvDetailsA2 = this.h.a();
                String str5 = (umaxDlvDetailsA2 == null || (waybillNo2 = umaxDlvDetailsA2.getWaybillNo()) == null) ? str : waybillNo2;
                DlvExcpRemark dlvExcpRemarkA2 = this.G.a();
                String strValueOf = String.valueOf(dlvExcpRemarkA2 != null ? Integer.valueOf(dlvExcpRemarkA2.getRemarkCode()) : null);
                DlvExcpRemark dlvExcpRemarkA3 = this.G.a();
                String strValueOf2 = String.valueOf(dlvExcpRemarkA3 != null ? dlvExcpRemarkA3.getRemarkText() : null);
                String str6 = this.C;
                String str7 = str6 != null ? str6 : BuildConfig.FLAVOR;
                String str8 = this.D;
                io.b.b.b bVarA = bVarC.a(businessApi.a(new ConfirmExceptionReqBody(str3, str4, str5, strValueOf, strValueOf2, str7, str8 != null ? str8 : BuildConfig.FLAVOR, kotlin.collections.j.d(this.H)))).b(io.b.h.a.a()).a(io.b.a.b.a.a()).a(new n(), new o());
                this.f = bVarA;
                io.b.b.a aVar = this.g;
                if (aVar != null) {
                    if (bVarA == null) {
                        kotlin.jvm.internal.j.a();
                    }
                    aVar.a(bVarA);
                }
            } catch (Exception e2) {
                this.o.b(b(e2));
                this.j.b(false);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.p$q */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class q<T> implements io.b.d.d<Throwable> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PodFile f12637b;

        q(PodFile podFile) {
            this.f12637b = podFile;
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            DeliveryViewModel.this.n().add(this.f12637b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.p$p */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class p<T> implements io.b.d.d<Throwable> {
        p() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            w<String> wVarG = DeliveryViewModel.this.g();
            DeliveryViewModel deliveryViewModel = DeliveryViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "error");
            wVarG.b(deliveryViewModel.b(th));
            DeliveryViewModel.this.e().b(false);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.p$n */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "response", "Lid/anteraja/maa/agent/model/CommonResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class n<T> implements io.b.d.d<CommonResponse> {
        n() {
        }

        @Override // io.b.d.d
        public final void a(CommonResponse commonResponse) {
            DeliveryViewModel deliveryViewModel = DeliveryViewModel.this;
            kotlin.jvm.internal.j.a((Object) commonResponse, "response");
            deliveryViewModel.b(commonResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.p$o */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class o<T> implements io.b.d.d<Throwable> {
        o() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            DeliveryViewModel deliveryViewModel = DeliveryViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "error");
            deliveryViewModel.e(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(Throwable th) {
        Log.e("onConfirmExcptFailed", "Error occurred in confirm exception");
        this.o.b(b(th));
        this.j.b(false);
    }

    public final void B() {
        if (kotlin.jvm.internal.j.a((Object) this.j.a(), (Object) false)) {
            this.j.b(true);
            BusinessApi businessApi = this.f12612b;
            if (businessApi == null) {
                kotlin.jvm.internal.j.b("businessApi");
            }
            io.b.b.b bVarA = businessApi.a(70).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new e(), new f());
            this.f = bVarA;
            io.b.b.a aVar = this.g;
            if (aVar != null) {
                if (bVarA == null) {
                    kotlin.jvm.internal.j.a();
                }
                aVar.a(bVarA);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.p$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/DlvExcpRemarkCodeResp;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<DlvExcpRemarkCodeResp> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(DlvExcpRemarkCodeResp dlvExcpRemarkCodeResp) {
            DeliveryViewModel deliveryViewModel = DeliveryViewModel.this;
            kotlin.jvm.internal.j.a((Object) dlvExcpRemarkCodeResp, "it");
            deliveryViewModel.a(dlvExcpRemarkCodeResp);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.p$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements io.b.d.d<Throwable> {
        f() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            DeliveryViewModel deliveryViewModel = DeliveryViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            deliveryViewModel.f(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(DlvExcpRemarkCodeResp dlvExcpRemarkCodeResp) {
        if (dlvExcpRemarkCodeResp.getStatus() == 200) {
            w<ArrayList<DlvExcpRemark>> wVar = this.F;
            List<DlvExcpRemark> content = dlvExcpRemarkCodeResp.getContent();
            if (content == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<id.anteraja.maa.agent.model.response.DlvExcpRemark> /* = java.util.ArrayList<id.anteraja.maa.agent.model.response.DlvExcpRemark> */");
            }
            wVar.b((ArrayList<DlvExcpRemark>) content);
        } else {
            this.o.b(dlvExcpRemarkCodeResp.getInfo());
        }
        this.j.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(Throwable th) {
        this.j.b(false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String g(String str) {
        kotlin.jvm.internal.j.c(str, "picType");
        String str2 = String.valueOf(System.currentTimeMillis()) + "_" + str + "_1.jpg";
        switch (str.hashCode()) {
            case 48626:
                if (str.equals("101")) {
                    this.H = str2;
                }
                return str2;
            case 48627:
                if (str.equals("102")) {
                    this.s = str2;
                }
                return str2;
            case 48628:
                if (str.equals("103")) {
                    this.t = str2;
                }
                return str2;
            default:
                return str2;
        }
    }

    public final void a(Context context, Bitmap bitmap, String str) throws IOException {
        kotlin.jvm.internal.j.c(context, "context");
        kotlin.jvm.internal.j.c(bitmap, "bitmap");
        kotlin.jvm.internal.j.c(str, "picType");
        File file = new File(context.getExternalFilesDir(null), String.valueOf(g(str)));
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
        fileOutputStream.flush();
        fileOutputStream.close();
        b(file, R.styleable.AppCompatTheme_textAppearanceListItemSecondary, context);
    }

    public final void a(File file, int i2, Context context) {
        kotlin.jvm.internal.j.c(file, "file");
        kotlin.jvm.internal.j.c(context, "context");
        g(String.valueOf(i2));
        b(file, i2, context);
    }

    @Override // androidx.lifecycle.ae
    protected void T_() {
        super.T_();
        io.b.b.a aVar = this.g;
        if (aVar != null) {
            aVar.a();
        }
    }

    private final void b(File file, int i2, Context context) {
        if (file != null && file.exists()) {
            kotlinx.coroutines.f.a(af.a(this), Dispatchers.c(), null, new b(context, file, i2, null), 2, null);
        } else {
            Log.e("Compressor", "Input image file is missing or null");
        }
    }

    public final void C() {
        File fileH = h("pod_pic_path");
        if (fileH != null && fileH.exists()) {
            this.v.b(fileH);
            d.a.a.a("Restored podPic from: " + fileH.getAbsolutePath(), new Object[0]);
        }
        File fileH2 = h("pod_sign_path");
        if (fileH2 != null && fileH2.exists()) {
            this.u.b(fileH2);
            d.a.a.a("Restored podSign from: " + fileH2.getAbsolutePath(), new Object[0]);
        }
        File fileH3 = h("exc_pic_path");
        if (fileH3 == null || !fileH3.exists()) {
            return;
        }
        this.I.b(fileH3);
        d.a.a.a("Restored excPic from: " + fileH3.getAbsolutePath(), new Object[0]);
    }

    private final File h(String str) {
        String string = MaaAgentLib.f11181c.b().getString(str, null);
        if (string == null) {
            return null;
        }
        kotlin.jvm.internal.j.a((Object) string, "MaaAgentLib.mEncPrefs.ge…key, null) ?: return null");
        File file = new File(string);
        if (file.exists()) {
            return file;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(String str, String str2) {
        MaaAgentLib.f11181c.b().edit().putString(str, str2).apply();
    }

    private final void i(String str) {
        MaaAgentLib.f11181c.b().edit().remove(str).apply();
    }

    public final void D() {
        String string = MaaAgentLib.f11181c.b().getString("rsch_date_ui", null);
        String string2 = MaaAgentLib.f11181c.b().getString("rsch_start", null);
        String string3 = MaaAgentLib.f11181c.b().getString("rsch_end", null);
        if (string != null) {
            this.E.b(string);
            this.C = string2;
            this.D = string3;
            d.a.a.a("Restored schedule: " + string, new Object[0]);
        }
    }

    private final void d(String str, String str2) {
        if (str2 != null) {
            MaaAgentLib.f11181c.b().edit().putString(str, str2).apply();
        }
    }

    private final void j(String str) {
        MaaAgentLib.f11181c.b().edit().remove(str).apply();
    }

    public final boolean E() {
        return (this.C == null || this.D == null || this.G.a() == null || this.I.a() == null) ? false : true;
    }
}
