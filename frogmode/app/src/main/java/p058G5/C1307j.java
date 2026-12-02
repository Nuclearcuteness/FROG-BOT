package p058G5;

import android.util.Log;
import com.google.android.gms.cast.MediaInfo;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p040E5.C0883k;
import p040E5.C0886n;
import p040E5.C0889q;
import p083J5.AbstractC1929a;
import p083J5.C1930b;
import p083J5.C1940l;
import p083J5.InterfaceC1941m;
import p095L.C2770w;

/* renamed from: G5.j */
/* loaded from: classes3.dex */
public final class C1307j extends AbstractC1317t {

    /* renamed from: A */
    public final /* synthetic */ C1305h f4520A;

    /* renamed from: B */
    public final /* synthetic */ Object f4521B;

    /* renamed from: z */
    public final /* synthetic */ int f4522z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1307j(C1305h c1305h, Object obj, int i8) {
        super(c1305h, false);
        this.f4522z = i8;
        this.f4520A = c1305h;
        this.f4521B = obj;
    }

    @Override // p058G5.AbstractC1317t
    /* renamed from: b0 */
    public final void mo2777b0() {
        JSONObject jSONObject;
        Object obj = this.f4521B;
        C1305h c1305h = this.f4520A;
        boolean z8 = false;
        switch (this.f4522z) {
            case 0:
                InterfaceC1941m m2780c0 = m2780c0();
                C1940l c1940l = c1305h.f4509c;
                c1940l.getClass();
                long[] jArr = (long[]) obj;
                JSONObject jSONObject2 = new JSONObject();
                long m4014n = c1940l.m4014n();
                try {
                    jSONObject2.put("requestId", m4014n);
                    jSONObject2.put("type", "EDIT_TRACKS_INFO");
                    jSONObject2.put("mediaSessionId", c1940l.m3985B());
                    JSONArray jSONArray = new JSONArray();
                    for (int i8 = 0; i8 < jArr.length; i8++) {
                        jSONArray.put(i8, jArr[i8]);
                    }
                    jSONObject2.put("activeTrackIds", jSONArray);
                } catch (JSONException unused) {
                }
                c1940l.m4015o(m4014n, jSONObject2.toString());
                c1940l.f6993r.m3995a(m4014n, m2780c0);
                return;
            case 1:
                InterfaceC1941m m2780c02 = m2780c0();
                C1940l c1940l2 = c1305h.f4509c;
                c1940l2.getClass();
                C0883k c0883k = (C0883k) obj;
                MediaInfo mediaInfo = c0883k.f3153m;
                C0886n c0886n = c0883k.f3154n;
                if (mediaInfo == null && c0886n == null) {
                    throw new IllegalArgumentException("MediaInfo and MediaQueueData should not be both null");
                }
                JSONObject jSONObject3 = new JSONObject();
                try {
                    MediaInfo mediaInfo2 = c0883k.f3153m;
                    if (mediaInfo2 != null) {
                        jSONObject3.put("media", mediaInfo2.m11606c());
                    }
                    if (c0886n != null) {
                        jSONObject3.put("queueData", c0886n.m1971b());
                    }
                    jSONObject3.putOpt("autoplay", c0883k.f3155o);
                    long j8 = c0883k.f3156p;
                    if (j8 != -1) {
                        Pattern pattern = AbstractC1929a.f6965a;
                        jSONObject3.put("currentTime", j8 / 1000.0d);
                    }
                    jSONObject3.put("playbackRate", c0883k.f3157q);
                    jSONObject3.putOpt("credentials", c0883k.f3161u);
                    jSONObject3.putOpt("credentialsType", c0883k.f3162v);
                    jSONObject3.putOpt("atvCredentials", c0883k.f3163w);
                    jSONObject3.putOpt("atvCredentialsType", c0883k.f3164x);
                    long[] jArr2 = c0883k.f3158r;
                    if (jArr2 != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (int i9 = 0; i9 < jArr2.length; i9++) {
                            jSONArray2.put(i9, jArr2[i9]);
                        }
                        jSONObject3.put("activeTrackIds", jSONArray2);
                    }
                    jSONObject3.putOpt("customData", c0883k.f3160t);
                    jSONObject3.put("requestId", c0883k.f3165y);
                    jSONObject = jSONObject3;
                } catch (JSONException e3) {
                    Object[] objArr = {e3};
                    C1930b c1930b = C0883k.f3152z;
                    Log.e(c1930b.f6967a, c1930b.m3979d("Error transforming MediaLoadRequestData into JSONObject", objArr));
                    jSONObject = new JSONObject();
                }
                long m4014n2 = c1940l2.m4014n();
                try {
                    jSONObject.put("requestId", m4014n2);
                    jSONObject.put("type", "LOAD");
                } catch (JSONException unused2) {
                }
                c1940l2.m4015o(m4014n2, jSONObject.toString());
                c1940l2.f6985j.m3995a(m4014n2, m2780c02);
                return;
            default:
                C1940l c1940l3 = c1305h.f4509c;
                InterfaceC1941m m2780c03 = m2780c0();
                c1940l3.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long m4014n3 = c1940l3.m4014n();
                long j9 = ((C0889q) obj).f3197a;
                try {
                    jSONObject4.put("requestId", m4014n3);
                    jSONObject4.put("type", "SEEK");
                    jSONObject4.put("mediaSessionId", c1940l3.m3985B());
                    Pattern pattern2 = AbstractC1929a.f6965a;
                    jSONObject4.put("currentTime", j9 / 1000.0d);
                } catch (JSONException unused3) {
                }
                c1940l3.m4015o(m4014n3, jSONObject4.toString());
                c1940l3.f6982g = Long.valueOf(j9);
                c1940l3.f6989n.m3995a(m4014n3, new C2770w(c1940l3, z8 ? 1 : 0, m2780c03, 13));
                return;
        }
    }
}
