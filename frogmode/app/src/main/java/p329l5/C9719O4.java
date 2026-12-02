package p329l5;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9300h2;
import p320k5.C9142Q3;
import p320k5.C9186V3;
import p320k5.C9245b7;
import p320k5.C9285f7;
import p320k5.C9352m4;

/* renamed from: l5.O4 */
/* loaded from: classes3.dex */
public final class C9719O4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C9142Q3 f41056q;

    /* renamed from: r */
    public int f41057r;

    /* renamed from: s */
    public final /* synthetic */ int f41058s;

    /* renamed from: t */
    public final /* synthetic */ C9285f7 f41059t;

    /* renamed from: u */
    public final /* synthetic */ C9245b7 f41060u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f41061v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f41062w;

    /* renamed from: x */
    public final /* synthetic */ C5130d0 f41063x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f41064y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9719O4(int i8, C9285f7 c9285f7, C9245b7 c9245b7, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41058s = i8;
        this.f41059t = c9285f7;
        this.f41060u = c9245b7;
        this.f41061v = interfaceC5122Z;
        this.f41062w = interfaceC5122Z2;
        this.f41063x = c5130d0;
        this.f41064y = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9719O4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9719O4(this.f41058s, this.f41059t, this.f41060u, this.f41061v, this.f41062w, this.f41063x, this.f41064y, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0082, code lost:
    
        if (r7 >= 0) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0070 A[Catch: all -> 0x0016, Exception -> 0x0019, CancellationException -> 0x001c, TryCatch #3 {CancellationException -> 0x001c, Exception -> 0x0019, blocks: (B:7:0x0012, B:8:0x005a, B:10:0x0061, B:12:0x0065, B:13:0x006a, B:15:0x0070, B:21:0x0085, B:24:0x0093, B:17:0x007f, B:36:0x0027, B:37:0x0047, B:42:0x003a), top: B:2:0x000a, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0081 A[SYNTHETIC] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C9142Q3 c9142q3;
        int i8;
        List list;
        Iterator it;
        boolean z8 = true;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f41057r;
        InterfaceC5122Z interfaceC5122Z = this.f41062w;
        InterfaceC5122Z interfaceC5122Z2 = this.f41061v;
        try {
            try {
            } catch (CancellationException e3) {
                throw e3;
            } catch (Exception e8) {
                Set set = AbstractC9790W4.f41535a;
                interfaceC5122Z.setValue(Boolean.TRUE);
                AbstractC9300h2.m15450a("live", "catalogue", AbstractC9300h2.m15451b(e8));
            }
            if (i9 == 0) {
                AbstractC4759u.m7881Y(obj);
                Set set2 = AbstractC9790W4.f41535a;
                interfaceC5122Z2.setValue(Boolean.TRUE);
                interfaceC5122Z.setValue(Boolean.FALSE);
                C9352m4 c9352m4 = C9352m4.f39410a;
                int i10 = this.f41058s;
                this.f41057r = 1;
                obj = c9352m4.m15580f(i10, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i9 != 1) {
                    if (i9 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c9142q3 = this.f41056q;
                    AbstractC4759u.m7881Y(obj);
                    String str = (String) obj;
                    C5130d0 c5130d0 = this.f41063x;
                    if (c9142q3 != null && (list = c9142q3.f38414h) != null) {
                        it = list.iterator();
                        i8 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                i8 = -1;
                                break;
                            }
                            if (AbstractC5444k.m9023c(((C9186V3) it.next()).f38675a, str)) {
                                break;
                            }
                            i8++;
                        }
                    }
                    i8 = 0;
                    Set set3 = AbstractC9790W4.f41535a;
                    c5130d0.m8390g(i8);
                    this.f41064y.setValue(c9142q3);
                    if (c9142q3 == null) {
                        z8 = false;
                    }
                    interfaceC5122Z.setValue(Boolean.valueOf(z8));
                    interfaceC5122Z2.setValue(Boolean.FALSE);
                    return C0900B.f3255a;
                }
                AbstractC4759u.m7881Y(obj);
            }
            C9142Q3 c9142q32 = (C9142Q3) obj;
            C9285f7 c9285f7 = this.f41059t;
            C9245b7 c9245b7 = this.f41060u;
            this.f41056q = c9142q32;
            this.f41057r = 2;
            Object m15446c = c9285f7.m15446c(c9245b7, this);
            if (m15446c != enumC2975a) {
                c9142q3 = c9142q32;
                obj = m15446c;
                String str2 = (String) obj;
                C5130d0 c5130d02 = this.f41063x;
                if (c9142q3 != null) {
                    it = list.iterator();
                    i8 = 0;
                    while (true) {
                        if (it.hasNext()) {
                        }
                        i8++;
                    }
                }
                i8 = 0;
                Set set32 = AbstractC9790W4.f41535a;
                c5130d02.m8390g(i8);
                this.f41064y.setValue(c9142q3);
                if (c9142q3 == null) {
                }
                interfaceC5122Z.setValue(Boolean.valueOf(z8));
                interfaceC5122Z2.setValue(Boolean.FALSE);
                return C0900B.f3255a;
            }
            return enumC2975a;
        } catch (Throwable th) {
            Set set4 = AbstractC9790W4.f41535a;
            interfaceC5122Z2.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
