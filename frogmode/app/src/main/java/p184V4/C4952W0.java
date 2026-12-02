package p184V4;

import com.anilili.data.model.AiringSchedule;
import com.anilili.data.model.Media;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p039E4.C0799B;
import p039E4.C0812O;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1148q;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p176U5.AbstractC4802a;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p304j$.time.LocalDate;
import p322k7.C9528m0;
import p349o.AbstractC10303E;
import p437y4.C12221l1;

/* renamed from: V4.W0 */
/* loaded from: classes3.dex */
public final class C4952W0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f19902q;

    /* renamed from: r */
    public /* synthetic */ Object f19903r;

    /* renamed from: s */
    public final /* synthetic */ LocalDate f19904s;

    /* renamed from: t */
    public final /* synthetic */ C4954X0 f19905t;

    /* renamed from: u */
    public final /* synthetic */ boolean f19906u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4952W0(LocalDate localDate, C4954X0 c4954x0, boolean z8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f19904s = localDate;
        this.f19905t = c4954x0;
        this.f19906u = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4952W0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4952W0 c4952w0 = new C4952W0(this.f19904s, this.f19905t, this.f19906u, interfaceC2717d);
        c4952w0.f19903r = obj;
        return c4952w0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        LocalDate localDate;
        Throwable th;
        Object m7903z;
        Throwable m1988a;
        List<AiringSchedule> list;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f19902q;
        LocalDate localDate2 = this.f19904s;
        C4954X0 c4954x0 = this.f19905t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            LocalDate minusDays = localDate2.minusDays(1L);
            try {
                C12221l1 c12221l1 = c4954x0.f19908b;
                AbstractC5444k.m9025e(minusDays);
                boolean z8 = this.f19906u;
                this.f19903r = minusDays;
                this.f19902q = 1;
                Serializable m19431h0 = c12221l1.m19431h0(minusDays, 16, z8, this);
                if (m19431h0 == enumC2975a) {
                    return enumC2975a;
                }
                localDate = minusDays;
                obj = m19431h0;
            } catch (Throwable th2) {
                localDate = minusDays;
                th = th2;
                m7903z = AbstractC4759u.m7903z(th);
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                }
                if (m7903z instanceof C0913l) {
                }
                list = (List) m7903z;
                C0900B c0900b = C0900B.f3255a;
                if (list == null) {
                }
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            localDate = (LocalDate) this.f19903r;
            try {
                AbstractC4759u.m7881Y(obj);
            } catch (Throwable th3) {
                th = th3;
                m7903z = AbstractC4759u.m7903z(th);
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                }
                if (m7903z instanceof C0913l) {
                }
                list = (List) m7903z;
                C0900B c0900b2 = C0900B.f3255a;
                if (list == null) {
                }
            }
        }
        m7903z = (List) obj;
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            if (m1988a instanceof CancellationException) {
                throw m1988a;
            }
            C3057n0.f11008a.m5419t("Continue Watching schedule read failed from=" + localDate, m1988a);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        list = (List) m7903z;
        C0900B c0900b22 = C0900B.f3255a;
        if (list == null) {
            return c0900b22;
        }
        ArrayList arrayList = new ArrayList();
        for (AiringSchedule airingSchedule : list) {
            Media media = airingSchedule.getMedia();
            C0911j c0911j = media != null ? new C0911j(new Integer(media.getId()), new C0911j(new Integer(airingSchedule.getEpisode()), new Long(airingSchedule.getAiringAt()))) : null;
            if (c0911j != null) {
                arrayList.add(c0911j);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i9 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            C0911j c0911j2 = (C0911j) obj2;
            Integer num = new Integer(((Number) c0911j2.f3268m).intValue());
            Object obj3 = linkedHashMap.get(num);
            if (obj3 == null) {
                obj3 = new ArrayList();
                linkedHashMap.put(num, obj3);
            }
            ((List) obj3).add((C0911j) c0911j2.f3269n);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC1125G.m2224c0(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), AbstractC1125G.m2232k0((List) entry.getValue()));
        }
        c4954x0.f19925s = localDate2;
        Long l8 = new Long(AbstractC3656a.m6805l());
        C9528m0 c9528m0 = c4954x0.f19927u;
        c9528m0.getClass();
        c9528m0.m15773k(null, l8);
        C9528m0 c9528m02 = c4954x0.f19924r;
        c9528m02.getClass();
        c9528m02.m15773k(null, linkedHashMap2);
        C3057n0 c3057n0 = C3057n0.f11008a;
        int size2 = linkedHashMap2.size();
        Iterable<C0799B> iterable = (Iterable) ((C9528m0) C0812O.f2922j.f40064m).getValue();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            for (C0799B c0799b : iterable) {
                long currentTimeMillis = System.currentTimeMillis() / 1000;
                AbstractC5444k.m9028h(c0799b, "entry");
                if (AbstractC4802a.m7923E(c0799b, linkedHashMap2, currentTimeMillis) != null && (i9 = i9 + 1) < 0) {
                    AbstractC1148q.m2352o0();
                    throw null;
                }
            }
        }
        StringBuilder sb = new StringBuilder("Continue Watching read upcoming from=");
        sb.append(localDate);
        sb.append(" days=16 titles=");
        sb.append(size2);
        sb.append(" hidden=");
        AbstractC10303E.m16441E(sb, i9, c3057n0);
        return c0900b22;
    }
}
