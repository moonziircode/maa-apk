package id.anteraja.maa.agent.utils;

import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.RecipientOrderDetail;
import id.anteraja.maa.agent.model.SenderRecipient;
import id.anteraja.maa.agent.model.request.MaaCreateTaskRequestBody;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"toMaaCreateTaskRequestBody", "Lid/anteraja/maa/agent/model/request/MaaCreateTaskRequestBody;", "Lid/anteraja/maa/agent/model/RecipientOrderDetail;", "agentId", BuildConfig.FLAVOR, "sender", "Lid/anteraja/maa/agent/model/SenderRecipient;", "agent_release"}, k = 2, mv = {1, 1, 15})
public final class a {
    public static final MaaCreateTaskRequestBody a(RecipientOrderDetail recipientOrderDetail, String str, SenderRecipient senderRecipient) {
        j.c(recipientOrderDetail, "$this$toMaaCreateTaskRequestBody");
        j.c(str, "agentId");
        j.c(senderRecipient, "sender");
        return new MaaCreateTaskRequestBody(recipientOrderDetail.getService().getProductCode(), recipientOrderDetail.getService().getDeliveryPrice(), recipientOrderDetail.getItem().getWeight(), str, senderRecipient, recipientOrderDetail.getRecipient(), kotlin.collections.j.d(recipientOrderDetail.getItem()), recipientOrderDetail.getNote(), recipientOrderDetail.getUseInsurance(), recipientOrderDetail.getInsuranceItemCategory(), recipientOrderDetail.getItemValue(), recipientOrderDetail.getInsurancePrice(), null, null, null);
    }
}
