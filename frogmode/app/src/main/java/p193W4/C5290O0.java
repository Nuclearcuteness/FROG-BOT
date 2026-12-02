package p193W4;

import android.content.Context;
import android.widget.Toast;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p257d5.C6871i;
import p293h7.InterfaceC7631D;

/* renamed from: W4.O0 */
/* loaded from: classes3.dex */
public final class C5290O0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public String f21403q;

    /* renamed from: r */
    public int f21404r;

    /* renamed from: s */
    public final /* synthetic */ C6871i f21405s;

    /* renamed from: t */
    public final /* synthetic */ List f21406t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5042c f21407u;

    /* renamed from: v */
    public final /* synthetic */ Context f21408v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f21409w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5290O0(C6871i c6871i, List list, InterfaceC5042c interfaceC5042c, Context context, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21405s = c6871i;
        this.f21406t = list;
        this.f21407u = interfaceC5042c;
        this.f21408v = context;
        this.f21409w = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5290O0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5290O0(this.f21405s, this.f21406t, this.f21407u, this.f21408v, this.f21409w, interfaceC2717d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00e0 A[Catch: all -> 0x00c9, Exception -> 0x00cb, TryCatch #6 {Exception -> 0x00cb, all -> 0x00c9, blocks: (B:8:0x0097, B:9:0x009d, B:11:0x00a3, B:13:0x00b6, B:17:0x00ce, B:19:0x00e0, B:25:0x00e6, B:49:0x008e), top: B:48:0x008e }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e6 A[Catch: all -> 0x00c9, Exception -> 0x00cb, TRY_LEAVE, TryCatch #6 {Exception -> 0x00cb, all -> 0x00c9, blocks: (B:8:0x0097, B:9:0x009d, B:11:0x00a3, B:13:0x00b6, B:17:0x00ce, B:19:0x00e0, B:25:0x00e6, B:49:0x008e), top: B:48:0x008e }] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC5122Z interfaceC5122Z;
        int i8;
        Boolean bool;
        Object obj2;
        C5379n2 c5379n2;
        InterfaceC5122Z interfaceC5122Z2;
        C5257D0 c5257d0;
        String str;
        Object m8760g;
        String str2;
        C5379n2 c5379n22;
        C6871i c6871i = this.f21405s;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f21404r;
        Context context = this.f21408v;
        InterfaceC5122Z interfaceC5122Z3 = this.f21409w;
        try {
        } catch (Exception e3) {
            e = e3;
            interfaceC5122Z = interfaceC5122Z3;
            i8 = 1;
        } catch (Throwable th) {
            th = th;
            interfaceC5122Z = interfaceC5122Z3;
        }
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            String m8807g = AbstractC5275J0.m8807g(c6871i.f27511b);
            Iterator it = this.f21406t.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                C5379n2 c5379n23 = (C5379n2) obj2;
                if (AbstractC5275J0.m8807g(c5379n23.f21845b).equals(m8807g) || AbstractC5275J0.m8807g(c5379n23.f21846c).equals(m8807g)) {
                    break;
                }
            }
            c5379n2 = (C5379n2) obj2;
            if (c5379n2 != null) {
                interfaceC5122Z2 = interfaceC5122Z3;
                i8 = 1;
                if (c5379n2 == null) {
                    this.f21407u.mo350c(c5379n2);
                } else {
                    Toast.makeText(context, "Title not found. Hold the card to open its source.", i8).show();
                }
                bool = Boolean.FALSE;
                interfaceC5122Z = interfaceC5122Z2;
                interfaceC5122Z.setValue(bool);
                return C0900B.f3255a;
            }
            try {
                c5257d0 = C5257D0.f21180a;
                str = c6871i.f27511b;
                this.f21403q = m8807g;
                this.f21404r = 1;
                interfaceC5122Z2 = interfaceC5122Z3;
                i8 = 1;
            } catch (Exception e8) {
                e = e8;
                interfaceC5122Z2 = interfaceC5122Z3;
                i8 = 1;
            } catch (Throwable th2) {
                th = th2;
                interfaceC5122Z2 = interfaceC5122Z3;
            }
            try {
                m8760g = C5257D0.m8760g(c5257d0, 0, str, null, null, null, null, null, null, null, null, this, 1021);
                if (m8760g == enumC2975a) {
                    return enumC2975a;
                }
                str2 = m8807g;
            } catch (Exception e9) {
                e = e9;
                interfaceC5122Z = interfaceC5122Z2;
                try {
                    if (e instanceof CancellationException) {
                        throw e;
                    }
                    Toast.makeText(context, "Could not open the title. Hold the card for its source.", i8).show();
                    bool = Boolean.FALSE;
                    interfaceC5122Z.setValue(bool);
                    return C0900B.f3255a;
                } catch (Throwable th3) {
                    th = th3;
                    interfaceC5122Z.setValue(Boolean.FALSE);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                interfaceC5122Z = interfaceC5122Z2;
                interfaceC5122Z.setValue(Boolean.FALSE);
                throw th;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str3 = this.f21403q;
            AbstractC4759u.m7881Y(obj);
            str2 = str3;
            interfaceC5122Z2 = interfaceC5122Z3;
            i8 = 1;
            m8760g = obj;
        }
        Iterator it2 = ((Iterable) m8760g).iterator();
        while (true) {
            if (!it2.hasNext()) {
                c5379n22 = 0;
                break;
            }
            c5379n22 = it2.next();
            C5379n2 c5379n24 = (C5379n2) c5379n22;
            if (AbstractC5275J0.m8807g(c5379n24.f21845b).equals(str2) || AbstractC5275J0.m8807g(c5379n24.f21846c).equals(str2)) {
                break;
            }
        }
        c5379n2 = c5379n22;
        if (c5379n2 == null) {
        }
        bool = Boolean.FALSE;
        interfaceC5122Z = interfaceC5122Z2;
        interfaceC5122Z.setValue(bool);
        return C0900B.f3255a;
    }
}
