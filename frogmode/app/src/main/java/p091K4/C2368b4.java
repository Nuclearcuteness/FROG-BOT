package p091K4;

import com.anilili.data.model.Media;
import java.util.Set;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.C1120B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p241b7.C6434f;
import p247c4.C6505n;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7643J;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;
import p357o7.ExecutorC10362d;

/* renamed from: K4.b4 */
/* loaded from: classes3.dex */
public final class C2368b4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f8531q;

    /* renamed from: r */
    public int f8532r;

    /* renamed from: s */
    public /* synthetic */ Object f8533s;

    /* renamed from: t */
    public final /* synthetic */ C2382c4 f8534t;

    /* renamed from: u */
    public final /* synthetic */ Media f8535u;

    /* renamed from: v */
    public final /* synthetic */ int f8536v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2368b4(int i8, C2382c4 c2382c4, InterfaceC2717d interfaceC2717d, Media media) {
        super(2, interfaceC2717d);
        this.f8534t = c2382c4;
        this.f8535u = media;
        this.f8536v = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2368b4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2368b4 c2368b4 = new C2368b4(this.f8536v, this.f8534t, interfaceC2717d, this.f8535u);
        c2368b4.f8533s = obj;
        return c2368b4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0055, code lost:
    
        if (r11 == r0) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7641I m13224e;
        int i8;
        int intValue;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f8532r;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f8533s;
            C2382c4 c2382c4 = this.f8534t;
            c2382c4.f8638v.getClass();
            int m11354j = C6505n.m11354j(this.f8535u);
            ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
            int i10 = this.f8536v;
            C7643J m13224e2 = AbstractC7635F.m13224e(interfaceC7631D, executorC10362d, null, new C2354a4(c2382c4, i10, m11354j, null), 2);
            m13224e = AbstractC7635F.m13224e(interfaceC7631D, executorC10362d, null, new C2327Y3(c2382c4, i10, m11354j, null), 2);
            this.f8533s = m13224e;
            this.f8532r = 1;
            obj = m13224e2.m13329C(this);
        } else {
            if (i9 != 1) {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i8 = this.f8531q;
                AbstractC4759u.m7881Y(obj);
                intValue = ((Number) obj).intValue();
                if (i8 != 0 && intValue == 0) {
                    throw new IllegalStateException("Zoko has no entry for this title");
                }
                Set set = C1120B.f3914m;
                Set m2337w1 = i8 <= 0 ? AbstractC1147p.m2337w1(new C6434f(1, i8, 1)) : set;
                if (intValue > 0) {
                    set = AbstractC1147p.m2337w1(new C6434f(1, intValue, 1));
                }
                return new C2328Y4(m2337w1, set);
            }
            m13224e = (InterfaceC7641I) this.f8533s;
            AbstractC4759u.m7881Y(obj);
        }
        int intValue2 = ((Number) obj).intValue();
        this.f8533s = null;
        this.f8531q = intValue2;
        this.f8532r = 2;
        Object mo13253A = m13224e.mo13253A(this);
        if (mo13253A != enumC2975a) {
            i8 = intValue2;
            obj = mo13253A;
            intValue = ((Number) obj).intValue();
            if (i8 != 0) {
            }
            Set set2 = C1120B.f3914m;
            if (i8 <= 0) {
            }
            if (intValue > 0) {
            }
            return new C2328Y4(m2337w1, set2);
        }
        return enumC2975a;
    }
}
