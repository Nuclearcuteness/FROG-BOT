package p150R4;

import com.anilili.data.model.Media;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p247c4.AbstractC6513v;
import p295i0.InterfaceC7738q;

/* renamed from: R4.i3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3901i3 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14243m = 0;

    /* renamed from: n */
    public final /* synthetic */ String f14244n;

    /* renamed from: o */
    public final /* synthetic */ int f14245o;

    /* renamed from: p */
    public final /* synthetic */ int f14246p;

    /* renamed from: q */
    public final /* synthetic */ int f14247q;

    /* renamed from: r */
    public final /* synthetic */ Object f14248r;

    /* renamed from: s */
    public final /* synthetic */ Object f14249s;

    public /* synthetic */ C3901i3(Media media, InterfaceC7738q interfaceC7738q, int i8, int i9, String str, int i10) {
        this.f14248r = media;
        this.f14249s = interfaceC7738q;
        this.f14245o = i8;
        this.f14246p = i9;
        this.f14244n = str;
        this.f14247q = i10;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f14243m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                int m8587h0 = AbstractC5157r.m8587h0(this.f14247q | 1);
                AbstractC3780G1.m7004T((Media) this.f14248r, (InterfaceC7738q) this.f14249s, this.f14245o, this.f14246p, this.f14244n, c5155q, m8587h0);
                break;
            default:
                int m8587h02 = AbstractC5157r.m8587h0(this.f14246p | 1);
                AbstractC6513v.m11413h(this.f14244n, (InterfaceC5042c) this.f14248r, this.f14245o, (String) this.f14249s, c5155q, m8587h02, this.f14247q);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3901i3(String str, InterfaceC5042c interfaceC5042c, int i8, String str2, int i9, int i10) {
        this.f14244n = str;
        this.f14248r = interfaceC5042c;
        this.f14245o = i8;
        this.f14249s = str2;
        this.f14246p = i9;
        this.f14247q = i10;
    }
}
