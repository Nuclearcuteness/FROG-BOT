package p329l5;

import org.chromium.net.UrlRequest;
import p026D.C0481D;
import p026D.C0498f;
import p041E6.C0900B;
import p041E6.C0911j;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p186V6.InterfaceC5042c;
import p188W.C5089I;
import p195W6.AbstractC5444k;
import p222a.AbstractC5852a;
import p304j$.time.LocalDate;
import p320k5.AbstractC9053G4;
import p320k5.C9132P2;
import p320k5.C9214Y4;
import p320k5.C9243b5;
import p320k5.C9273e5;
import p333m0.AbstractC10102f;
import p399u.AbstractC11155I;
import p399u.C11191n;
import p407v.AbstractC11365d;
import p442z0.AbstractC12295c;

/* renamed from: l5.h5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9894h5 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f42183m;

    public /* synthetic */ C9894h5(int i8) {
        this.f42183m = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f42183m) {
            case 0:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                AbstractC3234v.m5635f(c3223k, "Continuous reader");
                return C0900B.f3255a;
            case 1:
                C9243b5 c9243b5 = (C9243b5) obj;
                AbstractC5444k.m9028h(c9243b5, "it");
                LocalDate m15191v = AbstractC9053G4.m15191v(c9243b5.f38967d);
                boolean z8 = false;
                if (m15191v != null && m15191v.isAfter(LocalDate.now())) {
                    z8 = true;
                }
                return Boolean.valueOf(!z8);
            case 2:
                C9273e5 c9273e5 = (C9273e5) obj;
                AbstractC5444k.m9028h(c9273e5, "it");
                return Integer.valueOf(c9273e5.f39089a);
            case 3:
                C9243b5 c9243b52 = (C9243b5) obj;
                AbstractC5444k.m9028h(c9243b52, "it");
                return Integer.valueOf(c9243b52.f38964a);
            case 4:
                AbstractC5444k.m9028h((C5089I) obj, "$this$DisposableEffect");
                return new C9612C5(1);
            case 5:
                C9214Y4 c9214y4 = (C9214Y4) obj;
                AbstractC5444k.m9028h(c9214y4, "it");
                return Integer.valueOf(c9214y4.f38837a);
            case 6:
                C9132P2 c9132p2 = (C9132P2) obj;
                AbstractC5444k.m9028h(c9132p2, "it");
                return Integer.valueOf(c9132p2.f38350a);
            case 7:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 8:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 9:
                return Integer.valueOf(((Integer) obj).intValue() / 6);
            case 10:
                return Integer.valueOf(((Integer) obj).intValue() / 6);
            case 11:
                AbstractC5444k.m9028h((C11191n) obj, "$this$AnimatedContent");
                return AbstractC10102f.m16039F0(AbstractC11155I.m18401b(AbstractC11365d.m18587r(160, 0, null, 6), 2), AbstractC11155I.m18402c(AbstractC11365d.m18587r(100, 0, null, 6), 2));
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "it");
                return "recent-".concat(str);
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "it");
                return "adult-category-".concat(str2);
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case AbstractC12295c.f51960e /* 15 */:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 16:
                AbstractC5444k.m9028h((C0481D) obj, "$this$item");
                return new C0498f(AbstractC5852a.m9666e(C0481D.f1708b));
            case 17:
                C9132P2 c9132p22 = (C9132P2) obj;
                AbstractC5444k.m9028h(c9132p22, "it");
                return Integer.valueOf(c9132p22.f38350a);
            case 18:
                AbstractC5444k.m9028h((C9132P2) obj, "it");
                return "poster";
            case 19:
                AbstractC5444k.m9028h((C0481D) obj, "$this$item");
                return new C0498f(AbstractC5852a.m9666e(C0481D.f1708b));
            case 20:
                C3223k c3223k2 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k2, "$this$semantics");
                AbstractC3234v.m5635f(c3223k2, "Clear search");
                return C0900B.f3255a;
            case 21:
                C0911j c0911j = (C0911j) obj;
                AbstractC5444k.m9028h(c0911j, "it");
                return c0911j.f3268m;
            case 22:
                AbstractC5444k.m9028h((C0911j) obj, "it");
                return "panel";
            case 23:
                C10052z1 c10052z1 = (C10052z1) obj;
                AbstractC5444k.m9028h(c10052z1, "it");
                return c10052z1.f43145a;
            case 24:
                C0911j c0911j2 = (C0911j) obj;
                AbstractC5444k.m9028h(c0911j2, "it");
                return Integer.valueOf(((C9132P2) c0911j2.f3268m).f38350a);
            case 25:
                AbstractC5444k.m9028h((C0911j) obj, "it");
                return "poster";
            case 26:
                String str3 = (String) obj;
                AbstractC5444k.m9028h(str3, "it");
                return str3;
            case 27:
                String str4 = (String) obj;
                AbstractC5444k.m9028h(str4, "it");
                return str4;
            case 28:
                String str5 = (String) obj;
                AbstractC5444k.m9028h(str5, "it");
                return str5;
            default:
                String str6 = (String) obj;
                AbstractC5444k.m9028h(str6, "it");
                return "suggested-".concat(str6);
        }
    }
}
