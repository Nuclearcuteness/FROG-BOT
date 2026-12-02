package p031D4;

import java.util.concurrent.CancellationException;
import p005A4.C0158f;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p266e7.AbstractC7049p;
import p293h7.C7703r;
import p293h7.InterfaceC7631D;
import p313j7.C8944b;
import p313j7.C8947e;

/* renamed from: D4.s */
/* loaded from: classes3.dex */
public final class C0630s extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C8944b f2233q;

    /* renamed from: r */
    public int f2234r;

    /* renamed from: s */
    public final /* synthetic */ C0633v f2235s;

    /* renamed from: t */
    public final /* synthetic */ String f2236t;

    /* renamed from: u */
    public final /* synthetic */ C7703r f2237u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0630s(C0633v c0633v, String str, C7703r c7703r, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f2235s = c0633v;
        this.f2236t = str;
        this.f2237u = c7703r;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0630s) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C0630s(this.f2235s, this.f2236t, this.f2237u, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0044 A[Catch: all -> 0x0016, CancellationException -> 0x0019, TryCatch #2 {CancellationException -> 0x0019, all -> 0x0016, blocks: (B:6:0x0012, B:7:0x003c, B:9:0x0044, B:11:0x004e, B:12:0x0031, B:16:0x0058, B:18:0x005c, B:20:0x00b5, B:21:0x00d7, B:23:0x00db, B:25:0x00df, B:26:0x00e4, B:31:0x0027), top: B:2:0x000c }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0039 -> B:7:0x003c). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C8944b c8944b;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f2234r;
        C0900B c0900b = C0900B.f3255a;
        C7703r c7703r = this.f2237u;
        C0633v c0633v = this.f2235s;
        try {
        } catch (CancellationException e3) {
            throw e3;
        } catch (Throwable th) {
            if (!c7703r.m13342a0()) {
                c7703r.m13318n0(th);
            }
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C8947e c8947e = c0633v.f2246c;
            c8947e.getClass();
            c8944b = new C8944b(c8947e);
            this.f2233q = c8944b;
            this.f2234r = 1;
            obj = c8944b.m14912b(this);
            if (obj == enumC2975a) {
            }
            if (((Boolean) obj).booleanValue()) {
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c8944b = this.f2233q;
        AbstractC4759u.m7881Y(obj);
        if (((Boolean) obj).booleanValue()) {
            InterfaceC0627p interfaceC0627p = (InterfaceC0627p) c8944b.m14913c();
            if (interfaceC0627p instanceof C0626o) {
                C0633v.m1486a(c0633v, ((C0626o) interfaceC0627p).f2228a, this.f2236t, c7703r);
                this.f2233q = c8944b;
                this.f2234r = 1;
                obj = c8944b.m14912b(this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
                if (((Boolean) obj).booleanValue()) {
                }
            } else {
                if (!(interfaceC0627p instanceof C0625n)) {
                    throw new C0907f();
                }
                int i9 = ((C0625n) interfaceC0627p).f2226a;
                String str = ((C0625n) interfaceC0627p).f2227b;
                C0611Z c0611z = new C0611Z(i9, str);
                C3057n0.m5402f(C3057n0.f11008a, "discord", "gateway.closed", AbstractC1125G.m2226e0(new C0911j("code", new Integer(i9)), new C0911j("fatal", Boolean.valueOf(c0611z.m1468a())), new C0911j("reason", AbstractC7049p.m12332D1(120, str))), 8);
                c0633v.m1494i(false);
                if (!c7703r.m13342a0()) {
                    c7703r.m13318n0(new IllegalStateException("Gateway closed " + ((C0625n) interfaceC0627p).f2226a + " before ready"));
                }
                C0158f c0158f = c0633v.f2254k;
                if (c0158f != null) {
                    c0158f.mo350c(c0611z);
                    return c0900b;
                }
            }
        }
        return c0900b;
    }
}
