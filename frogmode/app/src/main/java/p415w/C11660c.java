package p415w;

import p000A.C0010k;
import p000A.C0013n;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: w.c */
/* loaded from: classes3.dex */
public final class C11660c extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f49378q;

    /* renamed from: r */
    public final /* synthetic */ C0013n f49379r;

    /* renamed from: s */
    public final /* synthetic */ C0010k f49380s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11660c(C0013n c0013n, C0010k c0010k, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f49379r = c0013n;
        this.f49380s = c0010k;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11660c) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11660c(this.f49379r, this.f49380s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f49378q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f49378q = 1;
            if (this.f49379r.m7b(this.f49380s, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
