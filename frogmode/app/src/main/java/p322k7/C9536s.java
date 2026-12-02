package p322k7;

import p000A.C0003d;
import p004A3.C0110B;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p195W6.C5453t;

/* renamed from: k7.s */
/* loaded from: classes.dex */
public final class C9536s implements InterfaceC9517h {

    /* renamed from: m */
    public final /* synthetic */ int f40168m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC9517h f40169n;

    /* renamed from: o */
    public final /* synthetic */ AbstractC3103i f40170o;

    /* JADX WARN: Multi-variable type inference failed */
    public C9536s(InterfaceC9517h interfaceC9517h, InterfaceC5044e interfaceC5044e, int i8) {
        this.f40168m = i8;
        switch (i8) {
            case 2:
                this.f40169n = interfaceC9517h;
                this.f40170o = (AbstractC3103i) interfaceC5044e;
                break;
            default:
                this.f40169n = interfaceC9517h;
                this.f40170o = (AbstractC3103i) interfaceC5044e;
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006e  */
    /* JADX WARN: Type inference failed for: r1v5, types: [M6.i, V6.e] */
    /* JADX WARN: Type inference failed for: r2v3, types: [M6.i, V6.f] */
    /* JADX WARN: Type inference failed for: r2v6, types: [M6.i, V6.e] */
    @Override // p322k7.InterfaceC9517h
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5838b(InterfaceC9519i interfaceC9519i, InterfaceC2717d interfaceC2717d) {
        C9535r c9535r;
        int i8;
        C9536s c9536s;
        Throwable th;
        switch (this.f40168m) {
            case 0:
                if (interfaceC2717d instanceof C9535r) {
                    c9535r = (C9535r) interfaceC2717d;
                    int i9 = c9535r.f40164q;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        c9535r.f40164q = i9 - Integer.MIN_VALUE;
                        Object obj = c9535r.f40163p;
                        Object obj2 = EnumC2975a.f10724m;
                        i8 = c9535r.f40164q;
                        if (i8 != 0) {
                            AbstractC4759u.m7881Y(obj);
                            c9535r.f40166s = this;
                            c9535r.f40167t = interfaceC9519i;
                            c9535r.f40164q = 1;
                            obj = AbstractC9502Z.m15752f(this.f40169n, interfaceC9519i, c9535r);
                            if (obj == obj2) {
                                return obj2;
                            }
                            c9536s = this;
                        } else {
                            if (i8 != 1) {
                                if (i8 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                AbstractC4759u.m7881Y(obj);
                                return C0900B.f3255a;
                            }
                            interfaceC9519i = c9535r.f40167t;
                            c9536s = c9535r.f40166s;
                            AbstractC4759u.m7881Y(obj);
                        }
                        th = (Throwable) obj;
                        if (th != null) {
                            ?? r22 = c9536s.f40170o;
                            c9535r.f40166s = null;
                            c9535r.f40167t = null;
                            c9535r.f40164q = 2;
                            if (r22.mo360e(interfaceC9519i, th, c9535r) == obj2) {
                                return obj2;
                            }
                        }
                        return C0900B.f3255a;
                    }
                }
                c9535r = new C9535r(this, interfaceC2717d);
                Object obj3 = c9535r.f40163p;
                Object obj22 = EnumC2975a.f10724m;
                i8 = c9535r.f40164q;
                if (i8 != 0) {
                }
                th = (Throwable) obj3;
                if (th != null) {
                }
                return C0900B.f3255a;
            case 1:
                Object mo5838b = this.f40169n.mo5838b(new C0110B(new C5453t(), interfaceC9519i, (InterfaceC5044e) this.f40170o), interfaceC2717d);
                return mo5838b == EnumC2975a.f10724m ? mo5838b : C0900B.f3255a;
            default:
                Object mo5838b2 = this.f40169n.mo5838b(new C0003d(interfaceC9519i, this.f40170o), interfaceC2717d);
                return mo5838b2 == EnumC2975a.f10724m ? mo5838b2 : C0900B.f3255a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C9536s(InterfaceC9517h interfaceC9517h, InterfaceC5045f interfaceC5045f) {
        this.f40168m = 0;
        this.f40169n = interfaceC9517h;
        this.f40170o = (AbstractC3103i) interfaceC5045f;
    }
}
