package p264e5;

import android.content.ActivityNotFoundException;
import android.os.Handler;
import android.webkit.WebView;
import com.anilili.data.model.DiscoverFilters;
import com.anilili.data.model.MediaTag;
import com.anilili.data.model.StudioNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p043F.C0966e;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p100L4.C2880c2;
import p100L4.EnumC2932r;
import p109M4.C3057n0;
import p129P.AbstractC3487a;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.C5128c0;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p260e.C6922j;
import p273f5.C7272k;
import p273f5.C7301t1;
import p276g.C7340k;
import p277g0.C7362o;
import p277g0.C7373z;
import p285h.C7523d;
import p293h7.AbstractC7635F;
import p300i5.AbstractC7937O3;
import p300i5.AbstractC7979T1;
import p300i5.AbstractC8276x5;
import p300i5.C7893J8;
import p300i5.C7992U5;
import p300i5.C7994U7;
import p300i5.C8004W;
import p300i5.C8025Y2;
import p300i5.C8047a6;
import p300i5.C8184o3;
import p300i5.EnumC7880I5;
import p300i5.EnumC8040a;
import p300i5.RunnableC7934O0;
import p320k5.C9002A7;
import p320k5.C9074I7;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9193W1;
import p320k5.C9271e3;
import p329l5.C9661I0;
import p329l5.C9697M0;
import p340m7.C10207e;
import p342n0.C10257p;
import p395t2.AbstractC10980c;
import p396t3.C11122w;
import p437y4.C12173T1;
import p442z0.AbstractC12295c;

