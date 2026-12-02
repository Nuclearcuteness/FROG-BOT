package p329l5;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9037E6;
import p320k5.C9132P2;
import p320k5.C9153R6;
import p320k5.C9162S6;
import p320k5.C9426u6;
import p320k5.C9462y6;
import p320k5.EnumC9062H4;
import p423w7.C11862s;

/* renamed from: l5.r6 */
/* loaded from: classes3.dex */
public final class C9985r6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f42735q;

    /* renamed from: r */
    public final /* synthetic */ Context f42736r;

    /* renamed from: s */
    public final /* synthetic */ C9132P2 f42737s;

    /* renamed from: t */
    public final /* synthetic */ int f42738t;

    /* renamed from: u */
    public final /* synthetic */ C9426u6 f42739u;

    /* renamed from: v */
    public final /* synthetic */ List f42740v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f42741w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f42742x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9985r6(Context context, C9132P2 c9132p2, int i8, C9426u6 c9426u6, List list, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42736r = context;
        this.f42737s = c9132p2;
        this.f42738t = i8;
        this.f42739u = c9426u6;
        this.f42740v = list;
        this.f42741w = interfaceC5122Z;
        this.f42742x = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9985r6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9985r6(this.f42736r, this.f42737s, this.f42738t, this.f42739u, this.f42740v, this.f42741w, this.f42742x, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42735q;
        InterfaceC5122Z interfaceC5122Z = this.f42742x;
        InterfaceC5122Z interfaceC5122Z2 = this.f42741w;
        try {
            try {
                try {
                    if (i8 == 0) {
                        AbstractC4759u.m7881Y(obj);
                        interfaceC5122Z2.setValue(Boolean.TRUE);
                        interfaceC5122Z.setValue(Boolean.FALSE);
                        C11862s c11862s = AbstractC9037E6.f37813a;
                        Context context = this.f42736r;
                        int i9 = EnumC9062H4.f37938s.f37946m;
                        C9132P2 c9132p2 = this.f42737s;
                        int i10 = this.f42738t;
                        C9426u6 c9426u6 = this.f42739u;
                        String str = c9426u6.f39800b.f22017a;
                        List<String> list = this.f42740v;
                        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
                        for (String str2 : list) {
                            C9162S6.Companion.getClass();
                            arrayList.add(C9153R6.m15286a(str2, null));
                        }
                        C9462y6 c9462y6 = new C9462y6(i9, c9132p2, i10, str, arrayList, 0L, c9426u6, false, 736);
                        this.f42735q = 1;
                        if (AbstractC9037E6.m15134c(context, c9462y6, this) == enumC2975a) {
                            return enumC2975a;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                    }
                } catch (Exception unused) {
                    interfaceC5122Z.setValue(Boolean.TRUE);
                }
                return C0900B.f3255a;
            } catch (CancellationException e3) {
                throw e3;
            }
        } finally {
            interfaceC5122Z2.setValue(Boolean.FALSE);
        }
    }
}
