package p320k5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;

/* renamed from: k5.c1 */
/* loaded from: classes3.dex */
public final class C9249c1 extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public final /* synthetic */ int f38988q;

    /* renamed from: r */
    public int f38989r;

    /* renamed from: s */
    public final /* synthetic */ EnumC9062H4 f38990s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9249c1(EnumC9062H4 enumC9062H4, InterfaceC2717d interfaceC2717d, int i8) {
        super(1, interfaceC2717d);
        this.f38988q = i8;
        this.f38990s = enumC9062H4;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC2717d interfaceC2717d = (InterfaceC2717d) obj;
        switch (this.f38988q) {
            case 0:
                return new C9249c1(this.f38990s, interfaceC2717d, 0).mo5p(C0900B.f3255a);
            case 1:
                return new C9249c1(this.f38990s, interfaceC2717d, 1).mo5p(C0900B.f3255a);
            case 2:
                return new C9249c1(this.f38990s, interfaceC2717d, 2).mo5p(C0900B.f3255a);
            default:
                return new C9249c1(this.f38990s, interfaceC2717d, 3).mo5p(C0900B.f3255a);
        }
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        switch (this.f38988q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                int i8 = this.f38989r;
                if (i8 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    C9466z1 c9466z1 = C9466z1.f39967a;
                    this.f38989r = 1;
                    obj = c9466z1.m15714g(this.f38990s, "", "Albums", 1, this);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return ((C9190V7) obj).f38707a;
            case 1:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                int i9 = this.f38989r;
                if (i9 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    C9466z1 c9466z12 = C9466z1.f39967a;
                    this.f38989r = 1;
                    obj = c9466z12.m15714g(this.f38990s, "", "Artists", 1, this);
                    if (obj == enumC2975a2) {
                        return enumC2975a2;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return ((C9190V7) obj).f38707a;
            case 2:
                EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                int i10 = this.f38989r;
                if (i10 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    C9466z1 c9466z13 = C9466z1.f39967a;
                    this.f38989r = 1;
                    obj = c9466z13.m15714g(this.f38990s, "", "Recordings", 1, this);
                    if (obj == enumC2975a3) {
                        return enumC2975a3;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return ((C9190V7) obj).f38707a;
            default:
                EnumC2975a enumC2975a4 = EnumC2975a.f10724m;
                int i11 = this.f38989r;
                if (i11 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    C9466z1 c9466z14 = C9466z1.f39967a;
                    this.f38989r = 1;
                    obj = c9466z14.m15714g(this.f38990s, "", "Tracks", 1, this);
                    if (obj == enumC2975a4) {
                        return enumC2975a4;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return ((C9190V7) obj).f38707a;
        }
    }
}
