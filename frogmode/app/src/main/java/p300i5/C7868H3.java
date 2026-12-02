package p300i5;

import java.util.List;
import p008B.C0183B;
import p041E6.C0900B;
import p100L4.EnumC2956z;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5444k;

/* renamed from: i5.H3 */
/* loaded from: classes3.dex */
public final class C7868H3 implements InterfaceC5045f {

    /* renamed from: A */
    public final /* synthetic */ Boolean f32387A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5042c f32388B;

    /* renamed from: C */
    public final /* synthetic */ Boolean f32389C;

    /* renamed from: D */
    public final /* synthetic */ InterfaceC5042c f32390D;

    /* renamed from: E */
    public final /* synthetic */ EnumC7890J5 f32391E;

    /* renamed from: F */
    public final /* synthetic */ EnumC7880I5 f32392F;

    /* renamed from: G */
    public final /* synthetic */ InterfaceC5040a f32393G;

    /* renamed from: H */
    public final /* synthetic */ InterfaceC5040a f32394H;

    /* renamed from: m */
    public final /* synthetic */ boolean f32395m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f32396n;

    /* renamed from: o */
    public final /* synthetic */ Float f32397o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5042c f32398p;

    /* renamed from: q */
    public final /* synthetic */ Object f32399q;

    /* renamed from: r */
    public final /* synthetic */ String f32400r;

    /* renamed from: s */
    public final /* synthetic */ List f32401s;

    /* renamed from: t */
    public final /* synthetic */ String f32402t;

    /* renamed from: u */
    public final /* synthetic */ C7847F2 f32403u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5042c f32404v;

    /* renamed from: w */
    public final /* synthetic */ List f32405w;

    /* renamed from: x */
    public final /* synthetic */ String f32406x;

    /* renamed from: y */
    public final /* synthetic */ EnumC2956z f32407y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5042c f32408z;

    public C7868H3(boolean z8, InterfaceC5042c interfaceC5042c, Float f8, InterfaceC5042c interfaceC5042c2, List list, String str, List list2, String str2, C7847F2 c7847f2, InterfaceC5042c interfaceC5042c3, List list3, String str3, EnumC2956z enumC2956z, InterfaceC5042c interfaceC5042c4, Boolean bool, InterfaceC5042c interfaceC5042c5, Boolean bool2, InterfaceC5042c interfaceC5042c6, EnumC7890J5 enumC7890J5, EnumC7880I5 enumC7880I5, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2) {
        this.f32395m = z8;
        this.f32396n = interfaceC5042c;
        this.f32397o = f8;
        this.f32398p = interfaceC5042c2;
        this.f32399q = list;
        this.f32400r = str;
        this.f32401s = list2;
        this.f32402t = str2;
        this.f32403u = c7847f2;
        this.f32404v = interfaceC5042c3;
        this.f32405w = list3;
        this.f32406x = str3;
        this.f32407y = enumC2956z;
        this.f32408z = interfaceC5042c4;
        this.f32387A = bool;
        this.f32388B = interfaceC5042c5;
        this.f32389C = bool2;
        this.f32390D = interfaceC5042c6;
        this.f32391E = enumC7890J5;
        this.f32392F = enumC7880I5;
        this.f32393G = interfaceC5040a;
        this.f32394H = interfaceC5040a2;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, java.util.List] */
    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C0183B c0183b = (C0183B) obj;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h(c0183b, "$this$PlayerOptionsSheet");
        if ((intValue & 6) == 0) {
            intValue |= c5155q.m8520g(c0183b) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC7937O3.m13564n(c0183b, this.f32395m, this.f32396n, this.f32397o, this.f32398p, this.f32399q, this.f32400r, this.f32401s, this.f32402t, this.f32403u, this.f32404v, this.f32405w, this.f32406x, this.f32407y, this.f32408z, this.f32387A, this.f32388B, this.f32389C, this.f32390D, this.f32391E, this.f32392F, this.f32393G, this.f32394H, c5155q, (intValue & 14) | 1073741824);
        }
        return C0900B.f3255a;
    }
}
