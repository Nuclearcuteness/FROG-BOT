package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.cast.AbstractC6609K;
import com.google.android.gms.internal.cast.C6629P;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p040E5.C0873a;
import p040E5.C0874b;
import p040E5.C0884l;
import p040E5.C0892t;
import p040E5.C0893u;
import p040E5.C0895w;
import p083J5.AbstractC1929a;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;
import p168T5.AbstractC4583a;
import p244c1.AbstractC6456k;

/* loaded from: classes3.dex */
public class MediaInfo extends AbstractC3703a implements ReflectedParcelable {
    public static final Parcelable.Creator<MediaInfo> CREATOR;

    /* renamed from: A */
    public final String f26644A;

    /* renamed from: B */
    public final String f26645B;

    /* renamed from: C */
    public final String f26646C;

    /* renamed from: D */
    public final JSONObject f26647D;

    /* renamed from: m */
    public final String f26648m;

    /* renamed from: n */
    public final int f26649n;

    /* renamed from: o */
    public final String f26650o;

    /* renamed from: p */
    public final C0884l f26651p;

    /* renamed from: q */
    public final long f26652q;

    /* renamed from: r */
    public final ArrayList f26653r;

    /* renamed from: s */
    public final C0892t f26654s;

    /* renamed from: t */
    public String f26655t;

    /* renamed from: u */
    public ArrayList f26656u;

    /* renamed from: v */
    public ArrayList f26657v;

    /* renamed from: w */
    public final String f26658w;

    /* renamed from: x */
    public final C0893u f26659x;

    /* renamed from: y */
    public final long f26660y;

    /* renamed from: z */
    public final String f26661z;

    static {
        Pattern pattern = AbstractC1929a.f6965a;
        CREATOR = new C0895w(7);
    }

    public MediaInfo(String str, int i8, String str2, C0884l c0884l, long j8, ArrayList arrayList, C0892t c0892t, String str3, ArrayList arrayList2, ArrayList arrayList3, String str4, C0893u c0893u, long j9, String str5, String str6, String str7, String str8) {
        this.f26648m = str;
        this.f26649n = i8;
        this.f26650o = str2;
        this.f26651p = c0884l;
        this.f26652q = j8;
        this.f26653r = arrayList;
        this.f26654s = c0892t;
        this.f26655t = str3;
        if (str3 != null) {
            try {
                this.f26647D = new JSONObject(this.f26655t);
            } catch (JSONException unused) {
                this.f26647D = null;
                this.f26655t = null;
            }
        } else {
            this.f26647D = null;
        }
        this.f26656u = arrayList2;
        this.f26657v = arrayList3;
        this.f26658w = str4;
        this.f26659x = c0893u;
        this.f26660y = j9;
        this.f26661z = str5;
        this.f26644A = str6;
        this.f26645B = str7;
        this.f26646C = str8;
        if (this.f26648m == null && str6 == null && str4 == null) {
            throw new IllegalArgumentException("Either contentID or contentUrl or entity should be set");
        }
    }

    /* renamed from: b */
    public final String m11605b() {
        String str = this.f26648m;
        return str == null ? "" : str;
    }

