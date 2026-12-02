package p091K4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p449z7.C12468B;

/* renamed from: K4.c0 */
/* loaded from: classes3.dex */
public final class C2378c0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C2434g0 f8568q;

    /* renamed from: r */
    public final /* synthetic */ String f8569r;

    /* renamed from: s */
    public final /* synthetic */ String f8570s;

    /* renamed from: t */
    public final /* synthetic */ int f8571t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2378c0(C2434g0 c2434g0, String str, String str2, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8568q = c2434g0;
        this.f8569r = str;
        this.f8570s = str2;
        this.f8571t = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2378c0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2378c0(this.f8568q, this.f8569r, this.f8570s, this.f8571t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C12468B c12468b = C2434g0.f8805j;
        String str = this.f8570s;
        return this.f8568q.m4635i(this.f8569r, this.f8571t, str);
    }
}
