package p100L4;

import android.content.Context;
import java.io.File;
import p009B0.C0307x;
import p041E6.C0900B;
import p041E6.C0914m;
import p066H4.C1447I;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.AbstractC3046i;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p322k7.C9536s;
import p443z1.InterfaceC12339i;

/* renamed from: L4.S */
/* loaded from: classes.dex */
public final class C2845S extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f9996q;

    /* renamed from: r */
    public /* synthetic */ Object f9997r;

    /* renamed from: s */
    public final /* synthetic */ Context f9998s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2845S(Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f9998s = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2845S) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2845S c2845s = new C2845S(this.f9998s, interfaceC2717d);
        c2845s.f9997r = obj;
        return c2845s;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0099, code lost:
    
        if (p100L4.C2880c2.m5158d(r9) == r0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007b, code lost:
    
        if (p100L4.C2880c2.m5155b(r10, r9) != r0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0057, code lost:
    
        if (p100L4.C2880c2.m5153a(r10, r9) == r0) goto L57;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [h7.D] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v8, types: [h7.D, java.lang.Object] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m7903z;
        Object m7903z2;
        Object m7903z3;
        ?? r12;
        int i8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f9996q;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC2717d interfaceC2717d = null;
        int i10 = 3;
        try {
            try {
                try {
                } catch (Throwable th) {
                    m7903z3 = AbstractC4759u.m7903z(th);
                }
            } catch (Throwable th2) {
                m7903z2 = AbstractC4759u.m7903z(th2);
            }
        } catch (Throwable th3) {
            m7903z = AbstractC4759u.m7903z(th3);
            i8 = i9;
        }
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            ?? r13 = (InterfaceC7631D) this.f9997r;
            C1447I c1447i = C1447I.f5064a;
            File m3141c = C1447I.m3141c();
            r12 = r13;
            if (m3141c != null) {
                C2880c2 c2880c2 = C2880c2.f10210a;
                this.f9997r = r13;
                this.f9996q = 1;
                i9 = r13;
            }
            Context context = this.f9998s;
            C2880c2 c2880c22 = C2880c2.f10210a;
            AbstractC5444k.m9025e(context);
            this.f9997r = r12;
            this.f9996q = 2;
        } else if (i9 == 1) {
            ?? r14 = (InterfaceC7631D) this.f9997r;
            AbstractC4759u.m7881Y(obj);
            i9 = r14;
        } else {
            if (i9 != 2) {
                if (i9 != 3) {
                    if (i9 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return c0900b;
                }
                AbstractC4759u.m7881Y(obj);
                m7903z2 = c0900b;
                Throwable m1988a = C0914m.m1988a(m7903z2);
                if (m1988a != null) {
                    AbstractC3046i.m5396d("Hold-to-speed seed failed", m1988a);
                }
                C0307x c0307x = C2880c2.f10222c;
                if (c0307x == null) {
                    AbstractC5444k.m9032l("store");
                    throw null;
                }
                C9536s c9536s = new C9536s(((InterfaceC12339i) c0307x.f990n).getData(), new C2837P(i10, interfaceC2717d, 0));
                C2840Q c2840q = new C2840Q();
                this.f9997r = null;
                this.f9996q = 4;
                return c9536s.mo5838b(c2840q, this) == enumC2975a ? enumC2975a : c0900b;
            }
            AbstractC4759u.m7881Y(obj);
            m7903z3 = c0900b;
            Throwable m1988a2 = C0914m.m1988a(m7903z3);
            if (m1988a2 != null) {
                AbstractC3046i.m5396d("Settings migration failed", m1988a2);
            }
            C2880c2 c2880c23 = C2880c2.f10210a;
            this.f9997r = null;
            this.f9996q = 3;
        }
        m7903z = c0900b;
        i8 = i9;
        Throwable m1988a3 = C0914m.m1988a(m7903z);
        r12 = i8;
        if (m1988a3 != null) {
            AbstractC3046i.m5396d("Device settings carry-over failed", m1988a3);
            r12 = i8;
        }
        Context context2 = this.f9998s;
        C2880c2 c2880c222 = C2880c2.f10210a;
        AbstractC5444k.m9025e(context2);
        this.f9997r = r12;
        this.f9996q = 2;
    }
}
