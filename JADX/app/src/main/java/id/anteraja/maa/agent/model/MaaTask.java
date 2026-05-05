package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0003\b\u0082\u0001\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bç\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0016\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u001f0\u001ej\b\u0012\u0004\u0012\u00020\u001f` \u0012\u0006\u0010!\u001a\u00020\u0003\u0012\u0006\u0010\"\u001a\u00020\u0003\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010+\u001a\u0004\u0018\u00010,\u0012\b\u0010-\u001a\u0004\u0018\u00010.¢\u0006\u0002\u0010/J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010\u008c\u0001\u001a\u00020\rHÆ\u0003J\n\u0010\u008d\u0001\u001a\u00020\rHÆ\u0003J\n\u0010\u008e\u0001\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010lJ\f\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\n\u0010\u0092\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0093\u0001\u001a\u00020\u0003HÆ\u0003J\f\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010\u0098\u0001\u001a\u00020\u001bHÆ\u0003J\n\u0010\u0099\u0001\u001a\u00020\u001bHÆ\u0003J\u001a\u0010\u009a\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u001f0\u001ej\b\u0012\u0004\u0012\u00020\u001f` HÆ\u0003J\n\u0010\u009b\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u009c\u0001\u001a\u00020\u0003HÆ\u0003J\u0012\u0010\u009d\u0001\u001a\u0004\u0018\u00010$HÆ\u0003¢\u0006\u0003\u0010\u0085\u0001J\f\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u009f\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010IJ\u0011\u0010 \u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010IJ\f\u0010¡\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¢\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010£\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010IJ\f\u0010¤\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¥\u0001\u001a\u0004\u0018\u00010,HÆ\u0003J\f\u0010¦\u0001\u001a\u0004\u0018\u00010.HÆ\u0003J\f\u0010§\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010¨\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010©\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010ª\u0001\u001a\u00020\u0003HÆ\u0003J\f\u0010«\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010¬\u0001\u001a\u00020\u0003HÆ\u0003J\u009c\u0003\u0010\u00ad\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\u0018\b\u0002\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u001f0\u001ej\b\u0012\u0004\u0012\u00020\u001f` 2\b\b\u0002\u0010!\u001a\u00020\u00032\b\b\u0002\u0010\"\u001a\u00020\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.HÆ\u0001¢\u0006\u0003\u0010®\u0001J\u0016\u0010¯\u0001\u001a\u00020$2\n\u0010°\u0001\u001a\u0005\u0018\u00010±\u0001HÖ\u0003J\n\u0010²\u0001\u001a\u00020\u0011HÖ\u0001J\n\u0010³\u0001\u001a\u00020\u0003HÖ\u0001R \u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R \u0010\u0019\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00101\"\u0004\b5\u00103R\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00101\"\u0004\b7\u00103R\u001e\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00101\"\u0004\b9\u00103R\u001e\u0010!\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u00101\"\u0004\b;\u00103R\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R \u0010+\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR \u0010*\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u00101\"\u0004\bE\u00103R \u0010%\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u00101\"\u0004\bG\u00103R\"\u0010'\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010L\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u00101\"\u0004\bN\u00103R\"\u0010&\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010L\u001a\u0004\bO\u0010I\"\u0004\bP\u0010KR*\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u001f0\u001ej\b\u0012\u0004\u0012\u00020\u001f` X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u00101\"\u0004\bV\u00103R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u00101\"\u0004\bX\u00103R\u001c\u0010(\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u00101\"\u0004\bZ\u00103R\"\u0010)\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010L\u001a\u0004\b[\u0010I\"\u0004\b\\\u0010KR\u001e\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010=\"\u0004\b^\u0010?R\u001c\u0010-\u001a\u0004\u0018\u00010.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u001e\u0010\u0016\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u00101\"\u0004\bd\u00103R\u001e\u0010\u000b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u00101\"\u0004\bf\u00103R\u001e\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010o\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR \u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR \u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u00101\"\u0004\bu\u00103R\u001e\u0010\u001a\u001a\u00020\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010h\"\u0004\bw\u0010jR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u00101\"\u0004\by\u00103R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u00101\"\u0004\b{\u00103R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u00101\"\u0004\b}\u00103R \u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u00101\"\u0004\b\u007f\u00103R \u0010\u0015\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0001\u00101\"\u0005\b\u0081\u0001\u00103R \u0010\"\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0082\u0001\u00101\"\u0005\b\u0083\u0001\u00103R'\u0010#\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0003\u0010\u0088\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R\"\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0089\u0001\u00101\"\u0005\b\u008a\u0001\u00103¨\u0006´\u0001"}, d2 = {"Lid/anteraja/maa/agent/model/MaaTask;", "Ljava/io/Serializable;", "taskCode", BuildConfig.FLAVOR, "sourceOrderNo", "invoiceNo", "sysSource", "orderSource", "clientCode", "clientName", "waybillNo", "productCode", "deliveryPrice", BuildConfig.FLAVOR, "parcelTotalWeight", "note", "remarkCode", BuildConfig.FLAVOR, "remarkMessage", "remarkData", "Lid/anteraja/maa/agent/model/RemarksData;", "taskType", "paymentStatus", "taskStatus", "agentId", "agentStaffId", "shipperInfo", "Lid/anteraja/maa/agent/model/SenderRecipient;", "recipientInfo", "items", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaDropoffItem;", "Lkotlin/collections/ArrayList;", "createdAt", "updatedAt", "useInsurance", BuildConfig.FLAVOR, "insuranceItemCategory", "itemValue", "insurancePrice", "packing", "packingPrice", "flightNumber", "extInfo", "Lid/anteraja/maa/agent/model/ExtInfo;", "payment", "Lid/anteraja/maa/agent/model/MaaPayment;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lid/anteraja/maa/agent/model/RemarksData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lid/anteraja/maa/agent/model/SenderRecipient;Lid/anteraja/maa/agent/model/SenderRecipient;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Lid/anteraja/maa/agent/model/ExtInfo;Lid/anteraja/maa/agent/model/MaaPayment;)V", "getAgentId", "()Ljava/lang/String;", "setAgentId", "(Ljava/lang/String;)V", "getAgentStaffId", "setAgentStaffId", "getClientCode", "setClientCode", "getClientName", "setClientName", "getCreatedAt", "setCreatedAt", "getDeliveryPrice", "()D", "setDeliveryPrice", "(D)V", "getExtInfo", "()Lid/anteraja/maa/agent/model/ExtInfo;", "setExtInfo", "(Lid/anteraja/maa/agent/model/ExtInfo;)V", "getFlightNumber", "setFlightNumber", "getInsuranceItemCategory", "setInsuranceItemCategory", "getInsurancePrice", "()Ljava/lang/Double;", "setInsurancePrice", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getInvoiceNo", "setInvoiceNo", "getItemValue", "setItemValue", "getItems", "()Ljava/util/ArrayList;", "setItems", "(Ljava/util/ArrayList;)V", "getNote", "setNote", "getOrderSource", "setOrderSource", "getPacking", "setPacking", "getPackingPrice", "setPackingPrice", "getParcelTotalWeight", "setParcelTotalWeight", "getPayment", "()Lid/anteraja/maa/agent/model/MaaPayment;", "setPayment", "(Lid/anteraja/maa/agent/model/MaaPayment;)V", "getPaymentStatus", "setPaymentStatus", "getProductCode", "setProductCode", "getRecipientInfo", "()Lid/anteraja/maa/agent/model/SenderRecipient;", "setRecipientInfo", "(Lid/anteraja/maa/agent/model/SenderRecipient;)V", "getRemarkCode", "()Ljava/lang/Integer;", "setRemarkCode", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getRemarkData", "()Lid/anteraja/maa/agent/model/RemarksData;", "setRemarkData", "(Lid/anteraja/maa/agent/model/RemarksData;)V", "getRemarkMessage", "setRemarkMessage", "getShipperInfo", "setShipperInfo", "getSourceOrderNo", "setSourceOrderNo", "getSysSource", "setSysSource", "getTaskCode", "setTaskCode", "getTaskStatus", "setTaskStatus", "getTaskType", "setTaskType", "getUpdatedAt", "setUpdatedAt", "getUseInsurance", "()Ljava/lang/Boolean;", "setUseInsurance", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getWaybillNo", "setWaybillNo", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lid/anteraja/maa/agent/model/RemarksData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lid/anteraja/maa/agent/model/SenderRecipient;Lid/anteraja/maa/agent/model/SenderRecipient;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Lid/anteraja/maa/agent/model/ExtInfo;Lid/anteraja/maa/agent/model/MaaPayment;)Lid/anteraja/maa/agent/model/MaaTask;", "equals", "other", BuildConfig.FLAVOR, "hashCode", "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class MaaTask implements Serializable {

    @c(a = "agent_id")
    private String agentId;

    @c(a = "agent_staff_id")
    private String agentStaffId;

    @c(a = "client")
    private String clientCode;

    @c(a = "client_name")
    private String clientName;

    @c(a = "created_at")
    private String createdAt;

    @c(a = "delivery_price")
    private double deliveryPrice;

    @c(a = "ext_info")
    private ExtInfo extInfo;

    @c(a = "flight_number")
    private String flightNumber;

    @c(a = "insurance_item_category")
    private String insuranceItemCategory;

    @c(a = "insurance_price")
    private Double insurancePrice;

    @c(a = "invoice_no")
    private String invoiceNo;

    @c(a = "item_value")
    private Double itemValue;
    private ArrayList<MaaDropoffItem> items;
    private String note;

    @c(a = "order_source")
    private String orderSource;
    private String packing;

    @c(a = "packing_price")
    private Double packingPrice;

    @c(a = "parcel_total_weight")
    private double parcelTotalWeight;
    private MaaPayment payment;

    @c(a = "payment_status")
    private String paymentStatus;

    @c(a = "product_code")
    private String productCode;

    @c(a = "receiver_info")
    private SenderRecipient recipientInfo;

    @c(a = "remark_code")
    private Integer remarkCode;

    @c(a = "remark_data")
    private RemarksData remarkData;

    @c(a = "remark_message")
    private String remarkMessage;

    @c(a = "shipper_info")
    private SenderRecipient shipperInfo;

    @c(a = "source_order_no")
    private String sourceOrderNo;

    @c(a = "sys_source")
    private String sysSource;

    @c(a = "task_code")
    private String taskCode;

    @c(a = "task_status")
    private String taskStatus;

    @c(a = "task_type")
    private String taskType;

    @c(a = "updated_at")
    private String updatedAt;

    @c(a = "use_insurance")
    private Boolean useInsurance;

    @c(a = "waybill_no")
    private String waybillNo;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskCode() {
        return this.taskCode;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final double getDeliveryPrice() {
        return this.deliveryPrice;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final double getParcelTotalWeight() {
        return this.parcelTotalWeight;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getRemarkCode() {
        return this.remarkCode;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getRemarkMessage() {
        return this.remarkMessage;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final RemarksData getRemarkData() {
        return this.remarkData;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getTaskType() {
        return this.taskType;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getPaymentStatus() {
        return this.paymentStatus;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getTaskStatus() {
        return this.taskStatus;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getAgentId() {
        return this.agentId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSourceOrderNo() {
        return this.sourceOrderNo;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getAgentStaffId() {
        return this.agentStaffId;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final SenderRecipient getShipperInfo() {
        return this.shipperInfo;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final SenderRecipient getRecipientInfo() {
        return this.recipientInfo;
    }

    public final ArrayList<MaaDropoffItem> component23() {
        return this.items;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Boolean getUseInsurance() {
        return this.useInsurance;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getInsuranceItemCategory() {
        return this.insuranceItemCategory;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Double getItemValue() {
        return this.itemValue;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Double getInsurancePrice() {
        return this.insurancePrice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getInvoiceNo() {
        return this.invoiceNo;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getPacking() {
        return this.packing;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final Double getPackingPrice() {
        return this.packingPrice;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getFlightNumber() {
        return this.flightNumber;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final ExtInfo getExtInfo() {
        return this.extInfo;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final MaaPayment getPayment() {
        return this.payment;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSysSource() {
        return this.sysSource;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOrderSource() {
        return this.orderSource;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getClientCode() {
        return this.clientCode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getClientName() {
        return this.clientName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getWaybillNo() {
        return this.waybillNo;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getProductCode() {
        return this.productCode;
    }

    public final MaaTask copy(String taskCode, String sourceOrderNo, String invoiceNo, String sysSource, String orderSource, String clientCode, String clientName, String waybillNo, String productCode, double deliveryPrice, double parcelTotalWeight, String note, Integer remarkCode, String remarkMessage, RemarksData remarkData, String taskType, String paymentStatus, String taskStatus, String agentId, String agentStaffId, SenderRecipient shipperInfo, SenderRecipient recipientInfo, ArrayList<MaaDropoffItem> items, String createdAt, String updatedAt, Boolean useInsurance, String insuranceItemCategory, Double itemValue, Double insurancePrice, String packing, Double packingPrice, String flightNumber, ExtInfo extInfo, MaaPayment payment) {
        j.c(orderSource, "orderSource");
        j.c(clientCode, "clientCode");
        j.c(clientName, "clientName");
        j.c(productCode, "productCode");
        j.c(note, "note");
        j.c(taskType, "taskType");
        j.c(paymentStatus, "paymentStatus");
        j.c(shipperInfo, "shipperInfo");
        j.c(recipientInfo, "recipientInfo");
        j.c(items, "items");
        j.c(createdAt, "createdAt");
        j.c(updatedAt, "updatedAt");
        return new MaaTask(taskCode, sourceOrderNo, invoiceNo, sysSource, orderSource, clientCode, clientName, waybillNo, productCode, deliveryPrice, parcelTotalWeight, note, remarkCode, remarkMessage, remarkData, taskType, paymentStatus, taskStatus, agentId, agentStaffId, shipperInfo, recipientInfo, items, createdAt, updatedAt, useInsurance, insuranceItemCategory, itemValue, insurancePrice, packing, packingPrice, flightNumber, extInfo, payment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MaaTask)) {
            return false;
        }
        MaaTask maaTask = (MaaTask) other;
        return j.a((Object) this.taskCode, (Object) maaTask.taskCode) && j.a((Object) this.sourceOrderNo, (Object) maaTask.sourceOrderNo) && j.a((Object) this.invoiceNo, (Object) maaTask.invoiceNo) && j.a((Object) this.sysSource, (Object) maaTask.sysSource) && j.a((Object) this.orderSource, (Object) maaTask.orderSource) && j.a((Object) this.clientCode, (Object) maaTask.clientCode) && j.a((Object) this.clientName, (Object) maaTask.clientName) && j.a((Object) this.waybillNo, (Object) maaTask.waybillNo) && j.a((Object) this.productCode, (Object) maaTask.productCode) && Double.compare(this.deliveryPrice, maaTask.deliveryPrice) == 0 && Double.compare(this.parcelTotalWeight, maaTask.parcelTotalWeight) == 0 && j.a((Object) this.note, (Object) maaTask.note) && j.a(this.remarkCode, maaTask.remarkCode) && j.a((Object) this.remarkMessage, (Object) maaTask.remarkMessage) && j.a(this.remarkData, maaTask.remarkData) && j.a((Object) this.taskType, (Object) maaTask.taskType) && j.a((Object) this.paymentStatus, (Object) maaTask.paymentStatus) && j.a((Object) this.taskStatus, (Object) maaTask.taskStatus) && j.a((Object) this.agentId, (Object) maaTask.agentId) && j.a((Object) this.agentStaffId, (Object) maaTask.agentStaffId) && j.a(this.shipperInfo, maaTask.shipperInfo) && j.a(this.recipientInfo, maaTask.recipientInfo) && j.a(this.items, maaTask.items) && j.a((Object) this.createdAt, (Object) maaTask.createdAt) && j.a((Object) this.updatedAt, (Object) maaTask.updatedAt) && j.a(this.useInsurance, maaTask.useInsurance) && j.a((Object) this.insuranceItemCategory, (Object) maaTask.insuranceItemCategory) && j.a(this.itemValue, maaTask.itemValue) && j.a(this.insurancePrice, maaTask.insurancePrice) && j.a((Object) this.packing, (Object) maaTask.packing) && j.a(this.packingPrice, maaTask.packingPrice) && j.a((Object) this.flightNumber, (Object) maaTask.flightNumber) && j.a(this.extInfo, maaTask.extInfo) && j.a(this.payment, maaTask.payment);
    }

    public int hashCode() {
        String str = this.taskCode;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.sourceOrderNo;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.invoiceNo;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.sysSource;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.orderSource;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.clientCode;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.clientName;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.waybillNo;
        int iHashCode8 = (iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.productCode;
        int iHashCode9 = (((((iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31) + MaaDropoffItem$$ExternalSynthetic0.m0(this.deliveryPrice)) * 31) + MaaDropoffItem$$ExternalSynthetic0.m0(this.parcelTotalWeight)) * 31;
        String str10 = this.note;
        int iHashCode10 = (iHashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
        Integer num = this.remarkCode;
        int iHashCode11 = (iHashCode10 + (num != null ? num.hashCode() : 0)) * 31;
        String str11 = this.remarkMessage;
        int iHashCode12 = (iHashCode11 + (str11 != null ? str11.hashCode() : 0)) * 31;
        RemarksData remarksData = this.remarkData;
        int iHashCode13 = (iHashCode12 + (remarksData != null ? remarksData.hashCode() : 0)) * 31;
        String str12 = this.taskType;
        int iHashCode14 = (iHashCode13 + (str12 != null ? str12.hashCode() : 0)) * 31;
        String str13 = this.paymentStatus;
        int iHashCode15 = (iHashCode14 + (str13 != null ? str13.hashCode() : 0)) * 31;
        String str14 = this.taskStatus;
        int iHashCode16 = (iHashCode15 + (str14 != null ? str14.hashCode() : 0)) * 31;
        String str15 = this.agentId;
        int iHashCode17 = (iHashCode16 + (str15 != null ? str15.hashCode() : 0)) * 31;
        String str16 = this.agentStaffId;
        int iHashCode18 = (iHashCode17 + (str16 != null ? str16.hashCode() : 0)) * 31;
        SenderRecipient senderRecipient = this.shipperInfo;
        int iHashCode19 = (iHashCode18 + (senderRecipient != null ? senderRecipient.hashCode() : 0)) * 31;
        SenderRecipient senderRecipient2 = this.recipientInfo;
        int iHashCode20 = (iHashCode19 + (senderRecipient2 != null ? senderRecipient2.hashCode() : 0)) * 31;
        ArrayList<MaaDropoffItem> arrayList = this.items;
        int iHashCode21 = (iHashCode20 + (arrayList != null ? arrayList.hashCode() : 0)) * 31;
        String str17 = this.createdAt;
        int iHashCode22 = (iHashCode21 + (str17 != null ? str17.hashCode() : 0)) * 31;
        String str18 = this.updatedAt;
        int iHashCode23 = (iHashCode22 + (str18 != null ? str18.hashCode() : 0)) * 31;
        Boolean bool = this.useInsurance;
        int iHashCode24 = (iHashCode23 + (bool != null ? bool.hashCode() : 0)) * 31;
        String str19 = this.insuranceItemCategory;
        int iHashCode25 = (iHashCode24 + (str19 != null ? str19.hashCode() : 0)) * 31;
        Double d2 = this.itemValue;
        int iHashCode26 = (iHashCode25 + (d2 != null ? d2.hashCode() : 0)) * 31;
        Double d3 = this.insurancePrice;
        int iHashCode27 = (iHashCode26 + (d3 != null ? d3.hashCode() : 0)) * 31;
        String str20 = this.packing;
        int iHashCode28 = (iHashCode27 + (str20 != null ? str20.hashCode() : 0)) * 31;
        Double d4 = this.packingPrice;
        int iHashCode29 = (iHashCode28 + (d4 != null ? d4.hashCode() : 0)) * 31;
        String str21 = this.flightNumber;
        int iHashCode30 = (iHashCode29 + (str21 != null ? str21.hashCode() : 0)) * 31;
        ExtInfo extInfo = this.extInfo;
        int iHashCode31 = (iHashCode30 + (extInfo != null ? extInfo.hashCode() : 0)) * 31;
        MaaPayment maaPayment = this.payment;
        return iHashCode31 + (maaPayment != null ? maaPayment.hashCode() : 0);
    }

    public String toString() {
        return "MaaTask(taskCode=" + this.taskCode + ", sourceOrderNo=" + this.sourceOrderNo + ", invoiceNo=" + this.invoiceNo + ", sysSource=" + this.sysSource + ", orderSource=" + this.orderSource + ", clientCode=" + this.clientCode + ", clientName=" + this.clientName + ", waybillNo=" + this.waybillNo + ", productCode=" + this.productCode + ", deliveryPrice=" + this.deliveryPrice + ", parcelTotalWeight=" + this.parcelTotalWeight + ", note=" + this.note + ", remarkCode=" + this.remarkCode + ", remarkMessage=" + this.remarkMessage + ", remarkData=" + this.remarkData + ", taskType=" + this.taskType + ", paymentStatus=" + this.paymentStatus + ", taskStatus=" + this.taskStatus + ", agentId=" + this.agentId + ", agentStaffId=" + this.agentStaffId + ", shipperInfo=" + this.shipperInfo + ", recipientInfo=" + this.recipientInfo + ", items=" + this.items + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ", useInsurance=" + this.useInsurance + ", insuranceItemCategory=" + this.insuranceItemCategory + ", itemValue=" + this.itemValue + ", insurancePrice=" + this.insurancePrice + ", packing=" + this.packing + ", packingPrice=" + this.packingPrice + ", flightNumber=" + this.flightNumber + ", extInfo=" + this.extInfo + ", payment=" + this.payment + ")";
    }

    public MaaTask(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, double d2, double d3, String str10, Integer num, String str11, RemarksData remarksData, String str12, String str13, String str14, String str15, String str16, SenderRecipient senderRecipient, SenderRecipient senderRecipient2, ArrayList<MaaDropoffItem> arrayList, String str17, String str18, Boolean bool, String str19, Double d4, Double d5, String str20, Double d6, String str21, ExtInfo extInfo, MaaPayment maaPayment) {
        j.c(str5, "orderSource");
        j.c(str6, "clientCode");
        j.c(str7, "clientName");
        j.c(str9, "productCode");
        j.c(str10, "note");
        j.c(str12, "taskType");
        j.c(str13, "paymentStatus");
        j.c(senderRecipient, "shipperInfo");
        j.c(senderRecipient2, "recipientInfo");
        j.c(arrayList, "items");
        j.c(str17, "createdAt");
        j.c(str18, "updatedAt");
        this.taskCode = str;
        this.sourceOrderNo = str2;
        this.invoiceNo = str3;
        this.sysSource = str4;
        this.orderSource = str5;
        this.clientCode = str6;
        this.clientName = str7;
        this.waybillNo = str8;
        this.productCode = str9;
        this.deliveryPrice = d2;
        this.parcelTotalWeight = d3;
        this.note = str10;
        this.remarkCode = num;
        this.remarkMessage = str11;
        this.remarkData = remarksData;
        this.taskType = str12;
        this.paymentStatus = str13;
        this.taskStatus = str14;
        this.agentId = str15;
        this.agentStaffId = str16;
        this.shipperInfo = senderRecipient;
        this.recipientInfo = senderRecipient2;
        this.items = arrayList;
        this.createdAt = str17;
        this.updatedAt = str18;
        this.useInsurance = bool;
        this.insuranceItemCategory = str19;
        this.itemValue = d4;
        this.insurancePrice = d5;
        this.packing = str20;
        this.packingPrice = d6;
        this.flightNumber = str21;
        this.extInfo = extInfo;
        this.payment = maaPayment;
    }

    public final String getTaskCode() {
        return this.taskCode;
    }

    public final void setTaskCode(String str) {
        this.taskCode = str;
    }

    public final String getSourceOrderNo() {
        return this.sourceOrderNo;
    }

    public final void setSourceOrderNo(String str) {
        this.sourceOrderNo = str;
    }

    public final String getInvoiceNo() {
        return this.invoiceNo;
    }

    public final void setInvoiceNo(String str) {
        this.invoiceNo = str;
    }

    public /* synthetic */ MaaTask(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, double d2, double d3, String str10, Integer num, String str11, RemarksData remarksData, String str12, String str13, String str14, String str15, String str16, SenderRecipient senderRecipient, SenderRecipient senderRecipient2, ArrayList arrayList, String str17, String str18, Boolean bool, String str19, Double d4, Double d5, String str20, Double d6, String str21, ExtInfo extInfo, MaaPayment maaPayment, int i, int i2, g gVar) {
        this(str, str2, str3, (i & 8) != 0 ? (String) null : str4, str5, str6, str7, str8, str9, d2, d3, str10, (i & 4096) != 0 ? (Integer) null : num, (i & 8192) != 0 ? (String) null : str11, (i & 16384) != 0 ? (RemarksData) null : remarksData, str12, str13, (131072 & i) != 0 ? (String) null : str14, (262144 & i) != 0 ? (String) null : str15, str16, senderRecipient, senderRecipient2, arrayList, str17, str18, (33554432 & i) != 0 ? (Boolean) null : bool, (67108864 & i) != 0 ? (String) null : str19, (134217728 & i) != 0 ? (Double) null : d4, (268435456 & i) != 0 ? Double.valueOf(0.0d) : d5, (536870912 & i) != 0 ? (String) null : str20, (1073741824 & i) != 0 ? Double.valueOf(0.0d) : d6, (i & Integer.MIN_VALUE) != 0 ? (String) null : str21, extInfo, maaPayment);
    }

    public final String getSysSource() {
        return this.sysSource;
    }

    public final void setSysSource(String str) {
        this.sysSource = str;
    }

    public final String getOrderSource() {
        return this.orderSource;
    }

    public final void setOrderSource(String str) {
        j.c(str, "<set-?>");
        this.orderSource = str;
    }

    public final String getClientCode() {
        return this.clientCode;
    }

    public final void setClientCode(String str) {
        j.c(str, "<set-?>");
        this.clientCode = str;
    }

    public final String getClientName() {
        return this.clientName;
    }

    public final void setClientName(String str) {
        j.c(str, "<set-?>");
        this.clientName = str;
    }

    public final String getWaybillNo() {
        return this.waybillNo;
    }

    public final void setWaybillNo(String str) {
        this.waybillNo = str;
    }

    public final String getProductCode() {
        return this.productCode;
    }

    public final void setProductCode(String str) {
        j.c(str, "<set-?>");
        this.productCode = str;
    }

    public final double getDeliveryPrice() {
        return this.deliveryPrice;
    }

    public final void setDeliveryPrice(double d2) {
        this.deliveryPrice = d2;
    }

    public final double getParcelTotalWeight() {
        return this.parcelTotalWeight;
    }

    public final void setParcelTotalWeight(double d2) {
        this.parcelTotalWeight = d2;
    }

    public final String getNote() {
        return this.note;
    }

    public final void setNote(String str) {
        j.c(str, "<set-?>");
        this.note = str;
    }

    public final Integer getRemarkCode() {
        return this.remarkCode;
    }

    public final void setRemarkCode(Integer num) {
        this.remarkCode = num;
    }

    public final String getRemarkMessage() {
        return this.remarkMessage;
    }

    public final void setRemarkMessage(String str) {
        this.remarkMessage = str;
    }

    public final RemarksData getRemarkData() {
        return this.remarkData;
    }

    public final void setRemarkData(RemarksData remarksData) {
        this.remarkData = remarksData;
    }

    public final String getTaskType() {
        return this.taskType;
    }

    public final void setTaskType(String str) {
        j.c(str, "<set-?>");
        this.taskType = str;
    }

    public final String getPaymentStatus() {
        return this.paymentStatus;
    }

    public final void setPaymentStatus(String str) {
        j.c(str, "<set-?>");
        this.paymentStatus = str;
    }

    public final String getTaskStatus() {
        return this.taskStatus;
    }

    public final void setTaskStatus(String str) {
        this.taskStatus = str;
    }

    public final String getAgentId() {
        return this.agentId;
    }

    public final void setAgentId(String str) {
        this.agentId = str;
    }

    public final String getAgentStaffId() {
        return this.agentStaffId;
    }

    public final void setAgentStaffId(String str) {
        this.agentStaffId = str;
    }

    public final SenderRecipient getShipperInfo() {
        return this.shipperInfo;
    }

    public final void setShipperInfo(SenderRecipient senderRecipient) {
        j.c(senderRecipient, "<set-?>");
        this.shipperInfo = senderRecipient;
    }

    public final SenderRecipient getRecipientInfo() {
        return this.recipientInfo;
    }

    public final void setRecipientInfo(SenderRecipient senderRecipient) {
        j.c(senderRecipient, "<set-?>");
        this.recipientInfo = senderRecipient;
    }

    public final ArrayList<MaaDropoffItem> getItems() {
        return this.items;
    }

    public final void setItems(ArrayList<MaaDropoffItem> arrayList) {
        j.c(arrayList, "<set-?>");
        this.items = arrayList;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final void setCreatedAt(String str) {
        j.c(str, "<set-?>");
        this.createdAt = str;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final void setUpdatedAt(String str) {
        j.c(str, "<set-?>");
        this.updatedAt = str;
    }

    public final Boolean getUseInsurance() {
        return this.useInsurance;
    }

    public final void setUseInsurance(Boolean bool) {
        this.useInsurance = bool;
    }

    public final String getInsuranceItemCategory() {
        return this.insuranceItemCategory;
    }

    public final void setInsuranceItemCategory(String str) {
        this.insuranceItemCategory = str;
    }

    public final Double getItemValue() {
        return this.itemValue;
    }

    public final void setItemValue(Double d2) {
        this.itemValue = d2;
    }

    public final Double getInsurancePrice() {
        return this.insurancePrice;
    }

    public final void setInsurancePrice(Double d2) {
        this.insurancePrice = d2;
    }

    public final String getPacking() {
        return this.packing;
    }

    public final void setPacking(String str) {
        this.packing = str;
    }

    public final Double getPackingPrice() {
        return this.packingPrice;
    }

    public final void setPackingPrice(Double d2) {
        this.packingPrice = d2;
    }

    public final String getFlightNumber() {
        return this.flightNumber;
    }

    public final void setFlightNumber(String str) {
        this.flightNumber = str;
    }

    public final ExtInfo getExtInfo() {
        return this.extInfo;
    }

    public final void setExtInfo(ExtInfo extInfo) {
        this.extInfo = extInfo;
    }

    public final MaaPayment getPayment() {
        return this.payment;
    }

    public final void setPayment(MaaPayment maaPayment) {
        this.payment = maaPayment;
    }
}
