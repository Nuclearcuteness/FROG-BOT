package p320k5;

import java.util.List;
import p041E6.C0900B;
import p059G6.C1326d;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.C7643J;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;

/* renamed from: k5.K */
/* loaded from: classes3.dex */
public final class C9084K extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f38097q;

    /* renamed from: r */
    public Object f38098r;

    /* renamed from: s */
    public Object f38099s;

    /* renamed from: t */
    public Object f38100t;

    /* renamed from: u */
    public Object[] f38101u;

    /* renamed from: v */
    public int f38102v;

    /* renamed from: w */
    public int f38103w;

    /* renamed from: x */
    public /* synthetic */ Object f38104x;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9084K) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9084K c9084k = new C9084K(2, interfaceC2717d);
        c9084k.f38104x = obj;
        return c9084k;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00f8  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7641I m13224e;
        InterfaceC7641I m13224e2;
        InterfaceC7641I interfaceC7641I;
        InterfaceC7641I interfaceC7641I2;
        List[] listArr;
        C9278f0 c9278f0;
        Object[] objArr;
        List list;
        InterfaceC7641I interfaceC7641I3;
        int i8;
        Object[] objArr2;
        List list2;
        int i9;
        Object mo13253A;
        List list3;
        List list4;
        Object obj2 = EnumC2975a.f10724m;
        int i10 = this.f38103w;
        if (i10 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f38104x;
            C7643J m13224e3 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9075J(2, null), 3);
            m13224e = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9048G(2, null), 3);
            m13224e2 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9057H(2, null), 3);
            C7643J m13224e4 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9066I(2, null), 3);
            this.f38104x = m13224e;
            this.f38097q = m13224e2;
            this.f38098r = m13224e4;
            this.f38103w = 1;
            Object m13329C = m13224e3.m13329C(this);
            if (m13329C != obj2) {
                interfaceC7641I = m13224e4;
                obj = m13329C;
            }
            return obj2;
        }
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list3 = (List) this.f38097q;
                    list4 = (List) this.f38104x;
                    AbstractC4759u.m7881Y(obj);
                    return C9278f0.m15418c(C9278f0.f39110a, list4, list3, (List) obj, true);
                }
                i9 = this.f38102v;
                Object[] objArr3 = (List[]) this.f38100t;
                c9278f0 = (C9278f0) this.f38099s;
                listArr = (List[]) this.f38098r;
                list2 = (List) this.f38097q;
                interfaceC7641I3 = (InterfaceC7641I) this.f38104x;
                AbstractC4759u.m7881Y(obj);
                objArr2 = objArr3;
                objArr2[i9] = obj;
                C9278f0 c9278f02 = C9278f0.f39110a;
                c9278f0.getClass();
                C1326d m15430s = C9278f0.m15430s(listArr);
                this.f38104x = list2;
                this.f38097q = m15430s;
                this.f38098r = null;
                this.f38099s = null;
                this.f38100t = null;
                this.f38103w = 4;
                mo13253A = interfaceC7641I3.mo13253A(this);
                if (mo13253A != obj2) {
                    list3 = m15430s;
                    obj = mo13253A;
                    list4 = list2;
                    return C9278f0.m15418c(C9278f0.f39110a, list4, list3, (List) obj, true);
                }
                return obj2;
            }
            i8 = this.f38102v;
            Object[] objArr4 = (List[]) this.f38101u;
            C9278f0 c9278f03 = (C9278f0) this.f38100t;
            List[] listArr2 = (List[]) this.f38099s;
            List list5 = (List) this.f38098r;
            InterfaceC7641I interfaceC7641I4 = (InterfaceC7641I) this.f38097q;
            interfaceC7641I2 = (InterfaceC7641I) this.f38104x;
            AbstractC4759u.m7881Y(obj);
            objArr = objArr4;
            c9278f0 = c9278f03;
            listArr = listArr2;
            list = list5;
            interfaceC7641I3 = interfaceC7641I4;
            objArr[i8] = obj;
            this.f38104x = interfaceC7641I3;
            this.f38097q = list;
            this.f38098r = listArr;
            this.f38099s = c9278f0;
            this.f38100t = listArr;
            this.f38101u = null;
            this.f38102v = 1;
            this.f38103w = 3;
            obj = interfaceC7641I2.mo13253A(this);
            if (obj != obj2) {
                objArr2 = listArr;
                list2 = list;
                i9 = 1;
                objArr2[i9] = obj;
                C9278f0 c9278f022 = C9278f0.f39110a;
                c9278f0.getClass();
                C1326d m15430s2 = C9278f0.m15430s(listArr);
                this.f38104x = list2;
                this.f38097q = m15430s2;
                this.f38098r = null;
                this.f38099s = null;
                this.f38100t = null;
                this.f38103w = 4;
                mo13253A = interfaceC7641I3.mo13253A(this);
                if (mo13253A != obj2) {
                }
            }
            return obj2;
        }
        interfaceC7641I = (InterfaceC7641I) this.f38098r;
        m13224e2 = (InterfaceC7641I) this.f38097q;
        m13224e = (InterfaceC7641I) this.f38104x;
        AbstractC4759u.m7881Y(obj);
        interfaceC7641I2 = m13224e2;
        List list6 = (List) obj;
        C9278f0 c9278f04 = C9278f0.f39110a;
        listArr = new List[2];
        this.f38104x = interfaceC7641I2;
        this.f38097q = interfaceC7641I;
        this.f38098r = list6;
        this.f38099s = listArr;
        this.f38100t = c9278f04;
        this.f38101u = listArr;
        this.f38102v = 0;
        this.f38103w = 2;
        Object mo13253A2 = m13224e.mo13253A(this);
        if (mo13253A2 != obj2) {
            c9278f0 = c9278f04;
            obj = mo13253A2;
            objArr = listArr;
            list = list6;
            interfaceC7641I3 = interfaceC7641I;
            i8 = 0;
            objArr[i8] = obj;
            this.f38104x = interfaceC7641I3;
            this.f38097q = list;
            this.f38098r = listArr;
            this.f38099s = c9278f0;
            this.f38100t = listArr;
            this.f38101u = null;
            this.f38102v = 1;
            this.f38103w = 3;
            obj = interfaceC7641I2.mo13253A(this);
            if (obj != obj2) {
            }
        }
        return obj2;
    }
}
