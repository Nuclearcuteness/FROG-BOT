package p337m4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5457x;
import p281g4.C7485b;
import p281g4.C7486c;
import p293h7.InterfaceC7631D;
import p328l4.C9587m;
import p380r4.C10781h;
import p380r4.C10786m;

/* renamed from: m4.d */
/* loaded from: classes.dex */
public final class C10150d extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f43435q;

    /* renamed from: r */
    public final /* synthetic */ C10155i f43436r;

    /* renamed from: s */
    public final /* synthetic */ C5457x f43437s;

    /* renamed from: t */
    public final /* synthetic */ C5457x f43438t;

    /* renamed from: u */
    public final /* synthetic */ C10781h f43439u;

    /* renamed from: v */
    public final /* synthetic */ Object f43440v;

    /* renamed from: w */
    public final /* synthetic */ C5457x f43441w;

    /* renamed from: x */
    public final /* synthetic */ C7486c f43442x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10150d(C10155i c10155i, C5457x c5457x, C5457x c5457x2, C10781h c10781h, Object obj, C5457x c5457x3, C7486c c7486c, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f43436r = c10155i;
        this.f43437s = c5457x;
        this.f43438t = c5457x2;
        this.f43439u = c10781h;
        this.f43440v = obj;
        this.f43441w = c5457x3;
        this.f43442x = c7486c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10150d) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10150d(this.f43436r, this.f43437s, this.f43438t, this.f43439u, this.f43440v, this.f43441w, this.f43442x, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f43435q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C9587m c9587m = (C9587m) this.f43437s.f22113m;
        C7485b c7485b = (C7485b) this.f43438t.f22113m;
        C10786m c10786m = (C10786m) this.f43441w.f22113m;
        this.f43435q = 1;
        Object m16255a = C10155i.m16255a(this.f43436r, c9587m, c7485b, this.f43439u, this.f43440v, c10786m, this.f43442x, this);
        return m16255a == enumC2975a ? enumC2975a : m16255a;
    }
}
