package p162T;

import androidx.compose.material3.AbstractC6090a;
import p000A.C0013n;
import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p295i0.InterfaceC7738q;
import p359p0.InterfaceC10521b0;

/* renamed from: T.i3 */
/* loaded from: classes3.dex */
public final class C4373i3 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ InterfaceC7738q f16800n;

    /* renamed from: o */
    public final /* synthetic */ boolean f16801o;

    /* renamed from: p */
    public final /* synthetic */ boolean f16802p;

    /* renamed from: q */
    public final /* synthetic */ C4363g3 f16803q;

    /* renamed from: r */
    public final /* synthetic */ C0013n f16804r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC10521b0 f16805s;

    /* renamed from: t */
    public final /* synthetic */ int f16806t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4373i3(InterfaceC7738q interfaceC7738q, boolean z8, boolean z9, C4363g3 c4363g3, C0013n c0013n, InterfaceC10521b0 interfaceC10521b0, int i8) {
        super(2);
        this.f16800n = interfaceC7738q;
        this.f16801o = z8;
        this.f16802p = z9;
        this.f16803q = c4363g3;
        this.f16804r = c0013n;
        this.f16805s = interfaceC10521b0;
        this.f16806t = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(this.f16806t | 1);
        boolean z8 = this.f16802p;
        C4363g3 c4363g3 = this.f16803q;
        AbstractC6090a.m10248b(this.f16800n, this.f16801o, z8, c4363g3, this.f16804r, this.f16805s, (C5155q) obj, m8587h0);
        return C0900B.f3255a;
    }
}
