package p078J;

import p137Q0.C3612H;
import p137Q0.C3613I;
import p137Q0.C3625f;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;

/* renamed from: J.n */
/* loaded from: classes3.dex */
public final class C1871n extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f6719n;

    /* renamed from: o */
    public final /* synthetic */ C1832T0 f6720o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1871n(C1832T0 c1832t0, int i8) {
        super(0);
        this.f6719n = i8;
        this.f6720o = c1832t0;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C3612H c3612h;
        switch (this.f6719n) {
            case 0:
                C1832T0 c1832t0 = this.f6720o;
                return Boolean.valueOf(c1832t0 != null ? ((Boolean) new C1871n(c1832t0, 2).mo15a()).booleanValue() : false);
            case 1:
                C1832T0 c1832t02 = this.f6720o;
                return Boolean.valueOf(c1832t02 != null ? ((Boolean) new C1871n(c1832t02, 2).mo15a()).booleanValue() : false);
            default:
                C1832T0 c1832t03 = this.f6720o;
                C3625f c3625f = c1832t03.f6560c;
                C3613I c3613i = (C3613I) c1832t03.f6559b.getValue();
                return Boolean.valueOf(AbstractC5444k.m9023c(c3625f, (c3613i == null || (c3612h = c3613i.f13105a) == null) ? null : c3612h.f13095a));
        }
    }
}
