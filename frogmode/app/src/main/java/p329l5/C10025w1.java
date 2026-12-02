package p329l5;

import java.util.ArrayList;
import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p162T.AbstractC4237E3;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p320k5.C9132P2;
import p320k5.C9180U6;
import p320k5.C9321j3;
import p320k5.EnumC9062H4;

/* renamed from: l5.w1 */
/* loaded from: classes3.dex */
public final class C10025w1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ C9132P2 f42985m;

    /* renamed from: n */
    public final /* synthetic */ C9180U6 f42986n;

    /* renamed from: o */
    public final /* synthetic */ EnumC9062H4 f42987o;

    /* renamed from: p */
    public final /* synthetic */ int f42988p;

    /* renamed from: q */
    public final /* synthetic */ C9321j3 f42989q;

    public C10025w1(C9132P2 c9132p2, C9180U6 c9180u6, EnumC9062H4 enumC9062H4, int i8, C9321j3 c9321j3) {
        this.f42985m = c9132p2;
        this.f42986n = c9180u6;
        this.f42987o = enumC9062H4;
        this.f42988p = i8;
        this.f42989q = c9321j3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9321j3 c9321j3;
        C9180U6 c9180u6;
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C9132P2 c9132p2 = this.f42985m;
            C9180U6 c9180u62 = this.f42986n;
            AbstractC4237E3.m7395b(c9132p2.f38352c, null, c9180u62.f38630k, 0L, null, null, 0L, null, 0L, 2, false, 3, 0, null, AbstractC9820Z7.f41703b, c5155q, 0, 1575984, 55290);
            C5155q c5155q2 = c5155q;
            String str = this.f42987o == EnumC9062H4.f37944y ? "Chapter " + this.f42988p : "";
            C9321j3 c9321j32 = this.f42989q;
            List m2345h0 = AbstractC1148q.m2345h0(c9321j32.f39271b, str);
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : m2345h0) {
                if (!AbstractC7049p.m12354c1((String) obj3)) {
                    arrayList.add(obj3);
                }
            }
            String m2306R0 = AbstractC1147p.m2306R0(arrayList, " · ", null, null, 0, null, null, 62);
            c5155q2.m8506Y(-1101068929);
            if (m2306R0.length() > 0) {
                c9180u6 = c9180u62;
                c9321j3 = c9321j32;
                AbstractC4237E3.m7395b(m2306R0, null, c9180u62.f38620a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41707f, c5155q2, 0, 1572864, 65530);
                c5155q2 = c5155q2;
            } else {
                c9321j3 = c9321j32;
                c9180u6 = c9180u62;
            }
            c5155q2.m8536q(false);
            if (!AbstractC5444k.m9023c(c9321j3.f39270a, c9132p2.f38352c)) {
                AbstractC4237E3.m7395b(c9321j3.f39270a, null, c9180u6.f38630k, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q2, 0, 1572864, 65530);
            }
        }
        return C0900B.f3255a;
    }
}
