package p320k5;

import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p050F6.C1157z;
import p068H7.C1497g;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p266e7.AbstractC7056w;
import p293h7.InterfaceC7631D;
import p449z7.C12470D;
import p449z7.C12472F;

/* renamed from: k5.h8 */
/* loaded from: classes3.dex */
public final class C9306h8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f39219q;

    /* renamed from: r */
    public final /* synthetic */ C9099L5 f39220r;

    /* renamed from: s */
    public final /* synthetic */ EnumC9062H4 f39221s;

    /* renamed from: t */
    public final /* synthetic */ int f39222t;

    /* renamed from: u */
    public final /* synthetic */ String f39223u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9306h8(C9099L5 c9099l5, EnumC9062H4 enumC9062H4, int i8, String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39220r = c9099l5;
        this.f39221s = enumC9062H4;
        this.f39222t = i8;
        this.f39223u = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9306h8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9306h8(this.f39220r, this.f39221s, this.f39222t, this.f39223u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C9099L5 c9099l5 = this.f39220r;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39219q;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                String m12388F0 = AbstractC7056w.m12388F0(AbstractC9326j8.m15540e(this.f39222t, c9099l5.f38186d, "subtitles", this.f39221s), "{imdb}", this.f39223u, false);
                C12472F c12472f = new C12472F();
                c12472f.m19719i(m12388F0);
                c12472f.m19715e("Accept", "application/json");
                C1497g m19712b = c12472f.m19712b();
                C12470D c12470d = (C12470D) AbstractC9326j8.f39295a.getValue();
                C9296g8 c9296g8 = new C9296g8(c9099l5, 0);
                this.f39219q = 1;
                obj = AbstractC9053G4.m15176g(c12470d, m19712b, c9296g8, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            return (List) obj;
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception unused) {
            return C1157z.f3959m;
        }
    }
}
