package p398t7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p013B4.C0339a;
import p041E6.C0911j;
import p041E6.C0916o;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1122D;
import p050F6.C1123E;
import p050F6.C1134c;
import p129P.AbstractC3487a;
import p188W.AbstractC5147m;
import p193W4.C5370l1;
import p195W6.AbstractC5444k;
import p316k1.AbstractC8970b;
import p414v7.AbstractC11572P;
import p414v7.InterfaceC11602k;
import p442z0.AbstractC12295c;

/* renamed from: t7.f */
/* loaded from: classes.dex */
public final class C11142f implements SerialDescriptor, InterfaceC11602k {

    /* renamed from: a */
    public final String f47431a;

    /* renamed from: b */
    public final AbstractC8970b f47432b;

    /* renamed from: c */
    public final int f47433c;

    /* renamed from: d */
    public final List f47434d;

    /* renamed from: e */
    public final HashSet f47435e;

    /* renamed from: f */
    public final String[] f47436f;

    /* renamed from: g */
    public final SerialDescriptor[] f47437g;

    /* renamed from: h */
    public final List[] f47438h;

    /* renamed from: i */
    public final boolean[] f47439i;

    /* renamed from: j */
    public final Map f47440j;

    /* renamed from: k */
    public final SerialDescriptor[] f47441k;

    /* renamed from: l */
    public final C0916o f47442l;

    public C11142f(String str, AbstractC8970b abstractC8970b, int i8, List list, C11137a c11137a) {
        AbstractC5444k.m9028h(str, "serialName");
        this.f47431a = str;
        this.f47432b = abstractC8970b;
        this.f47433c = i8;
        this.f47434d = c11137a.f47415b;
        ArrayList arrayList = c11137a.f47416c;
        this.f47435e = AbstractC1147p.m2330p1(arrayList);
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.f47436f = strArr;
        this.f47437g = AbstractC11572P.m18852c(c11137a.f47418e);
        this.f47438h = (List[]) c11137a.f47419f.toArray(new List[0]);
        ArrayList arrayList2 = c11137a.f47420g;
        AbstractC5444k.m9028h(arrayList2, "<this>");
        boolean[] zArr = new boolean[arrayList2.size()];
        Iterator it = arrayList2.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            zArr[i9] = ((Boolean) it.next()).booleanValue();
            i9++;
        }
        this.f47439i = zArr;
        AbstractC5444k.m9028h(strArr, "<this>");
        C1123E c1123e = new C1123E(new C0339a(1, strArr));
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(c1123e, 10));
        Iterator it2 = c1123e.iterator();
        while (true) {
            C1134c c1134c = (C1134c) it2;
            if (!((Iterator) c1134c.f3941o).hasNext()) {
                this.f47440j = AbstractC1125G.m2232k0(arrayList3);
                this.f47441k = AbstractC11572P.m18852c(list);
                this.f47442l = AbstractC12295c.m19507B(new C0339a(12, this));
                return;
            }
            C1122D c1122d = (C1122D) c1134c.next();
            arrayList3.add(new C0911j(c1122d.f3916b, Integer.valueOf(c1122d.f3915a)));
        }
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: a */
    public final int mo15774a(String str) {
        AbstractC5444k.m9028h(str, "name");
        Integer num = (Integer) this.f47440j.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: b */
    public final String mo15775b() {
        return this.f47431a;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: c */
    public final AbstractC8970b mo15776c() {
        return this.f47432b;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: d */
    public final List mo15777d() {
        return this.f47434d;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: e */
    public final int mo15778e() {
        return this.f47433c;
    }

    public final boolean equals(Object obj) {
        int i8;
        if (this == obj) {
            return true;
        }
        if (obj instanceof C11142f) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (AbstractC5444k.m9023c(this.f47431a, serialDescriptor.mo15775b()) && Arrays.equals(this.f47441k, ((C11142f) obj).f47441k)) {
                int mo15778e = serialDescriptor.mo15778e();
                int i9 = this.f47433c;
                if (i9 == mo15778e) {
                    while (i8 < i9) {
                        SerialDescriptor[] serialDescriptorArr = this.f47437g;
                        i8 = (AbstractC5444k.m9023c(serialDescriptorArr[i8].mo15775b(), serialDescriptor.mo15783k(i8).mo15775b()) && AbstractC5444k.m9023c(serialDescriptorArr[i8].mo15776c(), serialDescriptor.mo15783k(i8).mo15776c())) ? i8 + 1 : 0;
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
        return this.f47436f[i8];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: g */
    public final boolean mo15780g() {
        return false;
    }

    @Override // p414v7.InterfaceC11602k
    /* renamed from: h */
    public final Set mo18399h() {
        return this.f47435e;
    }

    public final int hashCode() {
        return ((Number) this.f47442l.getValue()).intValue();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: i */
    public final boolean mo15781i() {
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: j */
    public final List mo15782j(int i8) {
        return this.f47438h[i8];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: k */
    public final SerialDescriptor mo15783k(int i8) {
        return this.f47437g[i8];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: l */
    public final boolean mo15784l(int i8) {
        return this.f47439i[i8];
    }

    public final String toString() {
        return AbstractC1147p.m2306R0(AbstractC3487a.m6345m0(0, this.f47433c), ", ", AbstractC5147m.m8447r(new StringBuilder(), this.f47431a, '('), ")", 0, null, new C5370l1(27, this), 24);
    }
}
