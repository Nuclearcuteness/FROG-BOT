package p162T;

import androidx.compose.material3.internal.AbstractC6091a;
import p008B.C0208P;
import p017C.C0399L;
import p041E6.C0900B;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p170U.C4632s;
import p186V6.InterfaceC5042c;
import p244c1.InterfaceC6447b;

/* renamed from: T.B2 */
/* loaded from: classes3.dex */
public final class C4221B2 {

    /* renamed from: a */
    public final boolean f15814a;

    /* renamed from: b */
    public final C4632s f15815b;

    public C4221B2(boolean z8, InterfaceC6447b interfaceC6447b, EnumC4226C2 enumC4226C2, InterfaceC5042c interfaceC5042c) {
        this.f15814a = z8;
        if (z8 && enumC4226C2 == EnumC4226C2.f15832o) {
            throw new IllegalArgumentException("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true.");
        }
        this.f15815b = new C4632s(enumC4226C2, new C0208P(17, interfaceC6447b), new C0399L(13, interfaceC6447b), AbstractC4216A2.f15802b, interfaceC5042c);
    }

    /* renamed from: a */
    public static Object m7376a(C4221B2 c4221b2, EnumC4226C2 enumC4226C2, AbstractC3103i abstractC3103i) {
        Object m10250b = AbstractC6091a.m10250b(c4221b2.f15815b, enumC4226C2, c4221b2.f15815b.f17959k.m8386f(), abstractC3103i);
        return m10250b == EnumC2975a.f10724m ? m10250b : C0900B.f3255a;
    }

    /* renamed from: b */
    public final Object m7377b(AbstractC3103i abstractC3103i) {
        Object m7376a = m7376a(this, EnumC4226C2.f15830m, abstractC3103i);
        return m7376a == EnumC2975a.f10724m ? m7376a : C0900B.f3255a;
    }

    /* renamed from: c */
    public final boolean m7378c() {
        return this.f15815b.f17955g.getValue() != EnumC4226C2.f15830m;
    }

    /* renamed from: d */
    public final Object m7379d(AbstractC3103i abstractC3103i) {
        if (this.f15814a) {
            throw new IllegalStateException("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.");
        }
        Object m7376a = m7376a(this, EnumC4226C2.f15832o, abstractC3103i);
        return m7376a == EnumC2975a.f10724m ? m7376a : C0900B.f3255a;
    }
}
