package p320k5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: k5.P */
/* loaded from: classes3.dex */
public final class C9129P extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f38342q;

    /* renamed from: r */
    public final /* synthetic */ int f38343r;

    /* renamed from: s */
    public final /* synthetic */ String f38344s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9129P(int i8, String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38343r = i8;
        this.f38344s = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9129P) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9129P(this.f38343r, this.f38344s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f38342q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        int i9 = this.f38343r;
        String str = this.f38344s;
        C9120O c9120o = new C9120O(i9, str, (InterfaceC2717d) null);
        C9120O c9120o2 = new C9120O(str, i9, (InterfaceC2717d) null);
        this.f38342q = 1;
        Object m13230k = AbstractC7635F.m13230k(new C9338l0(c9120o, c9120o2, null), this);
        return m13230k == enumC2975a ? enumC2975a : m13230k;
    }
}
