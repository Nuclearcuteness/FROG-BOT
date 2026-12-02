package p162T;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p295i0.InterfaceC7738q;
import p400u0.AbstractC11205b;
import p408v0.C11428g;

/* renamed from: T.E0 */
/* loaded from: classes.dex */
public final class C4234E0 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f15904n;

    /* renamed from: o */
    public final /* synthetic */ String f15905o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC7738q f15906p;

    /* renamed from: q */
    public final /* synthetic */ long f15907q;

    /* renamed from: r */
    public final /* synthetic */ int f15908r;

    /* renamed from: s */
    public final /* synthetic */ int f15909s;

    /* renamed from: t */
    public final /* synthetic */ Object f15910t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4234E0(Object obj, String str, InterfaceC7738q interfaceC7738q, long j8, int i8, int i9, int i10) {
        super(2);
        this.f15904n = i10;
        this.f15910t = obj;
        this.f15905o = str;
        this.f15906p = interfaceC7738q;
        this.f15907q = j8;
        this.f15908r = i8;
        this.f15909s = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f15904n) {
            case 0:
                ((Number) obj2).intValue();
                int m8587h0 = AbstractC5157r.m8587h0(this.f15908r | 1);
                String str = this.f15905o;
                AbstractC4239F0.m7398b((C11428g) this.f15910t, str, this.f15906p, this.f15907q, (C5155q) obj, m8587h0, this.f15909s);
                break;
            default:
                ((Number) obj2).intValue();
                int m8587h02 = AbstractC5157r.m8587h0(this.f15908r | 1);
                String str2 = this.f15905o;
                AbstractC4239F0.m7397a((AbstractC11205b) this.f15910t, str2, this.f15906p, this.f15907q, (C5155q) obj, m8587h02, this.f15909s);
                break;
        }
        return C0900B.f3255a;
    }
}
