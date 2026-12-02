package p331l7;

import java.util.ArrayList;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.C2724k;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p129P.AbstractC3488b;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.EnumC7633E;
import p293h7.InterfaceC7631D;
import p313j7.C8959q;
import p313j7.EnumC8943a;
import p313j7.InterfaceC8960r;
import p313j7.InterfaceC8962t;
import p322k7.InterfaceC9517h;
import p322k7.InterfaceC9519i;

/* renamed from: l7.g */
/* loaded from: classes.dex */
public abstract class AbstractC10075g implements InterfaceC10091w {

    /* renamed from: m */
    public final InterfaceC2723j f43205m;

    /* renamed from: n */
    public final int f43206n;

    /* renamed from: o */
    public final EnumC8943a f43207o;

    public AbstractC10075g(InterfaceC2723j interfaceC2723j, int i8, EnumC8943a enumC8943a) {
        this.f43205m = interfaceC2723j;
        this.f43206n = i8;
        this.f43207o = enumC8943a;
    }

    @Override // p331l7.InterfaceC10091w
    /* renamed from: a */
    public final InterfaceC9517h mo15729a(InterfaceC2723j interfaceC2723j, int i8, EnumC8943a enumC8943a) {
        InterfaceC2723j interfaceC2723j2 = this.f43205m;
        InterfaceC2723j mo3362t = interfaceC2723j.mo3362t(interfaceC2723j2);
        EnumC8943a enumC8943a2 = EnumC8943a.f37468m;
        EnumC8943a enumC8943a3 = this.f43207o;
        int i9 = this.f43206n;
        if (enumC8943a == enumC8943a2) {
            if (i9 != -3) {
                if (i8 != -3) {
                    if (i9 != -2) {
                        if (i8 != -2) {
                            i8 += i9;
                            if (i8 < 0) {
                                i8 = Integer.MAX_VALUE;
                            }
                        }
                    }
                }
                i8 = i9;
            }
            enumC8943a = enumC8943a3;
        }
        return (AbstractC5444k.m9023c(mo3362t, interfaceC2723j2) && i8 == i9 && enumC8943a == enumC8943a3) ? this : mo15766e(mo3362t, i8, enumC8943a);
    }

    @Override // p322k7.InterfaceC9517h
    /* renamed from: b */
    public Object mo5838b(InterfaceC9519i interfaceC9519i, InterfaceC2717d interfaceC2717d) {
        Object m13230k = AbstractC7635F.m13230k(new C10073e(interfaceC9519i, this, null), interfaceC2717d);
        return m13230k == EnumC2975a.f10724m ? m13230k : C0900B.f3255a;
    }

    /* renamed from: c */
    public String mo15767c() {
        return null;
    }

    /* renamed from: d */
    public abstract Object mo15765d(InterfaceC8960r interfaceC8960r, InterfaceC2717d interfaceC2717d);

    /* renamed from: e */
    public abstract AbstractC10075g mo15766e(InterfaceC2723j interfaceC2723j, int i8, EnumC8943a enumC8943a);

    /* renamed from: f */
    public InterfaceC9517h mo15768f() {
        return null;
    }

    /* renamed from: g */
    public InterfaceC8962t mo15769g(InterfaceC7631D interfaceC7631D) {
        int i8 = this.f43206n;
        if (i8 == -3) {
            i8 = -2;
        }
        EnumC7633E enumC7633E = EnumC7633E.f31445o;
        InterfaceC5044e c10074f = new C10074f(this, null);
        C8959q c8959q = new C8959q(AbstractC7635F.m13244y(interfaceC7631D, this.f43205m), AbstractC3488b.m6384a(i8, 4, this.f43207o));
        c8959q.m13284p0(enumC7633E, c8959q, c10074f);
        return c8959q;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String mo15767c = mo15767c();
        if (mo15767c != null) {
            arrayList.add(mo15767c);
        }
        C2724k c2724k = C2724k.f9706m;
        InterfaceC2723j interfaceC2723j = this.f43205m;
        if (interfaceC2723j != c2724k) {
            arrayList.add("context=" + interfaceC2723j);
        }
        int i8 = this.f43206n;
        if (i8 != -3) {
            arrayList.add("capacity=" + i8);
        }
        EnumC8943a enumC8943a = EnumC8943a.f37468m;
        EnumC8943a enumC8943a2 = this.f43207o;
        if (enumC8943a2 != enumC8943a) {
            arrayList.add("onBufferOverflow=" + enumC8943a2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        return AbstractC5147m.m8447r(sb, AbstractC1147p.m2306R0(arrayList, ", ", null, null, 0, null, null, 62), ']');
    }
}
