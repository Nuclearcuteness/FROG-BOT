package p300i5;

import com.anilili.data.model.StreamItem;
import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;

/* renamed from: i5.P4 */
/* loaded from: classes3.dex */
public final class C7947P4 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f33180m;

    /* renamed from: n */
    public final /* synthetic */ String f33181n;

    /* renamed from: o */
    public final /* synthetic */ StreamItem f33182o;

    /* renamed from: p */
    public final /* synthetic */ long f33183p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f33184q;

    public C7947P4(int i8, String str, StreamItem streamItem, long j8, InterfaceC5122Z interfaceC5122Z) {
        this.f33180m = i8;
        this.f33181n = str;
        this.f33182o = streamItem;
        this.f33183p = j8;
        this.f33184q = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            int i8 = this.f33180m;
            Integer valueOf = Integer.valueOf(i8);
            String url = this.f33182o.getUrl();
            long j8 = this.f33183p;
            Object[] objArr = {valueOf, this.f33181n, url, Long.valueOf(j8)};
            c5155q.m8506Y(-1746271574);
            boolean m8516e = c5155q.m8516e(i8) | c5155q.m8520g(this.f33184q) | c5155q.m8518f(j8);
            Object m8497O = c5155q.m8497O();
            if (m8516e || m8497O == C5145l.f20694a) {
                C7938O4 c7938o4 = new C7938O4(this.f33180m, this.f33183p, this.f33184q, null);
                c5155q.m8525i0(c7938o4);
                m8497O = c7938o4;
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8590j(objArr, (InterfaceC5044e) m8497O, c5155q);
        }
        return C0900B.f3255a;
    }
}
