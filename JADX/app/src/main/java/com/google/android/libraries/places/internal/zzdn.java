package com.google.android.libraries.places.internal;

import android.content.ComponentName;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.d;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.internal.zzea;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class zzdn implements zzdj {
    public final zzfm zza;
    private final d zzb;
    private final Intent zzc;
    private final zzfn zzd;
    private final zzes zze;
    private Handler zzf;
    private EditText zzg;
    private RecyclerView zzh;
    private View zzi;
    private View zzj;
    private TextView zzk;
    private ImageButton zzl;
    private Button zzm;
    private final boolean zzn;
    private final zzea zzo;
    private boolean zzp;
    private boolean zzq;
    private TextWatcher zzr = new zzdw(this);

    public zzdn(d dVar, Bundle bundle, zzes zzesVar, zzfn zzfnVar, zzb zzbVar) {
        try {
            this.zzb = dVar;
            Intent intent = dVar.getIntent();
            this.zzc = intent;
            this.zze = zzesVar;
            this.zzd = zzfnVar;
            if (bundle != null && bundle.containsKey("activityState") && bundle.containsKey("adapterState") && bundle.containsKey("session")) {
                this.zzn = true;
                this.zzo = (zzea) bundle.getParcelable("activityState");
                zzesVar.zza((zzel) bundle.getParcelable("adapterState"));
                this.zza = (zzfm) bundle.getParcelable("session");
            } else {
                this.zzn = false;
                this.zzo = new zzea(zzea.zza.NO_ERROR, null, null, false);
                AutocompleteActivityMode autocompleteActivityMode = (AutocompleteActivityMode) intent.getSerializableExtra("mode");
                zzdf zzdfVar = (zzdf) intent.getSerializableExtra("origin");
                String stringExtra = intent.getStringExtra("initial_query");
                zzgg.zza(autocompleteActivityMode, "Activity Mode must be present in the launch intent.");
                zzgg.zza(zzdfVar, "Origin must be present in the launch intent.");
                this.zza = new zzfm(zzdfVar, autocompleteActivityMode, stringExtra, zzbVar);
            }
            this.zzf = new Handler(Looper.getMainLooper());
            if (zzeb.zza[this.zza.zzb().ordinal()] != 2) {
                return;
            }
            dVar.setTheme(R.style.PlacesAutocompleteThemeFullscreen);
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzdj
    public final void zzb() {
    }

    @Override // com.google.android.libraries.places.internal.zzdj
    public final void zzf() {
    }

    @Override // com.google.android.libraries.places.internal.zzdj
    public final void zza() {
        ComponentName callingActivity = this.zzb.getCallingActivity();
        if (!((callingActivity == null || callingActivity.getPackageName() == null) ? false : true)) {
            if (Log.isLoggable("Places", 6)) {
                Log.e("Places", "Cannot find caller. Did you forget to use startActivityForResult?");
            }
            this.zzb.finish();
            return;
        }
        if (this.zze.zzc().equals(zzel.zzf)) {
            zza(2, zzel.zzf.zze, zzel.zzf.zzb);
            return;
        }
        AutocompleteActivityMode autocompleteActivityModeZzb = this.zza.zzb();
        int i = zzeb.zza[autocompleteActivityModeZzb.ordinal()];
        if (i == 1) {
            this.zzb.setContentView(R.layout.places_autocomplete_main_overlay);
            this.zzb.findViewById(R.id.places_autocomplete_back_button).setOnClickListener(new View.OnClickListener(this) { // from class: com.google.android.libraries.places.internal.zzdm
                private final zzdn zza;

                {
                    this.zza = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.zza.zze(view);
                }
            });
            View viewFindViewById = this.zzb.findViewById(R.id.places_autocomplete_overlay_root);
            this.zzb.findViewById(R.id.places_autocomplete_overlay_content).setOnTouchListener(zzdp.zza);
            viewFindViewById.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.google.android.libraries.places.internal.zzdo
                private final zzdn zza;

                {
                    this.zza = this;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return this.zza.zza(view, motionEvent);
                }
            });
        } else if (i == 2) {
            this.zzb.setContentView(R.layout.places_autocomplete_main_fullscreen);
            Toolbar toolbar = (Toolbar) this.zzb.findViewById(R.id.places_autocomplete_action_bar);
            this.zzb.findViewById(R.id.places_autocomplete_back_button).setVisibility(8);
            toolbar.setNavigationIcon(R.drawable.quantum_ic_arrow_back_grey600_24);
            this.zzb.setSupportActionBar(toolbar);
            toolbar.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: com.google.android.libraries.places.internal.zzdr
                private final zzdn zza;

                {
                    this.zza = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.zza.zzd(view);
                }
            });
            this.zzb.getWindow().setSoftInputMode(16);
        }
        this.zzg = (EditText) this.zzb.findViewById(R.id.places_autocomplete_edit_text);
        this.zzh = (RecyclerView) this.zzb.findViewById(R.id.places_autocomplete_list);
        this.zzi = this.zzb.findViewById(R.id.places_autocomplete_error);
        this.zzj = this.zzb.findViewById(R.id.places_autocomplete_error_progress);
        this.zzk = (TextView) this.zzb.findViewById(R.id.places_autocomplete_error_message);
        this.zzl = (ImageButton) this.zzb.findViewById(R.id.places_autocomplete_clear_button);
        this.zzm = (Button) this.zzb.findViewById(R.id.places_autocomplete_try_again);
        this.zze.zza(this.zza.zzo());
        this.zze.zza(new zzem(this) { // from class: com.google.android.libraries.places.internal.zzdq
            private final zzdn zza;

            {
                this.zza = this;
            }

            @Override // com.google.android.libraries.places.internal.zzem
            public final void zza(zzel zzelVar) {
                this.zza.zza(zzelVar);
            }
        });
        this.zze.zza(new zzdz(this));
        this.zzh.setLayoutManager(new LinearLayoutManager(this.zzb, 1, false));
        if (Build.VERSION.SDK_INT >= 16) {
            this.zzh.setItemAnimator(new zzew(this.zzb.getResources()));
        }
        this.zzh.a(new zzdy(this));
        if (!this.zzn) {
            this.zzo.zza((CharSequence) this.zza.zzj());
        }
        this.zzg.setSaveEnabled(false);
        this.zzg.requestFocus();
        this.zzg.addTextChangedListener(this.zzr);
        String stringExtra = this.zzc.getStringExtra("hint");
        if (stringExtra != null) {
            this.zzg.setHint(stringExtra);
        }
        this.zzg.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: com.google.android.libraries.places.internal.zzdt
            private final zzdn zza;

            {
                this.zza = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                return this.zza.zza(textView, i2, keyEvent);
            }
        });
        this.zzl.setOnClickListener(new View.OnClickListener(this) { // from class: com.google.android.libraries.places.internal.zzds
            private final zzdn zza;

            {
                this.zza = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.zza.zzc(view);
            }
        });
        this.zzi.setOnClickListener(new View.OnClickListener(this) { // from class: com.google.android.libraries.places.internal.zzdv
            private final zzdn zza;

            {
                this.zza = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.zza.zzb(view);
            }
        });
        this.zzm.setOnClickListener(new View.OnClickListener(this) { // from class: com.google.android.libraries.places.internal.zzdu
            private final zzdn zza;

            {
                this.zza = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.zza.zza(view);
            }
        });
        this.zzh.setAdapter(this.zze);
        int i2 = zzeb.zza[autocompleteActivityModeZzb.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                int intExtra = this.zzc.getIntExtra("primary_color", 0);
                int intExtra2 = this.zzc.getIntExtra("primary_color_dark", 0);
                int i3 = Color.alpha(intExtra) >= 255 ? intExtra : 0;
                if (i3 != 0 && intExtra2 != 0) {
                    int iZza = zzfe.zza(i3, this.zzb.getResources().getColor(R.color.places_text_white_alpha_87), this.zzb.getResources().getColor(R.color.places_text_black_alpha_87));
                    int iZza2 = zzfe.zza(i3, this.zzb.getResources().getColor(R.color.places_text_white_alpha_26), this.zzb.getResources().getColor(R.color.places_text_black_alpha_26));
                    zzfb.zza(this.zzb, i3, intExtra2, iZza);
                    this.zzg.setTextColor(iZza);
                    this.zzg.setHintTextColor(iZza2);
                    Drawable drawable = this.zzl.getDrawable();
                    zzfb.zza(drawable, iZza);
                    this.zzl.setImageDrawable(drawable);
                }
            }
        } else if (Build.VERSION.SDK_INT >= 19) {
            this.zzb.getWindow().addFlags(67108864);
            View viewFindViewById2 = this.zzb.findViewById(R.id.places_autocomplete_overlay_root);
            int paddingLeft = viewFindViewById2.getPaddingLeft();
            int paddingTop = viewFindViewById2.getPaddingTop();
            Resources resources = this.zzb.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            viewFindViewById2.setPadding(paddingLeft, paddingTop + (identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0), viewFindViewById2.getPaddingRight(), viewFindViewById2.getPaddingBottom());
        }
        if (this.zzn) {
            zzel zzelVarZzc = this.zze.zzc();
            zzea zzeaVar = this.zzo;
            zzeaVar.zza(true);
            zza(zzelVarZzc, zzeaVar);
            switch (zzelVarZzc.zza) {
                case -1:
                case 1:
                case 3:
                case 4:
                case 6:
                case 7:
                    break;
                case 0:
                default:
                    if (Log.isLoggable("Places", 6)) {
                        Log.e("Places", "Unknown AutocompleteAdapter state change.");
                    }
                    break;
                case 2:
                    zzi();
                    break;
                case 5:
                    this.zze.zza();
                    break;
            }
            return;
        }
        zza(this.zze.zzc(), this.zzo);
        zzi();
    }

    private final void zza(zzel zzelVar, final zzea zzeaVar) {
        String string = this.zzg.getText().toString();
        String strZzc = zzeaVar.zzc();
        if (!string.equals(strZzc)) {
            this.zzg.removeTextChangedListener(this.zzr);
            this.zzg.setText(strZzc);
            EditText editText = this.zzg;
            editText.setSelection(editText.getText().length());
            this.zzg.addTextChangedListener(this.zzr);
            zzj();
        }
        this.zzf.removeCallbacksAndMessages(null);
        if (zzeaVar.zzb()) {
            if (zzeaVar.zza() == zzea.zza.SHOW_ERROR_WHILE_LOADING) {
                zzc(zzeaVar);
            }
            if (zzeaVar.zze()) {
                zza(zzeaVar);
            } else {
                this.zzf.postDelayed(new Runnable(this, zzeaVar) { // from class: com.google.android.libraries.places.internal.zzdx
                    private final zzdn zza;
                    private final zzea zzb;

                    {
                        this.zza = this;
                        this.zzb = zzeaVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.zza.zza(this.zzb);
                    }
                }, 2000L);
            }
        } else {
            this.zzj.setVisibility(8);
            this.zzm.setVisibility(8);
            this.zzi.setVisibility(8);
            this.zzk.setText((CharSequence) null);
            this.zzh.setVisibility(0);
        }
        zzeaVar.zza(false);
        if (zzelVar.zza == 5) {
            zzfd.zza(this.zzb, this.zzg);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzdj
    public final void zzc() {
        this.zza.zzw();
    }

    @Override // com.google.android.libraries.places.internal.zzdj
    public final void zzd() {
        zzk();
    }

    @Override // com.google.android.libraries.places.internal.zzdj
    public final void zze() {
        this.zza.zzx();
    }

    @Override // com.google.android.libraries.places.internal.zzdj
    public final void zza(Bundle bundle) {
        bundle.putParcelable("session", this.zza);
        bundle.putParcelable("adapterState", this.zze.zzc());
        bundle.putParcelable("activityState", this.zzo);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeValue(bundle);
        int length = parcelObtain.marshall().length;
        if (length > 409600) {
            Log.e("Places", String.format("onSaveInstanceState: skipping saving state, it's too large (%d bytes, max is %dKB).", Integer.valueOf(length), 400));
            bundle.clear();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzdj
    public final void zzg() {
        if (this.zzb.isFinishing()) {
            if (!this.zzp && !this.zzq) {
                this.zza.zzq();
            }
            this.zzd.zza(this.zza);
        }
        this.zze.zzb();
    }

    public final void zzh() {
        this.zza.zzv();
        zzfd.zza(this.zzb, this.zzg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzi() {
        zzei zzeiVar = (zzei) this.zze.getFilter();
        String string = this.zzg.getText().toString();
        zzeiVar.publishResults(string, zzeiVar.performFiltering(string));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzj() {
        if (this.zzg.getText().toString().isEmpty()) {
            this.zzl.setVisibility(4);
        } else {
            this.zzl.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final void zza(zzea zzeaVar) {
        zzc(zzeaVar);
        this.zzi.setVisibility(0);
        this.zzk.setText(zzeaVar.zzd());
        this.zzh.setVisibility(8);
    }

    private final void zzc(zzea zzeaVar) {
        zzea.zza zzaVarZza = zzeaVar.zza();
        this.zzj.setVisibility(zzaVarZza == zzea.zza.SHOW_ERROR_WHILE_LOADING ? 0 : 8);
        this.zzm.setVisibility(zzaVarZza != zzea.zza.SHOW_ERROR_CAN_RETRY_NOT_LOADING ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(Place place) {
        zza(-1, place, new Status(0));
        this.zzq = true;
    }

    private final void zzk() {
        this.zzp = true;
        this.zza.zzp();
        zza(0, (Place) null, new Status(16));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(int i, Place place, Status status) {
        Intent intent = new Intent();
        if (place != null) {
            intent.putExtra("selected_place", place);
        }
        intent.putExtra("status", status);
        this.zzb.setResult(i, intent);
        this.zzb.supportFinishAfterTransition();
    }

    final /* synthetic */ void zza(View view) {
        try {
            zzi();
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    final /* synthetic */ void zzb(View view) {
        try {
            zzfd.zza(this.zzb, this.zzg);
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    final /* synthetic */ void zzc(View view) {
        try {
            this.zza.zzu();
            this.zzg.setText(BuildConfig.FLAVOR);
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    final /* synthetic */ boolean zza(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 3) {
            return false;
        }
        try {
            zzfd.zza(this.zzb, this.zzg);
            return true;
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    final /* synthetic */ void zza(zzel zzelVar) {
        try {
            zzea zzeaVar = this.zzo;
            switch (zzelVar.zza) {
                case 1:
                case 7:
                    zzeaVar.zza((String) null);
                    zzeaVar.zza(zzea.zza.NO_ERROR);
                    break;
                case 2:
                    if (zzeaVar.zza() == zzea.zza.SHOW_ERROR_CAN_RETRY_NOT_LOADING) {
                        zzeaVar.zza(zzea.zza.SHOW_ERROR_WHILE_LOADING);
                    } else {
                        zzeaVar.zza(zzea.zza.NO_ERROR);
                    }
                    break;
                case 3:
                    this.zza.zzs();
                    zzeaVar.zza(this.zzb.getString(R.string.places_search_error));
                    zzeaVar.zza(zzea.zza.SHOW_ERROR_CAN_RETRY_NOT_LOADING);
                    break;
                case 4:
                    this.zza.zzr();
                    if (zzelVar.zzc.isEmpty()) {
                        zzeaVar.zza(this.zzb.getString(R.string.places_autocomplete_no_results_for_query, new Object[]{zzeaVar.zzc()}));
                        zzeaVar.zza(zzea.zza.SHOW_ERROR_CANNOT_RETRY_NOT_LOADING);
                    } else {
                        zzeaVar.zza((String) null);
                        zzeaVar.zza(zzea.zza.NO_ERROR);
                    }
                    break;
                case 5:
                    zzel zzelVarZzc = this.zze.zzc();
                    AutocompletePrediction autocompletePrediction = !zzelVarZzc.zza() ? null : zzelVarZzc.zzc.get(zzelVarZzc.zzd);
                    if (autocompletePrediction != null) {
                        if (zzeaVar.zzb()) {
                            zzeaVar.zza(zzea.zza.SHOW_ERROR_WHILE_LOADING);
                        }
                        zzeaVar.zza(autocompletePrediction.getPrimaryText(null));
                        this.zza.zza(zzelVar.zzd);
                    }
                    break;
                case 6:
                    this.zza.zzt();
                    zzeaVar.zza(this.zzb.getString(R.string.places_search_error));
                    zzeaVar.zza(zzea.zza.SHOW_ERROR_CAN_RETRY_NOT_LOADING);
                    break;
                default:
                    if (Log.isLoggable("Places", 6)) {
                        Log.e("Places", "Unknown AutocompleteAdapter state change.");
                    }
                    break;
            }
            zza(zzelVar, zzeaVar);
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    final /* synthetic */ void zzd(View view) {
        try {
            zzk();
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    final /* synthetic */ boolean zza(View view, MotionEvent motionEvent) {
        try {
            zzk();
            return true;
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }

    final /* synthetic */ void zze(View view) {
        try {
            zzk();
        } catch (Error | RuntimeException e) {
            zzdc.zza(e);
            throw e;
        }
    }
}
