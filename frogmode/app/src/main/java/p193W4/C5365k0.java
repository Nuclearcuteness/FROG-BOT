package p193W4;

import java.util.List;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: W4.k0 */
/* loaded from: classes3.dex */
public final class C5365k0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f21781q;

    /* renamed from: r */
    public /* synthetic */ Object f21782r;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5365k0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5365k0 c5365k0 = new C5365k0(2, interfaceC2717d);
        c5365k0.f21782r = obj;
        return c5365k0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004e  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        String str;
        Throwable th;
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f21781q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            try {
                C5364k c5364k = C5364k.f21771a;
                this.f21782r = "mangadex-updated";
                this.f21781q = 1;
                Object m13230k = AbstractC7635F.m13230k(new C5360j("latestUploadedChapter", null), this);
                if (m13230k == enumC2975a) {
                    return enumC2975a;
                }
                str = "mangadex-updated";
                obj = m13230k;
            } catch (Throwable th2) {
                str = "mangadex-updated";
                th = th2;
                m7903z = AbstractC4759u.m7903z(th);
                C1157z c1157z = C1157z.f3959m;
                if (m7903z instanceof C0913l) {
                }
                return new C0911j(str, m7903z);
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.f21782r;
            try {
                AbstractC4759u.m7881Y(obj);
            } catch (Throwable th3) {
                th = th3;
                m7903z = AbstractC4759u.m7903z(th);
                C1157z c1157z2 = C1157z.f3959m;
                if (m7903z instanceof C0913l) {
                }
                return new C0911j(str, m7903z);
            }
        }
        m7903z = (List) obj;
        C1157z c1157z22 = C1157z.f3959m;
        if (m7903z instanceof C0913l) {
            m7903z = c1157z22;
        }
        return new C0911j(str, m7903z);
    }
}
