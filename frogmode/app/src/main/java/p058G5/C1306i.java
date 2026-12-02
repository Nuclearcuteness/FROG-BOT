package p058G5;

import org.json.JSONException;
import org.json.JSONObject;
import p040E5.C0890r;
import p083J5.C1940l;
import p083J5.InterfaceC1941m;

/* renamed from: G5.i */
/* loaded from: classes3.dex */
public final class C1306i extends AbstractC1317t {

    /* renamed from: A */
    public final /* synthetic */ C1305h f4518A;

    /* renamed from: z */
    public final /* synthetic */ int f4519z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1306i(C1305h c1305h, int i8) {
        super(c1305h, false);
        this.f4519z = i8;
        this.f4518A = c1305h;
    }

    @Override // p058G5.AbstractC1317t
    /* renamed from: b0 */
    public final void mo2777b0() {
        switch (this.f4519z) {
            case 0:
                C1940l c1940l = this.f4518A.f4509c;
                InterfaceC1941m m2780c0 = m2780c0();
                c1940l.getClass();
                JSONObject jSONObject = new JSONObject();
                long m4014n = c1940l.m4014n();
                try {
                    jSONObject.put("requestId", m4014n);
                    jSONObject.put("type", "GET_STATUS");
                    C0890r c0890r = c1940l.f6981f;
                    if (c0890r != null) {
                        jSONObject.put("mediaSessionId", c0890r.f3209n);
                    }
                } catch (JSONException unused) {
                }
                c1940l.m4015o(m4014n, jSONObject.toString());
                c1940l.f6992q.m3995a(m4014n, m2780c0);
                break;
            case 1:
                this.f4518A.f4509c.m3986p(m2780c0(), 0, -1L, -1, null);
                break;
            case 2:
                this.f4518A.f4509c.m3986p(m2780c0(), 0, -1L, 1, null);
                break;
            case 3:
                C1940l c1940l2 = this.f4518A.f4509c;
                InterfaceC1941m m2780c02 = m2780c0();
                c1940l2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long m4014n2 = c1940l2.m4014n();
                try {
                    jSONObject2.put("requestId", m4014n2);
                    jSONObject2.put("type", "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", c1940l2.m3985B());
                } catch (JSONException unused2) {
                }
                c1940l2.m4015o(m4014n2, jSONObject2.toString());
                c1940l2.f6998w.m3995a(m4014n2, m2780c02);
                break;
            case 4:
                C1940l c1940l3 = this.f4518A.f4509c;
                InterfaceC1941m m2780c03 = m2780c0();
                c1940l3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long m4014n3 = c1940l3.m4014n();
                try {
                    jSONObject3.put("requestId", m4014n3);
                    jSONObject3.put("type", "PAUSE");
                    jSONObject3.put("mediaSessionId", c1940l3.m3985B());
                } catch (JSONException unused3) {
                }
                c1940l3.m4015o(m4014n3, jSONObject3.toString());
                c1940l3.f6986k.m3995a(m4014n3, m2780c03);
                break;
            case 5:
                C1940l c1940l4 = this.f4518A.f4509c;
                InterfaceC1941m m2780c04 = m2780c0();
                c1940l4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long m4014n4 = c1940l4.m4014n();
                try {
                    jSONObject4.put("requestId", m4014n4);
                    jSONObject4.put("type", "STOP");
                    jSONObject4.put("mediaSessionId", c1940l4.m3985B());
                } catch (JSONException unused4) {
                }
                c1940l4.m4015o(m4014n4, jSONObject4.toString());
                c1940l4.f6988m.m3995a(m4014n4, m2780c04);
                break;
            default:
                C1940l c1940l5 = this.f4518A.f4509c;
                InterfaceC1941m m2780c05 = m2780c0();
                c1940l5.getClass();
                JSONObject jSONObject5 = new JSONObject();
                long m4014n5 = c1940l5.m4014n();
                try {
                    jSONObject5.put("requestId", m4014n5);
                    jSONObject5.put("type", "PLAY");
                    jSONObject5.put("mediaSessionId", c1940l5.m3985B());
                } catch (JSONException unused5) {
                }
                c1940l5.m4015o(m4014n5, jSONObject5.toString());
                c1940l5.f6987l.m3995a(m4014n5, m2780c05);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1306i(C1305h c1305h) {
        super(c1305h, true);
        this.f4519z = 3;
        this.f4518A = c1305h;
    }
}
