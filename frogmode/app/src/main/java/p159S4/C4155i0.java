package p159S4;

import android.support.v4.media.session.C6062z;
import com.anilili.data.model.DiscoverFilters;
import java.util.List;
import java.util.Set;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p050F6.AbstractC1130L;
import p066H4.C1453f;
import p100L4.EnumC2904i2;
import p125O4.C3356a2;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p193W4.AbstractC5343e2;
import p193W4.C5359i2;
import p193W4.C5379n2;
import p193W4.C5399s2;
import p193W4.C5411w;
import p195W6.AbstractC5444k;
import p228a5.C6006r;
import p228a5.EnumC6012u;
import p239b5.AbstractC6426z0;
import p264e5.AbstractC6963J0;
import p264e5.C6961I0;
import p273f5.C7301t1;
import p320k5.C9002A7;
import p320k5.C9038E7;
import p320k5.C9065H7;
import p320k5.C9074I7;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9203X2;
import p320k5.C9214Y4;
import p320k5.C9273e5;
import p320k5.C9388q4;
import p320k5.C9462y6;
import p320k5.EnumC9062H4;
import p395t2.AbstractC10980c;
import p437y4.C12173T1;
import p442z0.AbstractC12295c;

/* renamed from: S4.i0 */
/* loaded from: classes3.dex */
public final class C4155i0 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f15446m;

    /* renamed from: n */
    public final /* synthetic */ Object f15447n;

    /* renamed from: o */
    public final /* synthetic */ Object f15448o;

    public /* synthetic */ C4155i0(Object obj, int i8, Object obj2) {
        this.f15446m = i8;
        this.f15447n = obj;
        this.f15448o = obj2;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        Object obj = this.f15447n;
        Object obj2 = this.f15448o;
        switch (this.f15446m) {
            case 0:
                ((InterfaceC5042c) obj).mo350c((EnumC4098O0) obj2);
                break;
            case 1:
                ((InterfaceC5042c) obj).mo350c(((C3356a2) obj2).f12094a);
                break;
            case 2:
                ((InterfaceC5042c) obj).mo350c((C5359i2) obj2);
                break;
            case 3:
                ((InterfaceC5042c) obj).mo350c((C5411w) obj2);
                break;
            case 4:
                ((InterfaceC5042c) obj).mo350c((C5379n2) obj2);
                break;
            case 5:
                int i8 = AbstractC5343e2.f21676c;
                ((InterfaceC5122Z) obj).setValue(Boolean.FALSE);
                AbstractC10980c.m17936r((C5130d0) obj2, 1);
                break;
            case 6:
                String str = ((C7301t1) obj).f29986a;
                int i9 = AbstractC5343e2.f21676c;
                ((InterfaceC5122Z) obj2).setValue(str);
                break;
            case 7:
                ((InterfaceC5042c) obj).mo350c((EnumC6012u) obj2);
                break;
            case 8:
                ((InterfaceC5042c) ((C6062z) obj).f24121n).mo350c(((C6006r) obj2).f23861a);
                break;
            case 9:
                List list = AbstractC6426z0.f25929a;
                ((InterfaceC5122Z) obj).setValue(null);
                ((InterfaceC5122Z) obj2).setValue(Boolean.TRUE);
                break;
            case 10:
                ((InterfaceC5042c) obj).mo350c(((C1453f) obj2).f5078a);
                break;
            case 11:
                C6961I0 c6961i0 = (C6961I0) obj;
                String str2 = (String) obj2;
                AbstractC5444k.m9028h(str2, "value");
                DiscoverFilters m12260k = c6961i0.m12260k();
                Set<String> genres = c6961i0.m12260k().getGenres();
                List list2 = AbstractC6963J0.f27949a;
                c6961i0.m12254I(DiscoverFilters.copy$default(m12260k, null, genres.contains(str2) ? AbstractC1130L.m2240S(genres, str2) : AbstractC1130L.m2243V(genres, str2), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 2097149, null), 120L);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                ((InterfaceC5042c) obj).mo350c((C12173T1) obj2);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                ((InterfaceC5122Z) obj2).setValue((String) obj);
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                ((InterfaceC5042c) obj).mo350c((EnumC2904i2) obj2);
                break;
            case AbstractC12295c.f51960e /* 15 */:
                ((InterfaceC5042c) obj).mo350c(Long.valueOf(((C9388q4) obj2).f39621a));
                break;
            case 16:
                ((InterfaceC5042c) obj).mo350c((EnumC9062H4) obj2);
                break;
            case 17:
                C9132P2 m15363b = ((C9203X2) obj).m15363b();
                C9181U7 c9181u7 = (C9181U7) obj2;
                c9181u7.f38640b.m15341f(m15363b);
                c9181u7.m15318o(new C9002A7(m15363b.f38350a));
                break;
            case 18:
                ((C9181U7) obj).m15318o(new C9065H7(((C3356a2) obj2).f12094a));
                break;
            case 19:
                ((InterfaceC5122Z) obj2).setValue((C5399s2) obj);
                break;
            case 20:
                ((C9181U7) obj).m15318o(new C9074I7(((C9462y6) obj2).m15701d()));
                break;
            case 21:
                ((InterfaceC5122Z) obj2).setValue((C9462y6) obj);
                break;
            case 22:
                ((C5130d0) obj2).m8390g(((C9273e5) obj).f39089a);
                break;
            default:
                C9214Y4 c9214y4 = (C9214Y4) obj2;
                C9181U7 c9181u72 = (C9181U7) obj;
                c9181u72.m15318o(new C9038E7(c9214y4.f38838b, c9214y4.f38837a, c9214y4.f38840d));
                break;
        }
        return c0900b;
    }
}
