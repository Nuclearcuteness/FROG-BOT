package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import org.json.JSONObject;
import p040E5.C0895w;
import p083J5.AbstractC1929a;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;

/* loaded from: classes3.dex */
public class MediaError extends AbstractC3703a implements ReflectedParcelable {
    public static final Parcelable.Creator<MediaError> CREATOR = new C0895w(6);

    /* renamed from: m */
    public final String f26638m;

    /* renamed from: n */
    public final long f26639n;

    /* renamed from: o */
    public final Integer f26640o;

    /* renamed from: p */
    public final String f26641p;

    /* renamed from: q */
    public String f26642q;

    /* renamed from: r */
    public final JSONObject f26643r;

    public MediaError(String str, long j8, Integer num, String str2, JSONObject jSONObject) {
        this.f26638m = str;
        this.f26639n = j8;
        this.f26640o = num;
        this.f26641p = str2;
        this.f26643r = jSONObject;
    }

    /* renamed from: b */
    public static MediaError m11604b(JSONObject jSONObject) {
        return new MediaError(jSONObject.optString("type", "ERROR"), jSONObject.optLong("requestId"), jSONObject.has("detailedErrorCode") ? Integer.valueOf(jSONObject.optInt("detailedErrorCode")) : null, AbstractC1929a.m3971b(jSONObject, "reason"), jSONObject.has("customData") ? jSONObject.optJSONObject("customData") : null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        JSONObject jSONObject = this.f26643r;
        this.f26642q = jSONObject == null ? null : jSONObject.toString();
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4058S(parcel, 2, this.f26638m);
        AbstractC1957d.m4065Z(parcel, 3, 8);
        parcel.writeLong(this.f26639n);
        Integer num = this.f26640o;
        if (num != null) {
            AbstractC1957d.m4065Z(parcel, 4, 4);
            parcel.writeInt(num.intValue());
        }
        AbstractC1957d.m4058S(parcel, 5, this.f26641p);
        AbstractC1957d.m4058S(parcel, 6, this.f26642q);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}
