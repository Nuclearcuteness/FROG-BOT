package p125O4;

import android.content.Context;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: O4.s */
/* loaded from: classes3.dex */
public final class C3442s extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f12434q;

    /* renamed from: r */
    public /* synthetic */ Object f12435r;

    /* renamed from: s */
    public final /* synthetic */ Context f12436s;

    /* renamed from: t */
    public final /* synthetic */ C3371d2 f12437t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3442s(Context context, C3371d2 c3371d2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f12436s = context;
        this.f12437t = c3371d2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3442s) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3442s c3442s = new C3442s(this.f12436s, this.f12437t, interfaceC2717d);
        c3442s.f12435r = obj;
        return c3442s;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f12434q;
        C3371d2 c3371d2 = this.f12437t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                Context context = this.f12436s;
                C3250A c3250a = C3250A.f11730a;
                this.f12434q = 1;
                obj = C3250A.m5752b(context, c3371d2, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            m7903z = (Boolean) obj;
            m7903z.getClass();
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            if (m1988a instanceof CancellationException) {
                throw m1988a;
            }
            C3057n0.f11008a.m5419t("Episode download failed episode=" + c3371d2.f12159g.getDisplayNumber(), m1988a);
        }
        return m7903z instanceof C0913l ? Boolean.FALSE : m7903z;
    }
}
