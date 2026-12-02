package p414v7;

import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p050F6.C1157z;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p316k1.AbstractC8970b;
import p398t7.AbstractC11141e;

/* renamed from: v7.W */
/* loaded from: classes.dex */
public final class C11578W implements SerialDescriptor {

    /* renamed from: a */
    public final String f49209a;

    /* renamed from: b */
    public final AbstractC11141e f49210b;

    public C11578W(String str, AbstractC11141e abstractC11141e) {
        AbstractC5444k.m9028h(abstractC11141e, "kind");
        this.f49209a = str;
        this.f49210b = abstractC11141e;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: a */
    public final int mo15774a(String str) {
        AbstractC5444k.m9028h(str, "name");
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: b */
    public final String mo15775b() {
        return this.f49209a;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: c */
    public final AbstractC8970b mo15776c() {
        return this.f49210b;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: d */
    public final List mo15777d() {
        return C1157z.f3959m;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: e */
    public final int mo15778e() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11578W)) {
            return false;
        }
        C11578W c11578w = (C11578W) obj;
        if (AbstractC5444k.m9023c(this.f49209a, c11578w.f49209a)) {
            if (AbstractC5444k.m9023c(this.f49210b, c11578w.f49210b)) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: f */
    public final String mo15779f(int i8) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: g */
    public final boolean mo15780g() {
        return false;
    }

    public final int hashCode() {
        return (this.f49210b.hashCode() * 31) + this.f49209a.hashCode();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: i */
    public final boolean mo15781i() {
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: j */
    public final List mo15782j(int i8) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: k */
    public final SerialDescriptor mo15783k(int i8) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: l */
    public final boolean mo15784l(int i8) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final String toString() {
        return AbstractC5147m.m8447r(new StringBuilder("PrimitiveDescriptor("), this.f49209a, ')');
    }
}
