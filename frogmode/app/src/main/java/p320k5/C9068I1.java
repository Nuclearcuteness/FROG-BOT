package p320k5;

import p041E6.C0900B;
import p041E6.C0907f;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p288h2.C7541b;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: k5.I1 */
/* loaded from: classes3.dex */
public final class C9068I1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f37971q;

    /* renamed from: r */
    public final /* synthetic */ C9193W1 f37972r;

    /* renamed from: s */
    public final /* synthetic */ C9059H1 f37973s;

    /* renamed from: t */
    public final /* synthetic */ int f37974t;

    /* renamed from: u */
    public final /* synthetic */ C7541b f37975u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9068I1(C9193W1 c9193w1, C9059H1 c9059h1, int i8, C7541b c7541b, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f37972r = c9193w1;
        this.f37973s = c9059h1;
        this.f37974t = i8;
        this.f37975u = c7541b;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9068I1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9068I1(this.f37972r, this.f37973s, this.f37974t, this.f37975u, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x009f A[RETURN] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m15401e;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f37971q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C9256c8 c9256c8 = C9256c8.f39014a;
        EnumC9062H4 enumC9062H4 = this.f37972r.f38727a;
        C9059H1 c9059h1 = this.f37973s;
        String str = c9059h1.f37918a;
        this.f37971q = 1;
        int ordinal = enumC9062H4.ordinal();
        String str2 = c9059h1.f37919b;
        int i9 = this.f37974t;
        switch (ordinal) {
            case 0:
                m15401e = c9256c8.m15401e(i9, this, str, str2);
                return m15401e != enumC2975a ? enumC2975a : m15401e;
            case 1:
                m15401e = c9256c8.m15402f(i9, this, str, str2);
                if (m15401e != enumC2975a) {
                }
                break;
            case 2:
            case 3:
                m15401e = C9443w5.f39873a.m15675d(enumC9062H4, str, str2, i9, this);
                if (m15401e != enumC2975a) {
                }
                break;
            case 4:
                m15401e = C9352m4.f39410a.m15578b(str, str2, i9, 72, this);
                if (m15401e != enumC2975a) {
                }
                break;
            case 5:
                C9278f0 c9278f0 = C9278f0.f39110a;
                EnumC9348m0 enumC9348m0 = c9059h1.f37920c;
                if (enumC9348m0 == null) {
                    enumC9348m0 = EnumC9348m0.f39378n;
                }
                EnumC9348m0 enumC9348m02 = enumC9348m0;
                EnumC9257d enumC9257d = c9059h1.f37921d;
                if (enumC9257d == null) {
                    enumC9257d = EnumC9257d.f39021o;
                }
                m15401e = AbstractC7635F.m13230k(new C9446x(i9, str, str2, enumC9348m02, enumC9257d, null), this);
                if (m15401e != enumC2975a) {
                }
                break;
            case 6:
            case 7:
                C7541b c7541b = this.f37975u;
                if (c7541b == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                m15401e = AbstractC7635F.m13230k(new C9183V0(c7541b, i9, new C9217Y7(enumC9062H4, null), null), this);
                if (m15401e != enumC2975a) {
                }
                break;
            default:
                throw new C0907f();
        }
    }
}
