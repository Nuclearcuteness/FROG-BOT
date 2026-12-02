package p145R;

import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.C5128c0;
import p195W6.C5434a;
import p293h7.AbstractC7635F;

/* renamed from: R.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C3714b extends C5434a implements InterfaceC5044e {
    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        float floatValue = ((Number) obj).floatValue();
        C3719g c3719g = (C3719g) this.f22085m;
        float f8 = 0.0f;
        if (!c3719g.m6880b()) {
            if (c3719g.m6879a() > c3719g.f13495g.m8386f()) {
                ((InterfaceC5040a) c3719g.f13490b.getValue()).mo15a();
            }
            AbstractC7635F.m13243x(c3719g.f13489a, null, null, new C3718f(c3719g, 0.0f, null), 3);
            C5128c0 c5128c0 = c3719g.f13494f;
            if (c5128c0.m8386f() == 0.0f || floatValue < 0.0f) {
                floatValue = 0.0f;
            }
            c5128c0.m8387g(0.0f);
            f8 = floatValue;
        }
        return new Float(f8);
    }
}
