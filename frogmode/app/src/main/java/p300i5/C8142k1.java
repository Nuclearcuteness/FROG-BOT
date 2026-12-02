package p300i5;

import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.C5132e0;

/* renamed from: i5.k1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8142k1 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f34687m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5044e f34688n;

    /* renamed from: o */
    public final /* synthetic */ Long f34689o;

    /* renamed from: p */
    public final /* synthetic */ C5132e0 f34690p;

    public /* synthetic */ C8142k1(InterfaceC5044e interfaceC5044e, Long l8, C5132e0 c5132e0, int i8) {
        this.f34687m = i8;
        this.f34688n = interfaceC5044e;
        this.f34689o = l8;
        this.f34690p = c5132e0;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5044e interfaceC5044e = this.f34688n;
        C5132e0 c5132e0 = this.f34690p;
        Long l8 = this.f34689o;
        switch (this.f34687m) {
            case 0:
                long longValue = l8.longValue();
                Set set = AbstractC7979T1.f33363a;
                interfaceC5044e.mo3i(Long.valueOf(AbstractC6689e.m11950S(longValue, c5132e0.m8391f())), "manual-outro");
                break;
            default:
                long longValue2 = l8.longValue();
                List list = AbstractC8276x5.f35673a;
                interfaceC5044e.mo3i(Long.valueOf(AbstractC6689e.m11950S(longValue2, c5132e0.m8391f())), "manual-outro");
                break;
        }
        return c0900b;
    }
}
