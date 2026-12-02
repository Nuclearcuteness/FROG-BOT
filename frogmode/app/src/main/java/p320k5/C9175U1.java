package p320k5;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p091K4.C1995A1;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p259d7.C6897h;
import p259d7.C6898i;
import p266e7.AbstractC7049p;
import p281g4.C7484a;
import p281g4.C7494k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p300i5.C7903K8;
import p329l5.AbstractC9778V1;

/* renamed from: k5.U1 */
/* loaded from: classes3.dex */
public final class C9175U1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f38593q;

    /* renamed from: r */
    public final /* synthetic */ List f38594r;

    /* renamed from: s */
    public final /* synthetic */ C9193W1 f38595s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9175U1(List list, C9193W1 c9193w1, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38594r = list;
        this.f38595s = c9193w1;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9175U1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9175U1(this.f38594r, this.f38595s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        List list;
        String lowerCase;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f38593q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f38593q = 1;
            if (AbstractC7635F.m13231l(1500L, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        List m2345h0 = AbstractC1148q.m2345h0("ADULT_VIDEO", "HENTAI_ANIME", "HENTAI_MANGA");
        ArrayList arrayList = new ArrayList();
        Iterator it = m2345h0.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            list = this.f38594r;
            if (!hasNext) {
                break;
            }
            AbstractC1154w.m2361v0(arrayList, AbstractC6904o.m12199B0(AbstractC6904o.m12198A0(AbstractC6904o.m12205r0(AbstractC1147p.m2292D0(list), new C1995A1((String) it.next(), 26)), 2)));
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size = arrayList.size();
        int i9 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            arrayList2.add(((C9132P2) obj2).f38361l);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i9 < size2) {
            Object obj3 = arrayList2.get(i9);
            i9++;
            if (!AbstractC7049p.m12354c1((String) obj3)) {
                arrayList3.add(obj3);
            }
        }
        C6898i m12205r0 = AbstractC6904o.m12205r0(AbstractC1147p.m2292D0(list), new C9023D1(2));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C6897h c6897h = new C6897h(m12205r0);
        while (c6897h.hasNext()) {
            Object next = c6897h.next();
            C9132P2 c9132p2 = (C9132P2) next;
            C9227a m15592c = AbstractC9375p0.m15592c(c9132p2);
            if (m15592c == null || (lowerCase = m15592c.m15385b()) == null) {
                lowerCase = c9132p2.f38367r.toLowerCase(Locale.ROOT);
                AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            }
            Object obj4 = linkedHashMap.get(lowerCase);
            if (obj4 == null) {
                obj4 = AbstractC5147m.m8453x(lowerCase, linkedHashMap);
            }
            ((List) obj4).add(next);
        }
        List m2326l1 = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(linkedHashMap.entrySet(), new C7903K8(7, new C9392r(6))), 4);
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = m2326l1.iterator();
        while (it2.hasNext()) {
            C9132P2 c9132p22 = (C9132P2) AbstractC1147p.m2301M0((List) ((Map.Entry) it2.next()).getValue());
            String str = c9132p22 != null ? c9132p22.f38361l : null;
            if (str != null) {
                arrayList4.add(str);
            }
        }
        for (String str2 : AbstractC1147p.m2295G0(AbstractC1147p.m2317c1(arrayList3, arrayList4))) {
            C9193W1 c9193w1 = this.f38595s;
            Context context = c9193w1.f38728b;
            AbstractC5444k.m9027g(context, "access$getAppContext$p(...)");
            C7494k m13007a = C7484a.m13007a(context);
            Context context2 = c9193w1.f38728b;
            AbstractC5444k.m9027g(context2, "access$getAppContext$p(...)");
            m13007a.m13010b(AbstractC9778V1.m15960v(context2, str2, new Integer(320), new Integer(480)));
        }
        return C0900B.f3255a;
    }
}
