package p040E5;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.cast.MediaInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p083J5.AbstractC1929a;
import p083J5.C1930b;
import p085J7.AbstractC1957d;
import p092K5.AbstractC2713a;
import p134P5.AbstractC3556s;
import p142Q5.AbstractC3703a;
import p168T5.AbstractC4583a;
import p194W5.AbstractC5427e;

/* renamed from: E5.r */
/* loaded from: classes3.dex */
public final class C0890r extends AbstractC3703a {
    public static final Parcelable.Creator<C0890r> CREATOR;

    /* renamed from: A */
    public JSONObject f3198A;

    /* renamed from: B */
    public int f3199B;

    /* renamed from: D */
    public boolean f3201D;

    /* renamed from: E */
    public C0875c f3202E;

    /* renamed from: F */
    public C0894v f3203F;

    /* renamed from: G */
    public C0882j f3204G;

    /* renamed from: H */
    public C0886n f3205H;

    /* renamed from: I */
    public boolean f3206I;

    /* renamed from: m */
    public MediaInfo f3208m;

    /* renamed from: n */
    public long f3209n;

    /* renamed from: o */
    public int f3210o;

    /* renamed from: p */
    public double f3211p;

    /* renamed from: q */
    public int f3212q;

    /* renamed from: r */
    public int f3213r;

    /* renamed from: s */
    public long f3214s;

    /* renamed from: t */
    public long f3215t;

    /* renamed from: u */
    public double f3216u;

    /* renamed from: v */
    public boolean f3217v;

    /* renamed from: w */
    public long[] f3218w;

    /* renamed from: x */
    public int f3219x;

    /* renamed from: y */
    public int f3220y;

    /* renamed from: z */
    public String f3221z;

    /* renamed from: C */
    public final ArrayList f3200C = new ArrayList();

    /* renamed from: J */
    public final SparseArray f3207J = new SparseArray();

    static {
        AbstractC3556s.m6543d("MediaStatus", "The log tag cannot be null or empty.");
        TextUtils.isEmpty(null);
        CREATOR = new C0895w(15);
    }

    public C0890r(MediaInfo mediaInfo, long j8, int i8, double d8, int i9, int i10, long j9, long j10, double d9, boolean z8, long[] jArr, int i11, int i12, String str, int i13, ArrayList arrayList, boolean z9, C0875c c0875c, C0894v c0894v, C0882j c0882j, C0886n c0886n) {
        this.f3208m = mediaInfo;
        this.f3209n = j8;
        this.f3210o = i8;
        this.f3211p = d8;
        this.f3212q = i9;
        this.f3213r = i10;
        this.f3214s = j9;
        this.f3215t = j10;
        this.f3216u = d9;
        this.f3217v = z8;
        this.f3218w = jArr;
        this.f3219x = i11;
        this.f3220y = i12;
        this.f3221z = str;
        if (str != null) {
            try {
                this.f3198A = new JSONObject(this.f3221z);
            } catch (JSONException unused) {
                this.f3198A = null;
                this.f3221z = null;
            }
        } else {
            this.f3198A = null;
        }
        this.f3199B = i13;
        if (arrayList != null && !arrayList.isEmpty()) {
            m1977d(arrayList);
        }
        this.f3201D = z9;
        this.f3202E = c0875c;
        this.f3203F = c0894v;
        this.f3204G = c0882j;
        this.f3205H = c0886n;
        boolean z10 = false;
        if (c0886n != null && c0886n.f3185v) {
            z10 = true;
        }
        this.f3206I = z10;
    }

