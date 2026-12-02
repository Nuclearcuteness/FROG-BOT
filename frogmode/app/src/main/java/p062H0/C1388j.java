package p062H0;

import java.util.LinkedHashMap;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;

/* renamed from: H0.j */
/* loaded from: classes.dex */
public final class C1388j extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: o */
    public static final C1388j f4885o = new C1388j(0, 0);

    /* renamed from: p */
    public static final C1388j f4886p = new C1388j(0, 1);

    /* renamed from: q */
    public static final C1388j f4887q = new C1388j(0, 2);

    /* renamed from: n */
    public final /* synthetic */ int f4888n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1388j(int i8, int i9) {
        super(i8);
        this.f4888n = i9;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f4888n) {
            case 0:
                return new C1351G(2);
            case 1:
                return new LinkedHashMap();
            default:
                return new C1351G(3);
        }
    }
}
