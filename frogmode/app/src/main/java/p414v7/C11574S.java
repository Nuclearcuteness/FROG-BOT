package p414v7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p041E6.EnumC0909h;
import p050F6.AbstractC1147p;
import p050F6.C1119A;
import p050F6.C1157z;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5040a;
import p193W4.C5370l1;
import p195W6.AbstractC5444k;
import p316k1.AbstractC8970b;
import p398t7.C11145i;
import p442z0.AbstractC12295c;

/* renamed from: v7.S */
/* loaded from: classes.dex */
public class C11574S implements SerialDescriptor, InterfaceC11602k {

    /* renamed from: a */
    public final String f49196a;

    /* renamed from: b */
    public final InterfaceC11625z f49197b;

    /* renamed from: c */
    public final int f49198c;

    /* renamed from: d */
    public int f49199d = -1;

    /* renamed from: e */
    public final String[] f49200e;

    /* renamed from: f */
    public final List[] f49201f;

    /* renamed from: g */
    public final boolean[] f49202g;

    /* renamed from: h */
    public Object f49203h;

    /* renamed from: i */
    public final Object f49204i;

    /* renamed from: j */
    public final Object f49205j;

    /* renamed from: k */
    public final Object f49206k;

    public C11574S(String str, InterfaceC11625z interfaceC11625z, int i8) {
        this.f49196a = str;
        this.f49197b = interfaceC11625z;
        this.f49198c = i8;
        String[] strArr = new String[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            strArr[i9] = "[UNINITIALIZED]";
        }
        this.f49200e = strArr;
        int i10 = this.f49198c;
        this.f49201f = new List[i10];
        this.f49202g = new boolean[i10];
        this.f49203h = C1119A.f3913m;
        EnumC0909h enumC0909h = EnumC0909h.f3265n;
        final int i11 = 0;
        this.f49204i = AbstractC12295c.m19506A(enumC0909h, new InterfaceC5040a(this) { // from class: v7.Q

            /* renamed from: n */
            public final /* synthetic */ C11574S f49195n;

            {
                this.f49195n = this;
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [E6.g, java.lang.Object] */
            @Override // p186V6.InterfaceC5040a
            /* renamed from: a */
            public final Object mo15a() {
                KSerializer[] childSerializers;
                ArrayList arrayList;
                KSerializer[] typeParametersSerializers;
                switch (i11) {
                    case 0:
                        InterfaceC11625z interfaceC11625z2 = this.f49195n.f49197b;
                        return (interfaceC11625z2 == null || (childSerializers = interfaceC11625z2.childSerializers()) == null) ? AbstractC11572P.f49193b : childSerializers;
                    case 1:
                        InterfaceC11625z interfaceC11625z3 = this.f49195n.f49197b;
                        if (interfaceC11625z3 == null || (typeParametersSerializers = interfaceC11625z3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(typeParametersSerializers.length);
                            for (KSerializer kSerializer : typeParametersSerializers) {
                                arrayList.add(kSerializer.getDescriptor());
                            }
                        }
                        return AbstractC11572P.m18852c(arrayList);
                    default:
                        C11574S c11574s = this.f49195n;
                        return Integer.valueOf(AbstractC11572P.m18853d(c11574s, (SerialDescriptor[]) c11574s.f49205j.getValue()));
                }
            }
        });
        final int i12 = 1;
        this.f49205j = AbstractC12295c.m19506A(enumC0909h, new InterfaceC5040a(this) { // from class: v7.Q

            /* renamed from: n */
            public final /* synthetic */ C11574S f49195n;

            {
                this.f49195n = this;
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [E6.g, java.lang.Object] */
            @Override // p186V6.InterfaceC5040a
            /* renamed from: a */
            public final Object mo15a() {
                KSerializer[] childSerializers;
                ArrayList arrayList;
                KSerializer[] typeParametersSerializers;
                switch (i12) {
                    case 0:
                        InterfaceC11625z interfaceC11625z2 = this.f49195n.f49197b;
                        return (interfaceC11625z2 == null || (childSerializers = interfaceC11625z2.childSerializers()) == null) ? AbstractC11572P.f49193b : childSerializers;
                    case 1:
                        InterfaceC11625z interfaceC11625z3 = this.f49195n.f49197b;
                        if (interfaceC11625z3 == null || (typeParametersSerializers = interfaceC11625z3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(typeParametersSerializers.length);
                            for (KSerializer kSerializer : typeParametersSerializers) {
                                arrayList.add(kSerializer.getDescriptor());
                            }
                        }
                        return AbstractC11572P.m18852c(arrayList);
                    default:
                        C11574S c11574s = this.f49195n;
                        return Integer.valueOf(AbstractC11572P.m18853d(c11574s, (SerialDescriptor[]) c11574s.f49205j.getValue()));
                }
            }
        });
        final int i13 = 2;
        this.f49206k = AbstractC12295c.m19506A(enumC0909h, new InterfaceC5040a(this) { // from class: v7.Q

            /* renamed from: n */
            public final /* synthetic */ C11574S f49195n;

            {
                this.f49195n = this;
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [E6.g, java.lang.Object] */
            @Override // p186V6.InterfaceC5040a
            /* renamed from: a */
            public final Object mo15a() {
                KSerializer[] childSerializers;
                ArrayList arrayList;
                KSerializer[] typeParametersSerializers;
                switch (i13) {
                    case 0:
                        InterfaceC11625z interfaceC11625z2 = this.f49195n.f49197b;
                        return (interfaceC11625z2 == null || (childSerializers = interfaceC11625z2.childSerializers()) == null) ? AbstractC11572P.f49193b : childSerializers;
                    case 1:
                        InterfaceC11625z interfaceC11625z3 = this.f49195n.f49197b;
                        if (interfaceC11625z3 == null || (typeParametersSerializers = interfaceC11625z3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(typeParametersSerializers.length);
                            for (KSerializer kSerializer : typeParametersSerializers) {
                                arrayList.add(kSerializer.getDescriptor());
                            }
                        }
                        return AbstractC11572P.m18852c(arrayList);
                    default:
                        C11574S c11574s = this.f49195n;
                        return Integer.valueOf(AbstractC11572P.m18853d(c11574s, (SerialDescriptor[]) c11574s.f49205j.getValue()));
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: a */
    public final int mo15774a(String str) {
        AbstractC5444k.m9028h(str, "name");
        Integer num = (Integer) this.f49203h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: b */
    public final String mo15775b() {
        return this.f49196a;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: c */
    public AbstractC8970b mo15776c() {
        return C11145i.f47445f;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: d */
    public final List mo15777d() {
        return C1157z.f3959m;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: e */
    public final int mo15778e() {
        return this.f49198c;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [E6.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [E6.g, java.lang.Object] */
    public boolean equals(Object obj) {
        int i8;
        if (this == obj) {
            return true;
        }
        if (obj instanceof C11574S) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (this.f49196a.equals(serialDescriptor.mo15775b()) && Arrays.equals((SerialDescriptor[]) this.f49205j.getValue(), (SerialDescriptor[]) ((C11574S) obj).f49205j.getValue())) {
                int mo15778e = serialDescriptor.mo15778e();
                int i9 = this.f49198c;
                if (i9 == mo15778e) {
                    while (i8 < i9) {
                        i8 = (AbstractC5444k.m9023c(mo15783k(i8).mo15775b(), serialDescriptor.mo15783k(i8).mo15775b()) && AbstractC5444k.m9023c(mo15783k(i8).mo15776c(), serialDescriptor.mo15783k(i8).mo15776c())) ? i8 + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: f */
    public final String mo15779f(int i8) {
        return this.f49200e[i8];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: g */
    public boolean mo15780g() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    @Override // p414v7.InterfaceC11602k
    /* renamed from: h */
    public final Set mo18399h() {
        return this.f49203h.keySet();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [E6.g, java.lang.Object] */
    public int hashCode() {
        return ((Number) this.f49206k.getValue()).intValue();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: i */
    public final boolean mo15781i() {
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: j */
    public final List mo15782j(int i8) {
        List list = this.f49201f[i8];
        return list == null ? C1157z.f3959m : list;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [E6.g, java.lang.Object] */
    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: k */
    public SerialDescriptor mo15783k(int i8) {
        return ((KSerializer[]) this.f49204i.getValue())[i8].getDescriptor();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: l */
    public final boolean mo15784l(int i8) {
        return this.f49202g[i8];
    }

    /* renamed from: m */
    public final void m18855m(String str, boolean z8) {
        AbstractC5444k.m9028h(str, "name");
        int i8 = this.f49199d + 1;
        this.f49199d = i8;
        String[] strArr = this.f49200e;
        strArr[i8] = str;
        this.f49202g[i8] = z8;
        this.f49201f[i8] = null;
        if (i8 == this.f49198c - 1) {
            HashMap hashMap = new HashMap();
            int length = strArr.length;
            for (int i9 = 0; i9 < length; i9++) {
                hashMap.put(strArr[i9], Integer.valueOf(i9));
            }
            this.f49203h = hashMap;
        }
    }

    public String toString() {
        return AbstractC1147p.m2306R0(AbstractC3487a.m6345m0(0, this.f49198c), ", ", this.f49196a.concat("("), ")", 0, null, new C5370l1(28, this), 24);
    }
}
