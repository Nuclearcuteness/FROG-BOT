package p399u;

import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p244c1.C6457l;
import p407v.AbstractC11365d;

/* renamed from: u.c */
/* loaded from: classes3.dex */
public final class C11176c extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C11176c f47535o = new C11176c(1, 0);

    /* renamed from: p */
    public static final C11176c f47536p = new C11176c(1, 1);

    /* renamed from: q */
    public static final C11176c f47537q = new C11176c(1, 2);

    /* renamed from: r */
    public static final C11176c f47538r = new C11176c(1, 3);

    /* renamed from: s */
    public static final C11176c f47539s = new C11176c(1, 4);

    /* renamed from: t */
    public static final C11176c f47540t = new C11176c(1, 5);

    /* renamed from: u */
    public static final C11176c f47541u = new C11176c(1, 6);

    /* renamed from: v */
    public static final C11176c f47542v = new C11176c(1, 7);

    /* renamed from: w */
    public static final C11176c f47543w = new C11176c(1, 8);

    /* renamed from: n */
    public final /* synthetic */ int f47544n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11176c(int i8, int i9) {
        super(i8);
        this.f47544n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f47544n) {
            case 0:
                return obj;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 2:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return bool2;
            case 3:
                return obj;
            case 4:
                return AbstractC11365d.m18586q(0.0f, 0.0f, 7, null);
            case 5:
                ((Number) obj).intValue();
                return 0;
            case 6:
                long j8 = ((C6457l) obj).f25998a;
                return new C6457l(AbstractC3487a.m6332g(0, 0));
            case 7:
                ((Number) obj).intValue();
                return 0;
            default:
                return AbstractC11155I.f47477c;
        }
    }
}
