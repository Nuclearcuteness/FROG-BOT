package p320k5;

import android.content.Context;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p152R6.AbstractC4000l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p423w7.C11862s;

/* renamed from: k5.D6 */
/* loaded from: classes3.dex */
public final class C9028D6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f37775q;

    /* renamed from: r */
    public final /* synthetic */ C9462y6 f37776r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9028D6(InterfaceC2717d interfaceC2717d, Context context, C9462y6 c9462y6) {
        super(2, interfaceC2717d);
        this.f37775q = context;
        this.f37776r = c9462y6;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9028D6 c9028d6 = (C9028D6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c9028d6.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9028D6(interfaceC2717d, this.f37775q, this.f37776r);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object value;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C11862s c11862s = AbstractC9037E6.f37813a;
        if (!AbstractC4000l.m7145v0(AbstractC9037E6.m15133b(this.f37775q, this.f37776r.m15701d()))) {
            throw new IllegalStateException("Check failed.");
        }
        C9528m0 c9528m0 = AbstractC9037E6.f37815c;
        do {
            value = c9528m0.getValue();
        } while (!c9528m0.m15771h(value, new Integer(((Number) value).intValue() + 1)));
        return C0900B.f3255a;
    }
}
