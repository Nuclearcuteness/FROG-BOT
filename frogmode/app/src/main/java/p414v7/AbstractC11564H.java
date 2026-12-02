package p414v7;

import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;
import p316k1.AbstractC8970b;
import p349o.AbstractC10303E;
import p398t7.C11145i;

/* renamed from: v7.H */
/* loaded from: classes.dex */
public abstract class AbstractC11564H implements SerialDescriptor {

    /* renamed from: a */
    public final SerialDescriptor f49180a;

    public AbstractC11564H(SerialDescriptor serialDescriptor) {
        this.f49180a = serialDescriptor;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: a */
    public final int mo15774a(String str) {
        AbstractC5444k.m9028h(str, "name");
        Integer m12394L0 = AbstractC7056w.m12394L0(str);
        if (m12394L0 != null) {
            return m12394L0.intValue();
        }
        throw new IllegalArgumentException(str.concat(" is not a valid list index"));
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: c */
    public final AbstractC8970b mo15776c() {
        return C11145i.f47446g;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: d */
    public final List mo15777d() {
        return C1157z.f3959m;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: e */
    public final int mo15778e() {
        return 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC11564H)) {
            return false;
        }
        AbstractC11564H abstractC11564H = (AbstractC11564H) obj;
        return AbstractC5444k.m9023c(this.f49180a, abstractC11564H.f49180a) && AbstractC5444k.m9023c(mo15775b(), abstractC11564H.mo15775b());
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
        return mo15775b().hashCode() + (this.f49180a.hashCode() * 31);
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
        StringBuilder m16470x = AbstractC10303E.m16470x("Illegal index ", i8, ", ");
        m16470x.append(mo15775b());
        m16470x.append(" expects only non-negative indices");
        throw new IllegalArgumentException(m16470x.toString().toString());
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: k */
    public final SerialDescriptor mo15783k(int i8) {
        if (i8 >= 0) {
            return this.f49180a;
        }
        StringBuilder m16470x = AbstractC10303E.m16470x("Illegal index ", i8, ", ");
        m16470x.append(mo15775b());
        m16470x.append(" expects only non-negative indices");
        throw new IllegalArgumentException(m16470x.toString().toString());
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: l */
    public final boolean mo15784l(int i8) {
        if (i8 >= 0) {
            return false;
        }
        StringBuilder m16470x = AbstractC10303E.m16470x("Illegal index ", i8, ", ");
        m16470x.append(mo15775b());
        m16470x.append(" expects only non-negative indices");
        throw new IllegalArgumentException(m16470x.toString().toString());
    }

    public final String toString() {
        return mo15775b() + '(' + this.f49180a + ')';
    }
}
