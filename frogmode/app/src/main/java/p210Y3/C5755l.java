package p210Y3;

import p001A0.C0020b;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p100L4.C2837P;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p290h4.C7589t;
import p322k7.C9503a;
import p322k7.C9528m0;
import p322k7.C9536s;
import p322k7.InterfaceC9517h;
import p322k7.InterfaceC9519i;
import p331l7.AbstractC10071c;
import p331l7.C10062A;

/* renamed from: Y3.l */
/* loaded from: classes.dex */
public final class C5755l implements InterfaceC9517h {

    /* renamed from: m */
    public final /* synthetic */ int f22777m;

    /* renamed from: n */
    public final Object f22778n;

    public /* synthetic */ C5755l(int i8, Object obj) {
        this.f22777m = i8;
        this.f22778n = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Type inference failed for: r8v9, types: [M6.i, V6.e] */
    @Override // p322k7.InterfaceC9517h
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5838b(InterfaceC9519i interfaceC9519i, InterfaceC2717d interfaceC2717d) {
        C9503a c9503a;
        int i8;
        Throwable th;
        C10062A c10062a;
        switch (this.f22777m) {
            case 0:
                InterfaceC9517h[] interfaceC9517hArr = (InterfaceC9517h[]) this.f22778n;
                Object m16025a = AbstractC10071c.m16025a(interfaceC2717d, new C0020b(24, interfaceC9517hArr), new C2837P(3, null, 1), interfaceC9519i, interfaceC9517hArr);
                return m16025a == EnumC2975a.f10724m ? m16025a : C0900B.f3255a;
            case 1:
                ((C9528m0) this.f22778n).mo5838b(new C7589t(interfaceC9519i, 0), interfaceC2717d);
                return EnumC2975a.f10724m;
            case 2:
                if (interfaceC2717d instanceof C9503a) {
                    c9503a = (C9503a) interfaceC2717d;
                    int i9 = c9503a.f40090s;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        c9503a.f40090s = i9 - Integer.MIN_VALUE;
                        Object obj = c9503a.f40088q;
                        EnumC2975a enumC2975a = EnumC2975a.f10724m;
                        i8 = c9503a.f40090s;
                        C0900B c0900b = C0900B.f3255a;
                        if (i8 != 0) {
                            AbstractC4759u.m7881Y(obj);
                            InterfaceC2723j interfaceC2723j = c9503a.f11112n;
                            AbstractC5444k.m9025e(interfaceC2723j);
                            C10062A c10062a2 = new C10062A(interfaceC9519i, interfaceC2723j);
                            try {
                                c9503a.f40087p = c10062a2;
                                c9503a.f40090s = 1;
                                Object mo3i = ((AbstractC3103i) this.f22778n).mo3i(c10062a2, c9503a);
                                if (mo3i != enumC2975a) {
                                    mo3i = c0900b;
                                }
                                if (mo3i == enumC2975a) {
                                    return enumC2975a;
                                }
                                c10062a = c10062a2;
                            } catch (Throwable th2) {
                                th = th2;
                                c10062a = c10062a2;
                                c10062a.mo5477q();
                                throw th;
                            }
                        } else {
                            if (i8 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c10062a = c9503a.f40087p;
                            try {
                                AbstractC4759u.m7881Y(obj);
                            } catch (Throwable th3) {
                                th = th3;
                                c10062a.mo5477q();
                                throw th;
                            }
                        }
                        c10062a.mo5477q();
                        return c0900b;
                    }
                }
                c9503a = new C9503a(this, interfaceC2717d);
                Object obj2 = c9503a.f40088q;
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                i8 = c9503a.f40090s;
                C0900B c0900b2 = C0900B.f3255a;
                if (i8 != 0) {
                }
                c10062a.mo5477q();
                return c0900b2;
            default:
                Object mo5838b = ((C9536s) this.f22778n).mo5838b(new C7589t(interfaceC9519i, 1), interfaceC2717d);
                return mo5838b == EnumC2975a.f10724m ? mo5838b : C0900B.f3255a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C5755l(InterfaceC5044e interfaceC5044e) {
        this.f22777m = 2;
        this.f22778n = (AbstractC3103i) interfaceC5044e;
    }
}
