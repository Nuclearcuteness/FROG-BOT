package p329l5;

import android.content.Context;
import com.google.android.gms.internal.cast.AbstractC6569A;
import java.util.List;
import p041E6.C0900B;
import p059G6.C1329g;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p193W4.C5257D0;
import p193W4.C5359i2;
import p193W4.C5411w;
import p193W4.C5414x;
import p281g4.C7484a;
import p281g4.C7494k;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9053G4;
import p380r4.AbstractC10782i;
import p380r4.C10781h;
import p380r4.C10789p;

/* renamed from: l5.Y4 */
/* loaded from: classes3.dex */
public final class C9808Y4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C5414x f41630q;

    /* renamed from: r */
    public C1329g f41631r;

    /* renamed from: s */
    public int f41632s;

    /* renamed from: t */
    public int f41633t;

    /* renamed from: u */
    public final /* synthetic */ C5359i2 f41634u;

    /* renamed from: v */
    public final /* synthetic */ C5411w f41635v;

    /* renamed from: w */
    public final /* synthetic */ Integer f41636w;

    /* renamed from: x */
    public final /* synthetic */ float f41637x;

    /* renamed from: y */
    public final /* synthetic */ Context f41638y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9808Y4(C5359i2 c5359i2, C5411w c5411w, Integer num, float f8, Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41634u = c5359i2;
        this.f41635v = c5411w;
        this.f41636w = num;
        this.f41637x = f8;
        this.f41638y = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9808Y4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9808Y4(this.f41634u, this.f41635v, this.f41636w, this.f41637x, this.f41638y, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00b1, code lost:
    
        if (r12 != r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0040, code lost:
    
        if (r12 == r0) goto L28;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C1329g m8766n;
        C10781h m11638Q;
        C5414x c5414x;
        int i8;
        String str;
        C10781h m11638Q2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f41633t;
        C0900B c0900b = C0900B.f3255a;
        C5411w c5411w = this.f41635v;
        C5359i2 c5359i2 = this.f41634u;
        Context context = this.f41638y;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            C5257D0 c5257d0 = C5257D0.f21180a;
            this.f41633t = 1;
            obj = C5257D0.f21180a.m8775t(c5359i2, c5411w, false, this);
        } else {
            if (i9 != 1) {
                if (i9 != 2) {
                    if (i9 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return c0900b;
                }
                i8 = this.f41632s;
                m8766n = this.f41631r;
                c5414x = this.f41630q;
                AbstractC4759u.m7881Y(obj);
                if (!(((AbstractC10782i) obj) instanceof C10789p) && (str = (String) c5414x.f22030b.get(new Integer(i8))) != null) {
                    C7494k m13007a = C7484a.m13007a(context);
                    m11638Q2 = AbstractC6569A.m11638Q(context, str, m8766n, (r4 & 8) != 0 ? 0 : 1, false);
                    this.f41630q = null;
                    this.f41631r = null;
                    this.f41633t = 3;
                    obj = m13007a.m13011c(m11638Q2, this);
                }
                return c0900b;
            }
            AbstractC4759u.m7881Y(obj);
        }
        C5414x c5414x2 = (C5414x) obj;
        if (!c5414x2.f22029a.isEmpty()) {
            List list = c5414x2.f22029a;
            int m15193x = AbstractC9053G4.m15193x(this.f41636w, this.f41637x, list.size());
            C5257D0 c5257d02 = C5257D0.f21180a;
            m8766n = C5257D0.m8766n(c5359i2, c5411w.f22018b);
            C7494k m13007a2 = C7484a.m13007a(context);
            m11638Q = AbstractC6569A.m11638Q(context, (String) list.get(m15193x), m8766n, (r4 & 8) != 0 ? 0 : 1, false);
            this.f41630q = c5414x2;
            this.f41631r = m8766n;
            this.f41632s = m15193x;
            this.f41633t = 2;
            Object m13011c = m13007a2.m13011c(m11638Q, this);
            if (m13011c != enumC2975a) {
                c5414x = c5414x2;
                obj = m13011c;
                i8 = m15193x;
                if (!(((AbstractC10782i) obj) instanceof C10789p)) {
                    C7494k m13007a3 = C7484a.m13007a(context);
                    m11638Q2 = AbstractC6569A.m11638Q(context, str, m8766n, (r4 & 8) != 0 ? 0 : 1, false);
                    this.f41630q = null;
                    this.f41631r = null;
                    this.f41633t = 3;
                    obj = m13007a3.m13011c(m11638Q2, this);
                }
            }
            return enumC2975a;
        }
        return c0900b;
    }
}