/* renamed from: e5.Q */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6971Q implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f27975m;

    /* renamed from: n */
    public final /* synthetic */ Object f27976n;

    /* renamed from: o */
    public final /* synthetic */ Object f27977o;

    public /* synthetic */ C6971Q(Object obj, int i8, Object obj2) {
        this.f27975m = i8;
        this.f27976n = obj;
        this.f27977o = obj2;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        int i8 = 0;
        Object obj = C0900B.f3255a;
        Object obj2 = this.f27976n;
        Object obj3 = this.f27977o;
        switch (this.f27975m) {
            case 0:
                String name = ((MediaTag) obj3).getName();
                C6961I0 c6961i0 = (C6961I0) obj2;
                AbstractC5444k.m9028h(name, "value");
                c6961i0.m12254I(c6961i0.m12260k().getExcludedTags().contains(name) ? DiscoverFilters.copy$default(c6961i0.m12260k(), null, null, null, null, AbstractC1130L.m2240S(c6961i0.m12260k().getExcludedTags(), name), null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 2097135, null) : c6961i0.m12260k().getTags().contains(name) ? DiscoverFilters.copy$default(c6961i0.m12260k(), null, null, AbstractC1130L.m2240S(c6961i0.m12260k().getTags(), name), null, AbstractC1130L.m2243V(c6961i0.m12260k().getExcludedTags(), name), null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 2097131, null) : DiscoverFilters.copy$default(c6961i0.m12260k(), null, null, AbstractC1130L.m2243V(c6961i0.m12260k().getTags(), name), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 2097147, null), 120L);
                break;
            case 1:
                ((C6961I0) obj2).m12269t((StudioNode) obj3);
                break;
            case 2:
                if (((C3679c) obj2).m6847i()) {
                    float f8 = AbstractC7027x0.f28337a;
                    ((InterfaceC5122Z) obj3).setValue(Boolean.FALSE);
                    break;
                }
                break;
            case 3:
                ((InterfaceC5042c) obj2).mo350c((C12173T1) obj3);
                break;
            case 4:
                break;
            case 5:
                C6922j c6922j = (C6922j) obj2;
                try {
                    C7523d c7523d = C7523d.f30994a;
                    C7340k c7340k = new C7340k();
                    c7340k.f30124a = c7523d;
                    c6922j.m12217t0(c7340k);
                    break;
                } catch (ActivityNotFoundException unused) {
                    ((InterfaceC5042c) obj3).mo350c("This device has no photo picker.");
                    break;
                }
            case 6:
                ((InterfaceC5042c) obj2).mo350c((C7272k) obj3);
                break;
            case 7:
                C2880c2 c2880c2 = C2880c2.f10210a;
                C2880c2.m5161e0((String) obj2);
                ((InterfaceC5040a) obj3).mo15a();
                break;
            case 8:
                ((InterfaceC5042c) obj2).mo350c(((C7301t1) obj3).f29986a);
                break;
            case 9:
                ((InterfaceC5040a) obj2).mo15a();
                ((C6922j) obj3).m12217t0(null);
                break;
            case 10:
                ((Handler) obj2).post(new RunnableC7934O0(i8, (InterfaceC5122Z) obj3));
                break;
            case 11:
                Set set = AbstractC7979T1.f33363a;
                AbstractC7979T1.m13642v((WebView) ((InterfaceC5122Z) obj3).getValue(), ((C8004W) obj2).f33569a);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                ((InterfaceC5040a) obj2).mo15a();
                ((C8025Y2) obj3).f33664b.mo15a();
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                ((InterfaceC5042c) obj2).mo350c((C7992U5) obj3);
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                if (((EnumC7880I5) obj2) != EnumC7880I5.f32462q) {
                    ((InterfaceC5040a) obj3).mo15a();
                    break;
                }
                break;
            case AbstractC12295c.f51960e /* 15 */:
                float f9 = AbstractC7937O3.f33126a;
                C5128c0 c5128c0 = (C5128c0) obj2;
                int m9570M = AbstractC5779a.m9570M(c5128c0.m8386f());
                List list = (List) obj3;
                C8184o3 c8184o3 = (C8184o3) list.get(AbstractC3487a.m6302F(m9570M, AbstractC1148q.m2343f0(list)));
                c5128c0.m8387g(m9570M);
                if (!c8184o3.f34926b) {
                    c8184o3.f34928d.mo15a();
                    break;
                }
                break;
            case 16:
                AbstractC8276x5.m13810R((C11122w) obj2, (C8047a6) obj3);
                break;
            case 17:
                List list2 = AbstractC8276x5.f35673a;
                ((InterfaceC5122Z) obj2).setValue(Boolean.TRUE);
                AbstractC5147m.m8423B((C5130d0) obj3, 1);
                break;
            case 18:
                ((InterfaceC5042c) obj2).mo350c((EnumC8040a) obj3);
                break;
            case 19:
                C10257p c10257p = (C10257p) obj3;
                ((InterfaceC5122Z) obj2).setValue(Boolean.FALSE);
                try {
                    c10257p.m16366b();
                } catch (Throwable th) {
                    obj = AbstractC4759u.m7903z(th);
                }
                break;
            case 20:
                ((InterfaceC5042c) obj2).mo350c((C7994U7) obj3);
                break;
            case 21:
                ((InterfaceC5122Z) obj3).setValue(Boolean.FALSE);
                C7893J8 c7893j8 = (C7893J8) obj2;
                if (c7893j8.f32601j) {
                    C3057n0.f11008a.m5415e("Watch external player unavailable; built-in player keeps the episode");
                    c7893j8.f32601j = false;
                    break;
                }
                break;
            case 22:
                ((InterfaceC5042c) obj2).mo350c((EnumC2932r) obj3);
                break;
            case 23:
                break;
            case 24:
                AbstractC10980c.m17936r((C5130d0) obj3, 1);
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) obj2;
                if (interfaceC5040a != null) {
                    interfaceC5040a.mo15a();
                    break;
                }
                break;
            case 25:
                C9132P2 c9132p2 = (C9132P2) AbstractC1147p.m2302N0(((C0966e) obj2).m2050j(), (List) ((InterfaceC5122Z) obj3).getValue());
                if (c9132p2 != null) {
                    break;
                }
                break;
            case 26:
                C5130d0 c5130d0 = (C5130d0) obj2;
                C5130d0 c5130d02 = (C5130d0) obj3;
                if (c5130d0.m8389f() > c5130d02.m8389f()) {
                    c5130d02.m8390g(c5130d0.m8389f());
                    break;
                }
                break;
            case 27:
                C9181U7 c9181u7 = (C9181U7) obj2;
                C7362o c7362o = c9181u7.f38641c.f37998f.f30205n;
                ArrayList arrayList = new ArrayList();
                Iterator it = c7362o.iterator();
                while (((C7373z) it).hasNext()) {
                    Object next = ((C7373z) it).next();
                    if (!c9181u7.f38641c.f38000h.contains(((Map.Entry) next).getKey())) {
                        arrayList.add(next);
                    }
                }
                List m2324j1 = AbstractC1147p.m2324j1(arrayList, new C9661I0(i8));
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = m2324j1.iterator();
                while (it2.hasNext()) {
                    C9132P2 m15345m = ((C9193W1) obj3).m15345m(((Number) ((Map.Entry) it2.next()).getKey()).intValue());
                    if (m15345m != null) {
                        arrayList2.add(m15345m);
                    }
                }
                break;
            case 28:
                C9271e3 c9271e3 = (C9271e3) obj3;
                String str = c9271e3.f39086f;
                ((C9181U7) obj2).m15318o(str != null ? new C9074I7(str) : new C9002A7(c9271e3.f39082b));
                break;
            default:
                AbstractC7635F.m13243x((C10207e) obj2, null, null, new C9697M0((C9193W1) obj3, null), 3);
                break;
        }
        return obj;
        return obj;
    }
}
