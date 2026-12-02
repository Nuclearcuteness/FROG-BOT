package p193W4;

import com.anilili.data.model.AiringSchedule;
import com.anilili.data.model.Media;
import java.util.Iterator;
import java.util.List;
import p008B.AbstractC0203L;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p082J4.AbstractC1925s;
import p125O4.C3356a2;
import p129P.AbstractC3487a;
import p159S4.C4108S;
import p184V4.C5000n1;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p228a5.C5963W;
import p257d5.C6871i;
import p261e0.C6928a;

/* renamed from: W4.b1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5330b1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f21586m;

    /* renamed from: n */
    public final /* synthetic */ List f21587n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f21588o;

    public /* synthetic */ C5330b1(int i8, InterfaceC5042c interfaceC5042c, List list) {
        this.f21586m = i8;
        this.f21587n = list;
        this.f21588o = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Object obj2;
        Media media;
        Object obj3;
        C3356a2 c3356a2;
        switch (this.f21586m) {
            case 0:
                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                AbstractC0203L.m501b(interfaceC0425y, null, AbstractC5396s.f21951m, 3);
                AbstractC0203L.m501b(interfaceC0425y, null, AbstractC5396s.f21952n, 3);
                List list = this.f21587n;
                if (list.isEmpty()) {
                    AbstractC0203L.m501b(interfaceC0425y, null, AbstractC5396s.f21953o, 3);
                }
                interfaceC0425y.mo988c(list.size(), null, new C4108S(12, list, false), new C6928a(new C5386p1(1, this.f21588o, list), true, -632812321));
                break;
            case 1:
                C6871i c6871i = (C6871i) obj;
                AbstractC5444k.m9028h(c6871i, "entry");
                Iterator it = this.f21587n.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj2 = it.next();
                        if (AbstractC5444k.m9023c(AbstractC1925s.m3965b((AiringSchedule) obj2), c6871i.f27510a)) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                AiringSchedule airingSchedule = (AiringSchedule) obj2;
                if (airingSchedule != null && (media = airingSchedule.getMedia()) != null) {
                    this.f21588o.mo350c(Integer.valueOf(media.getId()));
                }
                break;
            case 2:
                C6871i c6871i2 = (C6871i) obj;
                AbstractC5444k.m9028h(c6871i2, "entry");
                Iterator it2 = this.f21587n.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        obj3 = it2.next();
                        if (AbstractC5444k.m9023c(AbstractC1925s.m3965b((AiringSchedule) obj3), c6871i2.f27510a)) {
                        }
                    } else {
                        obj3 = null;
                    }
                }
                AiringSchedule airingSchedule2 = (AiringSchedule) obj3;
                if (airingSchedule2 != null) {
                    this.f21588o.mo350c(airingSchedule2);
                }
                break;
            case 3:
                InterfaceC0425y interfaceC0425y2 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y2, "$this$LazyRow");
                List m2326l1 = AbstractC1147p.m2326l1(this.f21587n, 10);
                interfaceC0425y2.mo988c(m2326l1.size(), new C5000n1(new C5963W(27), 19, m2326l1), new C4108S(27, m2326l1, false), new C6928a(new C5386p1(4, this.f21588o, m2326l1), true, -632812321));
                break;
            case 4:
                C0911j c0911j = (C0911j) AbstractC1147p.m2302N0(((Integer) obj).intValue(), this.f21587n);
                if (c0911j != null && (c3356a2 = (C3356a2) c0911j.f3268m) != null) {
                    this.f21588o.mo350c(c3356a2);
                }
                break;
            default:
                int m9570M = AbstractC5779a.m9570M(((Float) obj).floatValue());
                List list2 = this.f21587n;
                this.f21588o.mo350c(list2.get(AbstractC3487a.m6301E(m9570M, 0, AbstractC1148q.m2344g0(list2))));
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C5330b1(InterfaceC5042c interfaceC5042c, List list) {
        this.f21586m = 5;
        this.f21588o = interfaceC5042c;
        this.f21587n = list;
    }
}
