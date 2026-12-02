package p415w;

import p009B0.C0283N;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p121O0.AbstractC3222j;
import p121O0.AbstractC3234v;
import p121O0.C3213a;
import p121O0.C3223k;
import p186V6.InterfaceC5040a;
import p249c7.InterfaceC6566e;
import p290h4.C7572c;
import p432y.AbstractC12018j1;

/* renamed from: w.C */
/* loaded from: classes.dex */
public final class C11630C extends AbstractC11676k {

    /* renamed from: T */
    public String f49294T;

    /* renamed from: U */
    public InterfaceC5040a f49295U;

    @Override // p415w.AbstractC11676k
    /* renamed from: B0 */
    public final void mo2822B0(C3223k c3223k) {
        if (this.f49295U != null) {
            String str = this.f49294T;
            C7572c c7572c = new C7572c(4, this);
            InterfaceC6566e[] interfaceC6566eArr = AbstractC3234v.f11684a;
            c3223k.m5610h(AbstractC3222j.f11598c, new C3213a(str, c7572c));
        }
    }

    @Override // p415w.AbstractC11676k
    /* renamed from: C0 */
    public final Object mo18869C0(C0283N c0283n, C11674j c11674j) {
        InterfaceC2717d interfaceC2717d = null;
        Object m19209e = AbstractC12018j1.m19209e(c0283n, c11674j, null, (!this.f49430F || this.f49295U == null) ? null : new C11628B(this, 0), new C11628B(this, 1), new C11702x(this, interfaceC2717d, 1));
        return m19209e == EnumC2975a.f10724m ? m19209e : C0900B.f3255a;
    }
}
