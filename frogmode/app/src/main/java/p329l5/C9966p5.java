package p329l5;

import com.google.android.gms.internal.cast.AbstractC6577C;
import p017C.C0396I;
import p041E6.C0900B;
import p041E6.C0907f;
import p043F.C0966e;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p320k5.EnumC9469z4;

/* renamed from: l5.p5 */
/* loaded from: classes3.dex */
public final class C9966p5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f42628q;

    /* renamed from: r */
    public final /* synthetic */ EnumC9469z4 f42629r;

    /* renamed from: s */
    public final /* synthetic */ C0396I f42630s;

    /* renamed from: t */
    public final /* synthetic */ C0396I f42631t;

    /* renamed from: u */
    public final /* synthetic */ C0966e f42632u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f42633v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9966p5(EnumC9469z4 enumC9469z4, C0396I c0396i, C0396I c0396i2, C0966e c0966e, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42629r = enumC9469z4;
        this.f42630s = c0396i;
        this.f42631t = c0396i2;
        this.f42632u = c0966e;
        this.f42633v = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9966p5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9966p5(this.f42629r, this.f42630s, this.f42631t, this.f42632u, this.f42633v, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
    
        if (p017C.C0396I.m958j(r9, r1, r11) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        if (p043F.AbstractC0954J.m2046t(r8, r9, r11) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        if (p017C.C0396I.m958j(r9, r12, r11) == r0) goto L28;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42628q;
        C0900B c0900b = C0900B.f3255a;
        EnumC9469z4 enumC9469z4 = this.f42629r;
        InterfaceC5122Z interfaceC5122Z = this.f42633v;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (enumC9469z4 == ((EnumC9469z4) interfaceC5122Z.getValue())) {
                return c0900b;
            }
            C0396I c0396i = this.f42630s;
            C0396I c0396i2 = this.f42631t;
            C0966e c0966e = this.f42632u;
            int m11735w = AbstractC6577C.m11735w(c0396i, c0396i2, c0966e, interfaceC5122Z);
            int ordinal = enumC9469z4.ordinal();
            if (ordinal == 0) {
                this.f42628q = 1;
            } else if (ordinal == 1) {
                this.f42628q = 3;
            } else {
                if (ordinal != 2) {
                    throw new C0907f();
                }
                this.f42628q = 2;
            }
        } else {
            if (i8 != 1 && i8 != 2 && i8 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        interfaceC5122Z.setValue(enumC9469z4);
        return c0900b;
    }
}
