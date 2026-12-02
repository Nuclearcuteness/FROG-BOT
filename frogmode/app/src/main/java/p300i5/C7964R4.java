package p300i5;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p100L4.EnumC2798C;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.AbstractC3369d0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p396t3.C11122w;

/* renamed from: i5.R4 */
/* loaded from: classes3.dex */
public final class C7964R4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ String f33276q;

    /* renamed from: r */
    public final /* synthetic */ String f33277r;

    /* renamed from: s */
    public final /* synthetic */ C5136g0 f33278s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f33279t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f33280u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7964R4(String str, String str2, C5136g0 c5136g0, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f33276q = str;
        this.f33277r = str2;
        this.f33278s = c5136g0;
        this.f33279t = interfaceC5122Z;
        this.f33280u = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C7964R4 c7964r4 = (C7964R4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c7964r4.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7964R4(this.f33276q, this.f33277r, this.f33278s, this.f33279t, this.f33280u, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
    
        if (r1.equals("TW") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0071, code lost:
    
        r1 = p100L4.EnumC2798C.f9882u;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006e, code lost:
    
        if (r1.equals("CN") == false) goto L36;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        List list = AbstractC8276x5.f35673a;
        C11122w c11122w = (C11122w) this.f33278s.getValue();
        C0900B c0900b = C0900B.f3255a;
        if (c11122w == null) {
            return c0900b;
        }
        if (!AbstractC3369d0.m6021d(this.f33276q)) {
            AbstractC8276x5.m13813U(c11122w, EnumC2798C.f9880s, EnumC2798C.f9878q);
            return c0900b;
        }
        EnumC2798C enumC2798C = (EnumC2798C) this.f33279t.getValue();
        AbstractC5444k.m9028h(enumC2798C, "preference");
        EnumC2798C enumC2798C2 = EnumC2798C.f9878q;
        if (enumC2798C == enumC2798C2) {
            String str = this.f33277r;
            if (str != null) {
                int hashCode = str.hashCode();
                if (hashCode != 2155) {
                    if (hashCode != 2374) {
                        if (hashCode != 2407) {
                            if (hashCode == 2691) {
                            }
                        } else if (str.equals("KR")) {
                            enumC2798C = EnumC2798C.f9881t;
                        }
                    } else if (str.equals("JP")) {
                        enumC2798C = EnumC2798C.f9879r;
                    }
                }
            }
            enumC2798C = enumC2798C2;
        }
        AbstractC8276x5.m13813U(c11122w, enumC2798C, (EnumC2798C) this.f33280u.getValue());
        return c0900b;
    }
}
