package id.anteraja.maa.view.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.f.a.h;
import com.bumptech.glide.f.e;
import com.bumptech.glide.load.b.q;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.R;
import id.anteraja.maa.b.ai;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.db.service.model.NonFirebaseNotifDb;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.n;

/* JADX INFO: renamed from: id.anteraja.maa.view.a.f, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002&'B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J$\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001c\u001a\u00020\u0017H\u0016J\u001c\u0010\u001d\u001a\u00020\u00152\n\u0010\u001e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0017H\u0016J\u001c\u0010 \u001a\u00060\u0002R\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0017H\u0016J\u0014\u0010$\u001a\u00020\u00152\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\f0\u0019R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR*\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006("}, d2 = {"Lid/anteraja/maa/view/adapter/NotificationAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/view/adapter/NotificationAdapter$ItemHolder;", "context", "Landroid/content/Context;", "listener", "Lid/anteraja/maa/view/adapter/NotificationAdapter$ListListener;", "(Landroid/content/Context;Lid/anteraja/maa/view/adapter/NotificationAdapter$ListListener;)V", "getContext", "()Landroid/content/Context;", "list", "Ljava/util/ArrayList;", "Lid/anteraja/maa/db/service/model/NonFirebaseNotifDb;", "Lkotlin/collections/ArrayList;", "getList", "()Ljava/util/ArrayList;", "setList", "(Ljava/util/ArrayList;)V", "getListener", "()Lid/anteraja/maa/view/adapter/NotificationAdapter$ListListener;", "add", BuildConfig.FLAVOR, "lastSize", BuildConfig.FLAVOR, "newOrder", BuildConfig.FLAVOR, "isUpdate", BuildConfig.FLAVOR, "getItemCount", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "refresh", "newPromoCode", "ItemHolder", "ListListener", "app_release"}, k = 1, mv = {1, 1, 15})
public final class NotificationAdapter extends RecyclerView.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<NonFirebaseNotifDb> f16890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f16891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f16892c;

    /* JADX INFO: renamed from: id.anteraja.maa.view.a.f$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lid/anteraja/maa/view/adapter/NotificationAdapter$ListListener;", BuildConfig.FLAVOR, "onClickedListener", BuildConfig.FLAVOR, "notif", "Lid/anteraja/maa/db/service/model/NonFirebaseNotifDb;", "position", BuildConfig.FLAVOR, "app_release"}, k = 1, mv = {1, 1, 15})
    public interface b {
        void a(NonFirebaseNotifDb nonFirebaseNotifDb, int i);
    }

    public NotificationAdapter(Context context, b bVar) {
        j.c(context, "context");
        j.c(bVar, "listener");
        this.f16891b = context;
        this.f16892c = bVar;
        this.f16890a = new ArrayList<>();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Context getF16891b() {
        return this.f16891b;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final b getF16892c() {
        return this.f16892c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        ai aiVarA = ai.a(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        j.a((Object) aiVarA, "NotificationItemBinding.…tInflater, parent, false)");
        return new a(this, aiVarA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        j.c(aVar, "holder");
        NonFirebaseNotifDb nonFirebaseNotifDb = this.f16890a.get(i);
        j.a((Object) nonFirebaseNotifDb, "list[position]");
        aVar.a(nonFirebaseNotifDb, aVar, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: getItemCount */
    public int getE() {
        return this.f16890a.size();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.a.f$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0000R\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lid/anteraja/maa/view/adapter/NotificationAdapter$ItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/databinding/NotificationItemBinding;", "(Lid/anteraja/maa/view/adapter/NotificationAdapter;Lid/anteraja/maa/databinding/NotificationItemBinding;)V", "getBinding", "()Lid/anteraja/maa/databinding/NotificationItemBinding;", "bind", BuildConfig.FLAVOR, "notif", "Lid/anteraja/maa/db/service/model/NonFirebaseNotifDb;", "holder", "Lid/anteraja/maa/view/adapter/NotificationAdapter;", "position", BuildConfig.FLAVOR, "app_release"}, k = 1, mv = {1, 1, 15})
    public final class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ NotificationAdapter f16893a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ai f16894b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(NotificationAdapter notificationAdapter, ai aiVar) {
            super(aiVar.a());
            j.c(aiVar, "binding");
            this.f16893a = notificationAdapter;
            this.f16894b = aiVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ai getF16894b() {
            return this.f16894b;
        }

        public final void a(NonFirebaseNotifDb nonFirebaseNotifDb, a aVar, int i) {
            String[] stringArray;
            String validFrom;
            j.c(nonFirebaseNotifDb, "notif");
            j.c(aVar, "holder");
            TextView textView = aVar.f16894b.g;
            j.a((Object) textView, "holder.binding.tvTitle");
            textView.setText(nonFirebaseNotifDb.getTitle());
            TextView textView2 = aVar.f16894b.f;
            j.a((Object) textView2, "holder.binding.tvDesc");
            textView2.setText(nonFirebaseNotifDb.getDescription());
            try {
                stringArray = this.f16893a.getF16891b().getResources().getStringArray(R.array.month_list);
                validFrom = nonFirebaseNotifDb.getValidFrom();
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (validFrom == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String strSubstring = validFrom.substring(5, 7);
            j.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            String str = stringArray[Integer.parseInt(strSubstring) - 1];
            TextView textView3 = aVar.f16894b.e;
            j.a((Object) textView3, "holder.binding.tvDate");
            StringBuilder sb = new StringBuilder();
            String validFrom2 = nonFirebaseNotifDb.getValidFrom();
            if (validFrom2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String strSubstring2 = validFrom2.substring(8, 10);
            j.b(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            sb.append(strSubstring2);
            sb.append(' ');
            j.a((Object) str, "monthIds");
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String strSubstring3 = str.substring(0, 3);
            j.b(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            sb.append(strSubstring3);
            sb.append(", ");
            String validFrom3 = nonFirebaseNotifDb.getValidFrom();
            if (validFrom3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String strSubstring4 = validFrom3.substring(0, 4);
            j.b(strSubstring4, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            sb.append(strSubstring4);
            textView3.setText(sb.toString());
            String fileUrl = nonFirebaseNotifDb.getFileUrl();
            if (fileUrl == null || n.a((CharSequence) fileUrl)) {
                ProgressBar progressBar = aVar.f16894b.f16417d;
                j.a((Object) progressBar, "holder.binding.loading");
                progressBar.setVisibility(8);
                ImageView imageView = aVar.f16894b.f16416c;
                j.a((Object) imageView, "holder.binding.ivHeader");
                imageView.setVisibility(8);
            } else {
                ProgressBar progressBar2 = aVar.f16894b.f16417d;
                j.a((Object) progressBar2, "holder.binding.loading");
                progressBar2.setVisibility(0);
                ImageView imageView2 = aVar.f16894b.f16416c;
                j.a((Object) imageView2, "holder.binding.ivHeader");
                imageView2.setVisibility(0);
                com.bumptech.glide.b.b(new CommonLib().a()).a(nonFirebaseNotifDb.getFileUrl()).f().b(R.drawable.maa_image_truck).a((e) new b()).a(aVar.f16894b.f16416c);
                ImageView imageView3 = aVar.f16894b.f16416c;
                j.a((Object) imageView3, "holder.binding.ivHeader");
                imageView3.setClipToOutline(true);
            }
            if (nonFirebaseNotifDb.getRead()) {
                aVar.f16894b.f16414a.setBackgroundResource(R.drawable.rounded_corner);
            } else {
                aVar.f16894b.f16414a.setBackgroundResource(R.drawable.rounded_corner_light_magenta_10dp);
            }
            aVar.f16894b.a().setOnClickListener(new ViewOnClickListenerC0254a(nonFirebaseNotifDb, i));
        }

        /* JADX INFO: renamed from: id.anteraja.maa.view.a.f$a$b */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J4\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016J>\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¨\u0006\u0010"}, d2 = {"id/anteraja/maa/view/adapter/NotificationAdapter$ItemHolder$bind$glideListener$1", "Lcom/bumptech/glide/request/RequestListener;", "Landroid/graphics/drawable/Drawable;", "onLoadFailed", BuildConfig.FLAVOR, "e", "Lcom/bumptech/glide/load/engine/GlideException;", "model", BuildConfig.FLAVOR, "target", "Lcom/bumptech/glide/request/target/Target;", "isFirstResource", "onResourceReady", "resource", "dataSource", "Lcom/bumptech/glide/load/DataSource;", "app_release"}, k = 1, mv = {1, 1, 15})
        public static final class b implements e<Drawable> {
            b() {
            }

            @Override // com.bumptech.glide.f.e
            public boolean a(q qVar, Object obj, h<Drawable> hVar, boolean z) {
                ProgressBar progressBar = a.this.getF16894b().f16417d;
                j.a((Object) progressBar, "binding.loading");
                progressBar.setVisibility(8);
                return false;
            }

            @Override // com.bumptech.glide.f.e
            public boolean a(Drawable drawable, Object obj, h<Drawable> hVar, com.bumptech.glide.load.a aVar, boolean z) {
                ProgressBar progressBar = a.this.getF16894b().f16417d;
                j.a((Object) progressBar, "binding.loading");
                progressBar.setVisibility(8);
                return false;
            }
        }

        /* JADX INFO: renamed from: id.anteraja.maa.view.a.f$a$a, reason: collision with other inner class name */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
        static final class ViewOnClickListenerC0254a implements View.OnClickListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ NonFirebaseNotifDb f16896b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f16897c;

            ViewOnClickListenerC0254a(NonFirebaseNotifDb nonFirebaseNotifDb, int i) {
                this.f16896b = nonFirebaseNotifDb;
                this.f16897c = i;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.this.f16893a.getF16892c().a(this.f16896b, this.f16897c);
            }
        }
    }

    public final void a(List<NonFirebaseNotifDb> list) {
        j.c(list, "newPromoCode");
        this.f16890a.clear();
        this.f16890a.addAll(list);
        notifyDataSetChanged();
    }
}
