package p403u3;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import p134P5.C3563z;
import p307j1.AbstractC8894f;

/* renamed from: u3.H */
/* loaded from: classes3.dex */
public final class C11262H implements Parcelable {
    public static final Parcelable.Creator<C11262H> CREATOR = new C3563z(19);

    /* renamed from: m */
    public final String f47889m;

    /* renamed from: n */
    public final CharSequence f47890n;

    /* renamed from: o */
    public final CharSequence f47891o;

    /* renamed from: p */
    public final CharSequence f47892p;

    /* renamed from: q */
    public final Bitmap f47893q;

    /* renamed from: r */
    public final Uri f47894r;

    /* renamed from: s */
    public final Bundle f47895s;

    /* renamed from: t */
    public final Uri f47896t;

    /* renamed from: u */
    public MediaDescription f47897u;

    public C11262H(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f47889m = str;
        this.f47890n = charSequence;
        this.f47891o = charSequence2;
        this.f47892p = charSequence3;
        this.f47893q = bitmap;
        this.f47894r = uri;
        this.f47895s = bundle;
        this.f47896t = uri2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C11262H m18478a(MediaDescription mediaDescription) {
        Uri uri;
        Uri m14770f;
        Bundle bundle;
        String mediaId = mediaDescription.getMediaId();
        CharSequence title = mediaDescription.getTitle();
        CharSequence subtitle = mediaDescription.getSubtitle();
        CharSequence description = mediaDescription.getDescription();
        Bitmap iconBitmap = mediaDescription.getIconBitmap();
        Uri iconUri = mediaDescription.getIconUri();
        Bundle extras = mediaDescription.getExtras();
        if (extras != null) {
            C11272S.m18495F(extras);
            try {
                extras.isEmpty();
            } catch (BadParcelableException unused) {
                Log.e("MediaSessionCompat", "Could not unparcel the data.");
            }
            if (extras != null) {
                extras = new Bundle(extras);
            }
            if (extras == null) {
                uri = (Uri) extras.getParcelable("android.support.v4.media.description.MEDIA_URI");
                if (uri != null) {
                    if (extras.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && extras.size() == 2) {
                        extras = null;
                    } else {
                        extras.remove("android.support.v4.media.description.MEDIA_URI");
                        extras.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                    }
                }
            } else {
                uri = null;
            }
            if (uri == null) {
                bundle = extras;
                m14770f = uri;
            } else {
                m14770f = Build.VERSION.SDK_INT >= 23 ? AbstractC8894f.m14770f(mediaDescription) : null;
                bundle = extras;
            }
            C11262H c11262h = new C11262H(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, m14770f);
            c11262h.f47897u = mediaDescription;
            return c11262h;
        }
        extras = null;
        if (extras != null) {
        }
        if (extras == null) {
        }
        if (uri == null) {
        }
        C11262H c11262h2 = new C11262H(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, m14770f);
        c11262h2.f47897u = mediaDescription;
        return c11262h2;
    }

    /* renamed from: b */
    public final MediaDescription m18479b() {
        Bundle bundle;
        MediaDescription mediaDescription = this.f47897u;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        MediaDescription.Builder builder = new MediaDescription.Builder();
        builder.setMediaId(this.f47889m);
        builder.setTitle(this.f47890n);
        builder.setSubtitle(this.f47891o);
        builder.setDescription(this.f47892p);
        builder.setIconBitmap(this.f47893q);
        builder.setIconUri(this.f47894r);
        int i8 = Build.VERSION.SDK_INT;
        Bundle bundle2 = this.f47895s;
        Uri uri = this.f47896t;
        if (i8 >= 23 || uri == null) {
            builder.setExtras(bundle2);
        } else {
            if (bundle2 == null) {
                bundle = new Bundle();
                bundle.putBoolean("android.support.v4.media.description.NULL_BUNDLE_FLAG", true);
            } else {
                bundle = new Bundle(bundle2);
            }
            bundle.putParcelable("android.support.v4.media.description.MEDIA_URI", uri);
            builder.setExtras(bundle);
        }
        if (i8 >= 23) {
            AbstractC8894f.m14781q(builder, uri);
        }
        MediaDescription build = builder.build();
        this.f47897u = build;
        return build;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.f47890n) + ", " + ((Object) this.f47891o) + ", " + ((Object) this.f47892p);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        m18479b().writeToParcel(parcel, i8);
    }
}
