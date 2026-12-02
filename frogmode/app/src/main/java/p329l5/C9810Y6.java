package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p193W4.C5284M0;
import p195W6.AbstractC5444k;
import p195W6.C5455v;
import p195W6.C5456w;
import p293h7.InterfaceC7631D;

/* renamed from: l5.Y6 */
/* loaded from: classes3.dex */
public final class C9810Y6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C5456w f41644q;

    /* renamed from: r */
    public C5455v f41645r;

    /* renamed from: s */
    public C5456w f41646s;

    /* renamed from: t */
    public C5456w f41647t;

    /* renamed from: u */
    public int f41648u;

    /* renamed from: v */
    public final /* synthetic */ C5130d0 f41649v;

    /* renamed from: w */
    public final /* synthetic */ C5130d0 f41650w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9810Y6(C5130d0 c5130d0, C5130d0 c5130d02, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41649v = c5130d0;
        this.f41650w = c5130d02;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C9810Y6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9810Y6(this.f41649v, this.f41650w, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C5456w c5456w;
        C5455v c5455v;
        C5456w c5456w2;
        C5456w c5456w3;
        C5284M0 c5284m0;
        InterfaceC2723j interfaceC2723j;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41648u;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C5456w c5456w4 = new C5456w();
            C5455v c5455v2 = new C5455v();
            c5456w = c5456w4;
            c5455v = c5455v2;
            c5456w2 = new C5456w();
            c5456w3 = new C5456w();
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C5456w c5456w5 = this.f41647t;
            C5456w c5456w6 = this.f41646s;
            C5455v c5455v3 = this.f41645r;
            C5456w c5456w7 = this.f41644q;
            AbstractC4759u.m7881Y(obj);
            c5456w3 = c5456w5;
            c5456w2 = c5456w6;
            c5455v = c5455v3;
            c5456w = c5456w7;
        }
        do {
            c5284m0 = new C5284M0(c5456w, c5456w2, c5456w3, c5455v, this.f41649v, this.f41650w, 13);
            this.f41644q = c5456w;
            this.f41645r = c5455v;
            this.f41646s = c5456w2;
            this.f41647t = c5456w3;
            this.f41648u = 1;
            interfaceC2723j = this.f11112n;
            AbstractC5444k.m9025e(interfaceC2723j);
        } while (AbstractC5157r.m8557L(interfaceC2723j).mo3548O(c5284m0, this) != enumC2975a);
        return enumC2975a;
    }
}
