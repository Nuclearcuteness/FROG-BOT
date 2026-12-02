package android.support.v4.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.C6062z;
import android.text.TextUtils;
import android.util.Log;
import p134P5.C3563z;
import p159S4.AbstractC4069E1;
import p384s.C10825e;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes3.dex */
public final class MediaMetadataCompat implements Parcelable {
    public static final Parcelable.Creator<MediaMetadataCompat> CREATOR;

    /* renamed from: p */
    public static final C10825e f24034p;

    /* renamed from: q */
    public static final String[] f24035q;

    /* renamed from: r */
    public static final String[] f24036r;

    /* renamed from: s */
    public static final String[] f24037s;

    /* renamed from: m */
    public final Bundle f24038m;

    /* renamed from: n */
    public MediaMetadata f24039n;

    /* renamed from: o */
    public MediaDescriptionCompat f24040o;

    static {
        C10825e c10825e = new C10825e(0);
        f24034p = c10825e;
        AbstractC4069E1.m7233s(1, c10825e, "android.media.metadata.TITLE", 1, "android.media.metadata.ARTIST");
        AbstractC4069E1.m7233s(0, c10825e, "android.media.metadata.DURATION", 1, "android.media.metadata.ALBUM");
        AbstractC4069E1.m7233s(1, c10825e, "android.media.metadata.AUTHOR", 1, "android.media.metadata.WRITER");
        AbstractC4069E1.m7233s(1, c10825e, "android.media.metadata.COMPOSER", 1, "android.media.metadata.COMPILATION");
        AbstractC4069E1.m7233s(1, c10825e, "android.media.metadata.DATE", 0, "android.media.metadata.YEAR");
        AbstractC4069E1.m7233s(1, c10825e, "android.media.metadata.GENRE", 0, "android.media.metadata.TRACK_NUMBER");
        AbstractC4069E1.m7233s(0, c10825e, "android.media.metadata.NUM_TRACKS", 0, "android.media.metadata.DISC_NUMBER");
        AbstractC4069E1.m7233s(1, c10825e, "android.media.metadata.ALBUM_ARTIST", 2, "android.media.metadata.ART");
        AbstractC4069E1.m7233s(1, c10825e, "android.media.metadata.ART_URI", 2, "android.media.metadata.ALBUM_ART");
        AbstractC4069E1.m7233s(1, c10825e, "android.media.metadata.ALBUM_ART_URI", 3, "android.media.metadata.USER_RATING");
        AbstractC4069E1.m7233s(3, c10825e, "android.media.metadata.RATING", 1, "android.media.metadata.DISPLAY_TITLE");
        AbstractC4069E1.m7233s(1, c10825e, "android.media.metadata.DISPLAY_SUBTITLE", 1, "android.media.metadata.DISPLAY_DESCRIPTION");
        AbstractC4069E1.m7233s(2, c10825e, "android.media.metadata.DISPLAY_ICON", 1, "android.media.metadata.DISPLAY_ICON_URI");
        AbstractC4069E1.m7233s(1, c10825e, "android.media.metadata.MEDIA_ID", 0, "android.media.metadata.BT_FOLDER_TYPE");
        AbstractC4069E1.m7233s(1, c10825e, "android.media.metadata.MEDIA_URI", 0, "android.media.metadata.ADVERTISEMENT");
        c10825e.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        f24035q = new String[]{"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER"};
        f24036r = new String[]{"android.media.metadata.DISPLAY_ICON", "android.media.metadata.ART", "android.media.metadata.ALBUM_ART"};
        f24037s = new String[]{"android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART_URI"};
        CREATOR = new C3563z(6);
    }

    public MediaMetadataCompat(Bundle bundle) {
        Bundle bundle2 = new Bundle(bundle);
        this.f24038m = bundle2;
        C6062z.m10065C(bundle2);
    }

