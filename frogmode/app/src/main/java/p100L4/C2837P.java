package p100L4;

import java.io.IOException;
import java.io.Serializable;
import p019C1.C0433c;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.AbstractC3046i;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;
import p195W6.AbstractC5444k;
import p210Y3.AbstractC5746c;
import p210Y3.C5744a;
import p322k7.InterfaceC9519i;

/* renamed from: L4.P */
/* loaded from: classes.dex */
public final class C2837P extends AbstractC3103i implements InterfaceC5045f {

    /* renamed from: q */
    public final /* synthetic */ int f9980q;

    /* renamed from: r */
    public int f9981r;

    /* renamed from: s */
    public /* synthetic */ InterfaceC9519i f9982s;

    /* renamed from: t */
    public /* synthetic */ Serializable f9983t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2837P(int i8, InterfaceC2717d interfaceC2717d, int i9) {
        super(i8, interfaceC2717d);
        this.f9980q = i9;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.Serializable, java.lang.Object[]] */
    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        InterfaceC9519i interfaceC9519i = (InterfaceC9519i) obj;
        switch (this.f9980q) {
            case 0:
                C2837P c2837p = new C2837P(3, (InterfaceC2717d) obj3, 0);
                c2837p.f9982s = interfaceC9519i;
                c2837p.f9983t = (Throwable) obj2;
                return c2837p.mo5p(C0900B.f3255a);
            default:
                C2837P c2837p2 = new C2837P(3, (InterfaceC2717d) obj3, 1);
                c2837p2.f9982s = interfaceC9519i;
                c2837p2.f9983t = (Object[]) obj2;
                return c2837p2.mo5p(C0900B.f3255a);
        }
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        AbstractC5746c abstractC5746c;
        AbstractC5746c abstractC5746c2;
        switch (this.f9980q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                int i8 = this.f9981r;
                if (i8 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    InterfaceC9519i interfaceC9519i = this.f9982s;
                    Throwable th = (Throwable) this.f9983t;
                    if (!(th instanceof IOException)) {
                        AbstractC3046i.m5396d("Settings read failed", th);
                    }
                    C0433c c0433c = new C0433c(true);
                    this.f9982s = null;
                    this.f9981r = 1;
                    if (interfaceC9519i.mo2j(c0433c, this) == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return C0900B.f3255a;
            default:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                int i9 = this.f9981r;
                if (i9 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    InterfaceC9519i interfaceC9519i2 = this.f9982s;
                    AbstractC5746c[] abstractC5746cArr = (AbstractC5746c[]) ((Object[]) this.f9983t);
                    int length = abstractC5746cArr.length;
                    int i10 = 0;
                    while (true) {
                        abstractC5746c = C5744a.f22754a;
                        if (i10 < length) {
                            abstractC5746c2 = abstractC5746cArr[i10];
                            if (AbstractC5444k.m9023c(abstractC5746c2, abstractC5746c)) {
                                i10++;
                            }
                        } else {
                            abstractC5746c2 = null;
                        }
                    }
                    if (abstractC5746c2 != null) {
                        abstractC5746c = abstractC5746c2;
                    }
                    this.f9981r = 1;
                    if (interfaceC9519i2.mo2j(abstractC5746c, this) == enumC2975a2) {
                        return enumC2975a2;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return C0900B.f3255a;
        }
    }
}
