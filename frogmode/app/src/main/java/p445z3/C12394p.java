package p445z3;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;

/* renamed from: z3.p */
/* loaded from: classes3.dex */
public final class C12394p extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C12394p f52313o = new C12394p(1, 0);

    /* renamed from: p */
    public static final C12394p f52314p = new C12394p(1, 1);

    /* renamed from: q */
    public static final C12394p f52315q = new C12394p(1, 2);

    /* renamed from: r */
    public static final C12394p f52316r = new C12394p(1, 3);

    /* renamed from: s */
    public static final C12394p f52317s = new C12394p(1, 4);

    /* renamed from: t */
    public static final C12394p f52318t = new C12394p(1, 5);

    /* renamed from: n */
    public final /* synthetic */ int f52319n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12394p(int i8, int i9) {
        super(i8);
        this.f52319n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f52319n) {
            case 0:
                C12367H c12367h = (C12367H) obj;
                AbstractC5444k.m9028h(c12367h, "$this$navOptions");
                c12367h.f52240c = true;
                return C0900B.f3255a;
            case 1:
                AbstractC12403y abstractC12403y = (AbstractC12403y) obj;
                AbstractC5444k.m9028h(abstractC12403y, "destination");
                C12360A c12360a = abstractC12403y.f52356n;
                if (c12360a == null || c12360a.f52187w != abstractC12403y.f52360r) {
                    return null;
                }
                return c12360a;
            case 2:
                AbstractC12403y abstractC12403y2 = (AbstractC12403y) obj;
                AbstractC5444k.m9028h(abstractC12403y2, "destination");
                C12360A c12360a2 = abstractC12403y2.f52356n;
                if (c12360a2 == null || c12360a2.f52187w != abstractC12403y2.f52360r) {
                    return null;
                }
                return c12360a2;
            case 3:
                AbstractC12403y abstractC12403y3 = (AbstractC12403y) obj;
                AbstractC5444k.m9028h(abstractC12403y3, "it");
                return Integer.valueOf(abstractC12403y3.f52360r);
            case 4:
                AbstractC12403y abstractC12403y4 = (AbstractC12403y) obj;
                AbstractC5444k.m9028h(abstractC12403y4, "it");
                if (!(abstractC12403y4 instanceof C12360A)) {
                    return null;
                }
                C12360A c12360a3 = (C12360A) abstractC12403y4;
                return c12360a3.m19574m(c12360a3.f52187w, c12360a3, false, null);
            default:
                C12367H c12367h2 = (C12367H) obj;
                AbstractC5444k.m9028h(c12367h2, "$this$navOptions");
                c12367h2.f52239b = true;
                return C0900B.f3255a;
        }
    }
}
