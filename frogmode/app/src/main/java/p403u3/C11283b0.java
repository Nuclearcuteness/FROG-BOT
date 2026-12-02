package p403u3;

import android.media.Rating;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import p134P5.C3563z;

/* renamed from: u3.b0 */
/* loaded from: classes3.dex */
public final class C11283b0 implements Parcelable {
    public static final Parcelable.Creator<C11283b0> CREATOR = new C3563z(27);

    /* renamed from: m */
    public final int f47963m;

    /* renamed from: n */
    public final float f47964n;

    /* renamed from: o */
    public Parcelable f47965o;

    public C11283b0(int i8, float f8) {
        this.f47963m = i8;
        this.f47964n = f8;
    }

    /* renamed from: a */
    public static C11283b0 m18526a(Parcelable parcelable) {
        C11283b0 c11283b0;
        C11283b0 c11283b02 = null;
        if (parcelable != null) {
            Rating rating = (Rating) parcelable;
            int ratingStyle = rating.getRatingStyle();
            if (!rating.isRated()) {
                switch (ratingStyle) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        c11283b02 = new C11283b0(ratingStyle, -1.0f);
                        break;
                }
            } else {
                switch (ratingStyle) {
                    case 1:
                        c11283b0 = new C11283b0(1, rating.hasHeart() ? 1.0f : 0.0f);
                        break;
                    case 2:
                        c11283b0 = new C11283b0(2, rating.isThumbUp() ? 1.0f : 0.0f);
                        break;
                    case 3:
                    case 4:
                    case 5:
                        c11283b02 = m18528e(ratingStyle, rating.getStarRating());
                        break;
                    case 6:
                        c11283b02 = m18527d(rating.getPercentRating());
                        break;
                }
                c11283b02 = c11283b0;
            }
            c11283b02.getClass();
            c11283b02.f47965o = parcelable;
        }
        return c11283b02;
    }

    /* renamed from: d */
    public static C11283b0 m18527d(float f8) {
        if (f8 >= 0.0f && f8 <= 100.0f) {
            return new C11283b0(6, f8);
        }
        Log.e("Rating", "Invalid percentage-based rating value");
        return null;
    }

    /* renamed from: e */
    public static C11283b0 m18528e(int i8, float f8) {
        float f9;
        if (i8 == 3) {
            f9 = 3.0f;
        } else if (i8 == 4) {
            f9 = 4.0f;
        } else {
            if (i8 != 5) {
                Log.e("Rating", "Invalid rating style (" + i8 + ") for a star rating");
                return null;
            }
            f9 = 5.0f;
        }
        if (f8 >= 0.0f && f8 <= f9) {
            return new C11283b0(i8, f8);
        }
        Log.e("Rating", "Trying to set out of range star-based rating");
        return null;
    }

    /* renamed from: b */
    public final float m18529b() {
        int i8 = this.f47963m;
        if ((i8 == 3 || i8 == 4 || i8 == 5) && m18530c()) {
            return this.f47964n;
        }
        return -1.0f;
    }

    /* renamed from: c */
    public final boolean m18530c() {
        return this.f47964n >= 0.0f;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.f47963m;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.f47963m);
        sb.append(" rating=");
        float f8 = this.f47964n;
        sb.append(f8 < 0.0f ? "unrated" : String.valueOf(f8));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f47963m);
        parcel.writeFloat(this.f47964n);
    }
}
