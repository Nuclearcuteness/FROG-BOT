package p281g4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p380r4.AbstractC10782i;
import p380r4.C10777d;
import p380r4.C10781h;

/* renamed from: g4.f */
/* loaded from: classes3.dex */
public final class C7489f extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f30887q;

    /* renamed from: r */
    public final /* synthetic */ C7494k f30888r;

    /* renamed from: s */
    public final /* synthetic */ C10781h f30889s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7489f(C7494k c7494k, C10781h c10781h, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f30888r = c7494k;
        this.f30889s = c10781h;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7489f) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7489f(this.f30888r, this.f30889s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f30887q;
        C7494k c7494k = this.f30888r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f30887q = 1;
            obj = C7494k.m13008a(c7494k, this.f30889s, 0, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        if (((AbstractC10782i) obj) instanceof C10777d) {
            c7494k.getClass();
        }
        return obj;
    }
}
