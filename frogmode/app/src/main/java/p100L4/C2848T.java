package p100L4;

import java.io.Closeable;
import java.io.File;
import p019C1.C0433c;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p101L5.C2967i;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p129P.AbstractC3488b;
import p136P7.AbstractC3580b;
import p136P7.C3569E;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p176U5.AbstractC4802a;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: L4.T */
/* loaded from: classes3.dex */
public final class C2848T extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f10003q;

    /* renamed from: r */
    public /* synthetic */ Object f10004r;

    /* renamed from: s */
    public final /* synthetic */ File f10005s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2848T(File file, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f10005s = file;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2848T) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2848T c2848t = new C2848T(this.f10005s, interfaceC2717d);
        c2848t.f10004r = obj;
        return c2848t;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        Closeable closeable;
        Throwable th;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f10003q;
        File file = this.f10005s;
        C2804E c2804e = null;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C3569E m6625c = AbstractC3580b.m6625c(AbstractC3580b.m6632j(file));
                try {
                    this.f10004r = m6625c;
                    this.f10003q = 1;
                    C0433c m7919A = AbstractC4802a.m7919A(m6625c);
                    if (m7919A == enumC2975a) {
                        return enumC2975a;
                    }
                    closeable = m6625c;
                    obj = m7919A;
                } catch (Throwable th2) {
                    closeable = m6625c;
                    th = th2;
                    throw th;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) this.f10004r;
                try {
                    AbstractC4759u.m7881Y(obj);
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        AbstractC3488b.m6408s(closeable, th);
                        throw th4;
                    }
                }
            }
            m7903z = (C0433c) obj;
            AbstractC3488b.m6408s(closeable, null);
        } catch (Throwable th5) {
            m7903z = AbstractC4759u.m7903z(th5);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0 c3057n0 = C3057n0.f11008a;
            File parentFile = file.getParentFile();
            c3057n0.m5419t("Profile look unreadable: " + (parentFile != null ? parentFile.getName() : null), m1988a);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        C0433c c0433c = (C0433c) m7903z;
        if (c0433c != null) {
            C2792A c2792a = EnumC2892f2.f10394p;
            String str = (String) c0433c.m1033c(C2880c2.f10338w3);
            c2792a.getClass();
            EnumC2892f2 m5110p = C2792A.m5110p(str);
            Integer num = (Integer) c0433c.m1033c(C2880c2.f10084A3);
            Integer m6800g = AbstractC3656a.m6800g(m5110p, num != null ? num.intValue() : -11743881);
            C2967i c2967i = EnumC2893g.f10408p;
            String str2 = (String) c0433c.m1033c(C2880c2.f10094C3);
            c2967i.getClass();
            String m6809p = AbstractC3656a.m6809p(C2967i.m5253r(str2), (String) c0433c.m1033c(C2880c2.f10099D3), (String) c0433c.m1033c(C2880c2.f10109F3));
            C2967i c2967i2 = EnumC2869a.f10043q;
            String str3 = (String) c0433c.m1033c(C2880c2.f10114G3);
            c2967i2.getClass();
            EnumC2869a m5252q = C2967i.m5252q(str3);
            Boolean bool = (Boolean) c0433c.m1033c(C2880c2.f10119H3);
            c2804e = new C2804E(m6800g, m6809p, m5252q.f10050p, bool != null ? bool.booleanValue() : true);
        }
        return c2804e;
    }
}
