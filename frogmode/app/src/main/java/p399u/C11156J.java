package p399u;

import p008B.C0247o0;
import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p244c1.C6454i;

/* renamed from: u.J */
/* loaded from: classes.dex */
public final class C11156J extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ AbstractC1007U f47479n;

    /* renamed from: o */
    public final /* synthetic */ long f47480o;

    /* renamed from: p */
    public final /* synthetic */ long f47481p;

    /* renamed from: q */
    public final /* synthetic */ C0247o0 f47482q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11156J(AbstractC1007U abstractC1007U, long j8, long j9, C0247o0 c0247o0) {
        super(1);
        this.f47479n = abstractC1007U;
        this.f47480o = j8;
        this.f47481p = j9;
        this.f47482q = c0247o0;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
        long j8 = this.f47480o;
        long j9 = this.f47481p;
        int i8 = ((int) (j8 >> 32)) + ((int) (j9 >> 32));
        int i9 = ((int) (j8 & 4294967295L)) + ((int) (4294967295L & j9));
        C0247o0 c0247o0 = this.f47482q;
        AbstractC1007U abstractC1007U = this.f47479n;
        abstractC1006T.getClass();
        long m6465j = AbstractC3489c.m6465j(i8, i9);
        AbstractC1006T.m2107a(abstractC1006T, abstractC1007U);
        abstractC1007U.mo2119e0(C6454i.m11110d(m6465j, abstractC1007U.f3642q), 0.0f, c0247o0);
        return C0900B.f3255a;
    }
}
