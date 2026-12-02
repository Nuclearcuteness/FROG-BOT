package p040E5;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p083J5.AbstractC1929a;
import p085J7.AbstractC1957d;
import p134P5.AbstractC3556s;
import p142Q5.AbstractC3703a;
import p194W5.AbstractC5427e;

/* renamed from: E5.n */
/* loaded from: classes3.dex */
public final class C0886n extends AbstractC3703a {
    public static final Parcelable.Creator<C0886n> CREATOR = new C0895w(13);

    /* renamed from: m */
    public String f3176m;

    /* renamed from: n */
    public String f3177n;

    /* renamed from: o */
    public int f3178o;

    /* renamed from: p */
    public String f3179p;

    /* renamed from: q */
    public C0885m f3180q;

    /* renamed from: r */
    public int f3181r;

    /* renamed from: s */
    public ArrayList f3182s;

    /* renamed from: t */
    public int f3183t;

    /* renamed from: u */
    public long f3184u;

    /* renamed from: v */
    public boolean f3185v;

    /* renamed from: b */
    public final JSONObject m1971b() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.f3176m)) {
                jSONObject.put("id", this.f3176m);
            }
            if (!TextUtils.isEmpty(this.f3177n)) {
                jSONObject.put("entity", this.f3177n);
            }
            switch (this.f3178o) {
                case 1:
                    jSONObject.put("queueType", "ALBUM");
                    break;
                case 2:
                    jSONObject.put("queueType", "PLAYLIST");
                    break;
                case 3:
                    jSONObject.put("queueType", "AUDIOBOOK");
                    break;
                case 4:
                    jSONObject.put("queueType", "RADIO_STATION");
                    break;
                case 5:
                    jSONObject.put("queueType", "PODCAST_SERIES");
                    break;
                case 6:
                    jSONObject.put("queueType", "TV_SERIES");
                    break;
                case 7:
                    jSONObject.put("queueType", "VIDEO_PLAYLIST");
                    break;
                case 8:
                    jSONObject.put("queueType", "LIVE_TV");
                    break;
                case 9:
                    jSONObject.put("queueType", "MOVIE");
                    break;
            }
            if (!TextUtils.isEmpty(this.f3179p)) {
                jSONObject.put("name", this.f3179p);
            }
            C0885m c0885m = this.f3180q;
            if (c0885m != null) {
                jSONObject.put("containerMetadata", c0885m.m1970b());
            }
            String m8919c0 = AbstractC5427e.m8919c0(Integer.valueOf(this.f3181r));
            if (m8919c0 != null) {
                jSONObject.put("repeatMode", m8919c0);
            }
            ArrayList arrayList = this.f3182s;
            if (arrayList != null && !arrayList.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                ArrayList arrayList2 = this.f3182s;
                int size = arrayList2.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList2.get(i8);
                    i8++;
                    jSONArray.put(((C0888p) obj).m1974c());
                }
                jSONObject.put("items", jSONArray);
            }
            jSONObject.put("startIndex", this.f3183t);
            long j8 = this.f3184u;
            if (j8 != -1) {
                Pattern pattern = AbstractC1929a.f6965a;
                jSONObject.put("startTime", j8 / 1000.0d);
            }
            jSONObject.put("shuffle", this.f3185v);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0886n)) {
            return false;
        }
        C0886n c0886n = (C0886n) obj;
        return TextUtils.equals(this.f3176m, c0886n.f3176m) && TextUtils.equals(this.f3177n, c0886n.f3177n) && this.f3178o == c0886n.f3178o && TextUtils.equals(this.f3179p, c0886n.f3179p) && AbstractC3556s.m6547h(this.f3180q, c0886n.f3180q) && this.f3181r == c0886n.f3181r && AbstractC3556s.m6547h(this.f3182s, c0886n.f3182s) && this.f3183t == c0886n.f3183t && this.f3184u == c0886n.f3184u && this.f3185v == c0886n.f3185v;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3176m, this.f3177n, Integer.valueOf(this.f3178o), this.f3179p, this.f3180q, Integer.valueOf(this.f3181r), this.f3182s, Integer.valueOf(this.f3183t), Long.valueOf(this.f3184u), Boolean.valueOf(this.f3185v)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4058S(parcel, 2, this.f3176m);
        AbstractC1957d.m4058S(parcel, 3, this.f3177n);
        int i9 = this.f3178o;
        AbstractC1957d.m4065Z(parcel, 4, 4);
        parcel.writeInt(i9);
        AbstractC1957d.m4058S(parcel, 5, this.f3179p);
        AbstractC1957d.m4057R(parcel, 6, this.f3180q, i8);
        int i10 = this.f3181r;
        AbstractC1957d.m4065Z(parcel, 7, 4);
        parcel.writeInt(i10);
        ArrayList arrayList = this.f3182s;
        AbstractC1957d.m4061V(parcel, 8, arrayList == null ? null : Collections.unmodifiableList(arrayList));
        int i11 = this.f3183t;
        AbstractC1957d.m4065Z(parcel, 9, 4);
        parcel.writeInt(i11);
        long j8 = this.f3184u;
        AbstractC1957d.m4065Z(parcel, 10, 8);
        parcel.writeLong(j8);
        boolean z8 = this.f3185v;
        AbstractC1957d.m4065Z(parcel, 11, 4);
        parcel.writeInt(z8 ? 1 : 0);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}
