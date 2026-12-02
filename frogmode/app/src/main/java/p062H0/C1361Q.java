package p062H0;

import java.util.Map;
import p044F0.C1037n;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10102f;
import p350o0.C10333c;

/* renamed from: H0.Q */
/* loaded from: classes3.dex */
public final class C1361Q extends AbstractC1370a {
    public C1361Q(C1357M c1357m) {
        super(c1357m);
    }

    @Override // p062H0.AbstractC1370a
    /* renamed from: b */
    public final long mo2887b(AbstractC1383g0 abstractC1383g0, long j8) {
        AbstractC1365V mo2824I0 = abstractC1383g0.mo2824I0();
        AbstractC5444k.m9025e(mo2824I0);
        long j9 = mo2824I0.f4777y;
        return C10333c.m16537j(AbstractC10102f.m16042I((int) (j9 >> 32), (int) (j9 & 4294967295L)), j8);
    }

    @Override // p062H0.AbstractC1370a
    /* renamed from: c */
    public final Map mo2888c(AbstractC1383g0 abstractC1383g0) {
        AbstractC1365V mo2824I0 = abstractC1383g0.mo2824I0();
        AbstractC5444k.m9025e(mo2824I0);
        return mo2824I0.mo2947t0().mo971l();
    }

    @Override // p062H0.AbstractC1370a
    /* renamed from: d */
    public final int mo2889d(AbstractC1383g0 abstractC1383g0, C1037n c1037n) {
        AbstractC1365V mo2824I0 = abstractC1383g0.mo2824I0();
        AbstractC5444k.m9025e(mo2824I0);
        return mo2824I0.mo2115Y(c1037n);
    }
}
