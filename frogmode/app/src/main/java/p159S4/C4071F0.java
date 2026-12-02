package p159S4;

import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0913l;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p133P4.C3531v;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p437y4.C12221l1;

/* renamed from: S4.F0 */
/* loaded from: classes3.dex */
public final class C4071F0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f14916q;

    /* renamed from: r */
    public /* synthetic */ Object f14917r;

    /* renamed from: s */
    public final /* synthetic */ C4148g f14918s;

    /* renamed from: t */
    public final /* synthetic */ C4077H0 f14919t;

    /* renamed from: u */
    public final /* synthetic */ int f14920u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4071F0(C4148g c4148g, C4077H0 c4077h0, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f14918s = c4148g;
        this.f14919t = c4077h0;
        this.f14920u = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4071F0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4071F0 c4071f0 = new C4071F0(this.f14918s, this.f14919t, this.f14920u, interfaceC2717d);
        c4071f0.f14917r = obj;
        return c4071f0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        Media media;
        C4148g c4148g;
        List list;
        Object obj2;
        Object m19395f;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f14916q;
        C4077H0 c4077h0 = this.f14919t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                int i9 = this.f14920u;
                C12221l1 c12221l1 = c4077h0.f14936b;
                this.f14916q = 1;
                m19395f = C12221l1.m19395f(c12221l1, i9, false, null, this, 6);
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
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        Media media2 = (Media) m7903z;
        int i10 = this.f14920u;
        if (media2 == null) {
            Iterator it = this.f14918s.f15383d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                if (((Media) obj2).getId() == i10) {
                    break;
                }
            }
            media = (Media) obj2;
        } else {
            media = media2;
        }
        List m7263b = media != null ? AbstractC4092M0.m7263b(media) : null;
        if (m7263b == null) {
            m7263b = C1157z.f3959m;
        }
        List list2 = m7263b;
        Object value = c4077h0.f14939e.getValue();
        C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
        C0900B c0900b = C0900B.f3255a;
        if (c3531v != null && (c4148g = (C4148g) c3531v.f12820a) != null && c4148g.f15387h == i10) {
            boolean z8 = media != null && AbstractC4092M0.m7265d(media);
            List list3 = c4148g.f15383d;
            if (media2 == null) {
                list = list3;
            } else {
                List<Media> list4 = list3;
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list4, 10));
                for (Media media3 : list4) {
                    if (media3.getId() == i10) {
                        media3 = media2;
                    }
                    arrayList.add(media3);
                }
                list = arrayList;
            }
            C3531v c3531v2 = new C3531v(C4148g.m7332a(c4148g, null, list2, list, null, 0, z8, null, null, 1781));
            C9528m0 c9528m0 = c4077h0.f14939e;
            c9528m0.getClass();
            c9528m0.m15773k(null, c3531v2);
            c4077h0.m7245i(i10, media != null ? media.getIdMal() : null);
            if (media != null) {
                c4077h0.m7247k(media);
            }
            c4077h0.m7246j(i10);
        }
        return c0900b;
    }
}
