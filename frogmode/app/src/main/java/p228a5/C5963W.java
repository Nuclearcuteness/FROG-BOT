package p228a5;

import com.anilili.data.model.Media;
import com.anilili.data.model.WatchedFilter;
import java.util.List;
import java.util.Set;
import org.chromium.net.UrlRequest;
import p026D.C0481D;
import p026D.C0498f;
import p039E4.AbstractC0855q;
import p039E4.C0799B;
import p039E4.C0848m0;
import p041E6.C0900B;
import p041E6.C0907f;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p186V6.InterfaceC5042c;
import p193W4.C5379n2;
import p195W6.AbstractC5444k;
import p222a.AbstractC5852a;
import p239b5.AbstractC6426z0;
import p239b5.C6377b;
import p239b5.C6379c;
import p239b5.C6381d;
import p239b5.C6383e;
import p239b5.C6385f;
import p239b5.InterfaceC6387g;
import p244c1.C6460o;
import p248c5.AbstractC6526I;
import p259d7.InterfaceC6902m;
import p264e5.AbstractC7027x0;
import p264e5.C6980a;
import p342n0.C10257p;
import p342n0.InterfaceC10251j;
import p359p0.C10516Y;
import p423w7.C11852i;
import p437y4.C12173T1;
import p442z0.AbstractC12295c;

/* renamed from: a5.W */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5963W implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f23611m;

    public /* synthetic */ C5963W(int i8) {
        this.f23611m = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        switch (this.f23611m) {
            case 0:
                EnumC6012u enumC6012u = (EnumC6012u) obj;
                AbstractC5444k.m9028h(enumC6012u, "it");
                return enumC6012u.name();
            case 1:
                EnumC6012u enumC6012u2 = (EnumC6012u) obj;
                AbstractC5444k.m9028h(enumC6012u2, "it");
                return enumC6012u2.name();
            case 2:
                C6006r c6006r = (C6006r) obj;
                AbstractC5444k.m9028h(c6006r, "it");
                return "custom_".concat(AbstractC0855q.m1921b(c6006r.f23861a));
            case 3:
                return ((EnumC6012u) obj).name();
            case 4:
                C0799B c0799b = (C0799B) obj;
                AbstractC5444k.m9028h(c0799b, "it");
                return Integer.valueOf(c0799b.f2861a);
            case 5:
                C5949O0 c5949o0 = (C5949O0) obj;
                AbstractC5444k.m9028h(c5949o0, "it");
                return Integer.valueOf(c5949o0.f23535a);
            case 6:
                C10516Y c10516y = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y, "$this$graphicsLayer");
                c10516y.m16930l(1.16f);
                c10516y.m16931m(1.16f);
                return c0900b;
            case 7:
                InterfaceC6387g interfaceC6387g = (InterfaceC6387g) obj;
                AbstractC5444k.m9028h(interfaceC6387g, "tile");
                if (interfaceC6387g.equals(C6383e.f25796a)) {
                    return "initial";
                }
                if (interfaceC6387g instanceof C6385f) {
                    return "own";
                }
                if (interfaceC6387g.equals(C6379c.f25780a)) {
                    return "phone";
                }
                if (interfaceC6387g.equals(C6381d.f25784a)) {
                    return "tv";
                }
                if (interfaceC6387g instanceof C6377b) {
                    return ((C6377b) interfaceC6387g).f25777a.f5077b;
                }
                throw new C0907f();
            case 8:
                ((Long) obj).getClass();
                List list = AbstractC6426z0.f25929a;
                return c0900b;
            case 9:
                AbstractC5444k.m9028h((Media) obj, "it");
                return Boolean.FALSE;
            case 10:
                return Float.valueOf(((Float) obj).floatValue() - 0.5f);
            case 11:
                return Boolean.valueOf(((Float) obj).floatValue() >= C6460o.m11153c(AbstractC6526I.f26359d));
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                Media media = (Media) obj;
                AbstractC5444k.m9028h(media, "it");
                Set set = C0848m0.f3025a;
                return Boolean.valueOf(C0848m0.m1903c(media, WatchedFilter.STARTED));
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                InterfaceC6902m interfaceC6902m = (InterfaceC6902m) obj;
                AbstractC5444k.m9028h(interfaceC6902m, "it");
                return interfaceC6902m.iterator();
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return obj;
            case AbstractC12295c.f51960e /* 15 */:
                C11852i c11852i = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i, "$this$Json");
                c11852i.f50154c = true;
                return c0900b;
            case 16:
                InterfaceC10251j interfaceC10251j = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j, "$this$focusProperties");
                interfaceC10251j.mo3059h(new C5963W(17));
                return c0900b;
            case 17:
                return C10257p.f43721c;
            case 18:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                AbstractC3234v.m5637h(c3223k, "Catalog filters");
                return c0900b;
            case 19:
                C6980a c6980a = (C6980a) obj;
                AbstractC5444k.m9028h(c6980a, "it");
                return c6980a.f28031a;
            case 20:
                ((Integer) obj).getClass();
                float f8 = AbstractC7027x0.f28337a;
                return c0900b;
            case 21:
                AbstractC5444k.m9028h((C0481D) obj, "$this$item");
                return new C0498f(AbstractC5852a.m9666e(C0481D.f1708b));
            case 22:
                AbstractC5444k.m9028h((C0481D) obj, "$this$item");
                return new C0498f(AbstractC5852a.m9666e(C0481D.f1708b));
            case 23:
                AbstractC5444k.m9028h((C0481D) obj, "$this$item");
                return new C0498f(AbstractC5852a.m9666e(C0481D.f1708b));
            case 24:
                AbstractC5444k.m9028h((C0481D) obj, "$this$item");
                return new C0498f(AbstractC5852a.m9666e(C0481D.f1708b));
            case 25:
                return c0900b;
            case 26:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "it");
                return str;
            case 27:
                C12173T1 c12173t1 = (C12173T1) obj;
                AbstractC5444k.m9028h(c12173t1, "it");
                return Integer.valueOf(c12173t1.f51359a);
            case 28:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "it");
                return str2;
            default:
                C5379n2 c5379n2 = (C5379n2) obj;
                return new C12173T1(c5379n2.f21844a, c5379n2.f21845b);
        }
    }
}
