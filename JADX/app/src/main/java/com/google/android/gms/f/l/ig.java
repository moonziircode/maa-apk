package com.google.android.gms.f.l;

import com.karumi.dexter.R;

/* JADX INFO: loaded from: classes.dex */
public enum ig implements co {
    NO_ERROR(0),
    INCOMPATIBLE_INPUT(1),
    INCOMPATIBLE_OUTPUT(2),
    INCOMPATIBLE_TFLITE_VERSION(3),
    MISSING_OP(4),
    DATA_TYPE_ERROR(6),
    TFLITE_INTERNAL_ERROR(7),
    TFLITE_UNKNOWN_ERROR(8),
    MEDIAPIPE_ERROR(9),
    TIME_OUT_FETCHING_MODEL_METADATA(5),
    MODEL_NOT_DOWNLOADED(100),
    URI_EXPIRED(R.styleable.AppCompatTheme_textAppearanceListItem),
    NO_NETWORK_CONNECTION(R.styleable.AppCompatTheme_textAppearanceListItemSecondary),
    METERED_NETWORK(R.styleable.AppCompatTheme_textAppearanceListItemSmall),
    DOWNLOAD_FAILED(R.styleable.AppCompatTheme_textAppearancePopupMenuHeader),
    MODEL_INFO_DOWNLOAD_UNSUCCESSFUL_HTTP_STATUS(R.styleable.AppCompatTheme_textAppearanceSearchResultSubtitle),
    MODEL_INFO_DOWNLOAD_NO_HASH(R.styleable.AppCompatTheme_textAppearanceSearchResultTitle),
    MODEL_INFO_DOWNLOAD_CONNECTION_FAILED(R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu),
    NO_VALID_MODEL(R.styleable.AppCompatTheme_textColorAlertDialogListItem),
    LOCAL_MODEL_INVALID(R.styleable.AppCompatTheme_textColorSearchUrl),
    REMOTE_MODEL_INVALID(R.styleable.AppCompatTheme_toolbarNavigationButtonStyle),
    REMOTE_MODEL_LOADER_ERROR(R.styleable.AppCompatTheme_toolbarStyle),
    REMOTE_MODEL_LOADER_LOADS_NO_MODEL(R.styleable.AppCompatTheme_tooltipForegroundColor),
    SMART_REPLY_LANG_ID_DETECTAION_FAILURE(R.styleable.AppCompatTheme_tooltipFrameBackground),
    MODEL_NOT_REGISTERED(R.styleable.AppCompatTheme_viewInflaterClass),
    MODEL_TYPE_MISUSE(R.styleable.AppCompatTheme_windowActionBar),
    MODEL_HASH_MISMATCH(R.styleable.AppCompatTheme_windowActionBarOverlay),
    UNKNOWN_ERROR(9999);

    private final int C;

    ig(int i) {
        this.C = i;
    }

    @Override // com.google.android.gms.f.l.co
    public final int a() {
        return this.C;
    }
}
