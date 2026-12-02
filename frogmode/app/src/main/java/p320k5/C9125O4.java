package p320k5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;

/* renamed from: k5.O4 */
/* loaded from: classes3.dex */
public final class C9125O4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC10723a f38331q;

    /* renamed from: r */
    public C9196W4 f38332r;

    /* renamed from: s */
    public C9245b7 f38333s;

    /* renamed from: t */
    public String f38334t;

    /* renamed from: u */
    public int f38335u;

    /* renamed from: v */
    public final /* synthetic */ C9196W4 f38336v;

    /* renamed from: w */
    public final /* synthetic */ C9245b7 f38337w;

    /* renamed from: x */
    public final /* synthetic */ String f38338x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9125O4(C9196W4 c9196w4, C9245b7 c9245b7, String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38336v = c9196w4;
        this.f38337w = c9245b7;
        this.f38338x = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9125O4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9125O4(this.f38336v, this.f38337w, this.f38338x, interfaceC2717d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [q7.a] */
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
        int i8 = this.f38335u;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                c9196w4 = this.f38336v;
                c10725c = c9196w4.f38760g;
                this.f38331q = c10725c;
                this.f38332r = c9196w4;
                C9245b7 c9245b72 = this.f38337w;
                this.f38333s = c9245b72;
                String str2 = this.f38338x;
                this.f38334t = str2;
                this.f38335u = 1;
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
                interfaceC10723a = this.f38331q;
                try {
                    AbstractC4759u.m7881Y(obj);
                    ((C10725c) interfaceC10723a).m17201f(null);
                    return C0900B.f3255a;
                } catch (Throwable th2) {
                    th = th2;
                    ((C10725c) interfaceC10723a).m17201f(null);
                    throw th;
                }
            }
            str = this.f38334t;
            c9245b7 = this.f38333s;
            c9196w4 = this.f38332r;
            ?? r62 = this.f38331q;
            AbstractC4759u.m7881Y(obj);
            c10725c = r62;
            C9285f7 c9285f7 = c9196w4.f38757d;
            this.f38331q = c10725c;
            this.f38332r = null;
            this.f38333s = null;
            this.f38334t = null;
            this.f38335u = 2;
            if (c9285f7.m15445b(c9245b7, str, this) != enumC2975a) {
                interfaceC10723a = c10725c;
                ((C10725c) interfaceC10723a).m17201f(null);
                return C0900B.f3255a;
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
