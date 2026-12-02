package p058G5;

import org.json.JSONException;
import org.json.JSONObject;
import p083J5.C1939k;
import p083J5.C1940l;
import p083J5.InterfaceC1941m;
import p134P5.AbstractC3556s;

/* renamed from: G5.q */
/* loaded from: classes3.dex */
public final class C1314q extends AbstractC1317t {

    /* renamed from: A */
    public final /* synthetic */ double f4540A;

    /* renamed from: B */
    public final /* synthetic */ C1305h f4541B;

    /* renamed from: z */
    public final /* synthetic */ int f4542z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1314q(C1305h c1305h, double d8, int i8) {
        super(c1305h, false);
        this.f4542z = i8;
        this.f4541B = c1305h;
        this.f4540A = d8;
    }

    @Override // p058G5.AbstractC1317t
    /* renamed from: b0 */
    public final void mo2777b0() {
        switch (this.f4542z) {
            case 0:
                C1940l c1940l = this.f4541B.f4509c;
                InterfaceC1941m m2780c0 = m2780c0();
                c1940l.getClass();
                double d8 = this.f4540A;
                if (Double.isInfinite(d8) || Double.isNaN(d8)) {
                    throw new IllegalArgumentException("Volume cannot be " + d8);
                }
                JSONObject jSONObject = new JSONObject();
                long m4014n = c1940l.m4014n();
                try {
                    jSONObject.put("requestId", m4014n);
                    jSONObject.put("type", "SET_VOLUME");
                    jSONObject.put("mediaSessionId", c1940l.m3985B());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("level", d8);
                    jSONObject.put("volume", jSONObject2);
                } catch (JSONException unused) {
                }
                c1940l.m4015o(m4014n, jSONObject.toString());
                c1940l.f6990o.m3995a(m4014n, m2780c0);
                return;
            default:
                C1940l c1940l2 = this.f4541B.f4509c;
                InterfaceC1941m m2780c02 = m2780c0();
                double d9 = this.f4540A;
                if (c1940l2.f6981f == null) {
                    throw new C1939k();
                }
                JSONObject jSONObject3 = new JSONObject();
                long m4014n2 = c1940l2.m4014n();
                try {
                    jSONObject3.put("requestId", m4014n2);
                    jSONObject3.put("type", "SET_PLAYBACK_RATE");
                    jSONObject3.put("playbackRate", d9);
                    AbstractC3556s.m6545f(c1940l2.f6981f, "mediaStatus should not be null");
                    jSONObject3.put("mediaSessionId", c1940l2.f6981f.f3209n);
                } catch (JSONException unused2) {
                }
                c1940l2.m4015o(m4014n2, jSONObject3.toString());
                c1940l2.f7001z.m3995a(m4014n2, m2780c02);
                return;
        }
    }
}
