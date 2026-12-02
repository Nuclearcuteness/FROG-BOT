package p300i5;

import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p133P4.C3531v;
import p159S4.AbstractC4092M0;
import p159S4.AbstractC4153h1;
import p159S4.C4086K0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p349o.AbstractC10303E;
import p437y4.C12221l1;

/* renamed from: i5.f8 */
/* loaded from: classes3.dex */
public final class C8099f8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f34290q;

    /* renamed from: r */
    public /* synthetic */ Object f34291r;

    /* renamed from: s */
    public final /* synthetic */ Media f34292s;

    /* renamed from: t */
    public final /* synthetic */ C7893J8 f34293t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8099f8(Media media, C7893J8 c7893j8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34292s = media;
        this.f34293t = c7893j8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8099f8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8099f8 c8099f8 = new C8099f8(this.f34292s, this.f34293t, interfaceC2717d);
        c8099f8.f34291r = obj;
        return c8099f8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b2, code lost:
    
        if (p050F6.AbstractC1147p.m2294F0(p300i5.AbstractC7913L8.f32795a, r2.getStatus()) == false) goto L43;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m7903z;
        Media media;
        Object m19432i;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34290q;
        Media media2 = this.f34292s;
        C7893J8 c7893j8 = this.f34293t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C12221l1 c12221l1 = c7893j8.f32585b;
                this.f34290q = 1;
                m19432i = c12221l1.m19432i(media2, this);
                if (m19432i == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                m19432i = obj;
            }
            m7903z = (List) m19432i;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            if (m1988a instanceof CancellationException) {
                throw m1988a;
            }
            AbstractC10303E.m16440D("Watch next season lookup failed id=", media2.getId(), C3057n0.f11008a, m1988a);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        List list = (List) m7903z;
        C0900B c0900b = C0900B.f3255a;
        if (list != null) {
            ArrayList m7269h = AbstractC4092M0.m7269h(list, media2);
            Set set = AbstractC7913L8.f32795a;
            if (AbstractC5444k.m9023c(media2.getStatus(), "FINISHED") && !AbstractC5444k.m9023c(media2.getFormat(), "MOVIE")) {
                int size = m7269h.size();
                int i9 = 0;
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        i9 = -1;
                        break;
                    }
                    Object obj2 = m7269h.get(i10);
                    i10++;
                    if (((Media) obj2).getId() == media2.getId()) {
                        break;
                    }
                    i9++;
                }
                if (i9 >= 0) {
                    media = (Media) AbstractC1147p.m2302N0(i9 + 1, m7269h);
                    if (media != null) {
                    }
                }
            }
            media = null;
            if (media != null) {
                int id = media.getId();
                String str = (String) AbstractC4153h1.m7341c(m7269h, C4086K0.f14971u).get(new Integer(media.getId()));
                if (str == null) {
                    str = media.getTitle().getPreferred();
                }
                Integer episodes = media2.getEpisodes();
                if (episodes == null || episodes.intValue() <= 0) {
                    episodes = null;
                }
                C8243u2 c8243u2 = new C8243u2(id, episodes, str);
                c7893j8.f32567J = c8243u2;
                C3057n0 c3057n0 = C3057n0.f11008a;
                StringBuilder m517r = AbstractC0203L.m517r(media2.getId(), id, "Watch next season found id=", " next=", " label=");
                m517r.append(str);
                m517r.append(" after=");
                m517r.append(episodes);
                c3057n0.m5415e(m517r.toString());
                C9528m0 c9528m0 = c7893j8.f32587c;
                Object value = c9528m0.getValue();
                C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
                if (c3531v != null) {
                    C3531v c3531v2 = new C3531v(C7851F6.m13456b((C7851F6) c3531v.f12820a, null, 0, null, null, null, null, null, 0L, c8243u2, 0, null, false, false, false, null, null, 267911167));
                    c9528m0.getClass();
                    c9528m0.m15773k(null, c3531v2);
                }
            }
        }
        return c0900b;
    }
}
