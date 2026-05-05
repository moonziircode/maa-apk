package com.google.android.libraries.places.internal;

import android.content.Context;
import android.database.DataSetObserver;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.j.b;
import com.google.android.gms.j.g;
import com.google.android.gms.j.h;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.google.android.libraries.places.api.net.PlacesStatusCodes;
import com.google.android.libraries.places.widget.listener.PlaceSelectionListener;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class zzed implements AdapterView.OnItemClickListener, Filterable, ListAdapter {
    b zza;
    private final Context zzb;
    private final PlacesClient zzc;
    private final zzeq zzd;
    private final Set<DataSetObserver> zze = new HashSet();
    private final zzei zzf = new zzei(this);
    private boolean zzg;
    private zzel zzh;
    private PlaceSelectionListener zzi;
    private zzem zzj;
    private AutocompleteSessionToken zzk;

    zzed(Context context, PlacesClient placesClient, zzeq zzeqVar) {
        this.zzb = context;
        this.zzc = placesClient;
        this.zzd = zzeqVar;
        if (zzeqVar.zza().isEmpty()) {
            this.zzh = zzel.zzf;
        } else {
            this.zzh = zzel.zzg;
        }
    }

    @Override // android.widget.ListAdapter
    public final boolean areAllItemsEnabled() {
        return false;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final int getViewTypeCount() {
        return 2;
    }

    @Override // android.widget.Adapter
    public final boolean hasStableIds() {
        return false;
    }

    public final void zza(AutocompleteSessionToken autocompleteSessionToken) {
        this.zzk = autocompleteSessionToken;
    }

    public final void zza(PlaceSelectionListener placeSelectionListener) {
        this.zzi = placeSelectionListener;
    }

    public final void zza(zzem zzemVar) {
        this.zzj = zzemVar;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        int i = this.zzh.zza;
        if (i != 2 && i != 4) {
            return 1;
        }
        int size = this.zzh.zzc.size();
        return size + 1;
    }

    @Override // android.widget.Adapter
    public final boolean isEmpty() {
        return getCount() == 0;
    }

    @Override // android.widget.Adapter
    public final int getItemViewType(int i) {
        int i2 = this.zzh.zza;
        return ((i2 == 2 || i2 == 4) && i < this.zzh.zzc.size()) ? 1 : 0;
    }

    @Override // android.widget.ListAdapter
    public final boolean isEnabled(int i) {
        return getItemViewType(i) == 1;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        int itemViewType = getItemViewType(i);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.zzb);
        if (itemViewType == 0) {
            if (view == null) {
                view = layoutInflaterFrom.inflate(R.layout.places_autocomplete_item_powered_by_google, viewGroup, false);
            }
            zza(view);
        } else if (itemViewType == 1) {
            if (view == null) {
                view = layoutInflaterFrom.inflate(R.layout.places_autocomplete_item_prediction, viewGroup, false);
            }
            zza(view, i);
        } else if (Log.isLoggable("Places", 6)) {
            Log.e("Places", "Unknown view type.");
        }
        return view;
    }

    public final void zza(View view) {
        boolean z = (this.zzh.zza == 2 && this.zzh.zzc.isEmpty()) || (this.zzh.zza == 4 && this.zzh.zzc.isEmpty()) || this.zzh.zza == 3 || this.zzh.zza == 6 || this.zzh.zza == 5;
        boolean z2 = getCount() > 1;
        view.findViewById(R.id.places_autocomplete_progress).setVisibility(z ? 0 : 4);
        view.findViewById(R.id.places_autocomplete_separator).setVisibility(z2 ? 0 : 8);
    }

    public final void zza(View view, int i) {
        AutocompletePrediction autocompletePrediction = (AutocompletePrediction) getItem(i);
        TextView textView = (TextView) view.findViewById(R.id.places_autocomplete_prediction_primary_text);
        TextView textView2 = (TextView) view.findViewById(R.id.places_autocomplete_prediction_secondary_text);
        SpannableString primaryText = autocompletePrediction.getPrimaryText(new ForegroundColorSpan(view.getContext().getResources().getColor(R.color.places_autocomplete_prediction_primary_text_highlight)));
        SpannableString secondaryText = autocompletePrediction.getSecondaryText(null);
        textView.setText(primaryText);
        textView2.setText(secondaryText);
        View viewFindViewById = view.findViewById(R.id.places_autocomplete_separator);
        if (TextUtils.isEmpty(secondaryText)) {
            textView2.setVisibility(8);
            viewFindViewById.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            viewFindViewById.setVisibility(0);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        if (this.zzh.zza()) {
            return;
        }
        zza(i, (AutocompletePrediction) getItem(i));
    }

    final void zza() {
        if (!this.zzh.zza() || this.zzh.zzd < 0 || this.zzh.zzd >= this.zzh.zzc.size()) {
            return;
        }
        zza(this.zzh.zzd, this.zzh.zzc.get(this.zzh.zzd));
    }

    private final void zza(int i, AutocompletePrediction autocompletePrediction) {
        if (zzd()) {
            return;
        }
        this.zza = new b();
        zza(new zzel(5, null, this.zzh.zzc, i, null));
        this.zzc.fetchPlace(FetchPlaceRequest.builder(autocompletePrediction.getPlaceId(), this.zzd.zza()).setSessionToken(this.zzk).setCancellationToken(this.zza.a()).build()).a(new h(this) { // from class: com.google.android.libraries.places.internal.zzeg
            private final zzed zza;

            {
                this.zza = this;
            }

            @Override // com.google.android.gms.j.h
            public final void onSuccess(Object obj) {
                this.zza.zza((FetchPlaceResponse) obj);
            }
        }).a(new g(this) { // from class: com.google.android.libraries.places.internal.zzef
            private final zzed zza;

            {
                this.zza = this;
            }

            @Override // com.google.android.gms.j.g
            public final void onFailure(Exception exc) {
                this.zza.zza(exc);
            }
        });
    }

    @Override // android.widget.Adapter
    public final void registerDataSetObserver(DataSetObserver dataSetObserver) {
        this.zze.add(dataSetObserver);
    }

    @Override // android.widget.Adapter
    public final void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        this.zze.remove(dataSetObserver);
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        return this.zzf;
    }

    public final zzel zzb() {
        return this.zzh;
    }

    final void zzc() {
        this.zzg = true;
        zzd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zzd() {
        b bVar = this.zza;
        if (bVar != null) {
            bVar.b();
        }
        return this.zzg;
    }

    final void zza(zzel zzelVar) {
        int iF;
        PlaceSelectionListener placeSelectionListener;
        if (this.zzh == zzel.zzf) {
            return;
        }
        this.zzh = zzelVar;
        if (zzelVar.zza == 3 || zzelVar.zza == 6) {
            if (Log.isLoggable("Places", 6)) {
                String strValueOf = String.valueOf(zzelVar.zzb != null ? PlacesStatusCodes.getStatusCodeString(zzelVar.zzb.f()) : "Unknown");
                Log.e("Places", strValueOf.length() != 0 ? "Error while autocompleting: ".concat(strValueOf) : new String("Error while autocompleting: "));
            }
            if (zzelVar.zzb != null && (((iF = zzelVar.zzb.f()) == 9011 || iF == 9012) && (placeSelectionListener = this.zzi) != null)) {
                placeSelectionListener.onError(zzelVar.zzb);
            }
        }
        for (DataSetObserver dataSetObserver : this.zze) {
            if (!this.zzh.zzc.isEmpty()) {
                dataSetObserver.onChanged();
            } else {
                dataSetObserver.onInvalidated();
            }
        }
        zzem zzemVar = this.zzj;
        if (zzemVar != null) {
            zzemVar.zza(this.zzh);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Status zzb(Exception exc) {
        if (exc instanceof com.google.android.gms.common.api.b) {
            com.google.android.gms.common.api.b bVar = (com.google.android.gms.common.api.b) exc;
            return new Status(bVar.a(), bVar.b());
        }
        return new Status(13, exc.getMessage());
    }

    @Override // android.widget.Adapter
    public final /* synthetic */ Object getItem(int i) {
        int i2 = this.zzh.zza;
        if ((i2 == 2 || i2 == 4) && i < this.zzh.zzc.size()) {
            return this.zzh.zzc.get(i);
        }
        return null;
    }

    final /* synthetic */ void zza(Exception exc) {
        this.zza = null;
        zza(zzel.zza(this.zzh, zzb(exc)));
    }

    final /* synthetic */ void zza(FetchPlaceResponse fetchPlaceResponse) {
        this.zza = null;
        zza(zzel.zza(this.zzh, fetchPlaceResponse.getPlace()));
        PlaceSelectionListener placeSelectionListener = this.zzi;
        if (placeSelectionListener != null) {
            placeSelectionListener.onPlaceSelected(this.zzh.zze);
        }
    }
}
