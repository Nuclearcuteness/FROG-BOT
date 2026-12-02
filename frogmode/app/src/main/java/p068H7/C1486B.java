package p068H7;

import p247c4.C6502k;
import p407v.AbstractC11393r;
import p407v.C11331E;
import p407v.InterfaceC11334F0;
import p407v.InterfaceC11409z;

/* renamed from: H7.B */
/* loaded from: classes.dex */
public final class C1486B implements InterfaceC11334F0 {

    /* renamed from: m */
    public final int f5212m;

    /* renamed from: n */
    public final int f5213n;

    /* renamed from: o */
    public final Object f5214o;

    public C1486B() {
        this.f5214o = new C1486B[256];
        this.f5212m = 0;
        this.f5213n = 0;
    }

    @Override // p407v.InterfaceC11334F0
    /* renamed from: A */
    public int mo3193A() {
        return this.f5212m;
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: B */
    public AbstractC11393r mo711B(AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        return ((C6502k) this.f5214o).mo716H(mo746y(abstractC11393r, abstractC11393r2, abstractC11393r3), abstractC11393r, abstractC11393r2, abstractC11393r3);
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: H */
    public AbstractC11393r mo716H(long j8, AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        return ((C6502k) this.f5214o).mo716H(j8, abstractC11393r, abstractC11393r2, abstractC11393r3);
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: b */
    public /* synthetic */ boolean mo726b() {
        return false;
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: n */
    public AbstractC11393r mo736n(long j8, AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        return ((C6502k) this.f5214o).mo736n(j8, abstractC11393r, abstractC11393r2, abstractC11393r3);
    }

    @Override // p407v.InterfaceC11334F0
    /* renamed from: o */
    public int mo3194o() {
        return this.f5213n;
    }

    @Override // p407v.InterfaceC11332E0
    /* renamed from: y */
    public long mo746y(AbstractC11393r abstractC11393r, AbstractC11393r abstractC11393r2, AbstractC11393r abstractC11393r3) {
        return (mo3193A() + mo3194o()) * 1000000;
    }

    public C1486B(int i8, int i9) {
        this.f5214o = null;
        this.f5212m = i8;
        int i10 = i9 & 7;
        this.f5213n = i10 == 0 ? 8 : i10;
    }

    public C1486B(int i8, int i9, InterfaceC11409z interfaceC11409z) {
        this.f5212m = i8;
        this.f5213n = i9;
        this.f5214o = new C6502k(new C11331E(i8, i9, interfaceC11409z));
    }
}
