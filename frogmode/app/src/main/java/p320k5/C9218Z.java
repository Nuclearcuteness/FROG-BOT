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

/* renamed from: k5.Z */
/* loaded from: classes3.dex */
public final class C9218Z extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f38851q;

    /* renamed from: r */
    public Object f38852r;

    /* renamed from: s */
    public Object f38853s;

    /* renamed from: t */
    public Object f38854t;

    /* renamed from: u */
    public Object f38855u;

    /* renamed from: v */
    public Object[] f38856v;

    /* renamed from: w */
    public int f38857w;

    /* renamed from: x */
    public int f38858x;

    /* renamed from: y */
    public /* synthetic */ Object f38859y;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9218Z) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9218Z c9218z = new C9218Z(2, interfaceC2717d);
        c9218z.f38859y = obj;
        return c9218z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0110  */
    /* JADX WARN: Type inference failed for: r10v7, types: [h7.I] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7641I interfaceC7641I;
        InterfaceC7641I interfaceC7641I2;
        C7643J c7643j;
        C9278f0 c9278f0;
        List list;
        InterfaceC7641I interfaceC7641I3;
        ?? r72;
        C9278f0 c9278f02;
        int i8;
        List[] listArr;
        List list2;
        C9278f0 c9278f03;
        List[] listArr2;
        InterfaceC7641I interfaceC7641I4;
        ?? r11;
        Object mo13253A;
        List list3;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f38858x;
        int i10 = 1;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f38859y;
            C7643J m13224e = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9209Y(2, null), 3);
            C7643J m13224e2 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9182V(2, null), 3);
            C7643J m13224e3 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9191W(2, null), 3);
            C7643J m13224e4 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9200X(2, null), 3);
            C9278f0 c9278f04 = C9278f0.f39110a;
            this.f38859y = m13224e2;
            this.f38851q = m13224e3;
            this.f38852r = m13224e4;
            this.f38853s = c9278f04;
            this.f38858x = 1;
            Object m13329C = m13224e.m13329C(this);
            if (m13329C != enumC2975a) {
                interfaceC7641I = m13224e3;
                interfaceC7641I2 = m13224e4;
                obj = m13329C;
                c7643j = m13224e2;
                c9278f0 = c9278f04;
            }
            return enumC2975a;
        }
        if (i9 != 1) {
            if (i9 != 2) {
                if (i9 != 3) {
                    if (i9 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list3 = (List) this.f38852r;
                    list2 = (List) this.f38851q;
                    c9278f03 = (C9278f0) this.f38859y;
                    AbstractC4759u.m7881Y(obj);
                    return C9278f0.m15418c(c9278f03, list2, list3, (List) obj, false);
                }
                i10 = this.f38857w;
                List[] listArr3 = (List[]) this.f38855u;
                C9278f0 c9278f05 = (C9278f0) this.f38854t;
                List list4 = (List) this.f38853s;
                C9278f0 c9278f06 = (C9278f0) this.f38852r;
                listArr2 = (List[]) this.f38851q;
                interfaceC7641I4 = (InterfaceC7641I) this.f38859y;
                AbstractC4759u.m7881Y(obj);
                c9278f02 = c9278f05;
                c9278f03 = c9278f06;
                r11 = listArr3;
                list2 = list4;
                r11[i10] = obj;
                C9278f0 c9278f07 = C9278f0.f39110a;
                c9278f02.getClass();
                C1326d m15430s = C9278f0.m15430s(listArr2);
                this.f38859y = c9278f03;
                this.f38851q = list2;
                this.f38852r = m15430s;
                this.f38853s = null;
                this.f38854t = null;
                this.f38855u = null;
                this.f38858x = 4;
                mo13253A = interfaceC7641I4.mo13253A(this);
                if (mo13253A != enumC2975a) {
                    list3 = m15430s;
                    obj = mo13253A;
                    return C9278f0.m15418c(c9278f03, list2, list3, (List) obj, false);
                }
                return enumC2975a;
            }
            i8 = this.f38857w;
            List[] listArr4 = (List[]) this.f38856v;
            c9278f02 = (C9278f0) this.f38855u;
            list = (List) this.f38854t;
            c9278f0 = (C9278f0) this.f38853s;
            List[] listArr5 = (List[]) this.f38852r;
            interfaceC7641I3 = (InterfaceC7641I) this.f38851q;
            interfaceC7641I = (InterfaceC7641I) this.f38859y;
            AbstractC4759u.m7881Y(obj);
            r72 = listArr4;
            listArr = listArr5;
            r72[i8] = obj;
            this.f38859y = interfaceC7641I3;
            this.f38851q = listArr;
            this.f38852r = c9278f0;
            this.f38853s = list;
            this.f38854t = c9278f02;
            this.f38855u = listArr;
            this.f38856v = null;
            this.f38857w = 1;
            this.f38858x = 3;
            obj = interfaceC7641I.mo13253A(this);
            if (obj != enumC2975a) {
                list2 = list;
                c9278f03 = c9278f0;
                listArr2 = listArr;
                interfaceC7641I4 = interfaceC7641I3;
                r11 = listArr;
                r11[i10] = obj;
                C9278f0 c9278f072 = C9278f0.f39110a;
                c9278f02.getClass();
                C1326d m15430s2 = C9278f0.m15430s(listArr2);
                this.f38859y = c9278f03;
                this.f38851q = list2;
                this.f38852r = m15430s2;
                this.f38853s = null;
                this.f38854t = null;
                this.f38855u = null;
                this.f38858x = 4;
                mo13253A = interfaceC7641I4.mo13253A(this);
                if (mo13253A != enumC2975a) {
                }
            }
            return enumC2975a;
        }
        C9278f0 c9278f08 = (C9278f0) this.f38853s;
        interfaceC7641I2 = (InterfaceC7641I) this.f38852r;
        InterfaceC7641I interfaceC7641I5 = (InterfaceC7641I) this.f38851q;
        ?? r10 = (InterfaceC7641I) this.f38859y;
        AbstractC4759u.m7881Y(obj);
        c9278f0 = c9278f08;
        c7643j = r10;
        interfaceC7641I = interfaceC7641I5;
        list = (List) obj;
        C9278f0 c9278f09 = C9278f0.f39110a;
        List[] listArr6 = new List[2];
        this.f38859y = interfaceC7641I;
        this.f38851q = interfaceC7641I2;
        this.f38852r = listArr6;
        this.f38853s = c9278f0;
        this.f38854t = list;
        this.f38855u = c9278f09;
        this.f38856v = listArr6;
        this.f38857w = 0;
        this.f38858x = 2;
        Object mo13253A2 = c7643j.mo13253A(this);
        if (mo13253A2 != enumC2975a) {
            interfaceC7641I3 = interfaceC7641I2;
            r72 = listArr6;
            c9278f02 = c9278f09;
            obj = mo13253A2;
            i8 = 0;
            listArr = listArr6;
            r72[i8] = obj;
            this.f38859y = interfaceC7641I3;
            this.f38851q = listArr;
            this.f38852r = c9278f0;
            this.f38853s = list;
            this.f38854t = c9278f02;
            this.f38855u = listArr;
            this.f38856v = null;
            this.f38857w = 1;
            this.f38858x = 3;
            obj = interfaceC7641I.mo13253A(this);
            if (obj != enumC2975a) {
            }
        }
        return enumC2975a;
    }
}
