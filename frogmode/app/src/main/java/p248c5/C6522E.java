package p248c5;

import androidx.compose.foundation.layout.C6077c;
import java.util.ArrayList;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p129P.AbstractC3488b;
import p137Q0.C3615K;
import p137Q0.C3617M;
import p137Q0.C3625f;
import p152R6.C3998j;
import p162T.AbstractC4237E3;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p228a5.C5963W;
import p244c1.C6446a;
import p244c1.C6460o;
import p259d7.AbstractC6904o;
import p259d7.C6899j;
import p359p0.C10548x;

/* renamed from: c5.E */
/* loaded from: classes3.dex */
public final class C6522E implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ ArrayList f26335m;

    /* renamed from: n */
    public final /* synthetic */ Integer f26336n;

    /* renamed from: o */
    public final /* synthetic */ C3617M f26337o;

    /* renamed from: p */
    public final /* synthetic */ long f26338p;

    /* renamed from: q */
    public final /* synthetic */ C3615K f26339q;

    public C6522E(ArrayList arrayList, Integer num, C3617M c3617m, long j8, C3615K c3615k) {
        this.f26335m = arrayList;
        this.f26336n = num;
        this.f26337o = c3617m;
        this.f26338p = j8;
        this.f26339q = c3615k;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C6077c c6077c = (C6077c) obj;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h(c6077c, "$this$BoxWithConstraints");
        if ((intValue & 6) == 0) {
            intValue |= c5155q.m8520g(c6077c) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            int m11061h = C6446a.m11061h(c6077c.f24405b);
            c5155q.m8506Y(-1224400529);
            ArrayList arrayList = this.f26335m;
            boolean m8520g = c5155q.m8520g(arrayList);
            Integer num = this.f26336n;
            boolean m8520g2 = m8520g | c5155q.m8520g(num);
            C3617M c3617m = this.f26337o;
            boolean m8520g3 = m8520g2 | c5155q.m8520g(c3617m) | c5155q.m8516e(m11061h);
            long j8 = this.f26338p;
            boolean m8518f = m8520g3 | c5155q.m8518f(j8);
            Object m8497O = c5155q.m8497O();
            if (m8518f || m8497O == C5145l.f20694a) {
                long j9 = c3617m.f13123a.f13073b;
                C6460o c6460o = new C6460o(j9);
                Object obj4 = null;
                if (AbstractC3488b.m6375P(j9)) {
                    c6460o = null;
                }
                float m11153c = c6460o != null ? C6460o.m11153c(c6460o.f26005a) : 14.0f;
                List m12199B0 = AbstractC6904o.m12199B0(new C3998j(AbstractC6904o.m12207t0(Float.valueOf(m11153c), new C5963W(10)), new C5963W(11), 2));
                if (m12199B0.isEmpty()) {
                    m12199B0 = AbstractC4759u.m7871M(Float.valueOf(m11153c));
                }
                List list = m12199B0;
                C3625f m11469n = AbstractC6526I.m11469n(arrayList, num, "  ·  ", j8);
                C3625f m11469n2 = AbstractC6526I.m11469n(arrayList, num, " · ", j8);
                C3617M m6723a = C3617M.m6723a(c3617m, 0L, AbstractC3488b.m6380U(((Number) AbstractC1147p.m2307S0(list)).floatValue(), 4294967296L), null, null, 0L, null, null, 0, 0L, null, 16777213);
                C6899j c6899j = new C6899j(AbstractC6904o.m12212y0(AbstractC6904o.m12210w0(AbstractC1147p.m2292D0(list), new C6554s(m11469n, 2, c3617m)), AbstractC6904o.m12213z0(new C0911j(m11469n2, m6723a))));
                while (true) {
                    if (!c6899j.hasNext()) {
                        break;
                    }
                    Object next = c6899j.next();
                    C0911j c0911j = (C0911j) next;
                    if (((int) (C3615K.m6715b(this.f26339q, (C3625f) c0911j.f3268m, (C3617M) c0911j.f3269n, 1, 0L, null, null, null, 2020).f13107c >> 32)) <= m11061h) {
                        obj4 = next;
                        break;
                    }
                }
                C0911j c0911j2 = (C0911j) obj4;
                m8497O = c0911j2 == null ? new C0911j(m11469n2, m6723a) : c0911j2;
                c5155q.m8525i0(m8497O);
            }
            C0911j c0911j3 = (C0911j) m8497O;
            c5155q.m8536q(false);
            AbstractC4237E3.m7396c((C3625f) c0911j3.f3268m, null, C10548x.m17061c(0.85f, C10548x.f44717e), 0L, null, 0L, null, 0L, 2, false, 1, 0, null, null, (C3617M) c0911j3.f3269n, c5155q, 384, 3120, 120826);
        }
        return C0900B.f3255a;
    }
}