    /* renamed from: a */
    public final MediaDescriptionCompat m9890a() {
        Bitmap bitmap;
        Uri uri;
        MediaDescriptionCompat mediaDescriptionCompat = this.f24040o;
        if (mediaDescriptionCompat != null) {
            return mediaDescriptionCompat;
        }
        Bundle bundle = this.f24038m;
        CharSequence charSequence = bundle.getCharSequence("android.media.metadata.MEDIA_ID");
        String charSequence2 = charSequence != null ? charSequence.toString() : null;
        CharSequence[] charSequenceArr = new CharSequence[3];
        CharSequence charSequence3 = bundle.getCharSequence("android.media.metadata.DISPLAY_TITLE");
        if (TextUtils.isEmpty(charSequence3)) {
            int i8 = 0;
            int i9 = 0;
            while (i8 < 3) {
                String[] strArr = f24035q;
                if (i9 >= strArr.length) {
                    break;
                }
                int i10 = i9 + 1;
                CharSequence charSequence4 = bundle.getCharSequence(strArr[i9]);
                if (!TextUtils.isEmpty(charSequence4)) {
                    charSequenceArr[i8] = charSequence4;
                    i8++;
                }
                i9 = i10;
            }
        } else {
            charSequenceArr[0] = charSequence3;
            charSequenceArr[1] = bundle.getCharSequence("android.media.metadata.DISPLAY_SUBTITLE");
            charSequenceArr[2] = bundle.getCharSequence("android.media.metadata.DISPLAY_DESCRIPTION");
        }
        int i11 = 0;
        while (true) {
            String[] strArr2 = f24036r;
            if (i11 >= strArr2.length) {
                bitmap = null;
                break;
            }
            try {
                bitmap = (Bitmap) bundle.getParcelable(strArr2[i11]);
            } catch (Exception e3) {
                Log.w("MediaMetadata", "Failed to retrieve a key as Bitmap.", e3);
                bitmap = null;
            }
            if (bitmap != null) {
                break;
            }
            i11++;
        }
        int i12 = 0;
        while (true) {
            String[] strArr3 = f24037s;
            if (i12 >= strArr3.length) {
                uri = null;
                break;
            }
            CharSequence charSequence5 = bundle.getCharSequence(strArr3[i12]);
            String charSequence6 = charSequence5 != null ? charSequence5.toString() : null;
            if (!TextUtils.isEmpty(charSequence6)) {
                uri = Uri.parse(charSequence6);
                break;
            }
            i12++;
        }
        CharSequence charSequence7 = bundle.getCharSequence("android.media.metadata.MEDIA_URI");
        String charSequence8 = charSequence7 != null ? charSequence7.toString() : null;
        Uri parse = !TextUtils.isEmpty(charSequence8) ? Uri.parse(charSequence8) : null;
        CharSequence charSequence9 = charSequenceArr[0];
        CharSequence charSequence10 = charSequenceArr[1];
        CharSequence charSequence11 = charSequenceArr[2];
        Bundle bundle2 = new Bundle();
        if (bundle.containsKey("android.media.metadata.BT_FOLDER_TYPE")) {
            bundle2.putLong("android.media.extra.BT_FOLDER_TYPE", bundle.getLong("android.media.metadata.BT_FOLDER_TYPE", 0L));
        }
        if (bundle.containsKey("android.media.metadata.DOWNLOAD_STATUS")) {
            bundle2.putLong("android.media.extra.DOWNLOAD_STATUS", bundle.getLong("android.media.metadata.DOWNLOAD_STATUS", 0L));
        }
        MediaDescriptionCompat mediaDescriptionCompat2 = new MediaDescriptionCompat(charSequence2, charSequence9, charSequence10, charSequence11, bitmap, uri, !bundle2.isEmpty() ? bundle2 : null, parse);
        this.f24040o = mediaDescriptionCompat2;
        return mediaDescriptionCompat2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeBundle(this.f24038m);
    }

    public MediaMetadataCompat(Parcel parcel) {
        this.f24038m = parcel.readBundle(C6062z.class.getClassLoader());
    }
}
