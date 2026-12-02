package p159S4;

import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p133P4.C3531v;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p437y4.C12221l1;

/* renamed from: S4.A0 */
/* loaded from: classes3.dex */
public final class C4056A0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f14842q;

    /* renamed from: r */
    public /* synthetic */ Object f14843r;

    /* renamed from: s */
    public final /* synthetic */ Media f14844s;

    /* renamed from: t */
    public final /* synthetic */ C4077H0 f14845t;

    /* renamed from: u */
    public final /* synthetic */ int f14846u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4056A0(int i8, InterfaceC2717d interfaceC2717d, C4077H0 c4077h0, Media media) {
        super(2, interfaceC2717d);
        this.f14844s = media;
        this.f14845t = c4077h0;
        this.f14846u = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4056A0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4056A0 c4056a0 = new C4056A0(this.f14846u, interfaceC2717d, this.f14845t, this.f14844s);
        c4056a0.f14843r = obj;
        return c4056a0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        Integer num;
        C4148g c4148g;
        Double d8;
        Object m19395f;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f14842q;
        C4077H0 c4077h0 = this.f14845t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                int i9 = this.f14846u;
                C12221l1 c12221l1 = c4077h0.f14936b;
                Long l8 = new Long(7200000L);
                this.f14842q = 1;
                m19395f = C12221l1.m19395f(c12221l1, i9, false, l8, this, 2);
                if (m19395f == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                m19395f = obj;
            }
            m7903z = (Media) m19395f;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null && (m1988a instanceof CancellationException)) {
            throw m1988a;
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        Media media = (Media) m7903z;
        C0900B c0900b = C0900B.f3255a;
        if (media != null && !media.equals(this.f14844s) && (num = c4077h0.f14943i) != null) {
            int intValue = num.intValue();
            int i10 = this.f14846u;
            if (intValue == i10) {
                C9528m0 c9528m0 = c4077h0.f14939e;
                Object value = c9528m0.getValue();
                C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
                if (c3531v != null && (c4148g = (C4148g) c3531v.f12820a) != null && c4148g.f15380a.getId() == i10) {
                    List list = c4148g.f15381b;
                    Iterator it = list.iterator();
                    if (it.hasNext()) {
                        double number = ((EpisodeItem) it.next()).getNumber();
                        while (it.hasNext()) {
                            number = Math.max(number, ((EpisodeItem) it.next()).getNumber());
                        }
                        d8 = new Double(number);
                    } else {
                        d8 = null;
                    }
                    double doubleValue = d8 != null ? d8.doubleValue() : 0.0d;
                    List m7263b = AbstractC4092M0.m7263b(media);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : m7263b) {
                        if (((EpisodeItem) obj2).getNumber() > doubleValue) {
                            arrayList.add(obj2);
                        }
                    }
                    boolean z8 = c4148g.f15387h == i10;
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    StringBuilder m517r = AbstractC0203L.m517r(i10, arrayList.size(), "Detail revalidated anilistId=", " newEpisodes=", " onShow=");
                    m517r.append(z8);
                    c3057n0.m5415e(m517r.toString());
                    List<Media> list2 = c4148g.f15383d;
                    ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                    for (Media media2 : list2) {
                        if (media2.getId() == i10) {
                            media2 = media;
                        }
                        arrayList2.add(media2);
                    }
                    if (z8) {
                        list = AbstractC1147p.m2317c1(list, arrayList);
                    }
                    C3531v c3531v2 = new C3531v(C4148g.m7332a(c4148g, media, list, arrayList2, null, 0, false, null, null, 2036));
                    c9528m0.getClass();
                    c9528m0.m15773k(null, c3531v2);
                    if (z8 && !arrayList.isEmpty()) {
                        c4077h0.m7245i(i10, media.getIdMal());
                    }
                }
            }
        }
        return c0900b;
    }
}
