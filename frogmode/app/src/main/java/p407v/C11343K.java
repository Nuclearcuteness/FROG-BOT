package p407v;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;

/* renamed from: v.K */
/* loaded from: classes.dex */
public final class C11343K extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ Number f48125n;

    /* renamed from: o */
    public final /* synthetic */ C11335G f48126o;

    /* renamed from: p */
    public final /* synthetic */ Number f48127p;

    /* renamed from: q */
    public final /* synthetic */ C11333F f48128q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11343K(Number number, C11335G c11335g, Number number2, C11333F c11333f) {
        super(0);
        this.f48125n = number;
        this.f48126o = c11335g;
        this.f48127p = number2;
        this.f48128q = c11333f;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C11335G c11335g = this.f48126o;
        Number number = c11335g.f48087m;
        Number number2 = this.f48125n;
        boolean equals = number2.equals(number);
        Number number3 = this.f48127p;
        if (!equals || !number3.equals(c11335g.f48088n)) {
            c11335g.f48087m = number2;
            c11335g.f48088n = number3;
            c11335g.f48091q = new C11384m0(this.f48128q, c11335g.f48089o, number2, number3, null);
            C11341J c11341j = c11335g.f48095u;
            c11341j.f48109b.setValue(Boolean.TRUE);
            c11335g.f48092r = false;
            c11335g.f48093s = true;
        }
        return C0900B.f3255a;
    }
}
