package p162T;

import androidx.compose.material3.AbstractC6090a;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p295i0.InterfaceC7738q;

/* renamed from: T.h3 */
/* loaded from: classes3.dex */
public final class C4368h3 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ boolean f16731n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f16732o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC7738q f16733p;

    /* renamed from: q */
    public final /* synthetic */ boolean f16734q;

    /* renamed from: r */
    public final /* synthetic */ C4363g3 f16735r;

    /* renamed from: s */
    public final /* synthetic */ int f16736s;

    /* renamed from: t */
    public final /* synthetic */ int f16737t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4368h3(boolean z8, InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, boolean z9, C4363g3 c4363g3, int i8, int i9) {
        super(2);
        this.f16731n = z8;
        this.f16732o = interfaceC5042c;
        this.f16733p = interfaceC7738q;
        this.f16734q = z9;
        this.f16735r = c4363g3;
        this.f16736s = i8;
        this.f16737t = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(this.f16736s | 1);
        boolean z8 = this.f16734q;
        AbstractC6090a.m10247a(this.f16731n, this.f16732o, this.f16733p, z8, this.f16735r, (C5155q) obj, m8587h0, this.f16737t);
        return C0900B.f3255a;
    }
}
