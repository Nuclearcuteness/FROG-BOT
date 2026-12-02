package p329l5;

import android.content.Context;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9037E6;
import p423w7.C11862s;

/* renamed from: l5.v6 */
/* loaded from: classes3.dex */
public final class C10021v6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f42973q;

    /* renamed from: r */
    public final /* synthetic */ String f42974r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10021v6(InterfaceC2717d interfaceC2717d, Context context, String str) {
        super(2, interfaceC2717d);
        this.f42973q = context;
        this.f42974r = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10021v6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10021v6(interfaceC2717d, this.f42973q, this.f42974r);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C11862s c11862s = AbstractC9037E6.f37813a;
        return AbstractC9037E6.m15136e(this.f42973q, this.f42974r);
    }
}
