package p329l5;

import org.chromium.net.UrlRequest;
import p026D.C0481D;
import p026D.C0498f;
import p041E6.C0900B;
import p041E6.C0911j;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p125O4.C3356a2;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p193W4.C5399s2;
import p195W6.AbstractC5444k;
import p222a.AbstractC5852a;
import p320k5.C9132P2;
import p320k5.C9171T6;
import p320k5.C9426u6;
import p320k5.C9462y6;
import p320k5.EnumC9062H4;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* renamed from: l5.j */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9906j implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f42260m;

    public /* synthetic */ C9906j(int i8) {
        this.f42260m = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f42260m) {
            case 0:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 1:
                return AbstractC10303E.m16467u(((Integer) obj).intValue(), "adult-episode-");
            case 2:
                AbstractC5444k.m9028h((C0481D) obj, "$this$item");
                return new C0498f(AbstractC5852a.m9666e(C0481D.f1708b));
            case 3:
                AbstractC5444k.m9028h((C0481D) obj, "$this$item");
                return new C0498f(AbstractC5852a.m9666e(C0481D.f1708b));
            case 4:
                AbstractC5444k.m9028h((C0481D) obj, "$this$item");
                return new C0498f(AbstractC5852a.m9666e(C0481D.f1708b));
            case 5:
                AbstractC5444k.m9028h((C9132P2) obj, "it");
                return "creator-post";
            case 6:
                AbstractC5444k.m9028h((C0481D) obj, "$this$item");
                return new C0498f(AbstractC5852a.m9666e(C0481D.f1708b));
            case 7:
                AbstractC5444k.m9028h((C0481D) obj, "$this$item");
                return new C0498f(AbstractC5852a.m9666e(C0481D.f1708b));
            case 8:
                AbstractC5444k.m9028h((C0481D) obj, "$this$item");
                return new C0498f(AbstractC5852a.m9666e(C0481D.f1708b));
            case 9:
                AbstractC5444k.m9028h((C0481D) obj, "$this$item");
                return new C0498f(AbstractC5852a.m9666e(C0481D.f1708b));
            case 10:
                AbstractC5444k.m9028h((C0481D) obj, "$this$item");
                return new C0498f(AbstractC5852a.m9666e(C0481D.f1708b));
            case 11:
                AbstractC5444k.m9028h((C0481D) obj, "$this$item");
                return new C0498f(AbstractC5852a.m9666e(C0481D.f1708b));
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                AbstractC5444k.m9028h((C0481D) obj, "$this$item");
                return new C0498f(AbstractC5852a.m9666e(C0481D.f1708b));
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                AbstractC5444k.m9028h((C0481D) obj, "$this$item");
                return new C0498f(AbstractC5852a.m9666e(C0481D.f1708b));
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "it");
                return str;
            case AbstractC12295c.f51960e /* 15 */:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "it");
                return str2;
            case 16:
                ((Boolean) obj).getClass();
                return C0900B.f3255a;
            case 17:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                AbstractC3234v.m5636g(c3223k);
                return C0900B.f3255a;
            case 18:
                C9132P2 c9132p2 = (C9132P2) obj;
                AbstractC5444k.m9028h(c9132p2, "it");
                return Integer.valueOf(c9132p2.f38350a);
            case 19:
                EnumC9062H4 enumC9062H4 = (EnumC9062H4) obj;
                AbstractC5444k.m9028h(enumC9062H4, "it");
                return enumC9062H4.name();
            case 20:
                C3223k c3223k2 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k2, "$this$semantics");
                AbstractC3234v.m5635f(c3223k2, "Parallax intensity");
                return C0900B.f3255a;
            case 21:
                C9171T6 c9171t6 = (C9171T6) obj;
                AbstractC5444k.m9028h(c9171t6, "it");
                return c9171t6.f38577a.m15701d();
            case 22:
                C0911j c0911j = (C0911j) obj;
                AbstractC5444k.m9028h(c0911j, "it");
                return "episode-" + c0911j.f3268m;
            case 23:
                C0911j c0911j2 = (C0911j) obj;
                AbstractC5444k.m9028h(c0911j2, "it");
                return AbstractC5147m.m8427F("episode-", ((C3356a2) c0911j2.f3268m).f12094a);
            case 24:
                C5399s2 c5399s2 = (C5399s2) obj;
                AbstractC5444k.m9028h(c5399s2, "it");
                return new C9426u6(c5399s2.f21974b, c5399s2.f21975c).m15655a(c5399s2.f21973a.f21844a);
            case 25:
                C9462y6 c9462y6 = (C9462y6) obj;
                AbstractC5444k.m9028h(c9462y6, "it");
                return c9462y6.m15701d();
            case 26:
                C3223k c3223k3 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k3, "$this$semantics");
                AbstractC3234v.m5635f(c3223k3, "Show reader controls");
                return C0900B.f3255a;
            case 27:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 28:
                return Integer.valueOf(-((Integer) obj).intValue());
            default:
                C9132P2 c9132p22 = (C9132P2) obj;
                AbstractC5444k.m9028h(c9132p22, "it");
                return Integer.valueOf(c9132p22.f38350a);
        }
    }
}
