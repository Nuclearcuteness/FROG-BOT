package p322k7;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;
import p186V6.InterfaceC5047h;

/* renamed from: k7.N */
/* loaded from: classes3.dex */
public final class C9491N extends AbstractC3103i implements InterfaceC5045f {

    /* renamed from: q */
    public final /* synthetic */ int f40054q = 0;

    /* renamed from: r */
    public int f40055r;

    /* renamed from: s */
    public /* synthetic */ InterfaceC9519i f40056s;

    /* renamed from: t */
    public /* synthetic */ Object[] f40057t;

    /* renamed from: u */
    public final /* synthetic */ AbstractC3103i f40058u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C9491N(InterfaceC2717d interfaceC2717d, InterfaceC5047h interfaceC5047h) {
        super(3, interfaceC2717d);
        this.f40058u = (AbstractC3103i) interfaceC5047h;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [M6.i, V6.h] */
    /* JADX WARN: Type inference failed for: r1v1, types: [M6.i, V6.f] */
    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        InterfaceC9519i interfaceC9519i = (InterfaceC9519i) obj;
        Object[] objArr = (Object[]) obj2;
        InterfaceC2717d interfaceC2717d = (InterfaceC2717d) obj3;
        switch (this.f40054q) {
            case 0:
                C9491N c9491n = new C9491N(interfaceC2717d, (InterfaceC5047h) this.f40058u);
                c9491n.f40056s = interfaceC9519i;
                c9491n.f40057t = objArr;
                return c9491n.mo5p(C0900B.f3255a);
            default:
                C9491N c9491n2 = new C9491N((InterfaceC5045f) this.f40058u, interfaceC2717d);
                c9491n2.f40056s = interfaceC9519i;
                c9491n2.f40057t = objArr;
                return c9491n2.mo5p(C0900B.f3255a);
        }
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [M6.i, V6.f] */
    /* JADX WARN: Type inference failed for: r5v0, types: [M6.i, V6.h] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        InterfaceC9519i interfaceC9519i;
        C9491N c9491n;
        InterfaceC9519i interfaceC9519i2;
        switch (this.f40054q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                int i8 = this.f40055r;
                if (i8 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    interfaceC9519i = this.f40056s;
                    Object[] objArr = this.f40057t;
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    Object obj4 = objArr[2];
                    Object obj5 = objArr[3];
                    this.f40056s = interfaceC9519i;
                    this.f40055r = 1;
                    c9491n = this;
                    obj = this.f40058u.mo8180b(obj2, obj3, obj4, obj5, c9491n);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        return C0900B.f3255a;
                    }
                    interfaceC9519i = this.f40056s;
                    AbstractC4759u.m7881Y(obj);
                    c9491n = this;
                }
                c9491n.f40056s = null;
                c9491n.f40055r = 2;
                if (interfaceC9519i.mo2j(obj, this) == enumC2975a) {
                    return enumC2975a;
                }
                return C0900B.f3255a;
            default:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                int i9 = this.f40055r;
                if (i9 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    interfaceC9519i2 = this.f40056s;
                    Object[] objArr2 = this.f40057t;
                    Object obj6 = objArr2[0];
                    Object obj7 = objArr2[1];
                    this.f40056s = interfaceC9519i2;
                    this.f40055r = 1;
                    obj = this.f40058u.mo360e(obj6, obj7, this);
                    if (obj == enumC2975a2) {
                        return enumC2975a2;
                    }
                } else {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        return C0900B.f3255a;
                    }
                    interfaceC9519i2 = this.f40056s;
                    AbstractC4759u.m7881Y(obj);
                }
                this.f40056s = null;
                this.f40055r = 2;
                if (interfaceC9519i2.mo2j(obj, this) == enumC2975a2) {
                    return enumC2975a2;
                }
                return C0900B.f3255a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C9491N(InterfaceC5045f interfaceC5045f, InterfaceC2717d interfaceC2717d) {
        super(3, interfaceC2717d);
        this.f40058u = (AbstractC3103i) interfaceC5045f;
    }
}