    /* renamed from: c */
    public final JSONObject m11606c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("contentId", this.f26648m);
            jSONObject.putOpt("contentUrl", this.f26644A);
            int i8 = this.f26649n;
            jSONObject.put("streamType", i8 != 1 ? i8 != 2 ? "NONE" : "LIVE" : "BUFFERED");
            String str = this.f26650o;
            if (str != null) {
                jSONObject.put("contentType", str);
            }
            C0884l c0884l = this.f26651p;
            if (c0884l != null) {
                jSONObject.put("metadata", c0884l.m1968e());
            }
            long j8 = this.f26652q;
            if (j8 <= -1) {
                jSONObject.put("duration", JSONObject.NULL);
            } else {
                Pattern pattern = AbstractC1929a.f6965a;
                jSONObject.put("duration", j8 / 1000.0d);
            }
            ArrayList arrayList = this.f26653r;
            int i9 = 0;
            if (arrayList != null) {
                JSONArray jSONArray = new JSONArray();
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    jSONArray.put(((MediaTrack) obj).m11608b());
                }
                jSONObject.put("tracks", jSONArray);
            }
            C0892t c0892t = this.f26654s;
            if (c0892t != null) {
                jSONObject.put("textTrackStyle", c0892t.m1980b());
            }
            JSONObject jSONObject2 = this.f26647D;
            if (jSONObject2 != null) {
                jSONObject.put("customData", jSONObject2);
            }
            String str2 = this.f26658w;
            if (str2 != null) {
                jSONObject.put("entity", str2);
            }
            if (this.f26656u != null) {
                JSONArray jSONArray2 = new JSONArray();
                ArrayList arrayList2 = this.f26656u;
                int size2 = arrayList2.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj2 = arrayList2.get(i11);
                    i11++;
                    jSONArray2.put(((C0874b) obj2).m1963b());
                }
                jSONObject.put("breaks", jSONArray2);
            }
            if (this.f26657v != null) {
                JSONArray jSONArray3 = new JSONArray();
                ArrayList arrayList3 = this.f26657v;
                int size3 = arrayList3.size();
                while (i9 < size3) {
                    Object obj3 = arrayList3.get(i9);
                    i9++;
                    jSONArray3.put(((C0873a) obj3).m1962b());
                }
                jSONObject.put("breakClips", jSONArray3);
            }
            C0893u c0893u = this.f26659x;
            if (c0893u != null) {
                jSONObject.put("vmapAdsRequest", c0893u.m1981b());
            }
            long j9 = this.f26660y;
            if (j9 != -1) {
                Pattern pattern2 = AbstractC1929a.f6965a;
                jSONObject.put("startAbsoluteTime", j9 / 1000.0d);
            }
            jSONObject.putOpt("atvEntity", this.f26661z);
            String str3 = this.f26645B;
            if (str3 != null) {
                jSONObject.put("hlsSegmentFormat", str3);
            }
            String str4 = this.f26646C;
            if (str4 != null) {
                jSONObject.put("hlsVideoSegmentFormat", str4);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00b9 A[LOOP:0: B:4:0x0024->B:11:0x00b9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01b2 A[LOOP:1: B:18:0x00e7->B:24:0x01b2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01b9 A[SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m11607d(JSONObject jSONObject) {
        long j8;
        C0873a c0873a;
        C0874b c0874b;
        long j9 = 1000;
        int i8 = 0;
        if (jSONObject.has("breaks")) {
            JSONArray jSONArray = jSONObject.getJSONArray("breaks");
            ArrayList arrayList = new ArrayList(jSONArray.length());
            int i9 = 0;
            while (true) {
                if (i9 >= jSONArray.length()) {
                    j8 = j9;
                    break;
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i9);
                if (jSONObject2 != null && jSONObject2.has("id") && jSONObject2.has("position")) {
                    try {
                        String string = jSONObject2.getString("id");
                        long j10 = jSONObject2.getLong("position");
                        Pattern pattern = AbstractC1929a.f6965a;
                        long j11 = j10 * j9;
                        boolean optBoolean = jSONObject2.optBoolean("isWatched");
                        long optLong = jSONObject2.optLong("duration") * j9;
                        JSONArray optJSONArray = jSONObject2.optJSONArray("breakClipIds");
                        String[] strArr = new String[0];
                        if (optJSONArray != null) {
                            strArr = new String[optJSONArray.length()];
                            j8 = j9;
                            for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                                try {
                                    strArr[i10] = optJSONArray.getString(i10);
                                } catch (JSONException e3) {
                                    e = e3;
                                    String message = e.getMessage();
                                    Locale locale = Locale.ROOT;
                                    Log.d("AdBreakInfo", "Error while creating an AdBreakInfo from JSON: " + message);
                                    c0874b = null;
                                    if (c0874b == null) {
                                    }
                                }
                            }
                        } else {
                            j8 = j9;
                        }
                        c0874b = new C0874b(j11, string, optLong, optBoolean, strArr, jSONObject2.optBoolean("isEmbedded"), jSONObject2.optBoolean("expanded"));
                    } catch (JSONException e8) {
                        e = e8;
                        j8 = j9;
                    }
                    if (c0874b == null) {
                        arrayList.clear();
                        break;
                    } else {
                        arrayList.add(c0874b);
                        i9++;
                        j9 = j8;
                    }
                } else {
                    j8 = j9;
                }
                c0874b = null;
                if (c0874b == null) {
                }
            }
            this.f26656u = new ArrayList(arrayList);
        } else {
            j8 = 1000;
        }
        if (jSONObject.has("breakClips")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("breakClips");
            ArrayList arrayList2 = new ArrayList(jSONArray2.length());
            while (true) {
                if (i8 >= jSONArray2.length()) {
                    break;
                }
                JSONObject jSONObject3 = jSONArray2.getJSONObject(i8);
                if (jSONObject3 != null && jSONObject3.has("id")) {
                    try {
                        String string2 = jSONObject3.getString("id");
                        long optLong2 = jSONObject3.optLong("duration") * j8;
                        String m3971b = AbstractC1929a.m3971b(jSONObject3, "clickThroughUrl");
                        String m3971b2 = AbstractC1929a.m3971b(jSONObject3, "contentUrl");
                        String m3971b3 = AbstractC1929a.m3971b(jSONObject3, "mimeType");
                        if (m3971b3 == null) {
                            m3971b3 = AbstractC1929a.m3971b(jSONObject3, "contentType");
                        }
                        String str = m3971b3;
                        String m3971b4 = AbstractC1929a.m3971b(jSONObject3, "title");
                        JSONObject optJSONObject = jSONObject3.optJSONObject("customData");
                        String m3971b5 = AbstractC1929a.m3971b(jSONObject3, "contentId");
                        String m3971b6 = AbstractC1929a.m3971b(jSONObject3, "posterUrl");
                        long intValue = jSONObject3.has("whenSkippable") ? ((Integer) jSONObject3.get("whenSkippable")).intValue() * j8 : -1L;
                        String m3971b7 = AbstractC1929a.m3971b(jSONObject3, "hlsSegmentFormat");
                        JSONObject optJSONObject2 = jSONObject3.optJSONObject("vastAdsRequest");
                        c0873a = new C0873a(string2, m3971b4, optLong2, m3971b2, str, m3971b, (optJSONObject == null || optJSONObject.length() == 0) ? null : optJSONObject.toString(), m3971b5, m3971b6, intValue, m3971b7, optJSONObject2 == null ? null : new C0893u(AbstractC1929a.m3971b(optJSONObject2, "adTagUrl"), AbstractC1929a.m3971b(optJSONObject2, "adsResponse")));
                    } catch (JSONException e9) {
                        String message2 = e9.getMessage();
                        Locale locale2 = Locale.ROOT;
                        Log.d("AdBreakClipInfo", "Error while creating an AdBreakClipInfo from JSON: " + message2);
                    }
                    if (c0873a != null) {
                        arrayList2.clear();
                        break;
                    } else {
                        arrayList2.add(c0873a);
                        i8++;
                    }
                }
                c0873a = null;
                if (c0873a != null) {
                }
            }
            this.f26657v = new ArrayList(arrayList2);
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaInfo) {
                MediaInfo mediaInfo = (MediaInfo) obj;
                JSONObject jSONObject = this.f26647D;
                boolean z8 = jSONObject == null;
                JSONObject jSONObject2 = mediaInfo.f26647D;
                if (z8 == (jSONObject2 == null) && ((jSONObject == null || jSONObject2 == null || AbstractC4583a.m7620a(jSONObject, jSONObject2)) && AbstractC1929a.m3974e(this.f26648m, mediaInfo.f26648m) && this.f26649n == mediaInfo.f26649n && AbstractC1929a.m3974e(this.f26650o, mediaInfo.f26650o) && AbstractC1929a.m3974e(this.f26651p, mediaInfo.f26651p) && this.f26652q == mediaInfo.f26652q && AbstractC1929a.m3974e(this.f26653r, mediaInfo.f26653r) && AbstractC1929a.m3974e(this.f26654s, mediaInfo.f26654s) && AbstractC1929a.m3974e(this.f26656u, mediaInfo.f26656u) && AbstractC1929a.m3974e(this.f26657v, mediaInfo.f26657v) && AbstractC1929a.m3974e(this.f26658w, mediaInfo.f26658w) && AbstractC1929a.m3974e(this.f26659x, mediaInfo.f26659x) && this.f26660y == mediaInfo.f26660y && AbstractC1929a.m3974e(this.f26661z, mediaInfo.f26661z) && AbstractC1929a.m3974e(this.f26644A, mediaInfo.f26644A) && AbstractC1929a.m3974e(this.f26645B, mediaInfo.f26645B) && AbstractC1929a.m3974e(this.f26646C, mediaInfo.f26646C))) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f26648m, Integer.valueOf(this.f26649n), this.f26650o, this.f26651p, Long.valueOf(this.f26652q), String.valueOf(this.f26647D), this.f26653r, this.f26654s, this.f26656u, this.f26657v, this.f26658w, this.f26659x, Long.valueOf(this.f26660y), this.f26661z, this.f26645B, this.f26646C});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        JSONObject jSONObject = this.f26647D;
        this.f26655t = jSONObject == null ? null : jSONObject.toString();
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4058S(parcel, 2, m11605b());
        AbstractC1957d.m4065Z(parcel, 3, 4);
        parcel.writeInt(this.f26649n);
        AbstractC1957d.m4058S(parcel, 4, this.f26650o);
        AbstractC1957d.m4057R(parcel, 5, this.f26651p, i8);
        AbstractC1957d.m4065Z(parcel, 6, 8);
        parcel.writeLong(this.f26652q);
        AbstractC1957d.m4061V(parcel, 7, this.f26653r);
        AbstractC1957d.m4057R(parcel, 8, this.f26654s, i8);
        AbstractC1957d.m4058S(parcel, 9, this.f26655t);
        ArrayList arrayList = this.f26656u;
        AbstractC1957d.m4061V(parcel, 10, arrayList == null ? null : Collections.unmodifiableList(arrayList));
        ArrayList arrayList2 = this.f26657v;
        AbstractC1957d.m4061V(parcel, 11, arrayList2 != null ? Collections.unmodifiableList(arrayList2) : null);
        AbstractC1957d.m4058S(parcel, 12, this.f26658w);
        AbstractC1957d.m4057R(parcel, 13, this.f26659x, i8);
        AbstractC1957d.m4065Z(parcel, 14, 8);
        parcel.writeLong(this.f26660y);
        AbstractC1957d.m4058S(parcel, 15, this.f26661z);
        AbstractC1957d.m4058S(parcel, 16, this.f26644A);
        AbstractC1957d.m4058S(parcel, 17, this.f26645B);
        AbstractC1957d.m4058S(parcel, 18, this.f26646C);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0312  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MediaInfo(JSONObject jSONObject) {
        this(jSONObject.optString("contentId"), -1, null, null, -1L, null, null, null, null, null, null, null, -1L, null, null, null, null);
        double d8;
        int i8;
        int i9;
        int i10;
        C6629P c6629p;
        String optString = jSONObject.optString("streamType", "NONE");
        if ("NONE".equals(optString)) {
            this.f26649n = 0;
        } else if ("BUFFERED".equals(optString)) {
            this.f26649n = 1;
        } else if ("LIVE".equals(optString)) {
            this.f26649n = 2;
        } else {
            this.f26649n = -1;
        }
        this.f26650o = AbstractC1929a.m3971b(jSONObject, "contentType");
        if (jSONObject.has("metadata")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("metadata");
            C0884l c0884l = new C0884l(jSONObject2.getInt("metadataType"));
            this.f26651p = c0884l;
            c0884l.m1969f(jSONObject2);
        }
        this.f26652q = -1L;
        if (this.f26649n != 2 && jSONObject.has("duration") && !jSONObject.isNull("duration")) {
            double optDouble = jSONObject.optDouble("duration", 0.0d);
            if (!Double.isNaN(optDouble) && !Double.isInfinite(optDouble) && optDouble >= 0.0d) {
                this.f26652q = (long) (optDouble * 1000.0d);
            }
        }
        int i11 = 4;
        if (jSONObject.has("tracks")) {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = jSONObject.getJSONArray("tracks");
            d8 = 0.0d;
            int i12 = 0;
            while (i12 < jSONArray.length()) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i12);
                long j8 = jSONObject3.getLong("trackId");
                String optString2 = jSONObject3.optString("type");
                if ("TEXT".equals(optString2)) {
                    i9 = 1;
                } else if ("AUDIO".equals(optString2)) {
                    i9 = 2;
                } else {
                    i9 = "VIDEO".equals(optString2) ? 3 : 0;
                }
                String m3971b = AbstractC1929a.m3971b(jSONObject3, "trackContentId");
                String m3971b2 = AbstractC1929a.m3971b(jSONObject3, "trackContentType");
                String m3971b3 = AbstractC1929a.m3971b(jSONObject3, "name");
                String m3971b4 = AbstractC1929a.m3971b(jSONObject3, "language");
                if (jSONObject3.has("subtype")) {
                    String string = jSONObject3.getString("subtype");
                    if ("SUBTITLES".equals(string)) {
                        i10 = 1;
                    } else if ("CAPTIONS".equals(string)) {
                        i10 = 2;
                    } else if ("DESCRIPTIONS".equals(string)) {
                        i10 = 3;
                    } else if ("CHAPTERS".equals(string)) {
                        i10 = 4;
                    } else {
                        i10 = "METADATA".equals(string) ? 5 : -1;
                    }
                } else {
                    i10 = 0;
                }
                if (jSONObject3.has("roles")) {
                    Object[] objArr = new Object[i11];
                    JSONArray jSONArray2 = jSONObject3.getJSONArray("roles");
                    int i13 = 0;
                    int i14 = 0;
                    while (i13 < jSONArray2.length()) {
                        String optString3 = jSONArray2.optString(i13);
                        optString3.getClass();
                        int i15 = i14 + 1;
                        int length = objArr.length;
                        if (length < i15) {
                            objArr = Arrays.copyOf(objArr, AbstractC6456k.m11118G(length, i15));
                        }
                        objArr[i14] = optString3;
                        i13++;
                        i14 = i15;
                    }
                    c6629p = AbstractC6609K.m11824l(i14, objArr);
                } else {
                    c6629p = null;
                }
                arrayList.add(new MediaTrack(j8, i9, m3971b, m3971b2, m3971b3, m3971b4, i10, c6629p, jSONObject3.optJSONObject("customData")));
                i12++;
                i11 = 4;
            }
            this.f26653r = new ArrayList(arrayList);
        } else {
            d8 = 0.0d;
            this.f26653r = null;
        }
        if (jSONObject.has("textTrackStyle")) {
            JSONObject jSONObject4 = jSONObject.getJSONObject("textTrackStyle");
            C0892t c0892t = new C0892t(1.0f, 0, 0, -1, 0, -1, 0, 0, null, -1, -1, null);
            c0892t.f3225m = (float) jSONObject4.optDouble("fontScale", 1.0d);
            c0892t.f3226n = C0892t.m1978c(jSONObject4.optString("foregroundColor"));
            c0892t.f3227o = C0892t.m1978c(jSONObject4.optString("backgroundColor"));
            if (jSONObject4.has("edgeType")) {
                String string2 = jSONObject4.getString("edgeType");
                if ("NONE".equals(string2)) {
                    c0892t.f3228p = 0;
                } else if ("OUTLINE".equals(string2)) {
                    c0892t.f3228p = 1;
                } else if ("DROP_SHADOW".equals(string2)) {
                    c0892t.f3228p = 2;
                } else if ("RAISED".equals(string2)) {
                    c0892t.f3228p = 3;
                } else if ("DEPRESSED".equals(string2)) {
                    c0892t.f3228p = 4;
                }
            }
            c0892t.f3229q = C0892t.m1978c(jSONObject4.optString("edgeColor"));
            if (jSONObject4.has("windowType")) {
                String string3 = jSONObject4.getString("windowType");
                if ("NONE".equals(string3)) {
                    c0892t.f3230r = 0;
                } else if ("NORMAL".equals(string3)) {
                    c0892t.f3230r = 1;
                } else if ("ROUNDED_CORNERS".equals(string3)) {
                    i8 = 2;
                    c0892t.f3230r = 2;
                    c0892t.f3231s = C0892t.m1978c(jSONObject4.optString("windowColor"));
                    if (c0892t.f3230r == i8) {
                        c0892t.f3232t = jSONObject4.optInt("windowRoundedCornerRadius", 0);
                    }
                    c0892t.f3233u = AbstractC1929a.m3971b(jSONObject4, "fontFamily");
                    if (jSONObject4.has("fontGenericFamily")) {
                        String string4 = jSONObject4.getString("fontGenericFamily");
                        if ("SANS_SERIF".equals(string4)) {
                            c0892t.f3234v = 0;
                        } else if ("MONOSPACED_SANS_SERIF".equals(string4)) {
                            c0892t.f3234v = 1;
                        } else if ("SERIF".equals(string4)) {
                            c0892t.f3234v = 2;
                        } else if ("MONOSPACED_SERIF".equals(string4)) {
                            c0892t.f3234v = 3;
                        } else if ("CASUAL".equals(string4)) {
                            c0892t.f3234v = 4;
                        } else if ("CURSIVE".equals(string4)) {
                            c0892t.f3234v = 5;
                        } else if ("SMALL_CAPITALS".equals(string4)) {
                            c0892t.f3234v = 6;
                        }
                    }
                    if (jSONObject4.has("fontStyle")) {
                        String string5 = jSONObject4.getString("fontStyle");
                        if ("NORMAL".equals(string5)) {
                            c0892t.f3235w = 0;
                        } else if ("BOLD".equals(string5)) {
                            c0892t.f3235w = 1;
                        } else if ("ITALIC".equals(string5)) {
                            c0892t.f3235w = 2;
                        } else if ("BOLD_ITALIC".equals(string5)) {
                            c0892t.f3235w = 3;
                        }
                    }
                    c0892t.f3237y = jSONObject4.optJSONObject("customData");
                    this.f26654s = c0892t;
                }
            }
            i8 = 2;
            c0892t.f3231s = C0892t.m1978c(jSONObject4.optString("windowColor"));
            if (c0892t.f3230r == i8) {
            }
            c0892t.f3233u = AbstractC1929a.m3971b(jSONObject4, "fontFamily");
            if (jSONObject4.has("fontGenericFamily")) {
            }
            if (jSONObject4.has("fontStyle")) {
            }
            c0892t.f3237y = jSONObject4.optJSONObject("customData");
            this.f26654s = c0892t;
        } else {
            this.f26654s = null;
        }
        m11607d(jSONObject);
        this.f26647D = jSONObject.optJSONObject("customData");
        this.f26658w = AbstractC1929a.m3971b(jSONObject, "entity");
        this.f26661z = AbstractC1929a.m3971b(jSONObject, "atvEntity");
        JSONObject optJSONObject = jSONObject.optJSONObject("vmapAdsRequest");
        this.f26659x = optJSONObject != null ? new C0893u(AbstractC1929a.m3971b(optJSONObject, "adTagUrl"), AbstractC1929a.m3971b(optJSONObject, "adsResponse")) : null;
        if (jSONObject.has("startAbsoluteTime") && !jSONObject.isNull("startAbsoluteTime")) {
            double optDouble2 = jSONObject.optDouble("startAbsoluteTime");
            if (!Double.isNaN(optDouble2) && !Double.isInfinite(optDouble2) && optDouble2 >= d8) {
                this.f26660y = (long) (optDouble2 * 1000.0d);
            }
        }
        if (jSONObject.has("contentUrl")) {
            this.f26644A = jSONObject.optString("contentUrl");
        }
        this.f26645B = AbstractC1929a.m3971b(jSONObject, "hlsSegmentFormat");
        this.f26646C = AbstractC1929a.m3971b(jSONObject, "hlsVideoSegmentFormat");
    }
}
