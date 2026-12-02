package p062H0;

import java.util.HashMap;
import java.util.Map;
import p004A3.C0109A;
import p044F0.AbstractC1007U;
import p044F0.AbstractC1017c;
import p044F0.C1037n;
import p050F6.AbstractC1125G;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10102f;
import p350o0.C10333c;

/* renamed from: H0.a */
/* loaded from: classes.dex */
public abstract class AbstractC1370a {

    /* renamed from: a */
    public final AbstractC1007U f4791a;

    /* renamed from: c */
    public boolean f4793c;

    /* renamed from: d */
    public boolean f4794d;

    /* renamed from: e */
    public boolean f4795e;

    /* renamed from: f */
    public boolean f4796f;

    /* renamed from: g */
    public boolean f4797g;

    /* renamed from: h */
    public InterfaceC1372b f4798h;

    /* renamed from: b */
    public boolean f4792b = true;

    /* renamed from: i */
    public final HashMap f4799i = new HashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC1370a(InterfaceC1372b interfaceC1372b) {
        this.f4791a = (AbstractC1007U) interfaceC1372b;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [V6.e, W6.i] */
    /* JADX WARN: Type inference failed for: r4v2, types: [F0.U, H0.b] */
    /* renamed from: a */
    public static final void m2973a(AbstractC1370a abstractC1370a, C1037n c1037n, int i8, AbstractC1383g0 abstractC1383g0) {
        abstractC1370a.getClass();
        float f8 = i8;
        long m16042I = AbstractC10102f.m16042I(f8, f8);
        while (true) {
            m16042I = abstractC1370a.mo2887b(abstractC1383g0, m16042I);
            abstractC1383g0 = abstractC1383g0.f4876z;
            AbstractC5444k.m9025e(abstractC1383g0);
            if (abstractC1383g0.equals(abstractC1370a.f4791a.mo2911k())) {
                break;
            } else if (abstractC1370a.mo2888c(abstractC1383g0).containsKey(c1037n)) {
                float mo2889d = abstractC1370a.mo2889d(abstractC1383g0, c1037n);
                m16042I = AbstractC10102f.m16042I(mo2889d, mo2889d);
            }
        }
        int round = Math.round(c1037n instanceof C1037n ? C10333c.m16534g(m16042I) : C10333c.m16533f(m16042I));
        HashMap hashMap = abstractC1370a.f4799i;
        if (hashMap.containsKey(c1037n)) {
            int intValue = ((Number) AbstractC1125G.m2222a0(c1037n, hashMap)).intValue();
            C1037n c1037n2 = AbstractC1017c.f3654a;
            round = ((Number) c1037n.f3691a.mo3i(Integer.valueOf(intValue), Integer.valueOf(round))).intValue();
        }
        hashMap.put(c1037n, Integer.valueOf(round));
    }

    /* renamed from: b */
    public abstract long mo2887b(AbstractC1383g0 abstractC1383g0, long j8);

    /* renamed from: c */
    public abstract Map mo2888c(AbstractC1383g0 abstractC1383g0);

    /* renamed from: d */
    public abstract int mo2889d(AbstractC1383g0 abstractC1383g0, C1037n c1037n);

    /* renamed from: e */
    public final boolean m2974e() {
        return this.f4793c || this.f4795e || this.f4796f || this.f4797g;
    }

    /* renamed from: f */
    public final boolean m2975f() {
        m2978i();
        return this.f4798h != null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [F0.U, H0.b] */
    /* renamed from: g */
    public final void m2976g() {
        this.f4792b = true;
        ?? r02 = this.f4791a;
        InterfaceC1372b mo2915o = r02.mo2915o();
        if (mo2915o == null) {
            return;
        }
        if (this.f4793c) {
            mo2915o.mo2910S();
        } else if (this.f4795e || this.f4794d) {
            mo2915o.requestLayout();
        }
        if (this.f4796f) {
            r02.mo2910S();
        }
        if (this.f4797g) {
            r02.requestLayout();
        }
        mo2915o.mo2912l().m2976g();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [F0.U, H0.b] */
    /* renamed from: h */
    public final void m2977h() {
        HashMap hashMap = this.f4799i;
        hashMap.clear();
        C0109A c0109a = new C0109A(7, this);
        ?? r22 = this.f4791a;
        r22.mo2913n(c0109a);
        hashMap.putAll(mo2888c(r22.mo2911k()));
        this.f4792b = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
    
        if (r0 != false) goto L29;
     */
    /* JADX WARN: Type inference failed for: r1v0, types: [F0.U, H0.b] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2978i() {
        AbstractC1370a mo2912l;
        AbstractC1370a mo2912l2;
        boolean m2974e = m2974e();
        ?? r12 = this.f4791a;
        InterfaceC1372b interfaceC1372b = r12;
        if (!m2974e) {
            InterfaceC1372b mo2915o = r12.mo2915o();
            if (mo2915o == null) {
                return;
            }
            InterfaceC1372b interfaceC1372b2 = mo2915o.mo2912l().f4798h;
            if (interfaceC1372b2 != null) {
                boolean m2974e2 = interfaceC1372b2.mo2912l().m2974e();
                interfaceC1372b = interfaceC1372b2;
            }
            InterfaceC1372b interfaceC1372b3 = this.f4798h;
            if (interfaceC1372b3 == null || interfaceC1372b3.mo2912l().m2974e()) {
                return;
            }
            InterfaceC1372b mo2915o2 = interfaceC1372b3.mo2915o();
            if (mo2915o2 != null && (mo2912l2 = mo2915o2.mo2912l()) != null) {
                mo2912l2.m2978i();
            }
            InterfaceC1372b mo2915o3 = interfaceC1372b3.mo2915o();
            interfaceC1372b = (mo2915o3 == null || (mo2912l = mo2915o3.mo2912l()) == null) ? null : mo2912l.f4798h;
        }
        this.f4798h = interfaceC1372b;
    }
}
