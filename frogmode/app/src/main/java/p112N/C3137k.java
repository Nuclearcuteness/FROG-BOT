package p112N;

import p129P.AbstractC3489c;
import p244c1.C6454i;
import p244c1.C6455j;
import p244c1.EnumC6458m;
import p278g1.InterfaceC7395v;
import p295i0.InterfaceC7725d;
import p333m0.AbstractC10102f;

/* renamed from: N.k */
/* loaded from: classes3.dex */
public final class C3137k implements InterfaceC7395v {

    /* renamed from: a */
    public final InterfaceC7725d f11237a;

    /* renamed from: b */
    public final InterfaceC3138l f11238b;

    /* renamed from: c */
    public long f11239c = 0;

    public C3137k(InterfaceC7725d interfaceC7725d, InterfaceC3138l interfaceC3138l) {
        this.f11237a = interfaceC7725d;
        this.f11238b = interfaceC3138l;
    }

    @Override // p278g1.InterfaceC7395v
    /* renamed from: a */
    public final long mo5528a(C6455j c6455j, long j8, EnumC6458m enumC6458m, long j9) {
        long mo3871a = this.f11238b.mo3871a();
        if (!AbstractC10102f.m16064l0(mo3871a)) {
            mo3871a = this.f11239c;
        }
        this.f11239c = mo3871a;
        return C6454i.m11110d(C6454i.m11110d(c6455j.m11113b(), AbstractC3489c.m6476o0(mo3871a)), this.f11237a.mo13355a(j9, 0L, enumC6458m));
    }
}
