package p403u3;

import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import p134P5.C3563z;

/* renamed from: u3.Z */
/* loaded from: classes3.dex */
public final class C11279Z implements Parcelable {
    public static final Parcelable.Creator<C11279Z> CREATOR = new C3563z(26);

    /* renamed from: m */
    public final String f47944m;

    /* renamed from: n */
    public final CharSequence f47945n;

    /* renamed from: o */
    public final int f47946o;

    /* renamed from: p */
    public final Bundle f47947p;

    /* renamed from: q */
    public PlaybackState.CustomAction f47948q;

    public C11279Z(String str, CharSequence charSequence, int i8, Bundle bundle) {
        this.f47944m = str;
        this.f47945n = charSequence;
        this.f47946o = i8;
        this.f47947p = bundle;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "Action:mName='" + ((Object) this.f47945n) + ", mIcon=" + this.f47946o + ", mExtras=" + this.f47947p;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeString(this.f47944m);
        TextUtils.writeToParcel(this.f47945n, parcel, i8);
        parcel.writeInt(this.f47946o);
        parcel.writeBundle(this.f47947p);
    }

    public C11279Z(Parcel parcel) {
        String readString = parcel.readString();
        readString.getClass();
        this.f47944m = readString;
        CharSequence charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        charSequence.getClass();
        this.f47945n = charSequence;
        this.f47946o = parcel.readInt();
        this.f47947p = parcel.readBundle(C11272S.class.getClassLoader());
    }
}
