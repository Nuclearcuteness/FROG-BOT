package p150R4;

import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.Map;
import java.util.Set;
import org.chromium.net.UrlRequest;
import p008B.AbstractC0203L;
import p009B0.C0305v;
import p041E6.C0900B;
import p066H4.InterfaceC1459l;
import p184V4.C4902B;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5128c0;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p195W6.C5454u;
import p202X4.C5664j;
import p219Z4.C5800D;
import p219Z4.C5816U;
import p228a5.AbstractC5988i;
import p228a5.C5971a;
import p239b5.AbstractC6358I;
import p241b7.AbstractC6437i;
import p244c1.AbstractC6463r;
import p257d5.AbstractC6858D;
import p266e7.AbstractC7049p;
import p295i0.C7735n;
import p300i5.C8253v2;
import p304j$.time.LocalDate;
import p320k5.C9132P2;
import p320k5.C9137P7;
import p322k7.C9528m0;
import p329l5.AbstractC9802X7;
import p329l5.C9765T6;
import p329l5.C9887g7;
import p350o0.C10333c;
import p420w4.C11826u;
import p445z3.C12363D;
import p445z3.C12387i;
import p446z4.EnumC12436d;

/* renamed from: R4.K2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3797K2 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f13752m;

    /* renamed from: n */
    public final /* synthetic */ Object f13753n;

    public /* synthetic */ C3797K2(int i8, Object obj) {
        this.f13752m = i8;
        this.f13753n = obj;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0900B c0900b = C0900B.f3255a;
        Object obj3 = this.f13753n;
        switch (this.f13752m) {
            case 0:
                float floatValue = ((Float) obj2).floatValue();
                ((C0305v) obj).m695a();
                ((C5454u) obj3).f22110m = floatValue;
                break;
            case 1:
                ((C0305v) obj).m695a();
                float m16534g = C10333c.m16534g(((C10333c) obj2).f44133a);
                C4902B c4902b = (C4902B) obj3;
                if (c4902b.m8160c() != null) {
                    C5128c0 c5128c0 = c4902b.f19625f;
                    c5128c0.m8387g(c5128c0.m8386f() + m16534g);
                    c4902b.m8162e();
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                String str2 = (String) obj2;
                C9528m0 c9528m0 = ((C5816U) obj3).f22954b;
                if (AbstractC5444k.m9023c(str2, "anilist")) {
                    C12387i c12387i = EnumC12436d.f52427n;
                    str2 = "AniList";
                } else if (AbstractC5444k.m9023c(str2, "mal")) {
                    C12387i c12387i2 = EnumC12436d.f52427n;
                    str2 = "MyAnimeList";
                }
                C5800D c5800d = new C5800D(str, str2);
                c9528m0.getClass();
                c9528m0.m15773k(null, c5800d);
                break;
            case 3:
                ((Integer) obj2).getClass();
                AbstractC5988i.m9876t((Map) obj3, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                AbstractC5988i.m9868l((C5971a) obj3, (C5155q) obj, AbstractC5157r.m8587h0(9));
                break;
            case 5:
                ((Integer) obj2).getClass();
                AbstractC6358I.m10967d((InterfaceC1459l) obj3, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                AbstractC6858D.m12177j((LocalDate) obj3, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case 7:
                CharSequence charSequence = (CharSequence) obj;
                int intValue = ((Integer) obj2).intValue();
                AbstractC5444k.m9028h(charSequence, "$this$DelimitedRangesSequence");
                int m12353b1 = AbstractC7049p.m12353b1(charSequence, (char[]) obj3, intValue, false);
                if (m12353b1 >= 0) {
                    break;
                }
                break;
            case 8:
                ((Integer) obj2).getClass();
                AbstractC6437i.m11044t((C7735n) obj3, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                AbstractC6577C.m11727o((InterfaceC5044e) obj3, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case 10:
                ((Long) obj2).longValue();
                AbstractC5444k.m9028h((String) obj, "<unused var>");
                ((InterfaceC5042c) obj3).mo350c("Playback stalled");
                break;
            case 11:
                ((Integer) obj2).getClass();
                AbstractC6463r.m11181a((C9137P7) obj3, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                int intValue2 = ((Integer) obj).intValue();
                C9765T6 c9765t6 = (C9765T6) obj2;
                AbstractC5444k.m9028h(c9765t6, "release");
                StringBuilder m8452w = AbstractC5147m.m8452w("sport-game|", ((C9887g7) obj3).f42159a, "|");
                m8452w.append(c9765t6.f41341a);
                m8452w.append("|");
                m8452w.append(c9765t6.f41346f);
                m8452w.append("|");
                m8452w.append(c9765t6.f41344d);
                m8452w.append("|");
                m8452w.append(intValue2);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                ((Integer) obj2).getClass();
                AbstractC9802X7.m15995h((C9132P2) obj3, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            default:
                C8253v2 c8253v2 = (C8253v2) obj;
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                AbstractC5444k.m9028h(c8253v2, "request");
                Set set = C5664j.f22576a;
                String str3 = c8253v2.f35487b;
                String str4 = c8253v2.f35488c;
                AbstractC5444k.m9028h(str4, "category");
                StringBuilder m518s = AbstractC0203L.m518s(C5664j.m9468d(c8253v2.f35486a, str3, str4, "1"), "?autoAdvanced=");
                m518s.append(c8253v2.f35489d);
                m518s.append("&fullscreen=");
                m518s.append(booleanValue);
                C12363D c12363d = (C12363D) obj3;
                c12363d.m19593n(new C11826u(2), m518s.toString());
                break;
        }
        return c0900b;
    }

    public /* synthetic */ C3797K2(Object obj, int i8, int i9) {
        this.f13752m = i9;
        this.f13753n = obj;
    }
}
