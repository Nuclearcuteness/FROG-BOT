package p026D;

import java.util.List;
import p041E6.C0900B;
import p050F6.C1157z;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;

/* renamed from: D.w */
/* loaded from: classes3.dex */
public final class C0515w extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C0515w f1821o = new C0515w(1, 0);

    /* renamed from: p */
    public static final C0515w f1822p = new C0515w(1, 1);

    /* renamed from: q */
    public static final C0515w f1823q = new C0515w(1, 2);

    /* renamed from: r */
    public static final C0515w f1824r = new C0515w(1, 3);

    /* renamed from: n */
    public final /* synthetic */ int f1825n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0515w(int i8, int i9) {
        super(i8);
        this.f1825n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f1825n) {
            case 0:
                return C0900B.f3255a;
            case 1:
                ((Number) obj).intValue();
                return null;
            case 2:
                List list = (List) obj;
                return new C0488K(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
            default:
                ((Number) obj).intValue();
                return C1157z.f3959m;
        }
    }
}
