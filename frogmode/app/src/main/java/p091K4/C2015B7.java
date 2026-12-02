package p091K4;

import java.util.LinkedHashMap;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3488b;
import p136P7.InterfaceC3590l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10108l;
import p449z7.AbstractC12477K;
import p449z7.C12472F;
import p449z7.C12476J;

/* renamed from: K4.B7 */
/* loaded from: classes3.dex */
public final class C2015B7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C2211P7 f7276q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2015B7(C2211P7 c2211p7, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7276q = c2211p7;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2015B7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2015B7(this.f7276q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C12472F c12472f = new C12472F();
        c12472f.m19719i("https://cdn.jsdelivr.net/gh/DATA_OWNER/media-index@main/data/dub-episodes.json");
        C12476J m2010f = this.f7276q.f8037a.m19710b(c12472f.m19712b()).m2010f();
        try {
            if (!m2010f.m19739e()) {
                throw new IllegalStateException(("Dub episodes HTTP " + m2010f.f52603p).toString());
            }
            AbstractC12477K abstractC12477K = m2010f.f52606s;
            if (abstractC12477K == null) {
                throw new IllegalStateException("Required value was null.");
            }
            InterfaceC3590l mo2384l = abstractC12477K.mo2384l();
            if (mo2384l.mo6574j(2000001L)) {
                throw new IllegalArgumentException("Dub episodes too large");
            }
            LinkedHashMap m16135n0 = AbstractC10108l.m16135n0(mo2384l.mo6583v());
            m2010f.close();
            return m16135n0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC3488b.m6408s(m2010f, th);
                throw th2;
            }
        }
    }
}
