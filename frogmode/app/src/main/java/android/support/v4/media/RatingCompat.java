package android.support.v4.media;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import p134P5.C3563z;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes3.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new C3563z(7);

    /* renamed from: m */
    public final int f24041m;

    /* renamed from: n */
    public final float f24042n;

    public RatingCompat(int i8, float f8) {
        this.f24041m = i8;
        this.f24042n = f8;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.f24041m;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.f24041m);
        sb.append(" rating=");
        float f8 = this.f24042n;
        sb.append(f8 < 0.0f ? "unrated" : String.valueOf(f8));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f24041m);
        parcel.writeFloat(this.f24042n);
    }
}
