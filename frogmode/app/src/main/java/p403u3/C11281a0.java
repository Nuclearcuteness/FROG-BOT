package p403u3;

import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.List;
import p134P5.C3563z;
import p159S4.AbstractC4069E1;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: u3.a0 */
/* loaded from: classes3.dex */
public final class C11281a0 implements Parcelable {
    public static final Parcelable.Creator<C11281a0> CREATOR = new C3563z(25);

    /* renamed from: m */
    public final int f47951m;

    /* renamed from: n */
    public final long f47952n;

    /* renamed from: o */
    public final long f47953o;

    /* renamed from: p */
    public final float f47954p;

    /* renamed from: q */
    public final long f47955q;

    /* renamed from: r */
    public final int f47956r;

    /* renamed from: s */
    public final CharSequence f47957s;

    /* renamed from: t */
    public final long f47958t;

    /* renamed from: u */
    public final AbstractCollection f47959u;

    /* renamed from: v */
    public final long f47960v;

    /* renamed from: w */
    public final Bundle f47961w;

    /* renamed from: x */
    public PlaybackState f47962x;

    public C11281a0(int i8, long j8, long j9, float f8, long j10, int i9, CharSequence charSequence, long j11, ArrayList arrayList, long j12, Bundle bundle) {
        AbstractCollection arrayList2;
        this.f47951m = i8;
        this.f47952n = j8;
        this.f47953o = j9;
        this.f47954p = f8;
        this.f47955q = j10;
        this.f47956r = i9;
        this.f47957s = charSequence;
        this.f47958t = j11;
        if (arrayList == null) {
            C8316O c8316o = AbstractC8318Q.f35904n;
            arrayList2 = C8354n0.f35980q;
        } else {
            arrayList2 = new ArrayList(arrayList);
        }
        this.f47959u = arrayList2;
        this.f47960v = j12;
        this.f47961w = bundle;
    }

    /* renamed from: a */
    public static C11281a0 m18525a(PlaybackState playbackState) {
        ArrayList arrayList = null;
        if (playbackState == null) {
            return null;
        }
        List<PlaybackState.CustomAction> customActions = playbackState.getCustomActions();
        if (customActions != null) {
            arrayList = new ArrayList(customActions.size());
            for (PlaybackState.CustomAction customAction : customActions) {
                if (customAction != null) {
                    Bundle extras = customAction.getExtras();
                    C11272S.m18495F(extras);
                    C11279Z c11279z = new C11279Z(customAction.getAction(), customAction.getName(), customAction.getIcon(), extras);
                    c11279z.f47948q = customAction;
                    arrayList.add(c11279z);
                }
            }
        }
        Bundle extras2 = playbackState.getExtras();
        C11272S.m18495F(extras2);
        C11281a0 c11281a0 = new C11281a0(playbackState.getState(), playbackState.getPosition(), playbackState.getBufferedPosition(), playbackState.getPlaybackSpeed(), playbackState.getActions(), 0, playbackState.getErrorMessage(), playbackState.getLastPositionUpdateTime(), arrayList, playbackState.getActiveQueueItemId(), extras2);
        c11281a0.f47962x = playbackState;
        return c11281a0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState {state=");
        sb.append(this.f47951m);
        sb.append(", position=");
        sb.append(this.f47952n);
        sb.append(", buffered position=");
        sb.append(this.f47953o);
        sb.append(", speed=");
        sb.append(this.f47954p);
        sb.append(", updated=");
        sb.append(this.f47958t);
        sb.append(", actions=");
        sb.append(this.f47955q);
        sb.append(", error code=");
        sb.append(this.f47956r);
        sb.append(", error message=");
        sb.append(this.f47957s);
        sb.append(", custom actions=");
        sb.append(this.f47959u);
        sb.append(", active item id=");
        return AbstractC4069E1.m7230p(this.f47960v, "}", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f47951m);
        parcel.writeLong(this.f47952n);
        parcel.writeFloat(this.f47954p);
        parcel.writeLong(this.f47958t);
        parcel.writeLong(this.f47953o);
        parcel.writeLong(this.f47955q);
        TextUtils.writeToParcel(this.f47957s, parcel, i8);
        parcel.writeTypedList(this.f47959u);
        parcel.writeLong(this.f47960v);
        parcel.writeBundle(this.f47961w);
        parcel.writeInt(this.f47956r);
    }

    public C11281a0(Parcel parcel) {
        this.f47951m = parcel.readInt();
        this.f47952n = parcel.readLong();
        this.f47954p = parcel.readFloat();
        this.f47958t = parcel.readLong();
        this.f47953o = parcel.readLong();
        this.f47955q = parcel.readLong();
        this.f47957s = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        AbstractCollection createTypedArrayList = parcel.createTypedArrayList(C11279Z.CREATOR);
        if (createTypedArrayList == null) {
            C8316O c8316o = AbstractC8318Q.f35904n;
            createTypedArrayList = C8354n0.f35980q;
        }
        this.f47959u = createTypedArrayList;
        this.f47960v = parcel.readLong();
        this.f47961w = parcel.readBundle(C11272S.class.getClassLoader());
        this.f47956r = parcel.readInt();
    }
}
