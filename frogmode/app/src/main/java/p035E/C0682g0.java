package p035E;

import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;

/* renamed from: E.g0 */
/* loaded from: classes.dex */
public final class C0682g0 extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f2393n;

    /* renamed from: o */
    public final /* synthetic */ C0688j0 f2394o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0682g0(C0688j0 c0688j0, int i8) {
        super(0);
        this.f2393n = i8;
        this.f2394o = c0688j0;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f2393n) {
            case 0:
                C0688j0 c0688j0 = this.f2394o;
                return Float.valueOf(c0688j0.f2416A.mo975a() - c0688j0.f2416A.mo978d());
            case 1:
                return Float.valueOf(this.f2394o.f2416A.mo976b());
            default:
                return Float.valueOf(this.f2394o.f2416A.mo979e());
        }
    }
}
