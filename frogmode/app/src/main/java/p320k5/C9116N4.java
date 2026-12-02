package p320k5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;

/* renamed from: k5.N4 */
/* loaded from: classes3.dex */
public final class C9116N4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC10723a f38283q;

    /* renamed from: r */
    public C9196W4 f38284r;

    /* renamed from: s */
    public C9245b7 f38285s;

    /* renamed from: t */
    public String f38286t;

    /* renamed from: u */
    public int f38287u;

    /* renamed from: v */
    public final /* synthetic */ C9196W4 f38288v;

    /* renamed from: w */
    public final /* synthetic */ C9245b7 f38289w;

    /* renamed from: x */
    public final /* synthetic */ String f38290x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9116N4(C9196W4 c9196w4, C9245b7 c9245b7, String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38288v = c9196w4;
        this.f38289w = c9245b7;
        this.f38290x = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9116N4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9116N4(this.f38288v, this.f38289w, this.f38290x, interfaceC2717d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [q7.a] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C9196W4 c9196w4;
        C10725c c10725c;
        C9245b7 c9245b7;
        String str;
        InterfaceC10723a interfaceC10723a;
        Throwable th;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f38287u;
        C0900B c0900b = C0900B.f3255a;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                c9196w4 = this.f38288v;
                c10725c = c9196w4.f38760g;
                this.f38283q = c10725c;
                this.f38284r = c9196w4;
                C9245b7 c9245b72 = this.f38289w;
                this.f38285s = c9245b72;
                String str2 = this.f38290x;
                this.f38286t = str2;
                this.f38287u = 1;
                if (c10725c.m17199d(this) != enumC2975a) {
                    c9245b7 = c9245b72;
                    str = str2;
                }
                return enumC2975a;
            }
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC10723a = this.f38283q;
                try {
                    AbstractC4759u.m7881Y(obj);
                    ((C10725c) interfaceC10723a).m17201f(null);
                    return c0900b;
                } catch (Throwable th2) {
                    th = th2;
                    ((C10725c) interfaceC10723a).m17201f(null);
                    throw th;
                }
            }
            str = this.f38286t;
            c9245b7 = this.f38285s;
            c9196w4 = this.f38284r;
            ?? r72 = this.f38283q;
            AbstractC4759u.m7881Y(obj);
            c10725c = r72;
            C9285f7 c9285f7 = c9196w4.f38757d;
            this.f38283q = c10725c;
            this.f38284r = null;
            this.f38285s = null;
            this.f38286t = null;
            this.f38287u = 2;
            c9285f7.getClass();
            Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9255c7(null, str, c9245b7, c9285f7), this);
            if (m13216H != enumC2975a) {
                m13216H = c0900b;
            }
            if (m13216H != enumC2975a) {
                interfaceC10723a = c10725c;
                ((C10725c) interfaceC10723a).m17201f(null);
                return c0900b;
            }
            return enumC2975a;
        } catch (Throwable th3) {
            interfaceC10723a = c10725c;
            th = th3;
            ((C10725c) interfaceC10723a).m17201f(null);
            throw th;
        }
    }
}
