package p058G5;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p083J5.C1940l;
import p083J5.InterfaceC1941m;
import p403u3.C11272S;

/* renamed from: G5.m */
/* loaded from: classes3.dex */
public final class C1310m extends AbstractC1317t {

    /* renamed from: A */
    public final /* synthetic */ int[] f4532A;

    /* renamed from: B */
    public final /* synthetic */ C1305h f4533B;

    /* renamed from: z */
    public final /* synthetic */ int f4534z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1310m(C1305h c1305h, int[] iArr, int i8) {
        super(c1305h, false);
        this.f4534z = i8;
        switch (i8) {
            case 1:
                this.f4533B = c1305h;
                this.f4532A = iArr;
                super(c1305h, true);
                break;
            default:
                this.f4533B = c1305h;
                this.f4532A = iArr;
                break;
        }
    }

    @Override // p058G5.AbstractC1317t
    /* renamed from: b0 */
    public final void mo2777b0() {
        switch (this.f4534z) {
            case 0:
                C1940l c1940l = this.f4533B.f4509c;
                InterfaceC1941m m2780c0 = m2780c0();
                c1940l.getClass();
                int[] iArr = this.f4532A;
                if (iArr.length == 0) {
                    throw new IllegalArgumentException("itemIdsToRemove must not be null or empty.");
                }
                JSONObject jSONObject = new JSONObject();
                long m4014n = c1940l.m4014n();
                try {
                    jSONObject.put("requestId", m4014n);
                    jSONObject.put("type", "QUEUE_REMOVE");
                    jSONObject.put("mediaSessionId", c1940l.m3985B());
                    JSONArray jSONArray = new JSONArray();
                    for (int i8 = 0; i8 < iArr.length; i8++) {
                        jSONArray.put(i8, iArr[i8]);
                    }
                    jSONObject.put("itemIds", jSONArray);
                    int i9 = c1940l.f6984i;
                    if (i9 != -1) {
                        jSONObject.put("sequenceNumber", i9);
                    }
                } catch (JSONException unused) {
                }
                c1940l.m4015o(m4014n, jSONObject.toString());
                c1940l.f6996u.m3995a(m4014n, new C11272S(c1940l, false, m2780c0, 10));
                return;
            default:
                C1940l c1940l2 = this.f4533B.f4509c;
                InterfaceC1941m m2780c02 = m2780c0();
                int[] iArr2 = this.f4532A;
                c1940l2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long m4014n2 = c1940l2.m4014n();
                try {
                    jSONObject2.put("requestId", m4014n2);
                    jSONObject2.put("type", "QUEUE_GET_ITEMS");
                    jSONObject2.put("mediaSessionId", c1940l2.m3985B());
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i10 : iArr2) {
                        jSONArray2.put(i10);
                    }
                    jSONObject2.put("itemIds", jSONArray2);
                } catch (JSONException unused2) {
                }
                c1940l2.m4015o(m4014n2, jSONObject2.toString());
                c1940l2.f6999x.m3995a(m4014n2, m2780c02);
                return;
        }
    }
}