    /* renamed from: b */
    public final C0888p m1975b(int i8) {
        Integer num = (Integer) this.f3207J.get(i8);
        if (num == null) {
            return null;
        }
        return (C0888p) this.f3200C.get(num.intValue());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x022e, code lost:
    
        if (r15 != 3) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x0232, code lost:
    
        if (r2 != 2) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x0235, code lost:
    
        if (r3 == 0) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:403:0x01ad, code lost:
    
        if (r33.f3218w != null) goto L111;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0390 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0448 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x06c4  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x03bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x036e A[Catch: JSONException -> 0x037a, TryCatch #4 {JSONException -> 0x037a, blocks: (B:379:0x0348, B:381:0x036e, B:382:0x0370), top: B:378:0x0348 }] */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x006e  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m1976c(JSONObject jSONObject, int i8) {
        JSONObject jSONObject2;
        long j8;
        int i9;
        int i10;
        JSONArray jSONArray;
        long[] jArr;
        int optInt;
        int optInt2;
        int i11;
        boolean z8;
        double d8;
        JSONObject optJSONObject;
        long optLong;
        C0875c c0875c;
        C0875c c0875c2;
        JSONObject optJSONObject2;
        C0894v c0894v;
        char c6;
        int i12;
        C0894v c0894v2;
        int i13;
        int i14;
        C0882j c0882j;
        char c8;
        String str;
        String str2;
        C0885m c0885m;
        int intValue;
        ArrayList arrayList;
        int optInt3;
        long optDouble;
        ArrayList arrayList2;
        String str3;
        String str4;
        boolean optBoolean;
        C0885m c0885m2;
        int i15;
        char c9;
        JSONArray optJSONArray;
        ArrayList arrayList3;
        JSONArray optJSONArray2;
        ArrayList arrayList4;
        String str5;
        MediaInfo mediaInfo;
        boolean z9;
        int i16;
        MediaInfo mediaInfo2;
        int i17;
        JSONObject optJSONObject3 = jSONObject.optJSONObject("extendedStatus");
        if (optJSONObject3 != null) {
            try {
                ArrayList arrayList5 = new ArrayList();
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    arrayList5.add(keys.next());
                }
                jSONObject2 = new JSONObject(jSONObject, (String[]) arrayList5.toArray(new String[0]));
                Iterator<String> keys2 = optJSONObject3.keys();
                while (keys2.hasNext()) {
                    String next = keys2.next();
                    jSONObject2.put(next, optJSONObject3.get(next));
                }
                jSONObject2.remove("extendedStatus");
            } catch (JSONException unused) {
            }
            j8 = jSONObject2.getLong("mediaSessionId");
            if (j8 == this.f3209n) {
                this.f3209n = j8;
                i9 = 1;
            } else {
                i9 = 0;
            }
            if (jSONObject2.has("playerState")) {
                String string = jSONObject2.getString("playerState");
                int i18 = string.equals("IDLE") ? 1 : string.equals("PLAYING") ? 2 : string.equals("PAUSED") ? 3 : string.equals("BUFFERING") ? 4 : string.equals("LOADING") ? 5 : 0;
                if (i18 != this.f3212q) {
                    this.f3212q = i18;
                    i9 |= 2;
                }
                if (i18 == 1 && jSONObject2.has("idleReason")) {
                    String string2 = jSONObject2.getString("idleReason");
                    int i19 = string2.equals("CANCELLED") ? 2 : string2.equals("INTERRUPTED") ? 3 : string2.equals("FINISHED") ? 1 : string2.equals("ERROR") ? 4 : 0;
                    if (i19 != this.f3213r) {
                        this.f3213r = i19;
                        i9 |= 2;
                    }
                }
            }
            if (jSONObject2.has("playbackRate")) {
                double d9 = jSONObject2.getDouble("playbackRate");
                if (this.f3211p != d9) {
                    this.f3211p = d9;
                    i9 |= 2;
                }
            }
            if (jSONObject2.has("currentTime")) {
                double d10 = jSONObject2.getDouble("currentTime");
                Pattern pattern = AbstractC1929a.f6965a;
                long j9 = (long) (d10 * 1000.0d);
                if (j9 != this.f3214s) {
                    this.f3214s = j9;
                    i9 |= 2;
                }
                i9 |= 128;
            }
            if (jSONObject2.has("supportedMediaCommands")) {
                long j10 = jSONObject2.getLong("supportedMediaCommands");
                if (j10 != this.f3215t) {
                    this.f3215t = j10;
                    i9 |= 2;
                }
            }
            if (jSONObject2.has("volume") || i8 != 0) {
                i10 = 4;
            } else {
                JSONObject jSONObject3 = jSONObject2.getJSONObject("volume");
                double d11 = jSONObject3.getDouble("level");
                i10 = 4;
                if (d11 != this.f3216u) {
                    this.f3216u = d11;
                    i9 |= 2;
                }
                boolean z10 = jSONObject3.getBoolean("muted");
                if (z10 != this.f3217v) {
                    this.f3217v = z10;
                    i9 |= 2;
                }
            }
            jSONArray = !jSONObject2.has("activeTrackIds") ? jSONObject2.getJSONArray("activeTrackIds") : null;
            Pattern pattern2 = AbstractC1929a.f6965a;
            if (jSONArray != null) {
                jArr = null;
            } else {
                jArr = new long[jSONArray.length()];
                for (int i20 = 0; i20 < jSONArray.length(); i20++) {
                    jArr[i20] = jSONArray.getLong(i20);
                }
            }
            if (jArr == null) {
                long[] jArr2 = this.f3218w;
                if (jArr2 != null && jArr2.length == jArr.length) {
                    for (int i21 = 0; i21 < jArr.length; i21++) {
                        if (this.f3218w[i21] == jArr[i21]) {
                        }
                    }
                }
                this.f3218w = jArr;
                i9 |= 2;
                break;
            }
            if (jSONObject2.has("customData")) {
                this.f3198A = jSONObject2.getJSONObject("customData");
                this.f3221z = null;
                i9 |= 2;
            }
            if (jSONObject2.has("media")) {
                JSONObject jSONObject4 = jSONObject2.getJSONObject("media");
                MediaInfo mediaInfo3 = new MediaInfo(jSONObject4);
                MediaInfo mediaInfo4 = this.f3208m;
                if (mediaInfo4 == null || !mediaInfo4.equals(mediaInfo3)) {
                    this.f3208m = mediaInfo3;
                    i9 |= 2;
                }
                if (jSONObject4.has("metadata")) {
                    i9 |= i10;
                }
            }
            if (jSONObject2.has("currentItemId") && this.f3210o != (i17 = jSONObject2.getInt("currentItemId"))) {
                this.f3210o = i17;
                i9 |= 2;
            }
            optInt = jSONObject2.optInt("preloadedItemId", 0);
            if (this.f3220y != optInt) {
                this.f3220y = optInt;
                i9 |= 16;
            }
            optInt2 = jSONObject2.optInt("loadingItemId", 0);
            if (this.f3219x != optInt2) {
                this.f3219x = optInt2;
                i9 |= 2;
            }
            MediaInfo mediaInfo5 = this.f3208m;
            int i22 = mediaInfo5 != null ? -1 : mediaInfo5.f26649n;
            i11 = this.f3212q;
            int i23 = this.f3213r;
            int i24 = this.f3219x;
            if (i11 == 1) {
                if (i23 != 1) {
                    if (i23 != 2) {
                    }
                    z8 = true;
                    ArrayList arrayList6 = this.f3200C;
                    SparseArray sparseArray = this.f3207J;
                    if (z8) {
                        d8 = 1000.0d;
                        this.f3210o = 0;
                        this.f3219x = 0;
                        this.f3220y = 0;
                        if (!arrayList6.isEmpty()) {
                            i9 |= 8;
                            this.f3199B = 0;
                            arrayList6.clear();
                            sparseArray.clear();
                        }
                    } else {
                        if (jSONObject2.has("repeatMode")) {
                            Integer m8895H = AbstractC5427e.m8895H(jSONObject2.getString("repeatMode"));
                            int intValue2 = m8895H == null ? this.f3199B : m8895H.intValue();
                            if (this.f3199B != intValue2) {
                                this.f3199B = intValue2;
                                z9 = true;
                                if (jSONObject2.has("items")) {
                                    d8 = 1000.0d;
                                } else {
                                    JSONArray jSONArray2 = jSONObject2.getJSONArray("items");
                                    d8 = 1000.0d;
                                    int length = jSONArray2.length();
                                    SparseArray sparseArray2 = new SparseArray();
                                    for (int i25 = 0; i25 < length; i25++) {
                                        sparseArray2.put(i25, Integer.valueOf(jSONArray2.getJSONObject(i25).getInt("itemId")));
                                    }
                                    ArrayList arrayList7 = new ArrayList();
                                    while (i16 < length) {
                                        Integer num = (Integer) sparseArray2.get(i16);
                                        JSONObject jSONObject5 = jSONArray2.getJSONObject(i16);
                                        C0888p m1975b = m1975b(num.intValue());
                                        if (m1975b != null) {
                                            z9 |= m1975b.m1973b(jSONObject5);
                                            arrayList7.add(m1975b);
                                            i16 = i16 == ((Integer) sparseArray.get(num.intValue())).intValue() ? i16 + 1 : 0;
                                        } else if (num.intValue() != this.f3210o || (mediaInfo2 = this.f3208m) == null) {
                                            arrayList7.add(new C0888p(jSONObject5));
                                        } else {
                                            C0888p m1972a = new C0887o(mediaInfo2).m1972a();
                                            m1972a.m1973b(jSONObject5);
                                            arrayList7.add(m1972a);
                                        }
                                        z9 = true;
                                    }
                                    z9 |= !(arrayList6.size() == length);
                                    m1977d(arrayList7);
                                }
                                if (z9) {
                                    i9 |= 8;
                                }
                            }
                        }
                        z9 = false;
                        if (jSONObject2.has("items")) {
                        }
                        if (z9) {
                        }
                    }
                    int i26 = i9;
                    optJSONObject = jSONObject2.optJSONObject("breakStatus");
                    Parcelable.Creator<C0875c> creator = C0875c.CREATOR;
                    if (optJSONObject != null && optJSONObject.has("currentBreakTime") && optJSONObject.has("currentBreakClipTime")) {
                        try {
                            long j11 = optJSONObject.getLong("currentBreakTime");
                            Pattern pattern3 = AbstractC1929a.f6965a;
                            long j12 = j11 * 1000;
                            long j13 = optJSONObject.getLong("currentBreakClipTime") * 1000;
                            String m3971b = AbstractC1929a.m3971b(optJSONObject, "breakId");
                            String m3971b2 = AbstractC1929a.m3971b(optJSONObject, "breakClipId");
                            optLong = optJSONObject.optLong("whenSkippable", -1L);
                            if (optLong != -1) {
                                optLong *= 1000;
                            }
                            c0875c = new C0875c(j12, j13, optLong, m3971b, m3971b2);
                        } catch (JSONException e3) {
                            C1930b c1930b = C0875c.f3121r;
                            Log.e(c1930b.f6967a, c1930b.m3979d("Error while creating an AdBreakClipInfo from JSON", new Object[0]), e3);
                        }
                        c0875c2 = this.f3202E;
                        if ((c0875c2 == null && c0875c != null) || (c0875c2 != null && !c0875c2.equals(c0875c))) {
                            this.f3201D = c0875c == null && !(c0875c.f3124o == null && c0875c.f3125p == null);
                            this.f3202E = c0875c;
                            i26 |= 32;
                        }
                        optJSONObject2 = jSONObject2.optJSONObject("videoInfo");
                        C1930b c1930b2 = C0894v.f3240p;
                        if (optJSONObject2 != null) {
                            c0894v = null;
                        } else {
                            try {
                                String string3 = optJSONObject2.getString("hdrType");
                                int hashCode = string3.hashCode();
                                if (hashCode == 3218) {
                                    if (string3.equals("dv")) {
                                        c6 = 0;
                                        if (c6 != 0) {
                                        }
                                        c0894v = new C0894v(optJSONObject2.getInt("width"), optJSONObject2.getInt("height"), i12);
                                    }
                                    c6 = 65535;
                                    if (c6 != 0) {
                                    }
                                    c0894v = new C0894v(optJSONObject2.getInt("width"), optJSONObject2.getInt("height"), i12);
                                } else if (hashCode == 103158) {
                                    if (string3.equals("hdr")) {
                                        c6 = 2;
                                        if (c6 != 0) {
                                        }
                                        c0894v = new C0894v(optJSONObject2.getInt("width"), optJSONObject2.getInt("height"), i12);
                                    }
                                    c6 = 65535;
                                    if (c6 != 0) {
                                    }
                                    c0894v = new C0894v(optJSONObject2.getInt("width"), optJSONObject2.getInt("height"), i12);
                                } else if (hashCode != 113729) {
                                    if (hashCode == 99136405 && string3.equals("hdr10")) {
                                        c6 = 1;
                                        if (c6 != 0) {
                                            i12 = 3;
                                        } else if (c6 == 1) {
                                            i12 = 2;
                                        } else if (c6 == 2) {
                                            i12 = 4;
                                        } else if (c6 != 3) {
                                            try {
                                                c1930b2.m3977b("Unknown HDR type: %s", string3);
                                                i12 = 0;
                                            } catch (JSONException e8) {
                                                e = e8;
                                                c1930b2.m3976a(e, "Error while creating a VideoInfo instance from JSON", new Object[0]);
                                                c0894v = null;
                                                c0894v2 = this.f3203F;
                                                if (c0894v2 == null) {
                                                }
                                                this.f3203F = c0894v;
                                                i26 |= 64;
                                                if (jSONObject2.has("breakInfo")) {
                                                }
                                                if (jSONObject2.has("queueData")) {
                                                }
                                                i14 = i13;
                                                if (jSONObject2.has("liveSeekableRange")) {
                                                }
                                                return i14;
                                            }
                                        } else {
                                            i12 = 1;
                                        }
                                        c0894v = new C0894v(optJSONObject2.getInt("width"), optJSONObject2.getInt("height"), i12);
                                    }
                                    c6 = 65535;
                                    if (c6 != 0) {
                                    }
                                    c0894v = new C0894v(optJSONObject2.getInt("width"), optJSONObject2.getInt("height"), i12);
                                } else {
                                    if (string3.equals("sdr")) {
                                        c6 = 3;
                                        if (c6 != 0) {
                                        }
                                        c0894v = new C0894v(optJSONObject2.getInt("width"), optJSONObject2.getInt("height"), i12);
                                    }
                                    c6 = 65535;
                                    if (c6 != 0) {
                                    }
                                    c0894v = new C0894v(optJSONObject2.getInt("width"), optJSONObject2.getInt("height"), i12);
                                }
                            } catch (JSONException e9) {
                                e = e9;
                            }
                        }
                        c0894v2 = this.f3203F;
                        if ((c0894v2 == null && c0894v != null) || (c0894v2 != null && !c0894v2.equals(c0894v))) {
                            this.f3203F = c0894v;
                            i26 |= 64;
                        }
                        if (jSONObject2.has("breakInfo") && (mediaInfo = this.f3208m) != null) {
                            mediaInfo.m11607d(jSONObject2.getJSONObject("breakInfo"));
                            i26 |= 2;
                        }
                        if (jSONObject2.has("queueData")) {
                            i13 = i26;
                        } else {
                            JSONObject jSONObject6 = jSONObject2.getJSONObject("queueData");
                            if (jSONObject6 == null) {
                                i13 = i26;
                                optDouble = -1;
                                c0885m2 = null;
                                i15 = 0;
                                intValue = 0;
                                optInt3 = 0;
                                optBoolean = false;
                                str4 = null;
                                arrayList2 = null;
                                str3 = null;
                                str2 = null;
                            } else {
                                String m3971b3 = AbstractC1929a.m3971b(jSONObject6, "id");
                                String m3971b4 = AbstractC1929a.m3971b(jSONObject6, "entity");
                                String optString = jSONObject6.optString("queueType");
                                int i27 = 7;
                                switch (optString.hashCode()) {
                                    case -1803151310:
                                        if (optString.equals("PODCAST_SERIES")) {
                                            c8 = 4;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -1758903120:
                                        if (optString.equals("RADIO_STATION")) {
                                            c8 = 3;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -1632865838:
                                        if (optString.equals("PLAYLIST")) {
                                            c8 = 1;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -1319760993:
                                        if (optString.equals("AUDIOBOOK")) {
                                            c8 = 2;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case -1088524588:
                                        if (optString.equals("TV_SERIES")) {
                                            c8 = 5;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 62359119:
                                        if (optString.equals("ALBUM")) {
                                            c8 = 0;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 73549584:
                                        if (optString.equals("MOVIE")) {
                                            c8 = '\b';
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 393100598:
                                        if (optString.equals("VIDEO_PLAYLIST")) {
                                            c8 = 6;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    case 902303413:
                                        if (optString.equals("LIVE_TV")) {
                                            c8 = 7;
                                            break;
                                        }
                                        c8 = 65535;
                                        break;
                                    default:
                                        c8 = 65535;
                                        break;
                                }
                                switch (c8) {
                                    case 0:
                                        i27 = 1;
                                        break;
                                    case 1:
                                        i27 = 2;
                                        break;
                                    case 2:
                                        i27 = 3;
                                        break;
                                    case 3:
                                        i27 = 4;
                                        break;
                                    case 4:
                                        i27 = 5;
                                        break;
                                    case 5:
                                        i27 = 6;
                                        break;
                                    case 6:
                                        break;
                                    case 7:
                                        i27 = 8;
                                        break;
                                    case '\b':
                                        i27 = 9;
                                        break;
                                    default:
                                        i27 = 0;
                                        break;
                                }
                                String m3971b5 = AbstractC1929a.m3971b(jSONObject6, "name");
                                JSONObject optJSONObject4 = jSONObject6.has("containerMetadata") ? jSONObject6.optJSONObject("containerMetadata") : null;
                                if (optJSONObject4 != null) {
                                    String optString2 = optJSONObject4.optString("containerType", "");
                                    int hashCode2 = optString2.hashCode();
                                    if (hashCode2 != 6924225) {
                                        if (hashCode2 == 828666841 && optString2.equals("GENERIC_CONTAINER")) {
                                            c9 = 0;
                                            int i28 = (c9 == 0 && c9 == 1) ? 1 : 0;
                                            String m3971b6 = AbstractC1929a.m3971b(optJSONObject4, "title");
                                            optJSONArray = optJSONObject4.optJSONArray("sections");
                                            if (optJSONArray == null) {
                                                arrayList3 = new ArrayList();
                                                i13 = i26;
                                                int i29 = 0;
                                                while (i29 < optJSONArray.length()) {
                                                    JSONObject optJSONObject5 = optJSONArray.optJSONObject(i29);
                                                    int i30 = i29;
                                                    if (optJSONObject5 != null) {
                                                        str5 = m3971b3;
                                                        C0884l c0884l = new C0884l(0);
                                                        c0884l.m1969f(optJSONObject5);
                                                        arrayList3.add(c0884l);
                                                    } else {
                                                        str5 = m3971b3;
                                                    }
                                                    i29 = i30 + 1;
                                                    m3971b3 = str5;
                                                }
                                            } else {
                                                i13 = i26;
                                                arrayList3 = null;
                                            }
                                            str = m3971b3;
                                            optJSONArray2 = optJSONObject4.optJSONArray("containerImages");
                                            if (optJSONArray2 == null) {
                                                arrayList4 = new ArrayList();
                                                AbstractC2713a.m4913c(arrayList4, optJSONArray2);
                                            } else {
                                                arrayList4 = null;
                                            }
                                            str2 = m3971b4;
                                            double optDouble2 = optJSONObject4.optDouble("containerDuration", 0.0d);
                                            c0885m = new C0885m();
                                            c0885m.f3171m = i28;
                                            c0885m.f3172n = m3971b6;
                                            c0885m.f3173o = arrayList3;
                                            c0885m.f3174p = arrayList4;
                                            c0885m.f3175q = optDouble2;
                                        }
                                        c9 = 65535;
                                        if (c9 == 0) {
                                        }
                                        String m3971b62 = AbstractC1929a.m3971b(optJSONObject4, "title");
                                        optJSONArray = optJSONObject4.optJSONArray("sections");
                                        if (optJSONArray == null) {
                                        }
                                        str = m3971b3;
                                        optJSONArray2 = optJSONObject4.optJSONArray("containerImages");
                                        if (optJSONArray2 == null) {
                                        }
                                        str2 = m3971b4;
                                        double optDouble22 = optJSONObject4.optDouble("containerDuration", 0.0d);
                                        c0885m = new C0885m();
                                        c0885m.f3171m = i28;
                                        c0885m.f3172n = m3971b62;
                                        c0885m.f3173o = arrayList3;
                                        c0885m.f3174p = arrayList4;
                                        c0885m.f3175q = optDouble22;
                                    } else {
                                        if (optString2.equals("AUDIOBOOK_CONTAINER")) {
                                            c9 = 1;
                                            if (c9 == 0) {
                                            }
                                            String m3971b622 = AbstractC1929a.m3971b(optJSONObject4, "title");
                                            optJSONArray = optJSONObject4.optJSONArray("sections");
                                            if (optJSONArray == null) {
                                            }
                                            str = m3971b3;
                                            optJSONArray2 = optJSONObject4.optJSONArray("containerImages");
                                            if (optJSONArray2 == null) {
                                            }
                                            str2 = m3971b4;
                                            double optDouble222 = optJSONObject4.optDouble("containerDuration", 0.0d);
                                            c0885m = new C0885m();
                                            c0885m.f3171m = i28;
                                            c0885m.f3172n = m3971b622;
                                            c0885m.f3173o = arrayList3;
                                            c0885m.f3174p = arrayList4;
                                            c0885m.f3175q = optDouble222;
                                        }
                                        c9 = 65535;
                                        if (c9 == 0) {
                                        }
                                        String m3971b6222 = AbstractC1929a.m3971b(optJSONObject4, "title");
                                        optJSONArray = optJSONObject4.optJSONArray("sections");
                                        if (optJSONArray == null) {
                                        }
                                        str = m3971b3;
                                        optJSONArray2 = optJSONObject4.optJSONArray("containerImages");
                                        if (optJSONArray2 == null) {
                                        }
                                        str2 = m3971b4;
                                        double optDouble2222 = optJSONObject4.optDouble("containerDuration", 0.0d);
                                        c0885m = new C0885m();
                                        c0885m.f3171m = i28;
                                        c0885m.f3172n = m3971b6222;
                                        c0885m.f3173o = arrayList3;
                                        c0885m.f3174p = arrayList4;
                                        c0885m.f3175q = optDouble2222;
                                    }
                                } else {
                                    i13 = i26;
                                    str = m3971b3;
                                    str2 = m3971b4;
                                    c0885m = null;
                                }
                                Integer m8895H2 = AbstractC5427e.m8895H(jSONObject6.optString("repeatMode"));
                                intValue = m8895H2 != null ? m8895H2.intValue() : 0;
                                JSONArray optJSONArray3 = jSONObject6.optJSONArray("items");
                                if (optJSONArray3 != null) {
                                    arrayList = new ArrayList();
                                    for (int i31 = 0; i31 < optJSONArray3.length(); i31++) {
                                        JSONObject optJSONObject6 = optJSONArray3.optJSONObject(i31);
                                        if (optJSONObject6 != null) {
                                            try {
                                                arrayList.add(new C0888p(optJSONObject6));
                                            } catch (JSONException unused2) {
                                            }
                                        }
                                    }
                                } else {
                                    arrayList = null;
                                }
                                optInt3 = jSONObject6.optInt("startIndex", 0);
                                optDouble = jSONObject6.has("startTime") ? (long) (jSONObject6.optDouble("startTime", -1L) * d8) : -1L;
                                arrayList2 = arrayList;
                                str3 = m3971b5;
                                str4 = str;
                                optBoolean = jSONObject6.optBoolean("shuffle");
                                c0885m2 = c0885m;
                                i15 = i27;
                            }
                            C0886n c0886n = new C0886n();
                            c0886n.f3176m = str4;
                            c0886n.f3177n = str2;
                            c0886n.f3178o = i15;
                            c0886n.f3179p = str3;
                            c0886n.f3180q = c0885m2;
                            c0886n.f3181r = intValue;
                            c0886n.f3182s = arrayList2;
                            c0886n.f3183t = optInt3;
                            c0886n.f3184u = optDouble;
                            c0886n.f3185v = optBoolean;
                            this.f3205H = c0886n;
                            if (this.f3206I != optBoolean) {
                                this.f3206I = optBoolean;
                                i14 = i13 | 8;
                                if (jSONObject2.has("liveSeekableRange")) {
                                    i14 |= 2;
                                    JSONObject optJSONObject7 = jSONObject2.optJSONObject("liveSeekableRange");
                                    Parcelable.Creator<C0882j> creator2 = C0882j.CREATOR;
                                    if (optJSONObject7 != null && optJSONObject7.has("start") && optJSONObject7.has("end")) {
                                        try {
                                            double d12 = optJSONObject7.getDouble("start");
                                            Pattern pattern4 = AbstractC1929a.f6965a;
                                            c0882j = new C0882j((long) (d12 * d8), (long) (optJSONObject7.getDouble("end") * d8), optJSONObject7.optBoolean("isMovingWindow"), optJSONObject7.optBoolean("isLiveDone"));
                                        } catch (JSONException unused3) {
                                            C1930b c1930b3 = C0882j.f3147q;
                                            Log.e(c1930b3.f6967a, c1930b3.m3979d("Ignoring Malformed MediaLiveSeekableRange: ".concat(optJSONObject7.toString()), new Object[0]));
                                        }
                                        this.f3204G = c0882j;
                                    }
                                    c0882j = null;
                                    this.f3204G = c0882j;
                                } else {
                                    if (this.f3204G != null) {
                                        i14 |= 2;
                                    }
                                    this.f3204G = null;
                                }
                                return i14;
                            }
                        }
                        i14 = i13;
                        if (jSONObject2.has("liveSeekableRange")) {
                        }
                        return i14;
                    }
                    c0875c = null;
                    c0875c2 = this.f3202E;
                    if (c0875c2 == null) {
                        this.f3201D = c0875c == null && !(c0875c.f3124o == null && c0875c.f3125p == null);
                        this.f3202E = c0875c;
                        i26 |= 32;
                        optJSONObject2 = jSONObject2.optJSONObject("videoInfo");
                        C1930b c1930b22 = C0894v.f3240p;
                        if (optJSONObject2 != null) {
                        }
                        c0894v2 = this.f3203F;
                        if (c0894v2 == null) {
                            this.f3203F = c0894v;
                            i26 |= 64;
                            if (jSONObject2.has("breakInfo")) {
                                mediaInfo.m11607d(jSONObject2.getJSONObject("breakInfo"));
                                i26 |= 2;
                            }
                            if (jSONObject2.has("queueData")) {
                            }
                            i14 = i13;
                            if (jSONObject2.has("liveSeekableRange")) {
                            }
                            return i14;
                        }
                        this.f3203F = c0894v;
                        i26 |= 64;
                        if (jSONObject2.has("breakInfo")) {
                        }
                        if (jSONObject2.has("queueData")) {
                        }
                        i14 = i13;
                        if (jSONObject2.has("liveSeekableRange")) {
                        }
                        return i14;
                    }
                    this.f3201D = c0875c == null && !(c0875c.f3124o == null && c0875c.f3125p == null);
                    this.f3202E = c0875c;
                    i26 |= 32;
                    optJSONObject2 = jSONObject2.optJSONObject("videoInfo");
                    C1930b c1930b222 = C0894v.f3240p;
                    if (optJSONObject2 != null) {
                    }
                    c0894v2 = this.f3203F;
                    if (c0894v2 == null) {
                    }
                    this.f3203F = c0894v;
                    i26 |= 64;
                    if (jSONObject2.has("breakInfo")) {
                    }
                    if (jSONObject2.has("queueData")) {
                    }
                    i14 = i13;
                    if (jSONObject2.has("liveSeekableRange")) {
                    }
                    return i14;
                }
            }
            z8 = false;
            ArrayList arrayList62 = this.f3200C;
            SparseArray sparseArray3 = this.f3207J;
            if (z8) {
            }
            int i262 = i9;
            optJSONObject = jSONObject2.optJSONObject("breakStatus");
            Parcelable.Creator<C0875c> creator3 = C0875c.CREATOR;
            if (optJSONObject != null) {
                long j112 = optJSONObject.getLong("currentBreakTime");
                Pattern pattern32 = AbstractC1929a.f6965a;
                long j122 = j112 * 1000;
                long j132 = optJSONObject.getLong("currentBreakClipTime") * 1000;
                String m3971b7 = AbstractC1929a.m3971b(optJSONObject, "breakId");
                String m3971b22 = AbstractC1929a.m3971b(optJSONObject, "breakClipId");
                optLong = optJSONObject.optLong("whenSkippable", -1L);
                if (optLong != -1) {
                }
                c0875c = new C0875c(j122, j132, optLong, m3971b7, m3971b22);
                c0875c2 = this.f3202E;
                if (c0875c2 == null) {
                }
                this.f3201D = c0875c == null && !(c0875c.f3124o == null && c0875c.f3125p == null);
                this.f3202E = c0875c;
                i262 |= 32;
                optJSONObject2 = jSONObject2.optJSONObject("videoInfo");
                C1930b c1930b2222 = C0894v.f3240p;
                if (optJSONObject2 != null) {
                }
                c0894v2 = this.f3203F;
                if (c0894v2 == null) {
                }
                this.f3203F = c0894v;
                i262 |= 64;
                if (jSONObject2.has("breakInfo")) {
                }
                if (jSONObject2.has("queueData")) {
                }
                i14 = i13;
                if (jSONObject2.has("liveSeekableRange")) {
                }
                return i14;
            }
            c0875c = null;
            c0875c2 = this.f3202E;
            if (c0875c2 == null) {
            }
            this.f3201D = c0875c == null && !(c0875c.f3124o == null && c0875c.f3125p == null);
            this.f3202E = c0875c;
            i262 |= 32;
            optJSONObject2 = jSONObject2.optJSONObject("videoInfo");
            C1930b c1930b22222 = C0894v.f3240p;
            if (optJSONObject2 != null) {
            }
            c0894v2 = this.f3203F;
            if (c0894v2 == null) {
            }
            this.f3203F = c0894v;
            i262 |= 64;
            if (jSONObject2.has("breakInfo")) {
            }
            if (jSONObject2.has("queueData")) {
            }
            i14 = i13;
            if (jSONObject2.has("liveSeekableRange")) {
            }
            return i14;
        }
        jSONObject2 = jSONObject;
        j8 = jSONObject2.getLong("mediaSessionId");
        if (j8 == this.f3209n) {
        }
        if (jSONObject2.has("playerState")) {
        }
        if (jSONObject2.has("playbackRate")) {
        }
        if (jSONObject2.has("currentTime")) {
        }
        if (jSONObject2.has("supportedMediaCommands")) {
        }
        if (jSONObject2.has("volume")) {
        }
        i10 = 4;
        if (!jSONObject2.has("activeTrackIds")) {
        }
        Pattern pattern22 = AbstractC1929a.f6965a;
        if (jSONArray != null) {
        }
        if (jArr == null) {
        }
        if (jSONObject2.has("customData")) {
        }
        if (jSONObject2.has("media")) {
        }
        if (jSONObject2.has("currentItemId")) {
            this.f3210o = i17;
            i9 |= 2;
        }
        optInt = jSONObject2.optInt("preloadedItemId", 0);
        if (this.f3220y != optInt) {
        }
        optInt2 = jSONObject2.optInt("loadingItemId", 0);
        if (this.f3219x != optInt2) {
        }
        MediaInfo mediaInfo52 = this.f3208m;
        if (mediaInfo52 != null) {
        }
        i11 = this.f3212q;
        int i232 = this.f3213r;
        int i242 = this.f3219x;
        if (i11 == 1) {
        }
        z8 = false;
        ArrayList arrayList622 = this.f3200C;
        SparseArray sparseArray32 = this.f3207J;
        if (z8) {
        }
        int i2622 = i9;
        optJSONObject = jSONObject2.optJSONObject("breakStatus");
        Parcelable.Creator<C0875c> creator32 = C0875c.CREATOR;
        if (optJSONObject != null) {
        }
        c0875c = null;
        c0875c2 = this.f3202E;
        if (c0875c2 == null) {
        }
        this.f3201D = c0875c == null && !(c0875c.f3124o == null && c0875c.f3125p == null);
        this.f3202E = c0875c;
        i2622 |= 32;
        optJSONObject2 = jSONObject2.optJSONObject("videoInfo");
        C1930b c1930b222222 = C0894v.f3240p;
        if (optJSONObject2 != null) {
        }
        c0894v2 = this.f3203F;
        if (c0894v2 == null) {
        }
        this.f3203F = c0894v;
        i2622 |= 64;
        if (jSONObject2.has("breakInfo")) {
        }
        if (jSONObject2.has("queueData")) {
        }
        i14 = i13;
        if (jSONObject2.has("liveSeekableRange")) {
        }
        return i14;
    }

    /* renamed from: d */
    public final void m1977d(ArrayList arrayList) {
        ArrayList arrayList2 = this.f3200C;
        arrayList2.clear();
        SparseArray sparseArray = this.f3207J;
        sparseArray.clear();
        if (arrayList != null) {
            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                C0888p c0888p = (C0888p) arrayList.get(i8);
                arrayList2.add(c0888p);
                sparseArray.put(c0888p.f3188n, Integer.valueOf(i8));
            }
        }
    }

    public final boolean equals(Object obj) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (this != obj) {
            if (obj instanceof C0890r) {
                C0890r c0890r = (C0890r) obj;
                if ((this.f3198A == null) == (c0890r.f3198A == null) && this.f3209n == c0890r.f3209n && this.f3210o == c0890r.f3210o && this.f3211p == c0890r.f3211p && this.f3212q == c0890r.f3212q && this.f3213r == c0890r.f3213r && this.f3214s == c0890r.f3214s && this.f3216u == c0890r.f3216u && this.f3217v == c0890r.f3217v && this.f3219x == c0890r.f3219x && this.f3220y == c0890r.f3220y && this.f3199B == c0890r.f3199B && Arrays.equals(this.f3218w, c0890r.f3218w) && AbstractC1929a.m3974e(Long.valueOf(this.f3215t), Long.valueOf(c0890r.f3215t)) && AbstractC1929a.m3974e(this.f3200C, c0890r.f3200C) && AbstractC1929a.m3974e(this.f3208m, c0890r.f3208m) && (((jSONObject = this.f3198A) == null || (jSONObject2 = c0890r.f3198A) == null || AbstractC4583a.m7620a(jSONObject, jSONObject2)) && this.f3201D == c0890r.f3201D && AbstractC1929a.m3974e(this.f3202E, c0890r.f3202E) && AbstractC1929a.m3974e(this.f3203F, c0890r.f3203F) && AbstractC1929a.m3974e(this.f3204G, c0890r.f3204G) && AbstractC3556s.m6547h(this.f3205H, c0890r.f3205H) && this.f3206I == c0890r.f3206I)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3208m, Long.valueOf(this.f3209n), Integer.valueOf(this.f3210o), Double.valueOf(this.f3211p), Integer.valueOf(this.f3212q), Integer.valueOf(this.f3213r), Long.valueOf(this.f3214s), Long.valueOf(this.f3215t), Double.valueOf(this.f3216u), Boolean.valueOf(this.f3217v), Integer.valueOf(Arrays.hashCode(this.f3218w)), Integer.valueOf(this.f3219x), Integer.valueOf(this.f3220y), String.valueOf(this.f3198A), Integer.valueOf(this.f3199B), this.f3200C, Boolean.valueOf(this.f3201D), this.f3202E, this.f3203F, this.f3204G, this.f3205H});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        JSONObject jSONObject = this.f3198A;
        this.f3221z = jSONObject == null ? null : jSONObject.toString();
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4057R(parcel, 2, this.f3208m, i8);
        long j8 = this.f3209n;
        AbstractC1957d.m4065Z(parcel, 3, 8);
        parcel.writeLong(j8);
        int i9 = this.f3210o;
        AbstractC1957d.m4065Z(parcel, 4, 4);
        parcel.writeInt(i9);
        double d8 = this.f3211p;
        AbstractC1957d.m4065Z(parcel, 5, 8);
        parcel.writeDouble(d8);
        int i10 = this.f3212q;
        AbstractC1957d.m4065Z(parcel, 6, 4);
        parcel.writeInt(i10);
        int i11 = this.f3213r;
        AbstractC1957d.m4065Z(parcel, 7, 4);
        parcel.writeInt(i11);
        long j9 = this.f3214s;
        AbstractC1957d.m4065Z(parcel, 8, 8);
        parcel.writeLong(j9);
        long j10 = this.f3215t;
        AbstractC1957d.m4065Z(parcel, 9, 8);
        parcel.writeLong(j10);
        double d9 = this.f3216u;
        AbstractC1957d.m4065Z(parcel, 10, 8);
        parcel.writeDouble(d9);
        boolean z8 = this.f3217v;
        AbstractC1957d.m4065Z(parcel, 11, 4);
        parcel.writeInt(z8 ? 1 : 0);
        AbstractC1957d.m4056Q(parcel, 12, this.f3218w);
        int i12 = this.f3219x;
        AbstractC1957d.m4065Z(parcel, 13, 4);
        parcel.writeInt(i12);
        int i13 = this.f3220y;
        AbstractC1957d.m4065Z(parcel, 14, 4);
        parcel.writeInt(i13);
        AbstractC1957d.m4058S(parcel, 15, this.f3221z);
        int i14 = this.f3199B;
        AbstractC1957d.m4065Z(parcel, 16, 4);
        parcel.writeInt(i14);
        AbstractC1957d.m4061V(parcel, 17, this.f3200C);
        boolean z9 = this.f3201D;
        AbstractC1957d.m4065Z(parcel, 18, 4);
        parcel.writeInt(z9 ? 1 : 0);
        AbstractC1957d.m4057R(parcel, 19, this.f3202E, i8);
        AbstractC1957d.m4057R(parcel, 20, this.f3203F, i8);
        AbstractC1957d.m4057R(parcel, 21, this.f3204G, i8);
        AbstractC1957d.m4057R(parcel, 22, this.f3205H, i8);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}
