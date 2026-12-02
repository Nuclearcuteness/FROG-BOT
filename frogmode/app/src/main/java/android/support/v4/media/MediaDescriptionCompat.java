package android.support.v4.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.C6062z;
import p134P5.C3563z;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes3.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new C3563z(5);

    /* renamed from: m */
    public final String f24025m;

    /* renamed from: n */
    public final CharSequence f24026n;

    /* renamed from: o */
    public final CharSequence f24027o;

    /* renamed from: p */
    public final CharSequence f24028p;

    /* renamed from: q */
    public final Bitmap f24029q;

    /* renamed from: r */
    public final Uri f24030r;

    /* renamed from: s */
    public final Bundle f24031s;

    /* renamed from: t */
    public final Uri f24032t;

    /* renamed from: u */
    public MediaDescription f24033u;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f24025m = str;
        this.f24026n = charSequence;
        this.f24027o = charSequence2;
        this.f24028p = charSequence3;
        this.f24029q = bitmap;
        this.f24030r = uri;
        this.f24031s = bundle;
        this.f24032t = uri2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MediaDescriptionCompat m9889a(Object obj) {
        Bundle bundle;
        if (obj == null) {
            return null;
        }
        int i8 = Build.VERSION.SDK_INT;
        MediaDescription mediaDescription = (MediaDescription) obj;
        String m9897g = AbstractC6028a.m9897g(mediaDescription);
        CharSequence m9899i = AbstractC6028a.m9899i(mediaDescription);
        CharSequence m9898h = AbstractC6028a.m9898h(mediaDescription);
        CharSequence m9893c = AbstractC6028a.m9893c(mediaDescription);
        Bitmap m9895e = AbstractC6028a.m9895e(mediaDescription);
        Uri m9896f = AbstractC6028a.m9896f(mediaDescription);
        Bundle m9894d = AbstractC6028a.m9894d(mediaDescription);
        if (m9894d != null) {
            m9894d = C6062z.m10069e0(m9894d);
        }
        Uri uri = m9894d != null ? (Uri) m9894d.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
        if (uri != null) {
            if (m9894d.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && m9894d.size() == 2) {
                bundle = null;
                if (uri == null) {
                    uri = i8 >= 23 ? AbstractC6029b.m9907a(mediaDescription) : null;
                }
                MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(m9897g, m9899i, m9898h, m9893c, m9895e, m9896f, bundle, uri);
                mediaDescriptionCompat.f24033u = mediaDescription;
                return mediaDescriptionCompat;
            }
            m9894d.remove("android.support.v4.media.description.MEDIA_URI");
            m9894d.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
        }
        bundle = m9894d;
        if (uri == null) {
        }
        MediaDescriptionCompat mediaDescriptionCompat2 = new MediaDescriptionCompat(m9897g, m9899i, m9898h, m9893c, m9895e, m9896f, bundle, uri);
        mediaDescriptionCompat2.f24033u = mediaDescription;
        return mediaDescriptionCompat2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.f24026n) + ", " + ((Object) this.f24027o) + ", " + ((Object) this.f24028p);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        Bundle bundle;
        int i9 = Build.VERSION.SDK_INT;
        MediaDescription mediaDescription = this.f24033u;
        if (mediaDescription == null) {
            MediaDescription.Builder m9892b = AbstractC6028a.m9892b();
            AbstractC6028a.m9904n(m9892b, this.f24025m);
            AbstractC6028a.m9906p(m9892b, this.f24026n);
            AbstractC6028a.m9905o(m9892b, this.f24027o);
            AbstractC6028a.m9900j(m9892b, this.f24028p);
            AbstractC6028a.m9902l(m9892b, this.f24029q);
            AbstractC6028a.m9903m(m9892b, this.f24030r);
            Bundle bundle2 = this.f24031s;
            Uri uri = this.f24032t;
            if (i9 >= 23 || uri == null) {
                AbstractC6028a.m9901k(m9892b, bundle2);
            } else {
                if (bundle2 == null) {
                    bundle = new Bundle();
                    bundle.putBoolean("android.support.v4.media.description.NULL_BUNDLE_FLAG", true);
                } else {
                    bundle = new Bundle(bundle2);
                }
                bundle.putParcelable("android.support.v4.media.description.MEDIA_URI", uri);
                AbstractC6028a.m9901k(m9892b, bundle);
            }
            if (i9 >= 23) {
                AbstractC6029b.m9908b(m9892b, uri);
            }
            mediaDescription = AbstractC6028a.m9891a(m9892b);
            this.f24033u = mediaDescription;
        }
        mediaDescription.writeToParcel(parcel, i8);
    }
}
