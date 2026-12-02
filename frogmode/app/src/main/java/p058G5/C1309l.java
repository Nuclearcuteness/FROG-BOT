package p058G5;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p040E5.C0888p;
import p083J5.C1940l;
import p083J5.InterfaceC1941m;
import p403u3.C11272S;

/* renamed from: G5.l */
/* loaded from: classes3.dex */
public final class C1309l extends AbstractC1317t {

    /* renamed from: A */
    public final /* synthetic */ int f4528A;

    /* renamed from: B */
    public final /* synthetic */ C1305h f4529B;

    /* renamed from: C */
    public final /* synthetic */ Object f4530C;

    /* renamed from: z */
    public final /* synthetic */ int f4531z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1309l(C1305h c1305h, Object obj, int i8, int i9) {
        super(c1305h, false);
        this.f4531z = i9;
        this.f4529B = c1305h;
        this.f4530C = obj;
        this.f4528A = i8;
    }

    @Override // p058G5.AbstractC1317t
    /* renamed from: b0 */
    public final void mo2777b0() {
        switch (this.f4531z) {
            case 0:
                C1940l c1940l = this.f4529B.f4509c;
                InterfaceC1941m m2780c0 = m2780c0();
                c1940l.getClass();
                C0888p[] c0888pArr = (C0888p[]) this.f4530C;
                if (c0888pArr.length == 0) {
                    throw new IllegalArgumentException("itemsToInsert must not be null or empty.");
                }
                JSONObject jSONObject = new JSONObject();
                long m4014n = c1940l.m4014n();
                try {
                    jSONObject.put("requestId", m4014n);
                    jSONObject.put("type", "QUEUE_INSERT");
                    jSONObject.put("mediaSessionId", c1940l.m3985B());
                    JSONArray jSONArray = new JSONArray();
                    for (int i8 = 0; i8 < c0888pArr.length; i8++) {
                        jSONArray.put(i8, c0888pArr[i8].m1974c());
                    }
                    jSONObject.put("items", jSONArray);
                    int i9 = this.f4528A;
                    if (i9 != 0) {
                        jSONObject.put("insertBefore", i9);
                    }
                    int i10 = c1940l.f6984i;
                    if (i10 != -1) {
                        jSONObject.put("sequenceNumber", i10);
                    }
                } catch (JSONException unused) {
                }
                c1940l.m4015o(m4014n, jSONObject.toString());
                c1940l.f6994s.m3995a(m4014n, new C11272S(c1940l, false, m2780c0, 10));
                return;
            default:
                C1940l c1940l2 = this.f4529B.f4509c;
                InterfaceC1941m m2780c02 = m2780c0();
                c1940l2.getClass();
                int[] iArr = (int[]) this.f4530C;
                if (iArr.length == 0) {
                    throw new IllegalArgumentException("itemIdsToReorder must not be null or empty.");
                }
                JSONObject jSONObject2 = new JSONObject();
                long m4014n2 = c1940l2.m4014n();
                try {
                    jSONObject2.put("requestId", m4014n2);
                    jSONObject2.put("type", "QUEUE_REORDER");
                    jSONObject2.put("mediaSessionId", c1940l2.m3985B());
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i11 = 0; i11 < iArr.length; i11++) {
                        jSONArray2.put(i11, iArr[i11]);
                    }
                    jSONObject2.put("itemIds", jSONArray2);
                    int i12 = this.f4528A;
                    if (i12 != 0) {
                        jSONObject2.put("insertBefore", i12);
                    }
                    int i13 = c1940l2.f6984i;
                    if (i13 != -1) {
                        jSONObject2.put("sequenceNumber", i13);
                    }
                } catch (JSONException unused2) {
                }
                c1940l2.m4015o(m4014n2, jSONObject2.toString());
                c1940l2.f6997v.m3995a(m4014n2, new C11272S(c1940l2, false, m2780c02, 10));
                return;
        }
    }
}
