package p300i5;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.C6076b;
import java.util.List;
import p041E6.C0900B;
import p141Q4.C3679c;
import p186V6.InterfaceC5044e;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.C5155q;
import p295i0.C7723b;
import p295i0.C7735n;

/* renamed from: i5.C4 */
/* loaded from: classes3.dex */
public final class C7819C4 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ C3679c f32039m;

    /* renamed from: n */
    public final /* synthetic */ boolean f32040n;

    /* renamed from: o */
    public final /* synthetic */ boolean f32041o;

    /* renamed from: p */
    public final /* synthetic */ C5136g0 f32042p;

    /* renamed from: q */
    public final /* synthetic */ C5136g0 f32043q;

    /* renamed from: r */
    public final /* synthetic */ C5132e0 f32044r;

    /* renamed from: s */
    public final /* synthetic */ C5132e0 f32045s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f32046t;

    public C7819C4(C3679c c3679c, boolean z8, boolean z9, C5136g0 c5136g0, C5136g0 c5136g02, C5132e0 c5132e0, C5132e0 c5132e02, C5136g0 c5136g03) {
        this.f32039m = c3679c;
        this.f32040n = z8;
        this.f32041o = z9;
        this.f32042p = c5136g0;
        this.f32043q = c5136g02;
        this.f32044r = c5132e0;
        this.f32045s = c5132e02;
        this.f32046t = c5136g03;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else if (this.f32039m.m6847i() && this.f32040n && !this.f32041o) {
            List list = AbstractC8276x5.f35673a;
            if (((Boolean) this.f32042p.getValue()).booleanValue() && !((Boolean) this.f32043q.getValue()).booleanValue()) {
                AbstractC8197p6.m13782e(this.f32044r.m8391f(), this.f32045s.m8391f(), ((Boolean) this.f32046t.getValue()).booleanValue(), AbstractC6075a.m10197h(C6076b.f24403a.mo590a(C7735n.f31624m, C7723b.f31600n), AbstractC8207q6.f35152a), c5155q, 0);
            }
        }
        return C0900B.f3255a;
    }
}
