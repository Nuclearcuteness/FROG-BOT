package p320k5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;

/* renamed from: k5.D2 */
/* loaded from: classes3.dex */
public final class C9024D2 extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public final /* synthetic */ int f37763q;

    /* renamed from: r */
    public int f37764r;

    /* renamed from: s */
    public final /* synthetic */ C9137P7 f37765s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9024D2(C9137P7 c9137p7, InterfaceC2717d interfaceC2717d, int i8) {
        super(1, interfaceC2717d);
        this.f37763q = i8;
        this.f37765s = c9137p7;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC2717d interfaceC2717d = (InterfaceC2717d) obj;
        switch (this.f37763q) {
            case 0:
                return new C9024D2(this.f37765s, interfaceC2717d, 0).mo5p(C0900B.f3255a);
            default:
                return new C9024D2(this.f37765s, interfaceC2717d, 1).mo5p(C0900B.f3255a);
        }
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        switch (this.f37763q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                int i8 = this.f37764r;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C9314i6 c9314i6 = C9314i6.f39245a;
                C9132P2 c9132p2 = this.f37765s.f38384a;
                this.f37764r = 1;
                Object m15533i = c9314i6.m15533i(c9132p2, this);
                return m15533i == enumC2975a ? enumC2975a : m15533i;
            default:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                int i9 = this.f37764r;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C9314i6 c9314i62 = C9314i6.f39245a;
                C9137P7 c9137p7 = this.f37765s;
                String str = c9137p7.f38386c;
                this.f37764r = 1;
                Object m15531d = c9314i62.m15531d(str, c9137p7.f38387d, this);
                return m15531d == enumC2975a2 ? enumC2975a2 : m15531d;
        }
    }
}
