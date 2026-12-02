package p329l5;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.internal.cast.AbstractC6569A;
import java.util.ListIterator;
import p041E6.C0900B;
import p059G6.C1325c;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.InterfaceC5122Z;
import p193W4.C5359i2;
import p193W4.C5399s2;
import p193W4.C5411w;
import p195W6.AbstractC5444k;
import p277g0.C7365r;
import p293h7.InterfaceC7631D;
import p320k5.C9181U7;
import p320k5.C9295g7;
import p320k5.C9399r6;

/* renamed from: l5.t3 */
/* loaded from: classes3.dex */
public final class C10000t3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ int f42862A;

    /* renamed from: q */
    public int f42863q;

    /* renamed from: r */
    public final /* synthetic */ boolean f42864r;

    /* renamed from: s */
    public final /* synthetic */ C5411w f42865s;

    /* renamed from: t */
    public final /* synthetic */ Integer f42866t;

    /* renamed from: u */
    public final /* synthetic */ C5399s2 f42867u;

    /* renamed from: v */
    public final /* synthetic */ Integer f42868v;

    /* renamed from: w */
    public final /* synthetic */ C9181U7 f42869w;

    /* renamed from: x */
    public final /* synthetic */ Context f42870x;

    /* renamed from: y */
    public final /* synthetic */ C9295g7 f42871y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f42872z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10000t3(boolean z8, C5411w c5411w, Integer num, C5399s2 c5399s2, Integer num2, C9181U7 c9181u7, Context context, C9295g7 c9295g7, InterfaceC5122Z interfaceC5122Z, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42864r = z8;
        this.f42865s = c5411w;
        this.f42866t = num;
        this.f42867u = c5399s2;
        this.f42868v = num2;
        this.f42869w = c9181u7;
        this.f42870x = context;
        this.f42871y = c9295g7;
        this.f42872z = interfaceC5122Z;
        this.f42862A = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10000t3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10000t3(this.f42864r, this.f42865s, this.f42866t, this.f42867u, this.f42868v, this.f42869w, this.f42870x, this.f42871y, this.f42872z, this.f42862A, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00d0 A[RETURN] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C5359i2 c5359i2;
        C5411w c5411w;
        Integer num;
        float f8;
        C5399s2 c5399s2;
        C5411w c5411w2;
        String str;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42863q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        if (this.f42864r && (c5359i2 = (C5359i2) this.f42872z.getValue()) != null && (c5411w = this.f42865s) != null) {
            Integer num2 = this.f42866t;
            String str2 = c5411w.f22018b;
            if ((num2 != null || (c5399s2 = this.f42867u) == null || (c5411w2 = c5399s2.f21975c) == null || (str = c5411w2.f22018b) == null || !(!str.equals(str2))) && (num = this.f42868v) != null) {
                int intValue = num.intValue() + 1;
                C7365r c7365r = this.f42869w.f38641c.f38004l;
                if (c7365r == null || !c7365r.isEmpty()) {
                    ListIterator listIterator = c7365r.listIterator();
                    while (true) {
                        C1325c c1325c = (C1325c) listIterator;
                        if (!c1325c.hasNext()) {
                            break;
                        }
                        C9399r6 c9399r6 = (C9399r6) c1325c.next();
                        if (c9399r6.f39667a == this.f42862A && c9399r6.f39668b == intValue) {
                            break;
                        }
                    }
                }
                Context context = this.f42870x;
                AbstractC5444k.m9028h(context, "context");
                SharedPreferences sharedPreferences = context.getSharedPreferences("frog_manga_v1", 0);
                String m8427F = AbstractC5147m.m8427F("page_", AbstractC3487a.m6337i0(str2.hashCode(), 16));
                Integer valueOf = sharedPreferences.contains(m8427F) ? Integer.valueOf(sharedPreferences.getInt(m8427F, 0)) : null;
                C9295g7 c9295g7 = this.f42871y;
                if (c9295g7 != null) {
                    C9295g7 c9295g72 = c9295g7.f39192a == intValue ? c9295g7 : null;
                    if (c9295g72 != null) {
                        f8 = c9295g72.f39193b;
                        this.f42863q = 1;
                        if (AbstractC6569A.m11647Z(this.f42870x, c5359i2, c5411w, valueOf, f8, this) != enumC2975a) {
                            return enumC2975a;
                        }
                    }
                }
                f8 = 0.0f;
                this.f42863q = 1;
                if (AbstractC6569A.m11647Z(this.f42870x, c5359i2, c5411w, valueOf, f8, this) != enumC2975a) {
                    break;
                }
            }
        }
        return c0900b;
    }
}
