package p175U4;

import java.util.ArrayList;
import p041E6.C0900B;
import p125O4.C3361b2;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p186V6.InterfaceC5044e;
import p188W.C5155q;
import p213Y6.AbstractC5779a;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p329l5.AbstractC9790W4;
import p359p0.C10548x;
import p408v0.C11428g;

/* renamed from: U4.s */
/* loaded from: classes3.dex */
public final class C4794s implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f19009m;

    /* renamed from: n */
    public final /* synthetic */ int f19010n;

    /* renamed from: o */
    public final /* synthetic */ Object f19011o;

    public C4794s(int i8, C9180U6 c9180u6) {
        this.f19009m = 1;
        this.f19010n = i8;
        this.f19011o = c9180u6;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f19009m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4237E3.m7395b(((C3361b2) ((ArrayList) this.f19011o).get(this.f19010n)).f12112a, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 0, 0, 131070);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C11428g m9601u = AbstractC5779a.m9601u();
                    C9180U6 c9180u6 = (C9180U6) this.f19011o;
                    AbstractC4239F0.m7398b(m9601u, null, null, this.f19010n > 0 ? c9180u6.f38630k : C10548x.m17061c(0.35f, c9180u6.f38631l), c5155q2, 48, 4);
                }
                break;
            default:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC9790W4.m15977b((C9181U7) this.f19011o, this.f19010n, c5155q3, 0);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C4794s(Object obj, int i8, int i9) {
        this.f19009m = i9;
        this.f19011o = obj;
        this.f19010n = i8;
    }
}
