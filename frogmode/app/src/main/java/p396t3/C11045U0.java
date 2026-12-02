package p396t3;

import p172U1.C4662M;
import p172U1.C4681d;
import p199X1.InterfaceC5627j;
import p301i6.AbstractC8318Q;
import p301i6.C8354n0;

/* renamed from: t3.U0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C11045U0 implements InterfaceC11079h1, InterfaceC5627j {

    /* renamed from: m */
    public final /* synthetic */ int f46933m;

    /* renamed from: n */
    public final /* synthetic */ boolean f46934n;

    /* renamed from: o */
    public final /* synthetic */ Object f46935o;

    public /* synthetic */ C11045U0(Object obj, boolean z8, int i8) {
        this.f46933m = i8;
        this.f46935o = obj;
        this.f46934n = z8;
    }

    @Override // p199X1.InterfaceC5627j
    public void accept(Object obj) {
        ((C11100o1) obj).mo5695Y((C4681d) this.f46935o, this.f46934n);
    }

    @Override // p396t3.InterfaceC11079h1
    /* renamed from: f */
    public Object mo319f(C11008B0 c11008b0, C11114t0 c11114t0, int i8) {
        switch (this.f46933m) {
            case 0:
                C8354n0 m13924t = AbstractC8318Q.m13924t((C4662M) this.f46935o);
                boolean z8 = this.f46934n;
                return c11008b0.m18010s(c11114t0, m13924t, z8 ? -1 : c11008b0.f46807t.mo5699a0(), z8 ? -9223372036854775807L : c11008b0.f46807t.mo5670L0());
            default:
                boolean z9 = this.f46934n;
                return c11008b0.m18010s(c11114t0, (C8354n0) this.f46935o, z9 ? -1 : c11008b0.f46807t.mo5699a0(), z9 ? -9223372036854775807L : c11008b0.f46807t.mo5670L0());
        }
    }
}
