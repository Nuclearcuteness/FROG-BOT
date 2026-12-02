package p293h7;

import p093K6.AbstractC2714a;
import p093K6.C2718e;
import p093K6.C2724k;
import p093K6.InterfaceC2719f;
import p093K6.InterfaceC2721h;
import p093K6.InterfaceC2722i;
import p093K6.InterfaceC2723j;
import p195W6.AbstractC5444k;
import p340m7.AbstractC10203a;
import p340m7.C10211i;

/* renamed from: h7.z */
/* loaded from: classes.dex */
public abstract class AbstractC7719z extends AbstractC2714a implements InterfaceC2719f {

    /* renamed from: n */
    public static final C7717y f31565n = new C7717y(C2718e.f9704m, C7715x.f31559n);

    public AbstractC7719z() {
        super(C2718e.f9704m);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0026 A[RETURN] */
    /* JADX WARN: Type inference failed for: r4v2, types: [V6.c, W6.l] */
    @Override // p093K6.AbstractC2714a, p093K6.InterfaceC2723j
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC2723j mo3359E(InterfaceC2722i interfaceC2722i) {
        AbstractC5444k.m9028h(interfaceC2722i, "key");
        boolean z8 = interfaceC2722i instanceof C7717y;
        C2724k c2724k = C2724k.f9706m;
        if (z8) {
            C7717y c7717y = (C7717y) interfaceC2722i;
            InterfaceC2722i interfaceC2722i2 = this.f9700m;
            return (interfaceC2722i2 == c7717y || c7717y.f31563n == interfaceC2722i2) ? ((InterfaceC2721h) c7717y.f31562m.mo350c(this)) != null ? c2724k : this : this;
        }
        if (C2718e.f9704m == interfaceC2722i) {
        }
    }

    /* renamed from: Q */
    public abstract void mo3539Q(InterfaceC2723j interfaceC2723j, Runnable runnable);

    /* renamed from: R */
    public void mo13352R(InterfaceC2723j interfaceC2723j, Runnable runnable) {
        mo3539Q(interfaceC2723j, runnable);
    }

    /* renamed from: S */
    public boolean mo7558S(InterfaceC2723j interfaceC2723j) {
        return !(this instanceof AbstractC7654O0);
    }

    /* renamed from: T */
    public AbstractC7719z mo13353T(int i8) {
        AbstractC10203a.m16300a(i8);
        return new C10211i(this, i8);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + AbstractC7635F.m13237r(this);
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [V6.c, W6.l] */
    @Override // p093K6.AbstractC2714a, p093K6.InterfaceC2723j
    /* renamed from: z */
    public final InterfaceC2721h mo3363z(InterfaceC2722i interfaceC2722i) {
        InterfaceC2721h interfaceC2721h;
        AbstractC5444k.m9028h(interfaceC2722i, "key");
        if (!(interfaceC2722i instanceof C7717y)) {
            if (C2718e.f9704m == interfaceC2722i) {
                return this;
            }
            return null;
        }
        C7717y c7717y = (C7717y) interfaceC2722i;
        InterfaceC2722i interfaceC2722i2 = this.f9700m;
        if ((interfaceC2722i2 == c7717y || c7717y.f31563n == interfaceC2722i2) && (interfaceC2721h = (InterfaceC2721h) c7717y.f31562m.mo350c(this)) != null) {
            return interfaceC2721h;
        }
        return null;
    }
}
