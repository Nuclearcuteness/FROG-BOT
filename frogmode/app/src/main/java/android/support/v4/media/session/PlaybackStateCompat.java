package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import p159S4.AbstractC4069E1;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes3.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new C6061y(4);

    /* renamed from: m */
    public final int f24065m;

    /* renamed from: n */
    public final long f24066n;

    /* renamed from: o */
    public final long f24067o;

    /* renamed from: p */
    public final float f24068p;

    /* renamed from: q */
    public final long f24069q;

    /* renamed from: r */
    public final int f24070r;

    /* renamed from: s */
    public final CharSequence f24071s;

    /* renamed from: t */
    public final long f24072t;

    /* renamed from: u */
    public final ArrayList f24073u;

    /* renamed from: v */
    public final long f24074v;

    /* renamed from: w */
    public final Bundle f24075w;

    /* renamed from: x */
    public PlaybackState f24076x;

    public PlaybackStateCompat(int i8, long j8, long j9, float f8, long j10, int i9, CharSequence charSequence, long j11, ArrayList arrayList, long j12, Bundle bundle) {
        this.f24065m = i8;
        this.f24066n = j8;
        this.f24067o = j9;
        this.f24068p = f8;
        this.f24069q = j10;
        this.f24070r = i9;
        this.f24071s = charSequence;
        this.f24072t = j11;
        this.f24073u = new ArrayList(arrayList);
        this.f24074v = j12;
        this.f24075w = bundle;
    }

    /* renamed from: a */
    public static PlaybackStateCompat m9955a(PlaybackState playbackState) {
        ArrayList arrayList;
        CustomAction customAction;
        if (playbackState == null) {
            return null;
        }
        List<PlaybackState.CustomAction> m9934j = AbstractC6032A.m9934j(playbackState);
        if (m9934j != null) {
            ArrayList arrayList2 = new ArrayList(m9934j.size());
            for (PlaybackState.CustomAction customAction2 : m9934j) {
                if (customAction2 != null) {
                    PlaybackState.CustomAction customAction3 = customAction2;
                    Bundle m9936l = AbstractC6032A.m9936l(customAction3);
                    C6062z.m10065C(m9936l);
                    customAction = new CustomAction(AbstractC6032A.m9930f(customAction3), AbstractC6032A.m9939o(customAction3), AbstractC6032A.m9937m(customAction3), m9936l);
                    customAction.f24081q = customAction3;
                } else {
                    customAction = null;
                }
                arrayList2.add(customAction);
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        Bundle m9949a = AbstractC6033B.m9949a(playbackState);
        C6062z.m10065C(m9949a);
        PlaybackStateCompat playbackStateCompat = new PlaybackStateCompat(AbstractC6032A.m9942r(playbackState), AbstractC6032A.m9941q(playbackState), AbstractC6032A.m9933i(playbackState), AbstractC6032A.m9940p(playbackState), AbstractC6032A.m9931g(playbackState), 0, AbstractC6032A.m9935k(playbackState), AbstractC6032A.m9938n(playbackState), arrayList, AbstractC6032A.m9932h(playbackState), m9949a);
        playbackStateCompat.f24076x = playbackState;
        return playbackStateCompat;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState {state=");
        sb.append(this.f24065m);
        sb.append(", position=");
        sb.append(this.f24066n);
        sb.append(", buffered position=");
        sb.append(this.f24067o);
        sb.append(", speed=");
        sb.append(this.f24068p);
        sb.append(", updated=");
        sb.append(this.f24072t);
        sb.append(", actions=");
        sb.append(this.f24069q);
        sb.append(", error code=");
        sb.append(this.f24070r);
        sb.append(", error message=");
        sb.append(this.f24071s);
        sb.append(", custom actions=");
        sb.append(this.f24073u);
        sb.append(", active item id=");
        return AbstractC4069E1.m7230p(this.f24074v, "}", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f24065m);
        parcel.writeLong(this.f24066n);
        parcel.writeFloat(this.f24068p);
        parcel.writeLong(this.f24072t);
        parcel.writeLong(this.f24067o);
        parcel.writeLong(this.f24069q);
        TextUtils.writeToParcel(this.f24071s, parcel, i8);
        parcel.writeTypedList(this.f24073u);
        parcel.writeLong(this.f24074v);
        parcel.writeBundle(this.f24075w);
        parcel.writeInt(this.f24070r);
    }

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new C6035D();

        /* renamed from: m */
        public final String f24077m;

        /* renamed from: n */
        public final CharSequence f24078n;

        /* renamed from: o */
        public final int f24079o;

        /* renamed from: p */
        public final Bundle f24080p;

        /* renamed from: q */
        public PlaybackState.CustomAction f24081q;

        public CustomAction(String str, CharSequence charSequence, int i8, Bundle bundle) {
            this.f24077m = str;
            this.f24078n = charSequence;
            this.f24079o = i8;
            this.f24080p = bundle;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.f24078n) + ", mIcon=" + this.f24079o + ", mExtras=" + this.f24080p;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i8) {
            parcel.writeString(this.f24077m);
            TextUtils.writeToParcel(this.f24078n, parcel, i8);
            parcel.writeInt(this.f24079o);
            parcel.writeBundle(this.f24080p);
        }

        public CustomAction(Parcel parcel) {
            this.f24077m = parcel.readString();
            this.f24078n = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f24079o = parcel.readInt();
            this.f24080p = parcel.readBundle(C6062z.class.getClassLoader());
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f24065m = parcel.readInt();
        this.f24066n = parcel.readLong();
        this.f24068p = parcel.readFloat();
        this.f24072t = parcel.readLong();
        this.f24067o = parcel.readLong();
        this.f24069q = parcel.readLong();
        this.f24071s = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f24073u = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f24074v = parcel.readLong();
        this.f24075w = parcel.readBundle(C6062z.class.getClassLoader());
        this.f24070r = parcel.readInt();
    }
}
