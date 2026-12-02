package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p040E5.C0895w;
import p083J5.AbstractC1929a;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;
import p168T5.AbstractC4583a;

/* loaded from: classes3.dex */
public final class MediaTrack extends AbstractC3703a implements ReflectedParcelable {
    public static final Parcelable.Creator<MediaTrack> CREATOR = new C0895w(16);

    /* renamed from: m */
    public final long f26662m;

    /* renamed from: n */
    public final int f26663n;

    /* renamed from: o */
    public final String f26664o;

    /* renamed from: p */
    public final String f26665p;

    /* renamed from: q */
    public final String f26666q;

    /* renamed from: r */
    public final String f26667r;

    /* renamed from: s */
    public final int f26668s;

    /* renamed from: t */
    public final AbstractCollection f26669t;

    /* renamed from: u */
    public String f26670u;

    /* renamed from: v */
    public final JSONObject f26671v;

    /* JADX WARN: Multi-variable type inference failed */
    public MediaTrack(long j8, int i8, String str, String str2, String str3, String str4, int i9, List list, JSONObject jSONObject) {
        this.f26662m = j8;
        this.f26663n = i8;
        this.f26664o = str;
        this.f26665p = str2;
        this.f26666q = str3;
        this.f26667r = str4;
        this.f26668s = i9;
        this.f26669t = (AbstractCollection) list;
        this.f26671v = jSONObject;
    }

    /* renamed from: b */
    public final JSONObject m11608b() {
        String str = this.f26667r;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("trackId", this.f26662m);
            int i8 = this.f26663n;
            if (i8 == 1) {
                jSONObject.put("type", "TEXT");
            } else if (i8 == 2) {
                jSONObject.put("type", "AUDIO");
            } else if (i8 == 3) {
                jSONObject.put("type", "VIDEO");
            }
            String str2 = this.f26664o;
            if (str2 != null) {
                jSONObject.put("trackContentId", str2);
            }
            String str3 = this.f26665p;
            if (str3 != null) {
                jSONObject.put("trackContentType", str3);
            }
            String str4 = this.f26666q;
            if (str4 != null) {
                jSONObject.put("name", str4);
            }
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("language", str);
            }
            int i9 = this.f26668s;
            if (i9 == 1) {
                jSONObject.put("subtype", "SUBTITLES");
            } else if (i9 == 2) {
                jSONObject.put("subtype", "CAPTIONS");
            } else if (i9 == 3) {
                jSONObject.put("subtype", "DESCRIPTIONS");
            } else if (i9 == 4) {
                jSONObject.put("subtype", "CHAPTERS");
            } else if (i9 == 5) {
                jSONObject.put("subtype", "METADATA");
            }
            AbstractCollection abstractCollection = this.f26669t;
            if (abstractCollection != null) {
                jSONObject.put("roles", new JSONArray((Collection) abstractCollection));
            }
            JSONObject jSONObject2 = this.f26671v;
            if (jSONObject2 != null) {
                jSONObject.put("customData", jSONObject2);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaTrack) {
                MediaTrack mediaTrack = (MediaTrack) obj;
                JSONObject jSONObject = this.f26671v;
                boolean z8 = jSONObject == null;
                JSONObject jSONObject2 = mediaTrack.f26671v;
                if (z8 == (jSONObject2 == null) && ((jSONObject == null || jSONObject2 == null || AbstractC4583a.m7620a(jSONObject, jSONObject2)) && this.f26662m == mediaTrack.f26662m && this.f26663n == mediaTrack.f26663n && AbstractC1929a.m3974e(this.f26664o, mediaTrack.f26664o) && AbstractC1929a.m3974e(this.f26665p, mediaTrack.f26665p) && AbstractC1929a.m3974e(this.f26666q, mediaTrack.f26666q) && AbstractC1929a.m3974e(this.f26667r, mediaTrack.f26667r) && this.f26668s == mediaTrack.f26668s && AbstractC1929a.m3974e(this.f26669t, mediaTrack.f26669t))) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Long valueOf = Long.valueOf(this.f26662m);
        Integer valueOf2 = Integer.valueOf(this.f26663n);
        Integer valueOf3 = Integer.valueOf(this.f26668s);
        String valueOf4 = String.valueOf(this.f26671v);
        return Arrays.hashCode(new Object[]{valueOf, valueOf2, this.f26664o, this.f26665p, this.f26666q, this.f26667r, valueOf3, this.f26669t, valueOf4});
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.AbstractCollection, java.util.List] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        JSONObject jSONObject = this.f26671v;
        this.f26670u = jSONObject == null ? null : jSONObject.toString();
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4065Z(parcel, 2, 8);
        parcel.writeLong(this.f26662m);
        AbstractC1957d.m4065Z(parcel, 3, 4);
        parcel.writeInt(this.f26663n);
        AbstractC1957d.m4058S(parcel, 4, this.f26664o);
        AbstractC1957d.m4058S(parcel, 5, this.f26665p);
        AbstractC1957d.m4058S(parcel, 6, this.f26666q);
        AbstractC1957d.m4058S(parcel, 7, this.f26667r);
        AbstractC1957d.m4065Z(parcel, 8, 4);
        parcel.writeInt(this.f26668s);
        AbstractC1957d.m4059T(parcel, 9, this.f26669t);
        AbstractC1957d.m4058S(parcel, 10, this.f26670u);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}
