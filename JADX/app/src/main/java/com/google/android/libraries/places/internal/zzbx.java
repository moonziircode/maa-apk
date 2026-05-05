package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes.dex */
final class zzbx {
    private zzb[] addressComponents;
    private String formattedAddress;
    private zza geometry;
    private String icon;
    private String internationalPhoneNumber;
    private String name;
    private zzc openingHours;
    private zzd[] photos;
    private String placeId;
    private zze plusCode;
    private Integer priceLevel;
    private Double rating;
    private String[] types;
    private Integer userRatingsTotal;
    private Integer utcOffset;
    private String website;

    static class zza {
        private zzb location;
        private C0148zza viewport;

        /* JADX INFO: renamed from: com.google.android.libraries.places.internal.zzbx$zza$zza, reason: collision with other inner class name */
        static class C0148zza {
            private zzb northeast;
            private zzb southwest;

            C0148zza() {
            }

            final zzb zza() {
                return this.northeast;
            }

            final zzb zzb() {
                return this.southwest;
            }
        }

        static class zzb {
            private Double lat;
            private Double lng;

            zzb() {
            }

            final Double zza() {
                return this.lat;
            }

            final Double zzb() {
                return this.lng;
            }
        }

        zza() {
        }

        final zzb zza() {
            return this.location;
        }

        final C0148zza zzb() {
            return this.viewport;
        }
    }

    static class zzb {
        private String longName;
        private String shortName;
        private String[] types;

        zzb() {
        }

        final String zza() {
            return this.longName;
        }

        final String zzb() {
            return this.shortName;
        }

        final zzgv<String> zzc() {
            String[] strArr = this.types;
            if (strArr != null) {
                return zzgv.zza(strArr);
            }
            return null;
        }
    }

    static class zzc {
        private zza[] periods;
        private String[] weekdayText;

        static class zza {
            private zzb close;
            private zzb open;

            zza() {
            }

            final zzb zza() {
                return this.close;
            }

            final zzb zzb() {
                return this.open;
            }
        }

        static class zzb {
            private Integer day;
            private String time;

            zzb() {
            }

            final Integer zza() {
                return this.day;
            }

            final String zzb() {
                return this.time;
            }
        }

        zzc() {
        }

        final zzgv<zza> zza() {
            zza[] zzaVarArr = this.periods;
            if (zzaVarArr != null) {
                return zzgv.zza(zzaVarArr);
            }
            return null;
        }

        final zzgv<String> zzb() {
            String[] strArr = this.weekdayText;
            if (strArr != null) {
                return zzgv.zza(strArr);
            }
            return null;
        }
    }

    static class zzd {
        private Integer height;
        private String[] htmlAttributions;
        private String photoReference;
        private Integer width;

        zzd() {
        }

        final Integer zza() {
            return this.height;
        }

        final Integer zzb() {
            return this.width;
        }

        final String zzc() {
            return this.photoReference;
        }

        final zzgv<String> zzd() {
            String[] strArr = this.htmlAttributions;
            if (strArr != null) {
                return zzgv.zza(strArr);
            }
            return null;
        }
    }

    static class zze {
        private String compoundCode;
        private String globalCode;

        zze() {
        }

        final String zza() {
            return this.compoundCode;
        }

        final String zzb() {
            return this.globalCode;
        }
    }

    zzbx() {
    }

    final zzgv<zzb> zza() {
        zzb[] zzbVarArr = this.addressComponents;
        if (zzbVarArr != null) {
            return zzgv.zza(zzbVarArr);
        }
        return null;
    }

    final String zzb() {
        return this.formattedAddress;
    }

    final zza zzc() {
        return this.geometry;
    }

    final String zzd() {
        return this.internationalPhoneNumber;
    }

    final String zze() {
        return this.name;
    }

    final zzc zzf() {
        return this.openingHours;
    }

    final zzgv<zzd> zzg() {
        zzd[] zzdVarArr = this.photos;
        if (zzdVarArr != null) {
            return zzgv.zza(zzdVarArr);
        }
        return null;
    }

    final String zzh() {
        return this.placeId;
    }

    final zze zzi() {
        return this.plusCode;
    }

    final Integer zzj() {
        return this.priceLevel;
    }

    final Double zzk() {
        return this.rating;
    }

    final zzgv<String> zzl() {
        String[] strArr = this.types;
        if (strArr != null) {
            return zzgv.zza(strArr);
        }
        return null;
    }

    final Integer zzm() {
        return this.userRatingsTotal;
    }

    final Integer zzn() {
        return this.utcOffset;
    }

    final String zzo() {
        return this.website;
    }
}
