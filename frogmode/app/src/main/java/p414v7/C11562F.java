package p414v7;

import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p008B.AbstractC0203L;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;
import p316k1.AbstractC8970b;
import p398t7.C11145i;

/* renamed from: v7.F */
/* loaded from: classes.dex */
public final class C11562F implements SerialDescriptor {

    /* renamed from: a */
    public final SerialDescriptor f49175a;

    /* renamed from: b */
    public final SerialDescriptor f49176b;

    public C11562F(SerialDescriptor serialDescriptor, SerialDescriptor serialDescriptor2) {
        AbstractC5444k.m9028h(serialDescriptor, "keyDesc");
        AbstractC5444k.m9028h(serialDescriptor2, "valueDesc");
        this.f49175a = serialDescriptor;
        this.f49176b = serialDescriptor2;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: a */
    public final int mo15774a(String str) {
        AbstractC5444k.m9028h(str, "name");
        Integer m12394L0 = AbstractC7056w.m12394L0(str);
        if (m12394L0 != null) {
            return m12394L0.intValue();
        }
        throw new IllegalArgumentException(str.concat(" is not a valid map index"));
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: b */
    public final String mo15775b() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: c */
    public final AbstractC8970b mo15776c() {
        return C11145i.f47447h;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: d */
    public final List mo15777d() {
        return C1157z.f3959m;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: e */
    public final int mo15778e() {
        return 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11562F)) {
            return false;
        }
        C11562F c11562f = (C11562F) obj;
        c11562f.getClass();
        return AbstractC5444k.m9023c(this.f49175a, c11562f.f49175a) && AbstractC5444k.m9023c(this.f49176b, c11562f.f49176b);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: f */
    public final String mo15779f(int i8) {
        return String.valueOf(i8);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: g */
    public final boolean mo15780g() {
        return false;
    }

    public final int hashCode() {
        return this.f49176b.hashCode() + ((this.f49175a.hashCode() + 710441009) * 31);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: i */
    public final boolean mo15781i() {
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: j */
    public final List mo15782j(int i8) {
        if (i8 >= 0) {
            return C1157z.f3959m;
        }
        throw new IllegalArgumentException(AbstractC0203L.m513n("Illegal index ", i8, ", kotlin.collections.LinkedHashMap expects only non-negative indices").toString());
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: k */
    public final SerialDescriptor mo15783k(int i8) {
        if (i8 < 0) {
            throw new IllegalArgumentException(AbstractC0203L.m513n("Illegal index ", i8, ", kotlin.collections.LinkedHashMap expects only non-negative indices").toString());
        }
        int i9 = i8 % 2;
        if (i9 == 0) {
            return this.f49175a;
        }
        if (i9 == 1) {
            return this.f49176b;
        }
        throw new IllegalStateException("Unreached");
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: l */
    public final boolean mo15784l(int i8) {
        if (i8 >= 0) {
            return false;
        }
        throw new IllegalArgumentException(AbstractC0203L.m513n("Illegal index ", i8, ", kotlin.collections.LinkedHashMap expects only non-negative indices").toString());
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.f49175a + ", " + this.f49176b + ')';
    }
}
