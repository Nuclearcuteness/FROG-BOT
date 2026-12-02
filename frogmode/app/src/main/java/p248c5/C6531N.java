package p248c5;

import android.app.Application;
import com.anilili.data.model.CoverImage;
import com.anilili.data.model.Media;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.C1119A;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p281g4.C7484a;
import p281g4.C7494k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;
import p322k7.C9528m0;
import p380r4.C10780g;

/* renamed from: c5.N */
/* loaded from: classes3.dex */
public final class C6531N extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f26375q;

    /* renamed from: r */
    public /* synthetic */ Object f26376r;

    /* renamed from: s */
    public final /* synthetic */ C6532O f26377s;

    /* renamed from: t */
    public final /* synthetic */ boolean f26378t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6531N(C6532O c6532o, boolean z8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f26377s = c6532o;
        this.f26378t = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6531N) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C6531N c6531n = new C6531N(this.f26377s, this.f26378t, interfaceC2717d);
        c6531n.f26376r = obj;
        return c6531n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x005b, code lost:
    
        if (r7.mo13253A(r17) == r2) goto L23;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m7903z;
        Object value;
        C6542g m11525a;
        CoverImage coverImage;
        String best;
        int i8;
        int i9;
        InterfaceC7641I m13224e;
        Object m11522a;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i10 = this.f26375q;
        Media media = null;
        C6532O c6532o = this.f26377s;
        try {
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (i10 == 0) {
            AbstractC4759u.m7881Y(obj);
            m13224e = AbstractC7635F.m13224e((InterfaceC7631D) this.f26376r, null, null, new C6530M(this.f26378t, null), 3);
            C6541f c6541f = c6532o.f26383g;
            this.f26376r = m13224e;
            this.f26375q = 1;
            m11522a = c6541f.m11522a(this);
            if (m11522a == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                m7903z = this.f26376r;
                AbstractC4759u.m7881Y(obj);
                Throwable m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null && (m1988a instanceof CancellationException)) {
                    throw m1988a;
                }
                Media media2 = (Media) (m7903z instanceof C0913l ? null : m7903z);
                C9528m0 c9528m0 = c6532o.f26384h;
                do {
                    value = c9528m0.getValue();
                    C6542g c6542g = (C6542g) value;
                    if (media2 != null) {
                        C6541f c6541f2 = c6532o.f26383g;
                        Media media3 = (c6541f2.f26421d == null || (i9 = c6541f2.f26422e) <= 0 || c6541f2.f26430m % i9 != i9 + (-1)) ? null : (Media) c6541f2.f26428k.m2251l();
                        if (media3 == null) {
                            media3 = (Media) c6541f2.f26427j.m2251l();
                        }
                        m11525a = C6542g.m11525a(c6542g, media2, media3, false, null, null, null, 48);
                    } else {
                        Throwable m1988a2 = C0914m.m1988a(m7903z);
                        if (m1988a2 == null) {
                            m1988a2 = new IllegalStateException("random pool returned no titles");
                        }
                        m11525a = C6542g.m11525a(c6542g, null, null, false, AbstractC3656a.m6793R(m1988a2, EnumC3170a.f11362C, new Object[0], C1119A.f3913m), null, null, 48);
                    }
                } while (!c9528m0.m15771h(value, m11525a));
                if (media2 != null) {
                    C6541f c6541f3 = c6532o.f26383g;
                    int i11 = c6541f3.f26430m;
                    if (c6541f3.f26421d != null && (i8 = c6541f3.f26422e) > 0 && i11 % i8 == i8 - 1) {
                        media = (Media) c6541f3.f26428k.m2251l();
                    }
                    if (media == null) {
                        media = (Media) c6541f3.f26427j.m2251l();
                    }
                    if (media != null && (coverImage = media.getCoverImage()) != null && (best = coverImage.getBest()) != null) {
                        Application application = c6532o.f24855b;
                        AbstractC5444k.m9026f(application, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
                        C7494k m13007a = C7484a.m13007a(application);
                        C10780g c10780g = new C10780g(application);
                        c10780g.f45883c = best;
                        m13007a.m13010b(c10780g.m17337a());
                    }
                }
                return C0900B.f3255a;
            }
            m13224e = (InterfaceC7641I) this.f26376r;
            AbstractC4759u.m7881Y(obj);
            m11522a = obj;
        }
        m7903z = (Media) m11522a;
        this.f26376r = m7903z;
        this.f26375q = 2;
    }
}
