package p026D;

import p050F6.AbstractC1148q;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p195W6.AbstractC5445l;
import p222a.AbstractC5852a;

/* renamed from: D.k */
/* loaded from: classes3.dex */
public final class C0503k extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: o */
    public static final C0503k f1783o = new C0503k(2, 0);

    /* renamed from: p */
    public static final C0503k f1784p = new C0503k(2, 1);

    /* renamed from: n */
    public final /* synthetic */ int f1785n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0503k(int i8, int i9) {
        super(i8);
        this.f1785n = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f1785n) {
            case 0:
                ((Number) obj2).intValue();
                return new C0498f(AbstractC5852a.m9666e(1));
            default:
                C0488K c0488k = (C0488K) obj2;
                return AbstractC1148q.m2345h0(Integer.valueOf(((C5130d0) c0488k.f1735b.f1700c).m8389f()), Integer.valueOf(((C5130d0) c0488k.f1735b.f1701d).m8389f()));
        }
    }
}
