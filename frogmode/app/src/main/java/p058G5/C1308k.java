package p058G5;

import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p040E5.C0888p;
import p083J5.AbstractC1929a;
import p083J5.C1940l;
import p083J5.InterfaceC1941m;
import p194W5.AbstractC5427e;
import p349o.AbstractC10303E;

/* renamed from: G5.k */
/* loaded from: classes3.dex */
public final class C1308k extends AbstractC1317t {

    /* renamed from: A */
    public final /* synthetic */ int f4523A;

    /* renamed from: B */
    public final /* synthetic */ int f4524B;

    /* renamed from: C */
    public final /* synthetic */ long f4525C;

    /* renamed from: D */
    public final /* synthetic */ C1305h f4526D;

    /* renamed from: z */
    public final /* synthetic */ C0888p[] f4527z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1308k(C1305h c1305h, C0888p[] c0888pArr, int i8, int i9, long j8) {
        super(c1305h, false);
        this.f4526D = c1305h;
        this.f4527z = c0888pArr;
        this.f4523A = i8;
        this.f4524B = i9;
        this.f4525C = j8;
    }

    @Override // p058G5.AbstractC1317t
    /* renamed from: b0 */
    public final void mo2777b0() {
        String m8919c0;
        boolean z8 = true;
        C1940l c1940l = this.f4526D.f4509c;
        InterfaceC1941m m2780c0 = m2780c0();
        int i8 = this.f4524B;
        c1940l.getClass();
        C0888p[] c0888pArr = this.f4527z;
        int length = c0888pArr.length;
        if (length == 0) {
            throw new IllegalArgumentException("items must not be null or empty.");
        }
        int i9 = this.f4523A;
        if (i9 < 0 || i9 >= length) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i9, "Invalid startIndex: "));
        }
        long j8 = this.f4525C;
        if (j8 != -1 && j8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16468v(j8, "playPosition can not be negative: "));
        }
        JSONObject jSONObject = new JSONObject();
        long m4014n = c1940l.m4014n();
        c1940l.f6985j.m3995a(m4014n, m2780c0);
        try {
            jSONObject.put("requestId", m4014n);
            jSONObject.put("type", "QUEUE_LOAD");
            JSONArray jSONArray = new JSONArray();
            for (int i10 = 0; i10 < c0888pArr.length; i10++) {
                jSONArray.put(i10, c0888pArr[i10].m1974c());
            }
            jSONObject.put("items", jSONArray);
            m8919c0 = AbstractC5427e.m8919c0(Integer.valueOf(i8));
        } catch (JSONException unused) {
        }
        if (m8919c0 == null) {
            throw new IllegalArgumentException("Invalid repeat mode: " + i8);
        }
        jSONObject.put("repeatMode", m8919c0);
        jSONObject.put("startIndex", i9);
        if (j8 != -1) {
            Pattern pattern = AbstractC1929a.f6965a;
            jSONObject.put("currentTime", j8 / 1000.0d);
        }
        int i11 = c1940l.f6984i;
        if (i11 == -1) {
            z8 = false;
        }
        if (z8) {
            jSONObject.put("sequenceNumber", i11);
        }
        c1940l.m4015o(m4014n, jSONObject.toString());
    }
}
